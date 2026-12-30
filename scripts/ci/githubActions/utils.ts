import * as core from '@actions/core';

import { LANGUAGES } from '../../common.ts';
import { getLanguageFolder } from '../../config.ts';
import type { Language } from '../../types.ts';
import { getNbGitDiff } from '../utils.ts';

export const SWIFT_CI_VERSION_FILE = 'config/.swift-ci-version';

// changes here affect every image, so they belong to all three per image lists
const DOCKER_COMPOSE_DEPENDENCIES = ['docker-compose.yml', 'scripts/docker/setup.sh'];

export const COMMON_DEPENDENCIES = {
  GITHUB_ACTIONS_CHANGED: ['.github/actions', '.github/workflows'],
  SCRIPTS_CHANGED: [
    'scripts',
    ':!scripts/docker',
    'eslint',
    'yarn.lock',
    '.eslintrc.cjs',
    'config/generation.config.mjs',
    'config/clients.config.json',
    'config/release.config.json',
    'generators',
    'tests/CTS',
    '.nvmrc',
  ],
  COMMON_SPECS_CHANGED: ['specs/common'],
};

/**
 * This dependency array is generated to match the "external" dependencies of a generated client.
 *
 * Those variables are used to determine if jobs should run, based on the changes
 * made in their respective dependencies.
 *
 * Negative paths should start with `:!`.
 *
 * The variable will be accessible in the CI via `steps.diff.outputs.<name>`.
 *
 * Variables starting by `LANGUAGENAME_` will be used in the `createMatrix` to determine
 * if a job should be added.
 */
export const DEPENDENCIES = {
  ...LANGUAGES.reduce(
    (finalDependencies, lang) => {
      const key = `${lang.toUpperCase()}_CLIENT_CHANGED`;
      const langFolder = getLanguageFolder(lang);

      finalDependencies[key] = [
        ':!**node_modules',
        `templates/${lang}`,
        'templates/Bug_report.yml',
        'templates/issue.yml',
        'templates/do-not-edit-this-repository.yml',
        'templates/LICENSE',
        // language related files
        langFolder,
        getVersionFileForLanguage(lang),
        ...(lang === 'swift' ? [SWIFT_CI_VERSION_FILE] : []),
        `tests/output/${lang}`,
        `:!${langFolder}/.github`,
        `:!${langFolder}/README.md`,
      ];

      return finalDependencies;
    },
    { ...COMMON_DEPENDENCIES } as Record<string, string[]>,
  ),
  WEBSITE_CHANGED: ['website', 'scripts/website', 'package.json', 'netlify.toml'],
  // kept out of COMMON_DEPENDENCIES so a docker pin bump does not rerun every client job.
  // the config version files are here so a renovate language bump reaches the tag drift check;
  // java is listed by its real path because config/.java-version is a symlink and its blob
  // holds the target string, so a version change never shows up under the config/ path
  DOCKER_CHANGED: [
    'scripts/docker',
    'docker-compose.yml',
    '.nvmrc',
    'config/.*-version',
    'clients/algoliasearch-client-java/.java-version',
    // hand-written copies of the ruby and dotnet versions, compared with their config file by the tag drift check
    'clients/algoliasearch-client-ruby/.github/workflows/release.yml',
    'clients/algoliasearch-client-swift/.github/workflows/release.yml',
    'clients/algoliasearch-client-csharp/.github/workflows/release.yml',
    // the swift images of the linux swift jobs, compared with their config file by the tag drift check
    '.github/workflows/check.yml',
  ],
  // per image, so a change to one Dockerfile does not rebuild the other two. the three images
  // are independent (none is built FROM another), and only the base one consumes java and node
  DOCKER_BASE_CHANGED: [
    ...DOCKER_COMPOSE_DEPENDENCIES,
    'scripts/docker/Dockerfile.base',
    'scripts/docker/sdkman-install.sh',
    '.nvmrc',
    'config/.csharp-version',
    'config/.dart-version',
    'config/.go-version',
    'config/.php-version',
    'config/.python-version',
    'clients/algoliasearch-client-java/.java-version',
  ],
  DOCKER_RUBY_CHANGED: [...DOCKER_COMPOSE_DEPENDENCIES, 'scripts/docker/Dockerfile.ruby', 'config/.ruby-version'],
  DOCKER_SWIFT_CHANGED: [...DOCKER_COMPOSE_DEPENDENCIES, 'scripts/docker/Dockerfile.swift', SWIFT_CI_VERSION_FILE],
};

export function getVersionFileForLanguage(lang: Language): string {
  // js rely on the nvmrc of the repo
  if (lang === 'javascript') {
    return '.nvmrc';
  }

  // jvm lang rely on the same java version
  if (lang === 'kotlin' || lang === 'java' || lang === 'scala') {
    return 'config/.java-version';
  }

  return `config/.${lang}-version`;
}

/**
 * Determines if changes have been found in the `dependencies`, compared to the `baseBranch`.
 *
 * If `output` is true, it will set log the variable values for the CI.
 */
export async function isBaseChanged(
  baseBranch: string,
  dependencies: Record<string, string[]>,
  output?: boolean,
): Promise<boolean> {
  for (const [key, path] of Object.entries(dependencies)) {
    const diff = await getNbGitDiff({
      branch: baseBranch,
      path,
    });

    if (output) {
      console.log(`Found ${diff} changes for '${key}'`);
      core.setOutput(key, diff);
    } else if (diff > 0) {
      return true;
    }
  }

  return false;
}
