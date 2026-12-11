package com.algolia.methods.snippets;

// >IMPORT
import com.algolia.api.CompositionClient;
import com.algolia.config.*;
// IMPORT<
import com.algolia.model.composition.*;
import java.util.*;

class SnippetCompositionClient {

  // Snippet for the customDelete method.
  //
  // allow del method for a custom path with minimal parameters
  void snippetForCustomDelete() throws Exception {
    // >SEPARATOR customDelete allow del method for a custom path with minimal parameters
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customDelete("test/minimal");
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customDelete method.
  //
  // allow del method for a custom path with all parameters
  void snippetForCustomDelete1() throws Exception {
    // >SEPARATOR customDelete allow del method for a custom path with all parameters
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customDelete(
      "test/all",
      new HashMap() {
        {
          put("query", "parameters");
        }
      }
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customGet method.
  //
  // allow get method for a custom path with minimal parameters
  void snippetForCustomGet() throws Exception {
    // >SEPARATOR customGet allow get method for a custom path with minimal parameters
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customGet("test/minimal");
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customGet method.
  //
  // allow get method for a custom path with all parameters
  void snippetForCustomGet1() throws Exception {
    // >SEPARATOR customGet allow get method for a custom path with all parameters
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customGet(
      "test/all",
      new HashMap() {
        {
          put("query", "parameters with space");
        }
      }
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customGet method.
  //
  // requestOptions should be escaped too
  void snippetForCustomGet2() throws Exception {
    // >SEPARATOR customGet requestOptions should be escaped too
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customGet(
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
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPost method.
  //
  // allow post method for a custom path with minimal parameters
  void snippetForCustomPost() throws Exception {
    // >SEPARATOR customPost allow post method for a custom path with minimal parameters
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPost("test/minimal");
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPost method.
  //
  // allow post method for a custom path with all parameters
  void snippetForCustomPost1() throws Exception {
    // >SEPARATOR customPost allow post method for a custom path with all parameters
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPost(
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
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPost method.
  //
  // requestOptions can override default query parameters
  void snippetForCustomPost2() throws Exception {
    // >SEPARATOR customPost requestOptions can override default query parameters
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPost(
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
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPost method.
  //
  // requestOptions merges query parameters with default ones
  void snippetForCustomPost3() throws Exception {
    // >SEPARATOR customPost requestOptions merges query parameters with default ones
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPost(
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
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPost method.
  //
  // requestOptions can override default headers
  void snippetForCustomPost4() throws Exception {
    // >SEPARATOR customPost requestOptions can override default headers
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPost(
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
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPost method.
  //
  // requestOptions merges headers with default ones
  void snippetForCustomPost5() throws Exception {
    // >SEPARATOR customPost requestOptions merges headers with default ones
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPost(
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
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPost method.
  //
  // requestOptions queryParameters accepts booleans
  void snippetForCustomPost6() throws Exception {
    // >SEPARATOR customPost requestOptions queryParameters accepts booleans
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPost(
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
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPost method.
  //
  // requestOptions queryParameters accepts integers
  void snippetForCustomPost7() throws Exception {
    // >SEPARATOR customPost requestOptions queryParameters accepts integers
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPost(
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
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPost method.
  //
  // requestOptions queryParameters accepts list of string
  void snippetForCustomPost8() throws Exception {
    // >SEPARATOR customPost requestOptions queryParameters accepts list of string
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPost(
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
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPost method.
  //
  // requestOptions queryParameters accepts list of booleans
  void snippetForCustomPost9() throws Exception {
    // >SEPARATOR customPost requestOptions queryParameters accepts list of booleans
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPost(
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
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPost method.
  //
  // requestOptions queryParameters accepts list of integers
  void snippetForCustomPost10() throws Exception {
    // >SEPARATOR customPost requestOptions queryParameters accepts list of integers
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPost(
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
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPut method.
  //
  // allow put method for a custom path with minimal parameters
  void snippetForCustomPut() throws Exception {
    // >SEPARATOR customPut allow put method for a custom path with minimal parameters
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPut("test/minimal");
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the customPut method.
  //
  // allow put method for a custom path with all parameters
  void snippetForCustomPut1() throws Exception {
    // >SEPARATOR customPut allow put method for a custom path with all parameters
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Object response = client.customPut(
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
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the deleteComposition method.
  //
  // deleteComposition
  void snippetForDeleteComposition() throws Exception {
    // >SEPARATOR deleteComposition default
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.deleteComposition("1234");
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the deleteCompositionRule method.
  //
  // deleteCompositionRule
  void snippetForDeleteCompositionRule() throws Exception {
    // >SEPARATOR deleteCompositionRule default
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.deleteCompositionRule("1234", "5678");
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the getComposition method.
  //
  // getComposition
  void snippetForGetComposition() throws Exception {
    // >SEPARATOR getComposition getComposition
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Composition response = client.getComposition("foo");
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the getComposition method.
  //
  // the Correlation-ID ends with the sent Request-ID
  void snippetForGetComposition1() throws Exception {
    // >SEPARATOR getComposition the Correlation-ID ends with the sent Request-ID
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Composition response = client.getComposition("id1", new RequestOptions().addExtraHeader("request-id", "CtsE2eEcho4"));
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the getComposition method.
  //
  // the Correlation-ID ends with the Request-ID sent as a query parameter
  void snippetForGetComposition2() throws Exception {
    // >SEPARATOR getComposition the Correlation-ID ends with the Request-ID sent as a query
    // parameter
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    Composition response = client.getComposition(
      "id1",
      new RequestOptions().addExtraQueryParameters("x-algolia-request-id", "CtsE2eEchoQ")
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the getRule method.
  //
  // getRule
  void snippetForGetRule() throws Exception {
    // >SEPARATOR getRule default
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    CompositionRule response = client.getRule("foo", "123");
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the getTask method.
  //
  // getTask
  void snippetForGetTask() throws Exception {
    // >SEPARATOR getTask default
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    GetTaskResponse response = client.getTask("foo", 42L);
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the listCompositions method.
  //
  // listCompositions
  void snippetForListCompositions() throws Exception {
    // >SEPARATOR listCompositions listCompositions
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    ListCompositionsResponse response = client.listCompositions();
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the listCompositions method.
  //
  // listCompositions
  void snippetForListCompositions1() throws Exception {
    // >SEPARATOR listCompositions listCompositions
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    ListCompositionsResponse response = client.listCompositions();
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the multipleBatch method.
  //
  // multipleBatch
  void snippetForMultipleBatch() throws Exception {
    // >SEPARATOR multipleBatch multipleBatch
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    MultipleBatchResponse response = client.multipleBatch(
      new BatchParams().setRequests(
        Arrays.asList(
          new MultipleBatchRequest().setAction(Action.UPSERT).setBody(
            new Composition()
              .setObjectID("foo")
              .setName("my first composition")
              .setBehavior(
                new CompositionInjectionBehavior().setInjection(
                  new Injection().setMain(
                    new InjectionMain().setSource(new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("bar")))
                  )
                )
              )
          ),
          new MultipleBatchRequest().setAction(Action.DELETE).setBody(new DeleteCompositionAction().setObjectID("baz"))
        )
      )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the multipleBatch method.
  //
  // multipleBatch
  void snippetForMultipleBatch1() throws Exception {
    // >SEPARATOR multipleBatch multipleBatch
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    MultipleBatchResponse response = client.multipleBatch(
      new BatchParams().setRequests(
        Arrays.asList(
          new MultipleBatchRequest().setAction(Action.UPSERT).setBody(
            new Composition()
              .setObjectID("my-external-injection-compo")
              .setName("my first composition")
              .setBehavior(
                new CompositionInjectionBehavior().setInjection(
                  new Injection()
                    .setMain(
                      new InjectionMain().setSource(new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("foo")))
                    )
                    .setInjectedItems(
                      Arrays.asList(
                        new InjectionInjectedItem()
                          .setKey("my-unique-external-group-key")
                          .setSource(
                            new InjectedItemExternalSource().setExternal(
                              new InjectedItemExternal()
                                .setIndex("foo")
                                .setOrdering(ExternalOrdering.USER_DEFINED)
                                .setParams(new BaseInjectionQueryParameters().setFilters("brand:adidas"))
                            )
                          )
                          .setPosition(2)
                          .setLength(1)
                      )
                    )
                )
              )
          )
        )
      )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the multipleBatch method.
  //
  // multipleBatch
  void snippetForMultipleBatch2() throws Exception {
    // >SEPARATOR multipleBatch multipleBatch
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    MultipleBatchResponse response = client.multipleBatch(
      new BatchParams().setRequests(
        Arrays.asList(
          new MultipleBatchRequest().setAction(Action.UPSERT).setBody(
            new Composition()
              .setObjectID("my-metadata-compo")
              .setName("my composition")
              .setBehavior(
                new CompositionInjectionBehavior().setInjection(
                  new Injection()
                    .setMain(
                      new InjectionMain().setSource(
                        new InjectionMainSearchSource().setSearch(
                          new InjectionMainSearch().setIndex("foo").setParams(new MainInjectionQueryParameters().setFilters("brand:adidas"))
                        )
                      )
                    )
                    .setInjectedItems(
                      Arrays.asList(
                        new InjectionInjectedItem()
                          .setKey("my-unique-group-key")
                          .setSource(
                            new InjectedItemSearchSource().setSearch(
                              new InjectedItemSearch()
                                .setIndex("foo")
                                .setParams(new BaseInjectionQueryParameters().setFilters("brand:adidas"))
                            )
                          )
                          .setPosition(2)
                          .setLength(1)
                          .setMetadata(
                            new InjectedItemMetadata().setHits(
                              new InjectedItemHitsMetadata().setAddItemKey(true).setExtra(
                                new HashMap() {
                                  {
                                    put("my-string", "string");
                                    put("my-bool", true);
                                    put("my-number", 42);
                                    put(
                                      "my-object",
                                      new HashMap() {
                                        {
                                          put("sub-key", "sub-value");
                                        }
                                      }
                                    );
                                  }
                                }
                              )
                            )
                          ),
                        new InjectionInjectedItem()
                          .setKey("my-unique-group-key")
                          .setSource(
                            new InjectedItemSearchSource().setSearch(
                              new InjectedItemSearch()
                                .setIndex("foo")
                                .setParams(new BaseInjectionQueryParameters().setFilters("brand:puma"))
                            )
                          )
                          .setPosition(5)
                          .setLength(5)
                          .setMetadata(
                            new InjectedItemMetadata().setHits(
                              new InjectedItemHitsMetadata().setAddItemKey(true).setExtra(
                                new HashMap() {
                                  {
                                    put("my-string", "string");
                                    put("my-bool", true);
                                    put("my-number", 42);
                                    put(
                                      "my-object",
                                      new HashMap() {
                                        {
                                          put("sub-key", "sub-value");
                                        }
                                      }
                                    );
                                  }
                                }
                              )
                            )
                          )
                      )
                    )
                )
              )
          )
        )
      )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the multipleBatch method.
  //
  // multipleBatch
  void snippetForMultipleBatch3() throws Exception {
    // >SEPARATOR multipleBatch multipleBatch
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    MultipleBatchResponse response = client.multipleBatch(
      new BatchParams().setRequests(
        Arrays.asList(
          new MultipleBatchRequest().setAction(Action.UPSERT).setBody(
            new Composition()
              .setObjectID("my-compo")
              .setName("my composition")
              .setBehavior(
                new CompositionInjectionBehavior().setInjection(
                  new Injection()
                    .setMain(
                      new InjectionMain().setSource(new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("foo")))
                    )
                    .setInjectedItems(
                      Arrays.asList(
                        new InjectionInjectedItem()
                          .setKey("my-unique-injected-item-key")
                          .setSource(new InjectedItemSearchSource().setSearch(new InjectedItemSearch().setIndex("foo")))
                          .setPosition(2)
                          .setLength(1)
                      )
                    )
                    .setDeduplication(new Deduplication().setPositioning(DedupPositioning.HIGHEST))
                )
              )
          )
        )
      )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // putComposition
  void snippetForPutComposition() throws Exception {
    // >SEPARATOR putComposition putComposition
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "1234",
      new Composition()
        .setObjectID("1234")
        .setName("my first composition")
        .setBehavior(
          new CompositionInjectionBehavior().setInjection(
            new Injection()
              .setMain(new InjectionMain().setSource(new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("foo"))))
              .setInjectedItems(
                Arrays.asList(
                  new InjectionInjectedItem()
                    .setKey("my-unique-group-key")
                    .setSource(new InjectedItemSearchSource().setSearch(new InjectedItemSearch().setIndex("foo")))
                    .setPosition(2)
                    .setLength(1)
                )
              )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // putComposition
  void snippetForPutComposition1() throws Exception {
    // >SEPARATOR putComposition putComposition
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "my-external-injection-compo",
      new Composition()
        .setObjectID("my-external-injection-compo")
        .setName("my first composition")
        .setBehavior(
          new CompositionInjectionBehavior().setInjection(
            new Injection()
              .setMain(new InjectionMain().setSource(new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("foo"))))
              .setInjectedItems(
                Arrays.asList(
                  new InjectionInjectedItem()
                    .setKey("my-unique-external-group-key")
                    .setSource(
                      new InjectedItemExternalSource().setExternal(
                        new InjectedItemExternal()
                          .setIndex("foo")
                          .setOrdering(ExternalOrdering.USER_DEFINED)
                          .setParams(new BaseInjectionQueryParameters().setFilters("brand:adidas"))
                      )
                    )
                    .setPosition(2)
                    .setLength(1)
                )
              )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // putComposition
  void snippetForPutComposition2() throws Exception {
    // >SEPARATOR putComposition putComposition
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "my-metadata-compo",
      new Composition()
        .setObjectID("my-metadata-compo")
        .setName("my composition")
        .setBehavior(
          new CompositionInjectionBehavior().setInjection(
            new Injection()
              .setMain(
                new InjectionMain().setSource(
                  new InjectionMainSearchSource().setSearch(
                    new InjectionMainSearch().setIndex("foo").setParams(new MainInjectionQueryParameters().setFilters("brand:adidas"))
                  )
                )
              )
              .setInjectedItems(
                Arrays.asList(
                  new InjectionInjectedItem()
                    .setKey("my-unique-group-key")
                    .setSource(
                      new InjectedItemSearchSource().setSearch(
                        new InjectedItemSearch().setIndex("foo").setParams(new BaseInjectionQueryParameters().setFilters("brand:adidas"))
                      )
                    )
                    .setPosition(2)
                    .setLength(1)
                    .setMetadata(
                      new InjectedItemMetadata().setHits(
                        new InjectedItemHitsMetadata().setAddItemKey(true).setExtra(
                          new HashMap() {
                            {
                              put("my-string", "string");
                              put("my-bool", true);
                              put("my-number", 42);
                              put(
                                "my-object",
                                new HashMap() {
                                  {
                                    put("sub-key", "sub-value");
                                  }
                                }
                              );
                            }
                          }
                        )
                      )
                    ),
                  new InjectionInjectedItem()
                    .setKey("my-unique-group-key")
                    .setSource(
                      new InjectedItemSearchSource().setSearch(
                        new InjectedItemSearch().setIndex("foo").setParams(new BaseInjectionQueryParameters().setFilters("brand:puma"))
                      )
                    )
                    .setPosition(5)
                    .setLength(5)
                    .setMetadata(
                      new InjectedItemMetadata().setHits(
                        new InjectedItemHitsMetadata().setAddItemKey(true).setExtra(
                          new HashMap() {
                            {
                              put("my-string", "string");
                              put("my-bool", true);
                              put("my-number", 42);
                              put(
                                "my-object",
                                new HashMap() {
                                  {
                                    put("sub-key", "sub-value");
                                  }
                                }
                              );
                            }
                          }
                        )
                      )
                    )
                )
              )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // putComposition
  void snippetForPutComposition3() throws Exception {
    // >SEPARATOR putComposition putComposition
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "my-compo",
      new Composition()
        .setObjectID("my-compo")
        .setName("my composition")
        .setBehavior(
          new CompositionInjectionBehavior().setInjection(
            new Injection()
              .setMain(
                new InjectionMain().setSource(
                  new InjectionMainSearchSource().setSearch(
                    new InjectionMainSearch().setIndex("foo").setParams(new MainInjectionQueryParameters().setFilters("brand:adidas"))
                  )
                )
              )
              .setInjectedItems(
                Arrays.asList(
                  new InjectionInjectedItem()
                    .setKey("my-unique-injected-item-key")
                    .setSource(new InjectedItemSearchSource().setSearch(new InjectedItemSearch().setIndex("foo")))
                    .setPosition(2)
                    .setLength(1)
                )
              )
              .setDeduplication(new Deduplication().setPositioning(DedupPositioning.HIGHEST))
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // putComposition
  void snippetForPutComposition4() throws Exception {
    // >SEPARATOR putComposition putComposition
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "my-compo",
      new Composition()
        .setObjectID("my-compo")
        .setName("my composition")
        .setSortingStrategy(
          new HashMap() {
            {
              put("Price-asc", "products-low-to-high");
              put("Price-desc", "products-high-to-low");
            }
          }
        )
        .setBehavior(
          new CompositionInjectionBehavior().setInjection(
            new Injection().setMain(
              new InjectionMain().setSource(new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("products")))
            )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // putComposition
  void snippetForPutComposition5() throws Exception {
    // >SEPARATOR putComposition putComposition
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "my-recommend-compo",
      new Composition()
        .setObjectID("my-recommend-compo")
        .setName("my recommend composition")
        .setBehavior(
          new CompositionInjectionBehavior().setInjection(
            new Injection()
              .setMain(
                new InjectionMain().setSource(
                  new InjectionMainRecommendSource().setRecommend(
                    new InjectionMainRecommend().setIndexName("<YOUR_INDEX_NAME>").setModel(Model.TRENDING_ITEMS).setThreshold(50)
                  )
                )
              )
              .setInjectedItems(
                Arrays.asList(
                  new InjectionInjectedItem()
                    .setKey("injected-recommend-key")
                    .setSource(
                      new InjectedItemRecommendSource().setRecommend(
                        new InjectedItemRecommend()
                          .setIndexName("<YOUR_INDEX_NAME>")
                          .setModel(Model.TRENDING_ITEMS)
                          .setThreshold(30)
                          .setFallbackParameters(new BaseInjectionQueryParameters().setFilters("category:electronics"))
                      )
                    )
                    .setPosition(3)
                    .setLength(2)
                )
              )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // putComposition
  void snippetForPutComposition6() throws Exception {
    // >SEPARATOR putComposition putComposition
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "my-search-and-recommend-compo",
      new Composition()
        .setObjectID("my-search-and-recommend-compo")
        .setName("my search main with recommend injection")
        .setBehavior(
          new CompositionInjectionBehavior().setInjection(
            new Injection()
              .setMain(
                new InjectionMain().setSource(
                  new InjectionMainSearchSource().setSearch(
                    new InjectionMainSearch().setIndex("products").setParams(new MainInjectionQueryParameters().setFilters("brand:nike"))
                  )
                )
              )
              .setInjectedItems(
                Arrays.asList(
                  new InjectionInjectedItem()
                    .setKey("injected-recommend-key")
                    .setSource(
                      new InjectedItemRecommendSource().setRecommend(
                        new InjectedItemRecommend().setIndexName("<YOUR_INDEX_NAME>").setModel(Model.TRENDING_ITEMS).setThreshold(40)
                      )
                    )
                    .setPosition(1)
                    .setLength(3)
                )
              )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // putComposition
  void snippetForPutComposition7() throws Exception {
    // >SEPARATOR putComposition putComposition
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "my-multifeed-recommend-compo",
      new Composition()
        .setObjectID("my-multifeed-recommend-compo")
        .setName("multifeed with recommend main")
        .setBehavior(
          new CompositionMultifeedBehavior().setMultifeed(
            new Multifeed()
              .setFeeds(
                new HashMap() {
                  {
                    put(
                      "trending",
                      new FeedInjection().setInjection(
                        new Injection().setMain(
                          new InjectionMain().setSource(
                            new InjectionMainRecommendSource().setRecommend(
                              new InjectionMainRecommend().setIndexName("<YOUR_INDEX_NAME>").setModel(Model.TRENDING_ITEMS).setThreshold(50)
                            )
                          )
                        )
                      )
                    );
                  }
                }
              )
              .setFeedsOrder(Arrays.asList("trending"))
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // putComposition
  void snippetForPutComposition8() throws Exception {
    // >SEPARATOR putComposition putComposition
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "my-compo",
      new Composition()
        .setObjectID("my-compo")
        .setName("my composition")
        .setBehavior(
          new CompositionMultifeedBehavior().setMultifeed(
            new Multifeed()
              .setFeeds(
                new HashMap() {
                  {
                    put(
                      "products",
                      new FeedInjection().setInjection(
                        new Injection()
                          .setMain(
                            new InjectionMain().setSource(
                              new InjectionMainSearchSource().setSearch(
                                new InjectionMainSearch()
                                  .setIndex("products")
                                  .setParams(new MainInjectionQueryParameters().setHitsPerPage(12))
                              )
                            )
                          )
                          .setInjectedItems(
                            Arrays.asList(
                              new InjectionInjectedItem()
                                .setKey("featured-products")
                                .setSource(
                                  new InjectedItemSearchSource().setSearch(
                                    new InjectedItemSearch()
                                      .setIndex("products")
                                      .setParams(new BaseInjectionQueryParameters().setFilters("featured:true"))
                                  )
                                )
                                .setPosition(0)
                                .setLength(2)
                            )
                          )
                      )
                    );
                    put(
                      "articles",
                      new FeedInjection().setInjection(
                        new Injection()
                          .setMain(
                            new InjectionMain().setSource(
                              new InjectionMainSearchSource().setSearch(
                                new InjectionMainSearch()
                                  .setIndex("articles")
                                  .setParams(
                                    new MainInjectionQueryParameters()
                                      .setHitsPerPage(5)
                                      .setAttributesToRetrieve(Arrays.asList("title", "excerpt", "publishedAt"))
                                  )
                              )
                            )
                          )
                          .setInjectedItems(
                            Arrays.asList(
                              new InjectionInjectedItem()
                                .setKey("editorial-picks")
                                .setSource(
                                  new InjectedItemSearchSource().setSearch(
                                    new InjectedItemSearch()
                                      .setIndex("articles")
                                      .setParams(new BaseInjectionQueryParameters().setFilters("editorial_pick:true"))
                                  )
                                )
                                .setPosition(0)
                                .setLength(1)
                            )
                          )
                      )
                    );
                    put(
                      "videos",
                      new FeedInjection().setInjection(
                        new Injection().setMain(
                          new InjectionMain().setSource(
                            new InjectionMainSearchSource().setSearch(
                              new InjectionMainSearch()
                                .setIndex("videos")
                                .setParams(
                                  new MainInjectionQueryParameters()
                                    .setHitsPerPage(3)
                                    .setAttributesToRetrieve(Arrays.asList("title", "thumbnail", "duration"))
                                )
                            )
                          )
                        )
                      )
                    );
                  }
                }
              )
              .setFeedsOrder(Arrays.asList("products", "articles", "videos"))
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // putComposition
  void snippetForPutComposition9() throws Exception {
    // >SEPARATOR putComposition putComposition
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "my-external-provider-compo",
      new Composition()
        .setObjectID("my-external-provider-compo")
        .setName("my external provider composition")
        .setBehavior(
          new CompositionInjectionBehavior().setInjection(
            new Injection()
              .setMain(
                new InjectionMain().setSource(
                  new InjectionMainExternalProviderSource().setExternalProvider(
                    new InjectionMainExternalProvider()
                      .setIndex("products")
                      .setConfigurationID("my-rmn-connection")
                      .setConfigurationParams(
                        new HashMap() {
                          {
                            put("campaign_id", "summer-sale");
                            put("customer_id", "customer-default");
                          }
                        }
                      )
                      .setParams(new MainInjectionQueryParameters().setFilters("instock:true"))
                      .setOrdering(ExternalProviderOrdering.PROVIDER_DEFINED)
                  )
                )
              )
              .setInjectedItems(
                Arrays.asList(
                  new InjectionInjectedItem()
                    .setKey("sponsored")
                    .setSource(
                      new InjectedItemExternalProviderSource().setExternalProvider(
                        new InjectedItemExternalProvider()
                          .setIndex("products")
                          .setConfigurationID("my-rmn-connection")
                          .setConfigurationParams(
                            new HashMap() {
                              {
                                put("campaign_id", "summer-sale");
                              }
                            }
                          )
                      )
                    )
                    .setPosition(0)
                    .setLength(2)
                )
              )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // puts a passthrough composition
  void snippetForPutComposition10() throws Exception {
    // >SEPARATOR putComposition puts a passthrough composition
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "winter-recommendations",
      new Composition()
        .setObjectID("winter-recommendations")
        .setName("Winter recommendations")
        .setBehavior(
          new CompositionPassthroughBehavior().setPassthrough(
            new Passthrough().setSource(
              new PassthroughSource().setExternalProvider(
                new PassthroughExternalProvider()
                  .setConfigurationID("recommendations-provider")
                  .setConfigurationParams(
                    new HashMap() {
                      {
                        put("locale", "fr-CA");
                        put("campaign", "Winter ski sale");
                      }
                    }
                  )
                  .setParams(
                    new HashMap() {
                      {
                        put("filters", "inStock:true");
                      }
                    }
                  )
              )
            )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // puts passthrough with only the required provider configuration
  void snippetForPutComposition11() throws Exception {
    // >SEPARATOR putComposition puts passthrough with only the required provider configuration
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "provider-only-passthrough",
      new Composition()
        .setObjectID("provider-only-passthrough")
        .setName("Provider-only passthrough")
        .setBehavior(
          new CompositionPassthroughBehavior().setPassthrough(
            new Passthrough().setSource(
              new PassthroughSource().setExternalProvider(new PassthroughExternalProvider().setConfigurationID("recommendations-provider"))
            )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putComposition method.
  //
  // puts mixed injection and passthrough feeds
  void snippetForPutComposition12() throws Exception {
    // >SEPARATOR putComposition puts mixed injection and passthrough feeds
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putComposition(
      "winter-storefront",
      new Composition()
        .setObjectID("winter-storefront")
        .setName("Winter storefront")
        .setBehavior(
          new CompositionMultifeedBehavior().setMultifeed(
            new Multifeed()
              .setFeeds(
                new HashMap() {
                  {
                    put(
                      "products",
                      new FeedInjection().setInjection(
                        new Injection().setMain(
                          new InjectionMain().setSource(
                            new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("products"))
                          )
                        )
                      )
                    );
                    put(
                      "recommendations",
                      new FeedPassthrough().setPassthrough(
                        new Passthrough().setSource(
                          new PassthroughSource().setExternalProvider(
                            new PassthroughExternalProvider()
                              .setConfigurationID("recommendations-provider")
                              .setConfigurationParams(
                                new HashMap() {
                                  {
                                    put("locale", "fr-CA");
                                    put("campaign", "Winter ski" + " sale");
                                  }
                                }
                              )
                              .setParams(
                                new HashMap() {
                                  {
                                    put("filters", "inStock:true");
                                  }
                                }
                              )
                          )
                        )
                      )
                    );
                  }
                }
              )
              .setFeedsOrder(Arrays.asList("recommendations", "products"))
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putCompositionRule method.
  //
  // putCompositionRule
  void snippetForPutCompositionRule() throws Exception {
    // >SEPARATOR putCompositionRule putCompositionRule
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putCompositionRule(
      "compositionID",
      "ruleID",
      new CompositionRule()
        .setObjectID("ruleID")
        .setConditions(Arrays.asList(new Condition().setAnchoring(Anchoring.IS).setPattern("test")))
        .setConsequence(
          new CompositionRuleConsequence().setBehavior(
            new CompositionInjectionBehavior().setInjection(
              new Injection()
                .setMain(
                  new InjectionMain().setSource(new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("foo")))
                )
                .setInjectedItems(
                  Arrays.asList(
                    new InjectionInjectedItem()
                      .setKey("my-unique-group-from-rule-key")
                      .setSource(new InjectedItemSearchSource().setSearch(new InjectedItemSearch().setIndex("foo")))
                      .setPosition(2)
                      .setLength(1)
                  )
                )
            )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putCompositionRule method.
  //
  // putCompositionRule
  void snippetForPutCompositionRule1() throws Exception {
    // >SEPARATOR putCompositionRule putCompositionRule
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putCompositionRule(
      "compositionID",
      "rule-with-metadata",
      new CompositionRule()
        .setObjectID("rule-with-metadata")
        .setConditions(Arrays.asList(new Condition().setAnchoring(Anchoring.IS).setPattern("test")))
        .setConsequence(
          new CompositionRuleConsequence().setBehavior(
            new CompositionInjectionBehavior().setInjection(
              new Injection()
                .setMain(
                  new InjectionMain().setSource(new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("foo")))
                )
                .setInjectedItems(
                  Arrays.asList(
                    new InjectionInjectedItem()
                      .setKey("my-unique-group-from-rule-key")
                      .setSource(
                        new InjectedItemSearchSource().setSearch(
                          new InjectedItemSearch().setIndex("foo").setParams(new BaseInjectionQueryParameters().setFilters("brand:adidas"))
                        )
                      )
                      .setPosition(2)
                      .setLength(1)
                      .setMetadata(
                        new InjectedItemMetadata().setHits(
                          new InjectedItemHitsMetadata().setAddItemKey(true).setExtra(
                            new HashMap() {
                              {
                                put("my-string", "string");
                                put("my-bool", true);
                                put("my-number", 42);
                                put(
                                  "my-object",
                                  new HashMap() {
                                    {
                                      put("sub-key", "sub-value");
                                    }
                                  }
                                );
                              }
                            }
                          )
                        )
                      )
                  )
                )
            )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putCompositionRule method.
  //
  // putCompositionRule
  void snippetForPutCompositionRule2() throws Exception {
    // >SEPARATOR putCompositionRule putCompositionRule
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putCompositionRule(
      "compositionID",
      "rule-with-exernal-source",
      new CompositionRule()
        .setObjectID("rule-with-exernal-source")
        .setDescription("my description")
        .setTags(Arrays.asList("tag1", "tag2"))
        .setEnabled(true)
        .setValidity(Arrays.asList(new TimeRange().setFrom(1704063600L).setUntil(1704083600L)))
        .setConditions(
          Arrays.asList(
            new Condition().setAnchoring(Anchoring.CONTAINS).setPattern("harry"),
            new Condition().setAnchoring(Anchoring.CONTAINS).setPattern("potter")
          )
        )
        .setConsequence(
          new CompositionRuleConsequence().setBehavior(
            new CompositionInjectionBehavior().setInjection(
              new Injection()
                .setMain(
                  new InjectionMain().setSource(
                    new InjectionMainSearchSource().setSearch(
                      new InjectionMainSearch()
                        .setIndex("my-index")
                        .setParams(new MainInjectionQueryParameters().setFilters("brand:adidas"))
                    )
                  )
                )
                .setInjectedItems(
                  Arrays.asList(
                    new InjectionInjectedItem()
                      .setKey("my-unique-external-group-from-rule-key")
                      .setSource(
                        new InjectedItemExternalSource().setExternal(
                          new InjectedItemExternal()
                            .setIndex("my-index")
                            .setParams(new BaseInjectionQueryParameters().setFilters("brand:adidas"))
                            .setOrdering(ExternalOrdering.USER_DEFINED)
                        )
                      )
                      .setPosition(0)
                      .setLength(3)
                  )
                )
            )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putCompositionRule method.
  //
  // putCompositionRule
  void snippetForPutCompositionRule3() throws Exception {
    // >SEPARATOR putCompositionRule putCompositionRule
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putCompositionRule(
      "compositionID",
      "rule-with-deduplication",
      new CompositionRule()
        .setObjectID("rule-with-deduplication")
        .setDescription("my description")
        .setEnabled(true)
        .setConditions(Arrays.asList(new Condition().setAnchoring(Anchoring.CONTAINS).setPattern("harry")))
        .setConsequence(
          new CompositionRuleConsequence().setBehavior(
            new CompositionInjectionBehavior().setInjection(
              new Injection()
                .setMain(
                  new InjectionMain().setSource(new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("my-index")))
                )
                .setInjectedItems(
                  Arrays.asList(
                    new InjectionInjectedItem()
                      .setKey("my-unique-injected-item-key")
                      .setSource(new InjectedItemSearchSource().setSearch(new InjectedItemSearch().setIndex("my-index")))
                      .setPosition(0)
                      .setLength(3)
                  )
                )
                .setDeduplication(new Deduplication().setPositioning(DedupPositioning.HIGHEST_INJECTED))
            )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putCompositionRule method.
  //
  // putCompositionRule
  void snippetForPutCompositionRule4() throws Exception {
    // >SEPARATOR putCompositionRule putCompositionRule
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putCompositionRule(
      "compositionID",
      "rule-with-external-provider-source",
      new CompositionRule()
        .setObjectID("rule-with-external-provider-source")
        .setConditions(Arrays.asList(new Condition().setAnchoring(Anchoring.CONTAINS).setPattern("harry")))
        .setConsequence(
          new CompositionRuleConsequence().setBehavior(
            new CompositionInjectionBehavior().setInjection(
              new Injection()
                .setMain(
                  new InjectionMain().setSource(new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("my-index")))
                )
                .setInjectedItems(
                  Arrays.asList(
                    new InjectionInjectedItem()
                      .setKey("my-unique-external-provider-group-from-rule-key")
                      .setSource(
                        new InjectedItemExternalProviderSource().setExternalProvider(
                          new InjectedItemExternalProvider()
                            .setIndex("my-index")
                            .setConfigurationID("my-rmn-connection")
                            .setConfigurationParams(
                              new HashMap() {
                                {
                                  put("campaign_id", "summer-sale");
                                }
                              }
                            )
                            .setOrdering(ExternalProviderOrdering.PROVIDER_DEFINED)
                        )
                      )
                      .setPosition(0)
                      .setLength(3)
                  )
                )
            )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the putCompositionRule method.
  //
  // puts a passthrough rule consequence
  void snippetForPutCompositionRule5() throws Exception {
    // >SEPARATOR putCompositionRule puts a passthrough rule consequence
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.putCompositionRule(
      "winter-storefront",
      "recommend-winter-boots",
      new CompositionRule()
        .setObjectID("recommend-winter-boots")
        .setConditions(Arrays.asList(new Condition().setAnchoring(Anchoring.IS).setPattern("Winter boots")))
        .setConsequence(
          new CompositionRuleConsequence().setBehavior(
            new CompositionPassthroughBehavior().setPassthrough(
              new Passthrough().setSource(
                new PassthroughSource().setExternalProvider(
                  new PassthroughExternalProvider()
                    .setConfigurationID("recommendations-provider")
                    .setConfigurationParams(
                      new HashMap() {
                        {
                          put("locale", "fr-CA");
                          put("campaign", "Winter ski sale");
                        }
                      }
                    )
                    .setParams(
                      new HashMap() {
                        {
                          put("filters", "inStock:true");
                        }
                      }
                    )
                )
              )
            )
          )
        )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the saveRules method.
  //
  // saveRules
  void snippetForSaveRules() throws Exception {
    // >SEPARATOR saveRules saveRules
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    RulesMultipleBatchResponse response = client.saveRules(
      "foo",
      new CompositionRulesBatchParams().setRequests(
        Arrays.asList(
          new RulesMultipleBatchRequest().setAction(Action.UPSERT).setBody(
            new CompositionRule()
              .setObjectID("123")
              .setConditions(Arrays.asList(new Condition().setPattern("a")))
              .setConsequence(
                new CompositionRuleConsequence().setBehavior(
                  new CompositionInjectionBehavior().setInjection(
                    new Injection().setMain(
                      new InjectionMain().setSource(
                        new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("<YOUR_INDEX_NAME>"))
                      )
                    )
                  )
                )
              )
          )
        )
      )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the saveRules method.
  //
  // saveRules
  void snippetForSaveRules1() throws Exception {
    // >SEPARATOR saveRules saveRules
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    RulesMultipleBatchResponse response = client.saveRules(
      "rule-with-metadata",
      new CompositionRulesBatchParams().setRequests(
        Arrays.asList(
          new RulesMultipleBatchRequest().setAction(Action.UPSERT).setBody(
            new CompositionRule()
              .setObjectID("rule-with-metadata")
              .setConditions(Arrays.asList(new Condition().setAnchoring(Anchoring.IS).setPattern("test")))
              .setConsequence(
                new CompositionRuleConsequence().setBehavior(
                  new CompositionInjectionBehavior().setInjection(
                    new Injection()
                      .setMain(
                        new InjectionMain().setSource(new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("foo")))
                      )
                      .setInjectedItems(
                        Arrays.asList(
                          new InjectionInjectedItem()
                            .setKey("my-unique-group-from-rule-key")
                            .setSource(
                              new InjectedItemSearchSource().setSearch(
                                new InjectedItemSearch()
                                  .setIndex("foo")
                                  .setParams(new BaseInjectionQueryParameters().setFilters("brand:adidas"))
                              )
                            )
                            .setPosition(2)
                            .setLength(1)
                            .setMetadata(
                              new InjectedItemMetadata().setHits(
                                new InjectedItemHitsMetadata().setAddItemKey(true).setExtra(
                                  new HashMap() {
                                    {
                                      put("my-string", "string");
                                      put("my-bool", true);
                                      put("my-number", 42);
                                      put(
                                        "my-object",
                                        new HashMap() {
                                          {
                                            put("sub-key", "sub-value");
                                          }
                                        }
                                      );
                                    }
                                  }
                                )
                              )
                            )
                        )
                      )
                  )
                )
              )
          )
        )
      )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the saveRules method.
  //
  // saveRules
  void snippetForSaveRules2() throws Exception {
    // >SEPARATOR saveRules saveRules
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    RulesMultipleBatchResponse response = client.saveRules(
      "rule-with-exernal-source",
      new CompositionRulesBatchParams().setRequests(
        Arrays.asList(
          new RulesMultipleBatchRequest().setAction(Action.UPSERT).setBody(
            new CompositionRule()
              .setObjectID("rule-with-exernal-source")
              .setDescription("my description")
              .setTags(Arrays.asList("tag1", "tag2"))
              .setEnabled(true)
              .setValidity(Arrays.asList(new TimeRange().setFrom(1704063600L).setUntil(1704083600L)))
              .setConditions(
                Arrays.asList(
                  new Condition().setAnchoring(Anchoring.CONTAINS).setPattern("harry"),
                  new Condition().setAnchoring(Anchoring.CONTAINS).setPattern("potter")
                )
              )
              .setConsequence(
                new CompositionRuleConsequence().setBehavior(
                  new CompositionInjectionBehavior().setInjection(
                    new Injection()
                      .setMain(
                        new InjectionMain().setSource(
                          new InjectionMainSearchSource().setSearch(
                            new InjectionMainSearch()
                              .setIndex("my-index")
                              .setParams(new MainInjectionQueryParameters().setFilters("brand:adidas"))
                          )
                        )
                      )
                      .setInjectedItems(
                        Arrays.asList(
                          new InjectionInjectedItem()
                            .setKey("my-unique-external-group-from-rule-key")
                            .setSource(
                              new InjectedItemExternalSource().setExternal(
                                new InjectedItemExternal()
                                  .setIndex("my-index")
                                  .setParams(new BaseInjectionQueryParameters().setFilters("brand:adidas"))
                                  .setOrdering(ExternalOrdering.USER_DEFINED)
                              )
                            )
                            .setPosition(0)
                            .setLength(3)
                        )
                      )
                  )
                )
              )
          )
        )
      )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the saveRules method.
  //
  // saveRules
  void snippetForSaveRules3() throws Exception {
    // >SEPARATOR saveRules saveRules
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    RulesMultipleBatchResponse response = client.saveRules(
      "rule-with-recommend",
      new CompositionRulesBatchParams().setRequests(
        Arrays.asList(
          new RulesMultipleBatchRequest().setAction(Action.UPSERT).setBody(
            new CompositionRule()
              .setObjectID("rule-with-recommend")
              .setConditions(Arrays.asList(new Condition().setAnchoring(Anchoring.IS).setPattern("trending")))
              .setConsequence(
                new CompositionRuleConsequence().setBehavior(
                  new CompositionInjectionBehavior().setInjection(
                    new Injection()
                      .setMain(
                        new InjectionMain().setSource(
                          new InjectionMainRecommendSource().setRecommend(
                            new InjectionMainRecommend().setIndexName("<YOUR_INDEX_NAME>").setModel(Model.TRENDING_ITEMS).setThreshold(50)
                          )
                        )
                      )
                      .setInjectedItems(
                        Arrays.asList(
                          new InjectionInjectedItem()
                            .setKey("injected-recommend-from-rule-key")
                            .setSource(
                              new InjectedItemRecommendSource().setRecommend(
                                new InjectedItemRecommend()
                                  .setIndexName("<YOUR_INDEX_NAME>")
                                  .setModel(Model.TRENDING_ITEMS)
                                  .setThreshold(30)
                                  .setFallbackParameters(new BaseInjectionQueryParameters().setFilters("category:electronics"))
                              )
                            )
                            .setPosition(2)
                            .setLength(3)
                        )
                      )
                  )
                )
              )
          )
        )
      )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the saveRules method.
  //
  // saveRules
  void snippetForSaveRules4() throws Exception {
    // >SEPARATOR saveRules saveRules
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    RulesMultipleBatchResponse response = client.saveRules(
      "rule-with-search-and-recommend",
      new CompositionRulesBatchParams().setRequests(
        Arrays.asList(
          new RulesMultipleBatchRequest().setAction(Action.UPSERT).setBody(
            new CompositionRule()
              .setObjectID("rule-with-search-and-recommend")
              .setConditions(Arrays.asList(new Condition().setAnchoring(Anchoring.CONTAINS).setPattern("shoes")))
              .setConsequence(
                new CompositionRuleConsequence().setBehavior(
                  new CompositionInjectionBehavior().setInjection(
                    new Injection()
                      .setMain(
                        new InjectionMain().setSource(
                          new InjectionMainSearchSource().setSearch(
                            new InjectionMainSearch()
                              .setIndex("products")
                              .setParams(new MainInjectionQueryParameters().setFilters("category:shoes"))
                          )
                        )
                      )
                      .setInjectedItems(
                        Arrays.asList(
                          new InjectionInjectedItem()
                            .setKey("injected-recommend-from-rule-key")
                            .setSource(
                              new InjectedItemRecommendSource().setRecommend(
                                new InjectedItemRecommend()
                                  .setIndexName("<YOUR_INDEX_NAME>")
                                  .setModel(Model.TRENDING_ITEMS)
                                  .setThreshold(40)
                              )
                            )
                            .setPosition(1)
                            .setLength(2)
                        )
                      )
                  )
                )
              )
          )
        )
      )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the saveRules method.
  //
  // saveRules
  void snippetForSaveRules5() throws Exception {
    // >SEPARATOR saveRules saveRules
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    RulesMultipleBatchResponse response = client.saveRules(
      "rule-with-multifeed-recommend",
      new CompositionRulesBatchParams().setRequests(
        Arrays.asList(
          new RulesMultipleBatchRequest().setAction(Action.UPSERT).setBody(
            new CompositionRule()
              .setObjectID("rule-with-multifeed-recommend")
              .setConditions(Arrays.asList(new Condition().setAnchoring(Anchoring.IS).setPattern("trending")))
              .setConsequence(
                new CompositionRuleConsequence().setBehavior(
                  new CompositionMultifeedBehavior().setMultifeed(
                    new Multifeed()
                      .setFeeds(
                        new HashMap() {
                          {
                            put(
                              "trending",
                              new FeedInjection().setInjection(
                                new Injection().setMain(
                                  new InjectionMain().setSource(
                                    new InjectionMainRecommendSource().setRecommend(
                                      new InjectionMainRecommend()
                                        .setIndexName("<YOUR_INDEX_NAME>")
                                        .setModel(Model.TRENDING_ITEMS)
                                        .setThreshold(50)
                                    )
                                  )
                                )
                              )
                            );
                          }
                        }
                      )
                      .setFeedsOrder(Arrays.asList("trending"))
                  )
                )
              )
          )
        )
      )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the saveRules method.
  //
  // saveRules
  void snippetForSaveRules6() throws Exception {
    // >SEPARATOR saveRules saveRules
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    RulesMultipleBatchResponse response = client.saveRules(
      "my-compo",
      new CompositionRulesBatchParams().setRequests(
        Arrays.asList(
          new RulesMultipleBatchRequest().setAction(Action.UPSERT).setBody(
            new CompositionRule()
              .setObjectID("rule-with-deduplication")
              .setDescription("my description")
              .setEnabled(true)
              .setConditions(
                Arrays.asList(
                  new Condition().setAnchoring(Anchoring.CONTAINS).setPattern("harry"),
                  new Condition().setSortBy("price-low-to-high")
                )
              )
              .setConsequence(
                new CompositionRuleConsequence().setBehavior(
                  new CompositionInjectionBehavior().setInjection(
                    new Injection()
                      .setMain(
                        new InjectionMain().setSource(
                          new InjectionMainSearchSource().setSearch(new InjectionMainSearch().setIndex("my-index"))
                        )
                      )
                      .setInjectedItems(
                        Arrays.asList(
                          new InjectionInjectedItem()
                            .setKey("my-unique-injected-item-key")
                            .setSource(new InjectedItemSearchSource().setSearch(new InjectedItemSearch().setIndex("my-index")))
                            .setPosition(0)
                            .setLength(3)
                        )
                      )
                      .setDeduplication(new Deduplication().setPositioning(DedupPositioning.HIGHEST_INJECTED))
                  )
                )
              )
          )
        )
      )
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the search method.
  //
  // search
  void snippetForSearch() throws Exception {
    // >SEPARATOR search search
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    SearchResponse response = client.search("foo", new RequestBody().setParams(new Params().setQuery("batman")), Hit.class);
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the search method.
  //
  // search
  void snippetForSearch1() throws Exception {
    // >SEPARATOR search search
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    SearchResponse response = client.search(
      "foo",
      new RequestBody().setParams(
        new Params().setQuery("batman").setInjectedItems(
          new HashMap() {
            {
              put(
                "my-unique-external-group-key",
                new ExternalInjectedItem().setItems(
                  Arrays.asList(
                    new ExternalInjection().setObjectID("my-object-1"),
                    new ExternalInjection().setObjectID("my-object-2").setMetadata(
                      new HashMap() {
                        {
                          put("my-string", "string");
                          put("my-bool", true);
                          put("my-number", 42);
                          put(
                            "my-object",
                            new HashMap() {
                              {
                                put("sub-key", "sub-value");
                              }
                            }
                          );
                        }
                      }
                    )
                  )
                )
              );
            }
          }
        )
      ),
      Hit.class
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the search method.
  //
  // search
  void snippetForSearch2() throws Exception {
    // >SEPARATOR search search
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    SearchResponse response = client.search(
      "foo",
      new RequestBody().setParams(new Params().setQuery("batman").setSortBy("Price (asc)")),
      Hit.class
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the search method.
  //
  // search
  void snippetForSearch3() throws Exception {
    // >SEPARATOR search search
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    SearchResponse response = client.search(
      "foo",
      new RequestBody().setParams(new Params().setQuery("batman")).setFeedsOrder(Arrays.asList("feed-movies", "feed-comics")),
      Hit.class
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the search method.
  //
  // search
  void snippetForSearch4() throws Exception {
    // >SEPARATOR search search
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    SearchResponse response = client.search(
      "foo",
      new RequestBody().setParams(new Params().setQuery("batman")).setExternalProvider(
        new ExternalProvider().setConfigurationParams(
          new HashMap() {
            {
              put("customer_id", "customer123");
            }
          }
        )
      ),
      Hit.class
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the search method.
  //
  // search
  void snippetForSearch5() throws Exception {
    // >SEPARATOR search search
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    SearchResponse response = client.search(
      "foo",
      new RequestBody()
        .setParams(new Params().setQuery("shoes").setFilters("brand:acme"))
        .setFeeds(
          new HashMap() {
            {
              put(
                "organic",
                new FeedRequest().setParams(new FeedParams().setFilters("brand:acme AND inStock:true").setSortBy("Price (asc)"))
              );
              put("banner", new FeedRequest().setParams(new FeedParams().setQuery("shoes sale").setFilters("")));
            }
          }
        )
        .setFeedsOrder(Arrays.asList("banner", "organic")),
      Hit.class
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the search method.
  //
  // runs with provider overrides and no search parameters
  void snippetForSearch6() throws Exception {
    // >SEPARATOR search runs with provider overrides and no search parameters
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    SearchResponse response = client.search(
      "provider-only-run",
      new RequestBody().setExternalProvider(
        new ExternalProvider().setConfigurationParams(
          new HashMap() {
            {
              put("customer_id", "customer123");
            }
          }
        )
      ),
      Hit.class
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the searchCompositionRules method.
  //
  // searchCompositionRules
  void snippetForSearchCompositionRules() throws Exception {
    // >SEPARATOR searchCompositionRules default
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    SearchCompositionRulesResponse response = client.searchCompositionRules("foo", new SearchCompositionRulesParams().setQuery("batman"));
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the searchForFacetValues method.
  //
  // searchForFacetValues
  void snippetForSearchForFacetValues() throws Exception {
    // >SEPARATOR searchForFacetValues default
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    SearchForFacetValuesResponse response = client.searchForFacetValues(
      "foo",
      "brand",
      new SearchForFacetValuesRequest().setParams(new SearchForFacetValuesParams().setMaxFacetHits(10))
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }

  // Snippet for the setClientApiKey method.
  //
  // switch API key
  void snippetForSetClientApiKey() throws Exception {
    // >SEPARATOR setClientApiKey default
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    client.setClientApiKey("updated-api-key");
    // >LOG
    // SEPARATOR<
  }

  // Snippet for the updateSortingStrategyComposition method.
  //
  // updateSortingStrategyComposition
  void snippetForUpdateSortingStrategyComposition() throws Exception {
    // >SEPARATOR updateSortingStrategyComposition default
    // Initialize the client
    CompositionClient client = new CompositionClient("ALGOLIA_APPLICATION_ID", "ALGOLIA_API_KEY");

    // Call the API
    TaskIDResponse response = client.updateSortingStrategyComposition(
      "my-compo",
      new HashMap() {
        {
          put("Price-asc", "products-low-to-high");
          put("Price-desc", "products-high-to-low");
        }
      }
    );
    // >LOG
    // print the response
    System.out.println(response);
    // SEPARATOR<
  }
}
