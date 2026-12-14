package manual

import (
	"encoding/json"
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/algolia/algoliasearch-client-go/v4/algolia/composition"
)

func TestInjectedItemSource_UnmarshalSearchSource(t *testing.T) {
	t.Parallel()

	input := `{"search": {"index": "demo"}}`

	var source composition.InjectedItemSource

	err := json.Unmarshal([]byte(input), &source)
	require.NoError(t, err)

	require.NotNil(t, source.InjectedItemSearchSource, "expected SearchSource to be set")
	require.Nil(t, source.InjectedItemExternalSource, "expected ExternalSource to be nil")
	require.Nil(t, source.InjectedItemRecommendSource, "expected RecommendSource to be nil")
	require.Equal(t, "demo", source.InjectedItemSearchSource.Search.Index)
}

func TestInjectedItemSource_UnmarshalExternalSource(t *testing.T) {
	t.Parallel()

	orderingUserDefined := "userDefined"
	orderingDefault := "default"
	orderingAlgoliaDefined := "algoliaDefined"

	for name, testcase := range map[string]struct {
		input            string
		expectedIndex    string
		expectedOrdering *string
	}{
		"nominal": {
			input:         `{"external": {"index": "sponsored"}}`,
			expectedIndex: "sponsored",
		},
		"with-default-ordering": {
			input:            `{"external": {"index": "sponsored", "ordering": "default"}}`,
			expectedIndex:    "sponsored",
			expectedOrdering: &orderingDefault,
		},
		"with-userDefined-ordering": {
			input:            `{"external": {"index": "sponsored", "ordering": "userDefined"}}`,
			expectedIndex:    "sponsored",
			expectedOrdering: &orderingUserDefined,
		},
		"with-algoliaDefined-ordering": {
			input:            `{"external": {"index": "sponsored", "ordering": "algoliaDefined"}}`,
			expectedIndex:    "sponsored",
			expectedOrdering: &orderingAlgoliaDefined,
		},
	} {
		t.Run(name, func(t *testing.T) {
			var source composition.InjectedItemSource
			err := json.Unmarshal([]byte(testcase.input), &source)
			require.NoError(t, err)
			require.NotNil(t, source.InjectedItemExternalSource, "expected External Source to be set")
			require.Nil(t, source.InjectedItemSearchSource, "expected Search Source to be nil")
			require.Nil(t, source.InjectedItemRecommendSource, "expected RecommendSource to be nil")
			require.Equal(t, testcase.expectedIndex, source.InjectedItemExternalSource.External.Index)
			require.EqualValues(t, testcase.expectedOrdering, source.InjectedItemExternalSource.External.Ordering)
		})
	}
}

func TestInjectedItemSource_UnmarshalRecommendSource(t *testing.T) {
	t.Parallel()

	input := `{"recommend": {"indexName": "demo", "model": "trending-items", "threshold": 50}}`

	var source composition.InjectedItemSource

	err := json.Unmarshal([]byte(input), &source)
	require.NoError(t, err)

	require.NotNil(t, source.InjectedItemRecommendSource, "expected RecommendSource to be set")
	require.Nil(t, source.InjectedItemSearchSource, "expected InjectedItemSourceSearchSource to be nil")
	require.Nil(t, source.InjectedItemExternalSource, "expected External Source to be nil")
	require.Equal(t, "demo", source.InjectedItemRecommendSource.Recommend.IndexName)
}

func TestInjectedItemSource_RoundTripSearchSource(t *testing.T) {
	t.Parallel()

	input := `{"search":{"index":"demo"}}`

	var source composition.InjectedItemSource

	err := json.Unmarshal([]byte(input), &source)
	require.NoError(t, err)

	output, err := json.Marshal(&source)
	require.NoError(t, err)
	require.JSONEq(t, input, string(output))
}

func TestInjectedItemSource_RoundTripExternalSource(t *testing.T) {
	t.Parallel()

	input := `{"external":{"index":"sponsored"}}`

	var source composition.InjectedItemSource

	err := json.Unmarshal([]byte(input), &source)
	require.NoError(t, err)

	output, err := json.Marshal(&source)
	require.NoError(t, err)
	require.JSONEq(t, input, string(output))
}

