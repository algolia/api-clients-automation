package com.algolia.requests;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.fail;

import com.algolia.EchoInterceptor;
import com.algolia.EchoResponse;
import com.algolia.api.RecommendClient;
import com.algolia.config.*;
import com.algolia.model.recommend.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import java.util.*;
import org.junit.jupiter.api.*;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class RecommendClientRequestsTests {

  private RecommendClient client;
  private EchoInterceptor echo;
  private ObjectMapper json;

  @BeforeAll
  void init() {
    this.json = JsonMapper.builder().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false).build();
    this.echo = new EchoInterceptor();
    ClientOptions options = ClientOptions.builder()
      .setRequesterConfig(requester -> requester.addInterceptor(echo))
      .build();
    this.client = new RecommendClient("appId", "apiKey", options);
  }

  @AfterAll
  void tearUp() throws Exception {
    client.close();
  }

  @Test
  @DisplayName("batch recommend rules")
  void batchRecommendRulesTest() {
    assertDoesNotThrow(() -> {
      client.batchRecommendRules("indexName", RecommendModels.RELATED_PRODUCTS);
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/indexName/related-products/recommend/rules/batch", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{}", req.body, JSONCompareMode.STRICT));
  }

  @Test
  @DisplayName("batch recommend rules for trending items with request scopes")
  void batchRecommendRulesTest1() {
    assertDoesNotThrow(() -> {
      client.batchRecommendRules(
        "indexName",
        RecommendModels.TRENDING_ITEMS,
        Arrays.asList(
          new RecommendRule()
            .setObjectID("global-rule")
            .setCondition(new Condition().setRequestScope(new GlobalRequestScope().setGlobal(true)))
            .setConsequence(
              new Consequence().setPromote(Arrays.asList(new PromoteConsequenceObject().setObjectID("item-1").setPosition(0)))
            ),
          new RecommendRule()
            .setObjectID("facet-rule")
            .setCondition(
              new Condition().setContext("mobile").setRequestScope(new FacetRequestScope().setFacetName("brand").setFacetValue("acme"))
            )
            .setConsequence(
              new Consequence()
                .setHide(Arrays.asList(new HideConsequenceObject().setObjectID("item-2")))
                .setParams(new ParamsConsequence().setFilters("inStock:true"))
            )
        )
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/indexName/trending-items/recommend/rules/batch", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() ->
      JSONAssert.assertEquals(
        "[{\"objectID\":\"global-rule\",\"condition\":{\"requestScope\":{\"global\":true}},\"consequence\":{\"promote\":[{\"objectID\":\"item-1\",\"position\":0}]}},{\"objectID\":\"facet-rule\",\"condition\":{\"context\":\"mobile\",\"requestScope\":{\"facetName\":\"brand\",\"facetValue\":\"acme\"}},\"consequence\":{\"hide\":[{\"objectID\":\"item-2\"}],\"params\":{\"filters\":\"inStock:true\"}}}]",
        req.body,
        JSONCompareMode.STRICT
      )
    );
  }

  @Test
  @DisplayName("batch recommend rules for looking similar")
  void batchRecommendRulesTest2() {
    assertDoesNotThrow(() -> {
      client.batchRecommendRules(
        "indexName",
        RecommendModels.LOOKING_SIMILAR,
        Arrays.asList(
          new RecommendRule()
            .setObjectID("looking-similar-rule")
            .setCondition(new Condition().setFilters("brand:acme"))
            .setConsequence(
              new Consequence().setParams(
                new ParamsConsequence().setAutomaticFacetFilters(
                  Arrays.asList(new AutoFacetFilter().setFacet("category").setNegative(false))
                )
              )
            )
        )
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/indexName/looking-similar/recommend/rules/batch", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() ->
      JSONAssert.assertEquals(
        "[{\"objectID\":\"looking-similar-rule\",\"condition\":{\"filters\":\"brand:acme\"},\"consequence\":{\"params\":{\"automaticFacetFilters\":[{\"facet\":\"category\",\"negative\":false}]}}}]",
        req.body,
        JSONCompareMode.STRICT
      )
    );
  }

  @Test
  @DisplayName("allow del method for a custom path with minimal parameters")
  void customDeleteTest() {
    assertDoesNotThrow(() -> {
      client.customDelete("test/minimal");
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/minimal", req.path);
    assertEquals("DELETE", req.method);
    assertNull(req.body);
  }

  @Test
  @DisplayName("allow del method for a custom path with all parameters")
  void customDeleteTest1() {
    assertDoesNotThrow(() -> {
      client.customDelete(
        "test/all",
        new HashMap() {
          {
            put("query", "parameters");
          }
        }
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/all", req.path);
    assertEquals("DELETE", req.method);
    assertNull(req.body);

    try {
      Map<String, String> expectedQuery = json.readValue("{\"query\":\"parameters\"}", new TypeReference<HashMap<String, String>>() {});
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }
  }

  @Test
  @DisplayName("allow get method for a custom path with minimal parameters")
  void customGetTest() {
    assertDoesNotThrow(() -> {
      client.customGet("test/minimal");
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/minimal", req.path);
    assertEquals("GET", req.method);
    assertNull(req.body);
  }

  @Test
  @DisplayName("allow get method for a custom path with all parameters")
  void customGetTest1() {
    assertDoesNotThrow(() -> {
      client.customGet(
        "test/all",
        new HashMap() {
          {
            put("query", "parameters with space");
          }
        }
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/all", req.path);
    assertEquals("GET", req.method);
    assertNull(req.body);

    try {
      Map<String, String> expectedQuery = json.readValue(
        "{\"query\":\"parameters%20with%20space\"}",
        new TypeReference<HashMap<String, String>>() {}
      );
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }
  }

  @Test
  @DisplayName("requestOptions should be escaped too")
  void customGetTest2() {
    assertDoesNotThrow(() -> {
      client.customGet(
        "test/all",
        new HashMap() {
          {
            put("query", "to be overridden");
          }
        },
        new RequestOptions()
          .addExtraQueryParameters("query", "parameters with space")
          .addExtraQueryParameters("and an array", Arrays.asList("array", "with spaces"))
          .addExtraHeader("x-header-1", "spaces are left alone")
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/all", req.path);
    assertEquals("GET", req.method);
    assertNull(req.body);

    try {
      Map<String, String> expectedQuery = json.readValue(
        "{\"query\":\"parameters%20with%20space\",\"and%20an%20array\":\"array%2Cwith%20spaces\"}",
        new TypeReference<HashMap<String, String>>() {}
      );
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }

    try {
      Map<String, String> expectedHeaders = json.readValue(
        "{\"x-header-1\":\"spaces are left alone\"}",
        new TypeReference<HashMap<String, String>>() {}
      );
      Map<String, String> actualHeaders = req.headers;

      for (Map.Entry<String, String> p : expectedHeaders.entrySet()) {
        assertEquals(p.getValue(), actualHeaders.get(p.getKey()));
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse headers json");
    }
  }

  @Test
  @DisplayName("allow post method for a custom path with minimal parameters")
  void customPostTest() {
    assertDoesNotThrow(() -> {
      client.customPost("test/minimal");
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/minimal", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{}", req.body, JSONCompareMode.STRICT));
  }

  @Test
  @DisplayName("allow post method for a custom path with all parameters")
  void customPostTest1() {
    assertDoesNotThrow(() -> {
      client.customPost(
        "test/all",
        new HashMap() {
          {
            put("query", "parameters");
          }
        },
        new HashMap() {
          {
            put("body", "parameters");
          }
        }
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/all", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{\"body\":\"parameters\"}", req.body, JSONCompareMode.STRICT));

    try {
      Map<String, String> expectedQuery = json.readValue("{\"query\":\"parameters\"}", new TypeReference<HashMap<String, String>>() {});
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }
  }

  @Test
  @DisplayName("requestOptions can override default query parameters")
  void customPostTest2() {
    assertDoesNotThrow(() -> {
      client.customPost(
        "test/requestOptions",
        new HashMap() {
          {
            put("query", "parameters");
          }
        },
        new HashMap() {
          {
            put("facet", "filters");
          }
        },
        new RequestOptions().addExtraQueryParameters("query", "myQueryParameter")
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/requestOptions", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{\"facet\":\"filters\"}", req.body, JSONCompareMode.STRICT));

    try {
      Map<String, String> expectedQuery = json.readValue(
        "{\"query\":\"myQueryParameter\"}",
        new TypeReference<HashMap<String, String>>() {}
      );
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }
  }

  @Test
  @DisplayName("requestOptions merges query parameters with default ones")
  void customPostTest3() {
    assertDoesNotThrow(() -> {
      client.customPost(
        "test/requestOptions",
        new HashMap() {
          {
            put("query", "parameters");
          }
        },
        new HashMap() {
          {
            put("facet", "filters");
          }
        },
        new RequestOptions().addExtraQueryParameters("query2", "myQueryParameter")
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/requestOptions", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{\"facet\":\"filters\"}", req.body, JSONCompareMode.STRICT));

    try {
      Map<String, String> expectedQuery = json.readValue(
        "{\"query\":\"parameters\",\"query2\":\"myQueryParameter\"}",
        new TypeReference<HashMap<String, String>>() {}
      );
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }
  }

  @Test
  @DisplayName("requestOptions can override default headers")
  void customPostTest4() {
    assertDoesNotThrow(() -> {
      client.customPost(
        "test/requestOptions",
        new HashMap() {
          {
            put("query", "parameters");
          }
        },
        new HashMap() {
          {
            put("facet", "filters");
          }
        },
        new RequestOptions().addExtraHeader("x-algolia-api-key", "ALGOLIA_API_KEY")
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/requestOptions", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{\"facet\":\"filters\"}", req.body, JSONCompareMode.STRICT));

    try {
      Map<String, String> expectedQuery = json.readValue("{\"query\":\"parameters\"}", new TypeReference<HashMap<String, String>>() {});
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }

    try {
      Map<String, String> expectedHeaders = json.readValue(
        "{\"x-algolia-api-key\":\"ALGOLIA_API_KEY\"}",
        new TypeReference<HashMap<String, String>>() {}
      );
      Map<String, String> actualHeaders = req.headers;

      for (Map.Entry<String, String> p : expectedHeaders.entrySet()) {
        assertEquals(p.getValue(), actualHeaders.get(p.getKey()));
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse headers json");
    }
  }

  @Test
  @DisplayName("requestOptions merges headers with default ones")
  void customPostTest5() {
    assertDoesNotThrow(() -> {
      client.customPost(
        "test/requestOptions",
        new HashMap() {
          {
            put("query", "parameters");
          }
        },
        new HashMap() {
          {
            put("facet", "filters");
          }
        },
        new RequestOptions().addExtraHeader("x-algolia-api-key", "ALGOLIA_API_KEY")
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/requestOptions", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{\"facet\":\"filters\"}", req.body, JSONCompareMode.STRICT));

    try {
      Map<String, String> expectedQuery = json.readValue("{\"query\":\"parameters\"}", new TypeReference<HashMap<String, String>>() {});
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }

    try {
      Map<String, String> expectedHeaders = json.readValue(
        "{\"x-algolia-api-key\":\"ALGOLIA_API_KEY\"}",
        new TypeReference<HashMap<String, String>>() {}
      );
      Map<String, String> actualHeaders = req.headers;

      for (Map.Entry<String, String> p : expectedHeaders.entrySet()) {
        assertEquals(p.getValue(), actualHeaders.get(p.getKey()));
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse headers json");
    }
  }

  @Test
  @DisplayName("requestOptions queryParameters accepts booleans")
  void customPostTest6() {
    assertDoesNotThrow(() -> {
      client.customPost(
        "test/requestOptions",
        new HashMap() {
          {
            put("query", "parameters");
          }
        },
        new HashMap() {
          {
            put("facet", "filters");
          }
        },
        new RequestOptions().addExtraQueryParameters("isItWorking", true)
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/requestOptions", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{\"facet\":\"filters\"}", req.body, JSONCompareMode.STRICT));

    try {
      Map<String, String> expectedQuery = json.readValue(
        "{\"query\":\"parameters\",\"isItWorking\":\"true\"}",
        new TypeReference<HashMap<String, String>>() {}
      );
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }
  }

  @Test
  @DisplayName("requestOptions queryParameters accepts integers")
  void customPostTest7() {
    assertDoesNotThrow(() -> {
      client.customPost(
        "test/requestOptions",
        new HashMap() {
          {
            put("query", "parameters");
          }
        },
        new HashMap() {
          {
            put("facet", "filters");
          }
        },
        new RequestOptions().addExtraQueryParameters("myParam", 2)
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/requestOptions", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{\"facet\":\"filters\"}", req.body, JSONCompareMode.STRICT));

    try {
      Map<String, String> expectedQuery = json.readValue(
        "{\"query\":\"parameters\",\"myParam\":\"2\"}",
        new TypeReference<HashMap<String, String>>() {}
      );
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }
  }

  @Test
  @DisplayName("requestOptions queryParameters accepts list of string")
  void customPostTest8() {
    assertDoesNotThrow(() -> {
      client.customPost(
        "test/requestOptions",
        new HashMap() {
          {
            put("query", "parameters");
          }
        },
        new HashMap() {
          {
            put("facet", "filters");
          }
        },
        new RequestOptions().addExtraQueryParameters("myParam", Arrays.asList("b and c", "d"))
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/requestOptions", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{\"facet\":\"filters\"}", req.body, JSONCompareMode.STRICT));

    try {
      Map<String, String> expectedQuery = json.readValue(
        "{\"query\":\"parameters\",\"myParam\":\"b%20and%20c%2Cd\"}",
        new TypeReference<HashMap<String, String>>() {}
      );
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }
  }

  @Test
  @DisplayName("requestOptions queryParameters accepts list of booleans")
  void customPostTest9() {
    assertDoesNotThrow(() -> {
      client.customPost(
        "test/requestOptions",
        new HashMap() {
          {
            put("query", "parameters");
          }
        },
        new HashMap() {
          {
            put("facet", "filters");
          }
        },
        new RequestOptions().addExtraQueryParameters("myParam", Arrays.asList(true, true, false))
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/requestOptions", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{\"facet\":\"filters\"}", req.body, JSONCompareMode.STRICT));

    try {
      Map<String, String> expectedQuery = json.readValue(
        "{\"query\":\"parameters\",\"myParam\":\"true%2Ctrue%2Cfalse\"}",
        new TypeReference<HashMap<String, String>>() {}
      );
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }
  }

  @Test
  @DisplayName("requestOptions queryParameters accepts list of integers")
  void customPostTest10() {
    assertDoesNotThrow(() -> {
      client.customPost(
        "test/requestOptions",
        new HashMap() {
          {
            put("query", "parameters");
          }
        },
        new HashMap() {
          {
            put("facet", "filters");
          }
        },
        new RequestOptions().addExtraQueryParameters("myParam", Arrays.asList(1, 2))
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/requestOptions", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{\"facet\":\"filters\"}", req.body, JSONCompareMode.STRICT));

    try {
      Map<String, String> expectedQuery = json.readValue(
        "{\"query\":\"parameters\",\"myParam\":\"1%2C2\"}",
        new TypeReference<HashMap<String, String>>() {}
      );
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }
  }

  @Test
  @DisplayName("allow put method for a custom path with minimal parameters")
  void customPutTest() {
    assertDoesNotThrow(() -> {
      client.customPut("test/minimal");
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/minimal", req.path);
    assertEquals("PUT", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{}", req.body, JSONCompareMode.STRICT));
  }

  @Test
  @DisplayName("allow put method for a custom path with all parameters")
  void customPutTest1() {
    assertDoesNotThrow(() -> {
      client.customPut(
        "test/all",
        new HashMap() {
          {
            put("query", "parameters");
          }
        },
        new HashMap() {
          {
            put("body", "parameters");
          }
        }
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/test/all", req.path);
    assertEquals("PUT", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{\"body\":\"parameters\"}", req.body, JSONCompareMode.STRICT));

    try {
      Map<String, String> expectedQuery = json.readValue("{\"query\":\"parameters\"}", new TypeReference<HashMap<String, String>>() {});
      Map<String, Object> actualQuery = req.queryParameters;

      assertEquals(expectedQuery.size(), actualQuery.size());
      for (Map.Entry<String, Object> p : actualQuery.entrySet()) {
        assertEquals(expectedQuery.get(p.getKey()), p.getValue());
      }
    } catch (JsonProcessingException e) {
      fail("failed to parse queryParameters json");
    }
  }

  @Test
  @DisplayName("deleteRecommendRule")
  void deleteRecommendRuleTest() {
    assertDoesNotThrow(() -> {
      client.deleteRecommendRule("indexName", RecommendModels.RELATED_PRODUCTS, "objectID");
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/indexName/related-products/recommend/rules/objectID", req.path);
    assertEquals("DELETE", req.method);
    assertNull(req.body);
  }

  @Test
  @DisplayName("getRecommendRule")
  void getRecommendRuleTest() {
    assertDoesNotThrow(() -> {
      client.getRecommendRule("indexName", RecommendModels.RELATED_PRODUCTS, "objectID");
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/indexName/related-products/recommend/rules/objectID", req.path);
    assertEquals("GET", req.method);
    assertNull(req.body);
  }

  @Test
  @DisplayName("get recommend rule for trending items")
  void getRecommendRuleTest1() {
    assertDoesNotThrow(() -> {
      client.getRecommendRule("indexName", RecommendModels.TRENDING_ITEMS, "objectID");
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/indexName/trending-items/recommend/rules/objectID", req.path);
    assertEquals("GET", req.method);
    assertNull(req.body);
  }

  @Test
  @DisplayName("get recommend rule for looking similar")
  void getRecommendRuleTest2() {
    assertDoesNotThrow(() -> {
      client.getRecommendRule("indexName", RecommendModels.LOOKING_SIMILAR, "objectID");
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/indexName/looking-similar/recommend/rules/objectID", req.path);
    assertEquals("GET", req.method);
    assertNull(req.body);
  }

  @Test
  @DisplayName("getRecommendStatus")
  void getRecommendStatusTest() {
    assertDoesNotThrow(() -> {
      client.getRecommendStatus("indexName", RecommendModels.RELATED_PRODUCTS, 12345L);
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/indexName/related-products/task/12345", req.path);
    assertEquals("GET", req.method);
    assertNull(req.body);
  }

  @Test
  @DisplayName("get recommendations for recommend model with minimal parameters")
  void getRecommendationsTest() {
    assertDoesNotThrow(() -> {
      client.getRecommendations(
        new GetRecommendationsParams().setRequests(
          Arrays.asList(
            new RelatedQuery().setIndexName("indexName").setObjectID("objectID").setModel(RelatedModel.RELATED_PRODUCTS).setThreshold(42.1)
          )
        )
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/*/recommendations", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() ->
      JSONAssert.assertEquals(
        "{\"requests\":[{\"indexName\":\"indexName\",\"objectID\":\"objectID\",\"model\":\"related-products\",\"threshold\":42.1}]}",
        req.body,
        JSONCompareMode.STRICT
      )
    );
  }

  @Test
  @DisplayName("get recommendations with e2e to check oneOf model")
  void getRecommendationsTest1() {
    assertDoesNotThrow(() -> {
      client.getRecommendations(
        new GetRecommendationsParams().setRequests(
          Arrays.asList(
            new RelatedQuery()
              .setIndexName("cts_e2e_browse")
              .setObjectID("Æon Flux")
              .setModel(RelatedModel.RELATED_PRODUCTS)
              .setThreshold(20.0)
              .setMaxRecommendations(2)
          )
        )
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/*/recommendations", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() ->
      JSONAssert.assertEquals(
        "{\"requests\":[{\"indexName\":\"cts_e2e_browse\",\"objectID\":\"Æon" +
          " Flux\",\"model\":\"related-products\",\"threshold\":20.0,\"maxRecommendations\":2}]}",
        req.body,
        JSONCompareMode.STRICT
      )
    );
  }

  @Test
  @DisplayName("get recommendations for recommend model with all parameters")
  void getRecommendationsTest2() {
    assertDoesNotThrow(() -> {
      client.getRecommendations(
        new GetRecommendationsParams().setRequests(
          Arrays.asList(
            new RelatedQuery()
              .setIndexName("indexName")
              .setObjectID("objectID")
              .setModel(RelatedModel.RELATED_PRODUCTS)
              .setThreshold(42.1)
              .setMaxRecommendations(10)
              .setQueryParameters(
                new RecommendSearchParams()
                  .setQuery("myQuery")
                  .setOptionalFilters(OptionalFilters.of(Arrays.asList(OptionalFilters.of("brand:apple"))))
              )
              .setFallbackParameters(
                new FallbackParams()
                  .setQuery("myQuery")
                  .setOptionalFilters(OptionalFilters.of(Arrays.asList(OptionalFilters.of("brand:samsung"))))
                  .setFacetFilters(FacetFilters.of(Arrays.asList(FacetFilters.of("brand:apple"))))
              )
          )
        )
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/*/recommendations", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() ->
      JSONAssert.assertEquals(
        "{\"requests\":[{\"indexName\":\"indexName\",\"objectID\":\"objectID\",\"model\":\"related-products\",\"threshold\":42.1,\"maxRecommendations\":10,\"queryParameters\":{\"query\":\"myQuery\",\"optionalFilters\":[\"brand:apple\"]},\"fallbackParameters\":{\"query\":\"myQuery\",\"optionalFilters\":[\"brand:samsung\"],\"facetFilters\":[\"brand:apple\"]}}]}",
        req.body,
        JSONCompareMode.STRICT
      )
    );
  }

  @Test
  @DisplayName("get recommendations for trending model with minimal parameters")
  void getRecommendationsTest3() {
    assertDoesNotThrow(() -> {
      client.getRecommendations(
        new GetRecommendationsParams().setRequests(
          Arrays.asList(
            new TrendingItemsQuery()
              .setIndexName("indexName")
              .setModel(TrendingItemsModel.TRENDING_ITEMS)
              .setThreshold(42.1)
              .setFacetName("facet")
              .setFacetValue("value")
          )
        )
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/*/recommendations", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() ->
      JSONAssert.assertEquals(
        "{\"requests\":[{\"indexName\":\"indexName\",\"model\":\"trending-items\",\"threshold\":42.1,\"facetName\":\"facet\",\"facetValue\":\"value\"}]}",
        req.body,
        JSONCompareMode.STRICT
      )
    );
  }

  @Test
  @DisplayName("get recommendations for trending model with all parameters")
  void getRecommendationsTest4() {
    assertDoesNotThrow(() -> {
      client.getRecommendations(
        new GetRecommendationsParams().setRequests(
          Arrays.asList(
            new TrendingItemsQuery()
              .setIndexName("indexName")
              .setModel(TrendingItemsModel.TRENDING_ITEMS)
              .setThreshold(42.1)
              .setMaxRecommendations(10)
              .setFacetName("myFacetName")
              .setFacetValue("myFacetValue")
              .setQueryParameters(
                new RecommendSearchParams()
                  .setQuery("myQuery")
                  .setOptionalFilters(OptionalFilters.of(Arrays.asList(OptionalFilters.of("brand:apple"))))
              )
              .setFallbackParameters(
                new FallbackParams()
                  .setQuery("myQuery")
                  .setOptionalFilters(OptionalFilters.of(Arrays.asList(OptionalFilters.of("brand:samsung"))))
              )
          )
        )
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/*/recommendations", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() ->
      JSONAssert.assertEquals(
        "{\"requests\":[{\"indexName\":\"indexName\",\"model\":\"trending-items\",\"threshold\":42.1,\"maxRecommendations\":10,\"facetName\":\"myFacetName\",\"facetValue\":\"myFacetValue\",\"queryParameters\":{\"query\":\"myQuery\",\"optionalFilters\":[\"brand:apple\"]},\"fallbackParameters\":{\"query\":\"myQuery\",\"optionalFilters\":[\"brand:samsung\"]}}]}",
        req.body,
        JSONCompareMode.STRICT
      )
    );
  }

  @Test
  @DisplayName("get recommendations for recommended-for-you model with minimal parameters")
  void getRecommendationsTest5() {
    assertDoesNotThrow(() -> {
      client.getRecommendations(
        new GetRecommendationsParams().setRequests(
          Arrays.asList(
            new RecommendedForYouQuery()
              .setIndexName("indexName")
              .setModel(RecommendedForYouModel.RECOMMENDED_FOR_YOU)
              .setThreshold(0.0)
              .setQueryParameters(new RecommendedForYouQueryParameters().setUserToken("user-1"))
          )
        )
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/*/recommendations", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() ->
      JSONAssert.assertEquals(
        "{\"requests\":[{\"indexName\":\"indexName\",\"model\":\"recommended-for-you\",\"threshold\":0.0,\"queryParameters\":{\"userToken\":\"user-1\"}}]}",
        req.body,
        JSONCompareMode.STRICT
      )
    );
  }

  @Test
  @DisplayName("get recommendations for recommended-for-you model with all parameters")
  void getRecommendationsTest6() {
    assertDoesNotThrow(() -> {
      client.getRecommendations(
        new GetRecommendationsParams().setRequests(
          Arrays.asList(
            new RecommendedForYouQuery()
              .setIndexName("indexName")
              .setModel(RecommendedForYouModel.RECOMMENDED_FOR_YOU)
              .setThreshold(42.1)
              .setMaxRecommendations(10)
              .setQueryParameters(
                new RecommendedForYouQueryParameters()
                  .setUserToken("user-1")
                  .setFilters("category:shoes")
                  .setFacetFilters(FacetFilters.of(Arrays.asList(FacetFilters.of("brand:apple"))))
                  .setNumericFilters(NumericFilters.of(Arrays.asList(NumericFilters.of("price<100"))))
                  .setTagFilters(TagFilters.of(Arrays.asList(TagFilters.of("new"))))
                  .setAttributesToRetrieve(Arrays.asList("name", "price"))
                  .setAnalytics(true)
                  .setClickAnalytics(true)
                  .setAnalyticsTags(Arrays.asList("home-page"))
                  .setEnableRules(true)
                  .setRuleContexts(Arrays.asList("home-page"))
                  .setGetRankingInfo(true)
              )
          )
        )
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/*/recommendations", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() ->
      JSONAssert.assertEquals(
        "{\"requests\":[{\"indexName\":\"indexName\",\"model\":\"recommended-for-you\",\"threshold\":42.1,\"maxRecommendations\":10,\"queryParameters\":{\"userToken\":\"user-1\",\"filters\":\"category:shoes\",\"facetFilters\":[\"brand:apple\"],\"numericFilters\":[\"price<100\"],\"tagFilters\":[\"new\"],\"attributesToRetrieve\":[\"name\",\"price\"],\"analytics\":true,\"clickAnalytics\":true,\"analyticsTags\":[\"home-page\"],\"enableRules\":true,\"ruleContexts\":[\"home-page\"],\"getRankingInfo\":true}}]}",
        req.body,
        JSONCompareMode.STRICT
      )
    );
  }

  @Test
  @DisplayName("get multiple recommendations with minimal parameters")
  void getRecommendationsTest7() {
    assertDoesNotThrow(() -> {
      client.getRecommendations(
        new GetRecommendationsParams().setRequests(
          Arrays.asList(
            new RelatedQuery()
              .setIndexName("indexName1")
              .setObjectID("objectID1")
              .setModel(RelatedModel.RELATED_PRODUCTS)
              .setThreshold(21.7),
            new RelatedQuery()
              .setIndexName("indexName2")
              .setObjectID("objectID2")
              .setModel(RelatedModel.RELATED_PRODUCTS)
              .setThreshold(21.7)
          )
        )
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/*/recommendations", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() ->
      JSONAssert.assertEquals(
        "{\"requests\":[{\"indexName\":\"indexName1\",\"objectID\":\"objectID1\",\"model\":\"related-products\",\"threshold\":21.7},{\"indexName\":\"indexName2\",\"objectID\":\"objectID2\",\"model\":\"related-products\",\"threshold\":21.7}]}",
        req.body,
        JSONCompareMode.STRICT
      )
    );
  }

  @Test
  @DisplayName("get multiple recommendations with all parameters")
  void getRecommendationsTest8() {
    assertDoesNotThrow(() -> {
      client.getRecommendations(
        new GetRecommendationsParams().setRequests(
          Arrays.asList(
            new RelatedQuery()
              .setIndexName("indexName1")
              .setObjectID("objectID1")
              .setModel(RelatedModel.RELATED_PRODUCTS)
              .setThreshold(21.7)
              .setMaxRecommendations(10)
              .setQueryParameters(
                new RecommendSearchParams()
                  .setQuery("myQuery")
                  .setOptionalFilters(OptionalFilters.of(Arrays.asList(OptionalFilters.of("brand:apple"))))
              )
              .setFallbackParameters(
                new FallbackParams()
                  .setQuery("myQuery")
                  .setOptionalFilters(OptionalFilters.of(Arrays.asList(OptionalFilters.of("brand:samsung"))))
              ),
            new RelatedQuery()
              .setIndexName("indexName2")
              .setObjectID("objectID2")
              .setModel(RelatedModel.RELATED_PRODUCTS)
              .setThreshold(21.7)
              .setMaxRecommendations(10)
              .setQueryParameters(
                new RecommendSearchParams()
                  .setQuery("myQuery")
                  .setOptionalFilters(OptionalFilters.of(Arrays.asList(OptionalFilters.of("brand:google"))))
              )
              .setFallbackParameters(
                new FallbackParams()
                  .setQuery("myQuery")
                  .setOptionalFilters(OptionalFilters.of(Arrays.asList(OptionalFilters.of("brand:microsoft"))))
              )
          )
        )
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/*/recommendations", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() ->
      JSONAssert.assertEquals(
        "{\"requests\":[{\"indexName\":\"indexName1\",\"objectID\":\"objectID1\",\"model\":\"related-products\",\"threshold\":21.7,\"maxRecommendations\":10,\"queryParameters\":{\"query\":\"myQuery\",\"optionalFilters\":[\"brand:apple\"]},\"fallbackParameters\":{\"query\":\"myQuery\",\"optionalFilters\":[\"brand:samsung\"]}},{\"indexName\":\"indexName2\",\"objectID\":\"objectID2\",\"model\":\"related-products\",\"threshold\":21.7,\"maxRecommendations\":10,\"queryParameters\":{\"query\":\"myQuery\",\"optionalFilters\":[\"brand:google\"]},\"fallbackParameters\":{\"query\":\"myQuery\",\"optionalFilters\":[\"brand:microsoft\"]}}]}",
        req.body,
        JSONCompareMode.STRICT
      )
    );
  }

  @Test
  @DisplayName("get frequently bought together recommendations")
  void getRecommendationsTest9() {
    assertDoesNotThrow(() -> {
      client.getRecommendations(
        new GetRecommendationsParams().setRequests(
          Arrays.asList(
            new BoughtTogetherQuery()
              .setIndexName("indexName1")
              .setObjectID("objectID1")
              .setModel(FbtModel.BOUGHT_TOGETHER)
              .setThreshold(42.7)
          )
        )
      );
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/*/recommendations", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() ->
      JSONAssert.assertEquals(
        "{\"requests\":[{\"indexName\":\"indexName1\",\"objectID\":\"objectID1\",\"model\":\"bought-together\",\"threshold\":42.7}]}",
        req.body,
        JSONCompareMode.STRICT
      )
    );
  }

  @Test
  @DisplayName("searchRecommendRules")
  void searchRecommendRulesTest() {
    assertDoesNotThrow(() -> {
      client.searchRecommendRules("indexName", RecommendModels.RELATED_PRODUCTS);
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/indexName/related-products/recommend/rules/search", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{}", req.body, JSONCompareMode.STRICT));
  }

  @Test
  @DisplayName("search recommend rules for trending items")
  void searchRecommendRulesTest1() {
    assertDoesNotThrow(() -> {
      client.searchRecommendRules("indexName", RecommendModels.TRENDING_ITEMS);
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/indexName/trending-items/recommend/rules/search", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{}", req.body, JSONCompareMode.STRICT));
  }

  @Test
  @DisplayName("search recommend rules for looking similar")
  void searchRecommendRulesTest2() {
    assertDoesNotThrow(() -> {
      client.searchRecommendRules("indexName", RecommendModels.LOOKING_SIMILAR);
    });
    EchoResponse req = echo.getLastResponse();
    assertEquals("/1/indexes/indexName/looking-similar/recommend/rules/search", req.path);
    assertEquals("POST", req.method);
    assertDoesNotThrow(() -> JSONAssert.assertEquals("{}", req.body, JSONCompareMode.STRICT));
  }
}
