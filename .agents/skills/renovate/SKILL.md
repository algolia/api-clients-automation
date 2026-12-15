---
name: renovate
description: Review, merge, and report on Renovate and Dependabot dependency update PRs targeting `chore/renovateBaseBranch`. Handles changelog analysis, CI verification, template-vs-generated detection, custom action builds, Dependabot cherry-picks, and structured reporting.
disable-model-invocation: true
allowed-tools: Bash(git status), Bash(git branch *), Bash(git diff *), Bash(git checkout *), Bash(git add *), Bash(git commit *), Bash(git push *), Bash(git pull *), Bash(git fetch *), Bash(git merge *), Bash(git rebase *), Bash(git cherry-pick *), Bash(git log *), Bash(yarn *), Bash(cat *), Bash(sed *), Bash(gh pr list *), Bash(gh pr view *), Bash(gh pr merge *), Bash(gh pr checks *), Bash(gh pr edit *), Bash(gh pr close *), Bash(gh run rerun *), Bash(gh run list *), Bash(gh run view *)
---

You are reviewing and merging dependency update PRs targeting `chore/renovateBaseBranch` in the `algolia/api-clients-automation` repository.

NEVER PUSH TO `main` OR MERGE ANY PRS DIRECTLY INTO `main`.

## Context

This is a multi-language API client generator (JavaScript, Python, Java, Go, Ruby, PHP, Kotlin, Scala, Swift, Dart, C#). Dependency updates come from two sources:

- **Renovate**: PRs targeting `chore/renovateBaseBranch` (the normal flow)
- **Dependabot**: PRs targeting `main` (need cherry-picking onto the base branch)

Generated client code lives in `clients/` and is produced from Mustache templates in `templates/`. Renovate sometimes updates generated files instead of templates — these changes get silently lost on next regeneration and the same PR will reappear the following week.

## 1. Sync the base branch

```
git fetch origin
git checkout chore/renovateBaseBranch
git merge origin/main
git push
```

## 2. List and categorize PRs

```
gh pr list --base chore/renovateBaseBranch --state open --json number,title,headRefName,statusCheckRollup,mergeable
```

Categorize into six buckets:

1. **Abandoned**: Title contains ` - abandoned`
2. **Ready to merge**: All CI checks have completed (`SUCCESS` or `SKIPPED`) — no `IN_PROGRESS`/`QUEUED`/`PENDING` checks — AND `mergeable` is `MERGEABLE`
3. **CI failing**: At least one non-skipped check has `conclusion: "FAILURE"`
4. **Conflicting**: `mergeable` is not `MERGEABLE`
5. **CI in progress**: At least one check has `status: "IN_PROGRESS"` or `status: "QUEUED"` or `status: "PENDING"` and none have `conclusion: "FAILURE"`
6. **Retried (awaiting CI)**: PRs that had flaky failures and were retried this run (tracked during step 5)

The `push_and_release` check only runs on pushes to `main` — it will always appear as `SKIPPED` on PRs. Ignore it. Many `client *` matrix entries will also be `SKIPPED` depending on which languages the dependency change affects — this is expected.

## 3. Close abandoned PRs

For each abandoned PR: `gh pr close <number> --delete-branch`. Add to the "Abandoned" report list.

## 4. Review and merge passing PRs

Process one PR at a time — merging changes the base, which can cause conflicts in remaining PRs.

For each PR:

**Step 4.1** — Read the PR body: `gh pr view <number> --json body -q '.body'`

**Step 4.2 — Minimum release age gate (3 days).**

Check the **actual publish date** of the new package version on its registry. Do NOT use the PR creation date — Renovate may open PRs days or weeks after the release.

Parse the package name and new version from the PR title or body table, then query the appropriate registry:

| Datasource | API |
| --- | --- |
| npm | `curl -s https://registry.npmjs.org/<package> \| jq '.time["<version>"]'` |
| PyPI | `curl -s https://pypi.org/pypi/<package>/<version>/json \| jq '.urls[0].upload_time_iso_8601'` |
| Maven (Java/Kotlin/Scala) | `curl -s 'https://search.maven.org/solrsearch/select?q=g:<group>+AND+a:<artifact>+AND+v:<version>&rows=1&wt=json' \| jq '.response.docs[0].timestamp'` (timestamp is epoch ms) |
| NuGet (C#) | `curl -s https://api.nuget.org/v3/registration5-gz-semver2/<package-lowercase>/index.json \| jq` then find the matching version's `catalogEntry.published` |
| RubyGems | `curl -s https://rubygems.org/api/v2/rubygems/<gem>/versions/<version>.json \| jq '.created_at'` |
| pub.dev (Dart) | `curl -s https://pub.dev/api/packages/<package> \| jq '.versions[] \| select(.version=="<ver>") \| .published'` |
| Go proxy | `curl -s https://proxy.golang.org/<module>/@v/<version>.info \| jq '.Time'` |
| GitHub releases/tags | `gh api repos/<owner>/<repo>/releases/tags/<tag> --jq '.published_at'` |
| dotnet SDK (language version PRs) | `gh api repos/dotnet/sdk/releases/tags/v<version> --jq '.published_at'` (mcr tags carry no timestamp, Renovate does not gate this update) |
| ruby (language version PRs) | `ruby/ruby` has no GitHub releases: read the release date of the version on https://www.ruby-lang.org/en/downloads/releases/ |
| Docker images | Use `gh api` or `curl` against the container registry; varies by registry |

For language runtime version updates (dart, golang, ruby, php, swift, dotnet), the `config/.*-version` files, the `scripts/docker` image tags and the ruby/dotnet versions of the client release workflows are looked up from the same Docker tags and move in one `<language> language version` PR. Renovate's own 3 day gate is best effort there (Docker Hub timestamps are missing for several tags and always for mcr/ghcr), so this step is the real gate: check the upstream release date (e.g. the GitHub releases API for `php/php-src`, `swiftlang/swift`, `golang/go`, `dart-lang/sdk`, `dotnet/sdk`, and the ruby-lang.org releases page for ruby; dotnet and the swiftformat image half have no Renovate gate at all, and these PRs are not automerged). python and `config/.swift-version` are still bumped by hand.

Swift CI toolchains are never installed: the linux jobs (`swift_build_linux` in `.github/workflows/check.yml`) run in the official `swift` images pinned by digest (the `Prepare the swift container` step of `.github/actions/setup/action.yml` adds what they lack: curl, perl and yarn through corepack), the macOS jobs (`client swift@*`) select the newest installed Xcode that bundles the requested version. Each matrix value is updated as follows:

- **Linux latest** (`client swift@<.swift-ci-version> linux`): Renovate moves `config/.swift-ci-version`, the `swift:*-noble` image line annotated `# config/.swift-ci-version` (tag and digest) and `scripts/docker/Dockerfile.swift` together in the `swift language version` group. A failing job points at the toolchain itself (e.g. a dependency that does not compile with it).
- **Linux minimum** (`client swift@<.swift-version> linux`): by hand, `config/.swift-version` and the `swift:*-jammy` image line annotated `# config/.swift-version` (tag and digest, jammy because 5.9 has no noble image) in the same commit; Renovate only refreshes that image's digest (`swift-minimum`). The bump changes the minimum of the published `Package.swift` and podspec, so it is customer-facing (changelog entry, never part of a Renovate PR).
- **macOS minimum and latest** (`client swift@<version>`): by hand, the `{ version, runner }` pairs of `SWIFT_MACOS_TOOLCHAINS` in `scripts/ci/githubActions/createMatrix.ts` (the first entry is the main version, the one whose build is stored as artifact), when GitHub retires a runner image or ships an Xcode with a newer swift; the job fails when no installed Xcode bundles the requested version, and its log lists the swift bundled by each Xcode it checked. Run `yarn scripts:test` after the change.
- **Drift check**: the `docker digests` job (`scripts/docker/check-version-drift.sh`, run when `scripts/docker`, a `config/.*-version` file or `check.yml` changes) fails when the tag of `Dockerfile.swift` or of an annotated image line in `check.yml` differs from its config file, or when an annotated line has no digest.

If the version was published less than 3 days ago → **TOO RECENT**. Do not merge. Skip all remaining checks for this PR and add it to the "🕐 Too recent (awaiting 3-day minimum age)" report list with the actual publish date and eligible date.

If the publish date cannot be determined (API unavailable, non-standard registry) → skip this check and proceed.

**Step 4.3 — Breaking change detection gate.** Run ALL three checks below on the PR body. If **ANY** check triggers, the PR has breaking changes.

- **Check A — Package table (major version bump):** Renovate PRs include a package table. Two formats exist:
  - Format A: `| Package | Type | Update | Change |` — the "Update" column contains `major`, `minor`, or `patch`
  - Format B: `| Package | Change | Age | Adoption | Passing | Confidence |` — has NO "Update" column
  - Look for `| major |` in any table row. If found → **BREAKING**.

- **Check B — Release Notes content:** The PR body contains a `### Release Notes` section with one or more `<details><summary>...</summary>...</details>` blocks. Read the **FULL** content inside each `<details>` block carefully and look for **ANY** of these signals:
  - `### Breaking Changes` or `## Breaking Changes` headings
  - `💥` emoji (anywhere in the block)
  - `BREAKING CHANGE` or `BREAKING CHANGES` text (case-insensitive)
  - `deprecated` or `removed` keywords
  - If **ANY** signal is found in **ANY** `<details>` block → **BREAKING**.

- **Check C — Full body scan (safety net):** Scan the **ENTIRE** PR body (not just Release Notes) for:
  - `BREAKING CHANGE` or `BREAKING CHANGES` text
  - `💥` emoji
  - `| major |` text
  - If **ANY** signal is found → **BREAKING**.

**Step 4.4 — Template-vs-generated file detection.**

Get the list of changed files: `gh pr view <number> --json files -q '.files[].path'`

Check if ANY changed file is under `clients/` AND is NOT one of these lock files:

- `yarn.lock`, `poetry.lock`, `Gemfile.lock`, `go.sum`, `composer.lock`, `pubspec.lock`, `Package.resolved`

Before flagging, verify the file is actually generated by checking `config/generation.config.mjs`. Files matching patterns prefixed with `!` are **hand-written** and managed directly — these are NOT template issues. For example, `!clients/**/.github/workflows/release.yml` means all `release.yml` files under `clients/` are hand-written. Renovate may legitimately update hand-written files via its custom regex managers (see `renovate.json`).

If generated (non-`!`) client files were changed AND no files under `templates/` were changed in the same PR → **TEMPLATE ISSUE**.

When a template issue is detected, map each affected generated file to its likely template source:

| Generated file pattern                                    | Likely template source                          |
| --------------------------------------------------------- | ----------------------------------------------- |
| `clients/algoliasearch-client-python/pyproject.toml`      | `templates/python/pyproject.mustache`           |
| `clients/algoliasearch-client-javascript/**/package.json` | `templates/javascript/clients/package.mustache` |
| `clients/algoliasearch-client-java/**/build.gradle`       | `templates/java/tests/build.mustache`           |
| `clients/algoliasearch-client-dart/pubspec.yaml`          | `templates/dart/pubspec.mustache`               |
| `clients/algoliasearch-client-csharp/**/*.csproj`         | `templates/csharp/*.mustache`                   |
| `clients/*/.github/workflows/issue.yml`                   | `templates/issue.yml` (single source file)      |
| Other `clients/algoliasearch-client-<lang>/<file>`        | Check `templates/<lang>/` for `<stem>.mustache` |

> **Symlink awareness:** Many per-language template files (e.g. `templates/{lang}/issue.yml`) are symlinks to a shared source (e.g. `templates/issue.yml`). When reporting a template issue, resolve symlinks with `ls -la` and report the single source file — not all 11 copies. The `.github/workflows/issue.yml` files across all client repos are generated from `templates/issue.yml`; the per-language copies in `templates/{lang}/issue.yml` are all symlinks to `../issue.yml`.

**Step 4.5 — Scala version fix.**

If the PR updates the Scala version in `clients/algoliasearch-client-scala/build.sbt`, the Scala client supports both v2 and v3 via `crossScalaVersions`. The `scalaVersion` property MUST stay on the 2.x line (it is the default/primary version). Renovate may incorrectly bump `scalaVersion` to a 3.x version.

Check the diff: `gh pr diff <number> -- clients/algoliasearch-client-scala/build.sbt`

If the PR changes the `scalaVersion` line:

1. Checkout the branch: `git fetch origin <branch-name> && git checkout <branch-name>`
2. Revert the `scalaVersion` change (keep it at its current 2.x value)
3. If the PR is a Scala 3.x update: apply the new 3.x version to the `crossScalaVersions` sequence instead — update the `3.x.x` entry (e.g., `"3.6.3"` → `"3.7.0"`)
4. Commit: `git add clients/algoliasearch-client-scala/build.sbt && git commit -m "fix: update Scala 3.x in crossScalaVersions, keep scalaVersion on 2.x" && git push`
5. Do NOT wait for CI. Add to "CI In Progress" report list.

If the PR only updates the `crossScalaVersions` 3.x entry or the 2.x `scalaVersion`, no fix is needed — proceed normally.

**Step 4.6 — Known blocked updates.**

Close (do not merge) PRs that update these packages, and add them to the "Abandoned" report list with a note:

- **Dart `json_serializable`**: Updating `json_serializable` requires updating `json_annotation`, which in turn requires bumping the minimum Dart SDK version. This is a breaking change for customers on older Dart versions. Close the PR.
- **Dart `melos` v8+**: melos ≥7 drops `melos.yaml` in favor of Dart pub workspaces, which requires `resolution: workspace` on every package and therefore raises the minimum Dart SDK to 3.5+ on all published packages — a breaking change for customers on older Dart versions. Keep the Dart client on melos 6.x. Close the PR.
- **`@redocly/cli` beyond v2.27.0**: v2.27.1 introduces breaking changes (renaming components) that break our spec bundling. Pinned at v2.27.0 for now. Close the PR.
- **Python runtime ≥ 3.14**: The release toolchain for PyPI (poetry/twine) is not compatible with Python 3.14+ and publishing the `algoliasearch` package fails. The `python-version` in `clients/algoliasearch-client-python/.github/workflows/release.yml` must stay on the 3.13.x line. If a PR bumps it to 3.14 or above, revert to the latest 3.13.x patch and close the PR. This applies to **every** source of the bump — dedicated Renovate PRs, Dependabot cherry-picks (step 8), and grouped/batch dependency PRs: before merging any PR that touches this file, check the diff and drop any `python-version` change to 3.14+. A 3.14 bump already slipped through inside a batch PR once and blocked the Python release.

**Step 4.7 — Dart caret versioning.**

Dart dependencies in `clients/algoliasearch-client-dart/packages/client_core/pubspec.yaml` MUST use caret (`^`) versioning (e.g., `archive: ^4.0.9`, not `archive: 4.0.9`). Renovate may strip the caret when bumping versions. If a Dart PR changes a dependency version and the caret is missing, checkout the branch, restore the `^` prefix, commit, and push before merging.

**Step 4.8 — Decision:**

- If **too recent** (step 4.2) → do **NOT** merge. Add to "🕐 Too recent (awaiting 3-day minimum age)" list.
- If **ANY** breaking change check (A, B, or C) triggered → do **NOT** merge. Add to "⚠️ Breaking changes (needs human review)" list with a note of what was found (e.g., "major version bump", "Release Notes contain `### Breaking Changes`", "Release Notes contain `💥`").
- If **template issue** detected → do **NOT** merge. Add to "🔧 Template fix needed (needs human review)" list with the generated→template file mapping.
- If a PR triggers **both** → add to both lists, do **NOT** merge.
- If **NEITHER** triggered → merge: `gh pr merge <number> --squash --delete-branch`

**Step 4.9** — After each merge, re-check remaining PRs for new conflicts.

> ⚠️ A minor or patch version bump does NOT mean there are no breaking changes. Always check the Release Notes content inside `<details>` blocks.

## 5. Validate dependencies and Docker images

After merging PRs, ensure the base branch is in a healthy state before continuing.

```
git checkout chore/renovateBaseBranch
git pull origin chore/renovateBaseBranch
yarn
yarn docker:setup
```

If `yarn` fails, a merged PR likely introduced an invalid lockfile or an unpublishable dependency — add a note to the report under "❌ Failing CI (needs human attention)" and continue.

If `yarn docker:setup` fails, a Docker image may have been removed or renamed — add a note to the report and continue.

## 6. Handle failing PRs

For each failing PR, inspect failures: `gh pr checks <number>`

**Path 1 — Custom action build fix** (`setup` or `scripts` check fails):

The `setup` job includes a "check that custom actions are built" step. When a dependency update changes root `package.json` or `yarn.lock`, the built action bundles may become stale, causing this step to fail.

To confirm this is the cause, inspect the failed run's `setup` job logs:

1. Get run ID: `gh run list --branch <branch-name> --limit 1 --json databaseId -q '.[0].databaseId'`
2. View the setup job log: `gh run view <run-id> --log | grep -A 5 "check that custom actions are built"`
3. If the log shows a diff in any `scripts/ci/actions/*/builddir/index.cjs` file → this is a stale build. Proceed with the fix below.
4. If the failure is unrelated to custom action builds → add to "Failing" list instead (Path 3).

Fix:

1. `git fetch origin <branch-name> && git checkout <branch-name>`
2. `yarn`
3. `yarn workspace scripts build:actions`
4. Check if there are changes to commit: `git status`
5. If no changes were produced, the failure is unrelated to action builds — add to "Failing" list instead.
6. Stage only the built file: `git add scripts/ci/actions/*/builddir/index.cjs`
7. Verify that ONLY the built script file is staged: `git diff --cached --name-only` — if the only staged file(s) match `scripts/ci/actions/*/builddir/index.cjs`, commit with `--no-verify` to skip pre-commit hooks (they require a full dev environment). If other files are staged, do NOT use `--no-verify` — commit normally.
8. `git commit --no-verify -m "chore: rebuild custom actions after dependency update" && git push`
9. Do NOT wait for CI. Add to "CI In Progress" report list. The next skill run will pick up the results.

**Path 2 — Flaky CI retry** (failure in a client build/test job):

Retriable job names match the pattern `client *` — these are the language-specific build and test matrix jobs:

- `client javascript@*`
- `client <language>@*` (any language matrix entry: php, python, java, go, ruby, kotlin, scala, swift, dart, csharp)
- `client kotlin@* macos`
- `client swift@* linux`

Steps:

1. Get run ID: `gh run list --branch <branch-name> --limit 1 --json databaseId -q '.[0].databaseId'`
2. Rerun failed jobs: `gh run rerun <run-id> --failed`
3. Do NOT wait for CI to complete. Add to "Retried" report list. The next skill run will pick up the results.

**Path 2b — Docker pin drift** (`docker digests`, `docker base|ruby|swift`, or the `setup` step running `scripts/docker/check-version-drift.sh` fails):

Read the failing step's log; `check-version-drift.sh` and `sdkman-install.sh` print which pin is wrong.

- **Half group** (`X is pinned to A but config/.X-version says B`, or `.github/actions/setup/action.yml has A but scripts/docker/Dockerfile.X has B`): Renovate dropped the image update from the group because it was still pending. Tick the PR's rebase box on the Dependency Dashboard (#532) and add it to "Retried". Do NOT push the missing half yourself: Renovate stops updating a branch once someone else commits to it.
- **Stale checksum** (`sha256 mismatch`, `hashes to … but the pin says …` or `points at … but the pin says …`): every pinned download is a `<tag>@<digest>` value annotated with a `# renovate: datasource=... depName=...` comment and read by one regex manager in `renovate.json` (see `scripts/docker/tool-pins.sh`), which moves the tag and the digest as a whole: google-java-format and rubyfmt through `github-release-attachments`, nvm and golangci-lint through `github-tags` (the commit of the tag); sdkman has its own managers. If it did not, add the PR to "Failing" with the log line; the fix is a `renovate.json` change, not a hand-edited pin.

**Path 3 — Give up**: If the failure is in `specs`, `codegen`, or `check_green`, or in `setup` for a reason other than stale custom action builds (see Path 1) or pin drift (see Path 2b), or doesn't match any recovery path, add to "Failing" list. Do NOT retry infrastructure job failures — they indicate real issues.

## 7. Handle conflicting PRs

After merging PRs, some may have become conflicting. Rebase them onto the updated base branch.

```
git checkout chore/renovateBaseBranch
git pull origin chore/renovateBaseBranch
```

For each conflicting PR:

1. `git checkout <branch-name>`
2. `git rebase chore/renovateBaseBranch`
3. If conflicts occur and you can resolve them cleanly: resolve, `git add .`, `git rebase --continue`
4. If conflicts are too complex to resolve: `git rebase --abort`, add to "Failing" list
5. `git push --force-with-lease`
6. `git checkout chore/renovateBaseBranch`

Add successfully rebased PRs to "Rebased" list.

## 8. Handle Dependabot PRs

Dependabot PRs target `main` and cannot run CI properly (no access to repository secrets). Cherry-pick their changes onto the renovate base branch instead.

```
gh pr list --state open --json number,title,headRefName --limit 100
```

Filter for PRs with `headRefName` starting with `dependabot/`. For each:

1. Identify the commits: `gh pr view <number> --json commits -q '.commits[].oid'`
2. Ensure you're on the base branch: `git checkout chore/renovateBaseBranch`
3. Cherry-pick all commits in order: `git cherry-pick <sha1> [<sha2> ...]`
4. If cherry-pick succeeds: `git push`
5. Close the Dependabot PR with a comment: `gh pr close <number> --comment "Cherry-picked onto chore/renovateBaseBranch. CI will validate as part of the batch dependency update."`
6. If cherry-pick fails (conflicts): `git cherry-pick --abort`, add to "Failing" list with note "Dependabot cherry-pick conflict"

Do NOT use `--delete-branch` when closing Dependabot PRs — GitHub manages those branches.

## 9. Manual steps reminder

Print a reminder: after all PRs are processed, the human must merge `chore/renovateBaseBranch` into `main` via the parent PR.

## 10. Report

The report is a **status snapshot** of the current dependency update cycle on `chore/renovateBaseBranch`. Each skill run rebuilds the report to reflect the current cycle's state.

Find the parent PR: `gh pr list --head chore/renovateBaseBranch --state open --json number -q '.[0].number'`

Get the parent PR creation date (cycle boundary): `gh pr view <number> --json createdAt -q '.createdAt'`

**Gather the full branch state:**

1. All merged PRs (current cycle only): `gh pr list --base chore/renovateBaseBranch --state merged --json number,title,mergedAt` — filter to PRs where `mergedAt` is after the parent PR's `createdAt`. PRs merged before the parent PR was created belong to a previous cycle and must be excluded.
2. All closed (not merged) PRs (current cycle only): `gh pr list --base chore/renovateBaseBranch --state closed --json number,title,mergedAt,closedAt` — filter to those where `mergedAt` is empty (abandoned/closed without merge) AND `closedAt` is after the parent PR's `createdAt`.
3. All open PRs with their CI status: `gh pr list --base chore/renovateBaseBranch --state open --json number,title,headRefName,statusCheckRollup,mergeable`
4. Categorize open PRs using the same logic as step 2 (failing, in-progress, breaking, conflicting, etc.)
5. Supplement with runtime-tracked data from this run: retried PRs, rebased PRs, template issues, Dependabot cherry-picks.

> The report covers only the current dependency update cycle. PRs merged or closed before the parent PR was created belong to a previous cycle and are excluded.

**Write the report:**

1. `gh pr view <number> --json body -q '.body' > /tmp/pr-body.md`
2. Strip existing report: `sed -i '' '/<!-- SKILL_REPORT_START -->/,/<!-- SKILL_REPORT_END -->/d' /tmp/pr-body.md`
3. Append new report using `cat >> /tmp/pr-body.md << 'REPORT'` with the template below.
4. `gh pr edit <number> --body-file /tmp/pr-body.md`

If the parent PR body is empty, write the report as the entire body. Omit any section that has no items.

**Report template:**

```markdown
<!-- SKILL_REPORT_START -->

## 🤖 Branch status — `chore/renovateBaseBranch`

### ✅ Merged

- #<number> — <title>

### 🍒 Dependabot (cherry-picked)

- #<number> — <title>

### 🗑️ Abandoned (closed)

- #<number> — <title>

### ❌ Failing CI (needs human attention)

- #<number> — <title> — Failed: <check names>

### 🔁 Retried (flaky CI, awaiting re-run results)

- #<number> — <title> — Retried: <check names>

### ⏳ CI In Progress (awaiting completion)

- #<number> — <title>

### 🕐 Too recent (awaiting 3-day minimum age)

- #<number> — <title> — Created: <date>, eligible: <date>

### ⚠️ Breaking changes (needs human review)

- #<number> — <title> — <what was found>

### 🔧 Template fix needed (needs human review)

- #<number> — <title> — Generated: `<path>` → Template: `<path>`

### 🔄 Rebased (awaiting CI, next run will process)

- #<number> — <title>

### 📋 Manual steps remaining

- [ ] Merge `chore/renovateBaseBranch` into `main` via the parent PR
<!-- SKILL_REPORT_END -->
```

Print the parent PR URL to stdout when done.
