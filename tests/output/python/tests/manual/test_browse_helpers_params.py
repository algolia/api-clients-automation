from asyncio import run
from copy import deepcopy
from types import SimpleNamespace
from typing import Any, Dict, List

import pytest

from algoliasearch.search.client import SearchClient, SearchClientSync
from algoliasearch.search.models.browse_params_object import BrowseParamsObject
from algoliasearch.search.models.search_rules_params import SearchRulesParams
from algoliasearch.search.models.search_synonyms_params import SearchSynonymsParams

RECORDS = list(range(2500))

NESTED_BROWSE_PARAMS = {
    "attributesToRetrieve": ["name"],
    "facetFilters": ["brand:algolia"],
    "renderingContent": {"facetOrdering": {"facets": {"order": ["brand"]}}},
}

HELPERS = [
    ("browse_objects", "browse", BrowseParamsObject, NESTED_BROWSE_PARAMS),
    ("browse_rules", "search_rules", SearchRulesParams, {"query": "shoes"}),
    ("browse_synonyms", "search_synonyms", SearchSynonymsParams, {"query": "shoes"}),
]


def fake_response(requests: List[Dict[str, Any]], **kwargs: Any) -> SimpleNamespace:
    if "browse_params" in kwargs:
        params = kwargs["browse_params"].actual_instance
        start = int(params.cursor or 0)
    else:
        params = kwargs.get("search_rules_params") or kwargs["search_synonyms_params"]
        start = (params.page or 0) * params.hits_per_page

    requests.append(deepcopy(params.to_dict()))
    end = start + params.hits_per_page
    return SimpleNamespace(
        hits=RECORDS[start:end],
        page=getattr(params, "page", None) or 0,
        cursor=str(end) if end < len(RECORDS) else None,
    )


def call_helper(is_sync: bool, helper: str, method: str, params: Any):
    hits: List[int] = []
    requests: List[Dict[str, Any]] = []

    async def fake_async(**kwargs: Any) -> SimpleNamespace:
        return fake_response(requests, **kwargs)

    client = (SearchClientSync if is_sync else SearchClient)("app-id", "api-key")
    setattr(
        client,
        method,
        (lambda **kwargs: fake_response(requests, **kwargs)) if is_sync else fake_async,
    )
    result = getattr(client, helper)("index", lambda r: hits.extend(r.hits), params)
    if not is_sync:
        run(result)

    return hits, requests


@pytest.mark.parametrize("is_sync", [True, False], ids=["sync", "async"])
@pytest.mark.parametrize("kind", ["model", "dict", "none"])
@pytest.mark.parametrize("helper,method,model,values", HELPERS)
def test_params_can_be_reused(
    is_sync: bool, kind: str, helper: str, method: str, model: Any, values: Any
) -> None:
    params = None
    if kind == "dict":
        params = deepcopy(values)
    elif kind == "model":
        params = model.from_dict(deepcopy(values))
    before = deepcopy(params)

    first_hits, first_requests = call_helper(is_sync, helper, method, params)
    # covers the nested values too
    assert params == before

    second_hits, second_requests = call_helper(is_sync, helper, method, params)
    assert params == before

    assert first_hits == second_hits == RECORDS
    assert first_requests == second_requests