func TestRequestBody_RoundTripFeeds(t *testing.T) {
	t.Parallel()

	input := `{
  "params": {
    "query": "shoes",
    "filters": "brand:acme"
  },
  "feeds": {
    "organic": {
      "params": {
        "filters": "brand:acme AND inStock:true",
        "sortBy": "Price (asc)"
      }
    },
    "banner": {
      "params": {
        "query": "shoes sale",
        "filters": "",
        "sortBy": ""
      }
    }
  },
  "feedsOrder": ["banner", "organic"]
}`

	var body composition.RequestBody

	err := json.Unmarshal([]byte(input), &body)
	require.NoError(t, err)

	output, marshalErr := json.Marshal(&body)

	require.NoError(t, marshalErr)
	require.NotNil(t, body.Params)
	require.NotNil(t, body.Params.Query)
	require.Equal(t, "shoes", *body.Params.Query)
	require.Equal(t, []string{"banner", "organic"}, body.FeedsOrder)
	require.NotNil(t, body.Feeds)

	feeds := *body.Feeds
	organic := feeds["organic"].Params
	banner := feeds["banner"].Params

	require.NotNil(t, organic)
	require.Nil(t, organic.Query)
	require.NotNil(t, organic.Filters)
	require.NotNil(t, organic.SortBy)
	require.Equal(t, "brand:acme AND inStock:true", *organic.Filters)
	require.Equal(t, "Price (asc)", *organic.SortBy)

	require.NotNil(t, banner)
	require.NotNil(t, banner.Query)
	require.NotNil(t, banner.Filters)
	require.NotNil(t, banner.SortBy)
	require.Equal(t, "shoes sale", *banner.Query)
	require.Empty(t, *banner.Filters)
	require.Empty(t, *banner.SortBy)

	require.JSONEq(t, input, string(output))
}

func TestInjectionMainSource_UnmarshalSearchSource(t *testing.T) {
	t.Parallel()

	input := `{"search": {"index": "demo"}}`

	var source composition.InjectionMainSource

	err := json.Unmarshal([]byte(input), &source)
	require.NoError(t, err)

	require.NotNil(t, source.InjectionMainSearchSource, "expected SearchSource to be set")
	require.Nil(t, source.InjectionMainRecommendSource, "expected RecommendSource to be nil")
	require.Equal(t, "demo", source.InjectionMainSearchSource.Search.Index)
}

func TestInjectionMainSource_UnmarshalRecommendSource(t *testing.T) {
	t.Parallel()

	input := `{"recommend": {"indexName": "demo", "model": "trending-items", "threshold": 50}}`

	var source composition.InjectionMainSource

	err := json.Unmarshal([]byte(input), &source)
	require.NoError(t, err)

	require.NotNil(t, source.InjectionMainRecommendSource, "expected RecommendSource to be set")
	require.Nil(t, source.InjectionMainSearchSource, "expected SearchSource to be nil")
	require.Equal(t, "demo", source.InjectionMainRecommendSource.Recommend.IndexName)
}

func TestInjectionMainSource_RoundTripSearchSource(t *testing.T) {
	t.Parallel()

	input := `{"search":{"index":"demo"}}`

	var source composition.InjectionMainSource

	err := json.Unmarshal([]byte(input), &source)
	require.NoError(t, err)

	output, err := json.Marshal(&source)
	require.NoError(t, err)
	require.JSONEq(t, input, string(output))
}

func TestFeedResult_UnmarshalSearchResultsItem(t *testing.T) {
	t.Parallel()

	input := `{"feedID": "products", "hits": [], "compositions": {}}`

	var result composition.FeedResult

	err := json.Unmarshal([]byte(input), &result)
	require.NoError(t, err)

	require.NotNil(t, result.SearchResultsItem, "expected SearchResultsItem to be set")
	require.Nil(t, result.PassthroughResult, "expected PassthroughResult to be nil")
	require.NotNil(t, result.SearchResultsItem.FeedID)
	require.Equal(t, "products", *result.SearchResultsItem.FeedID)
}

