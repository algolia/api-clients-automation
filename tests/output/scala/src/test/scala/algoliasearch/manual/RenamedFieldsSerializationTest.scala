package algoliasearch.manual

import algoliasearch.search.{Hit, HighlightResult, HighlightResultOption, JsonSupport, MatchLevel}

import org.json4s.*
import org.scalatest.funsuite.AnyFunSuite

/** A model with a property name that isn't a valid Scala identifier (e.g. `_highlightResult`) stores it under an
  * escaped name (`highlightResult`), and its serializer renames it back. Only the model's own fields must be renamed:
  * here the record has an attribute literally named `highlightResult`, which appears as a key nested inside
  * `_highlightResult`.
  */
class RenamedFieldsSerializationTest extends AnyFunSuite {
  implicit val formats: Formats = JsonSupport.format

  test("serializing a model only renames its own top-level fields") {
    val highlight: HighlightResult = HighlightResultOption(
      value = "shoes",
      matchLevel = MatchLevel.None,
      matchedWords = Seq.empty
    )
    val hit = Hit(objectID = "1", highlightResult = Some(Map("highlightResult" -> highlight)))

    val json = Extraction.decompose(hit)

    assert(json \ "objectID" == JString("1"))
    json \ "_highlightResult" match {
      case JObject(fields) => assert(fields.map(_._1) == List("highlightResult"))
      case other           => fail(s"expected a `_highlightResult` object, got $other")
    }
    assert(json \ "highlightResult" == JNothing)
  }
}