func TestFeedResult_UnmarshalPassthroughResult(t *testing.T) {
	t.Parallel()

	feedIDBanner := "banner"

	// The payload is the provider response as-is: any JSON value, including null (simulate).
	for name, testcase := range map[string]struct {
		input           string
		expectedFeedID  *string
		expectedPayload any
	}{
		"object": {
			input:           `{"feedID": "banner", "payload": {"banners": [{"id": "boots-123"}]}}`,
			expectedFeedID:  &feedIDBanner,
			expectedPayload: map[string]any{"banners": []any{map[string]any{"id": "boots-123"}}},
		},
		"array": {
			input:           `{"feedID": "banner", "payload": [{"adUrl": "a"}, {"adUrl": "b"}]}`,
			expectedFeedID:  &feedIDBanner,
			expectedPayload: []any{map[string]any{"adUrl": "a"}, map[string]any{"adUrl": "b"}},
		},
		"scalar": {
			input:           `{"payload": "banner-html"}`,
			expectedPayload: "banner-html",
		},
		"null": {
			input:           `{"feedID": "banner", "payload": null}`,
			expectedFeedID:  &feedIDBanner,
			expectedPayload: nil,
		},
	} {
		t.Run(name, func(t *testing.T) {
			var result composition.FeedResult
			err := json.Unmarshal([]byte(testcase.input), &result)
			require.NoError(t, err)
			require.NotNil(t, result.PassthroughResult, "expected PassthroughResult to be set")
			require.Nil(t, result.SearchResultsItem, "expected SearchResultsItem to be nil")
			require.Equal(t, testcase.expectedFeedID, result.PassthroughResult.FeedID)
			require.Equal(t, testcase.expectedPayload, result.PassthroughResult.Payload)
		})
	}
}

func TestFeedResult_RoundTrip(t *testing.T) {
	t.Parallel()

	for name, input := range map[string]string{
		"search-results-item": `{"feedID":"products","hits":[],"compositions":{}}`,
		"provider-payload":    `{"feedID":"banner","payload":{"banners":[{"id":"boots-123"}]}}`,
	} {
		t.Run(name, func(t *testing.T) {
			var result composition.FeedResult
			err := json.Unmarshal([]byte(input), &result)
			require.NoError(t, err)

			output, err := json.Marshal(&result)
			require.NoError(t, err)
			require.JSONEq(t, input, string(output))
		})
	}
}

func TestInnerFeedID_Unmarshal(t *testing.T) {
	t.Parallel()

	t.Run("injection", func(t *testing.T) {
		input := `{"injection": {"main": {"source": {"search": {"index": "products"}}}}}`

		var feed composition.InnerFeedID
		err := json.Unmarshal([]byte(input), &feed)
		require.NoError(t, err)
		require.NotNil(t, feed.FeedInjection, "expected FeedInjection to be set")
		require.Nil(t, feed.FeedPassthrough, "expected FeedPassthrough to be nil")
	})

	t.Run("passthrough", func(t *testing.T) {
		input := `{"passthrough": {"source": {"externalProvider": {"configurationID": "banner-provider-id"}}}}`

		var feed composition.InnerFeedID
		err := json.Unmarshal([]byte(input), &feed)
		require.NoError(t, err)
		require.NotNil(t, feed.FeedPassthrough, "expected FeedPassthrough to be set")
		require.Nil(t, feed.FeedInjection, "expected FeedInjection to be nil")
	})
}

func TestMultifeed_RoundTripFeeds(t *testing.T) {
	t.Parallel()

	input := `{
  "feeds": {
    "products": {"injection": {"main": {"source": {"search": {"index": "products"}}}}},
    "banner": {"passthrough": {"source": {"externalProvider": {"configurationID": "banner-provider-id", "configurationParams": {"zone": "us"}, "params": {"hitsPerPage": 5}}}}}
  },
  "feedsOrder": ["products", "banner"]
}`

	var multifeed composition.Multifeed

	err := json.Unmarshal([]byte(input), &multifeed)
	require.NoError(t, err)
	require.NotNil(t, multifeed.Feeds["products"].FeedInjection, "expected products to be an injection feed")
	require.NotNil(t, multifeed.Feeds["banner"].FeedPassthrough, "expected banner to be a passthrough feed")

	output, err := json.Marshal(&multifeed)
	require.NoError(t, err)
	require.JSONEq(t, input, string(output))
}
