// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'recommended_for_you_query.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

RecommendedForYouQuery _$RecommendedForYouQueryFromJson(
        Map<String, dynamic> json) =>
    $checkedCreate(
      'RecommendedForYouQuery',
      json,
      ($checkedConvert) {
        final val = RecommendedForYouQuery(
          indexName: $checkedConvert('indexName', (v) => v as String),
          threshold: $checkedConvert('threshold', (v) => (v as num).toDouble()),
          maxRecommendations: $checkedConvert(
              'maxRecommendations', (v) => (v as num?)?.toInt()),
          model: $checkedConvert(
              'model', (v) => $enumDecode(_$RecommendedForYouModelEnumMap, v)),
          queryParameters: $checkedConvert(
              'queryParameters',
              (v) => RecommendedForYouQueryParameters.fromJson(
                  v as Map<String, dynamic>)),
        );
        return val;
      },
    );

Map<String, dynamic> _$RecommendedForYouQueryToJson(
    RecommendedForYouQuery instance) {
  final val = <String, dynamic>{
    'indexName': instance.indexName,
    'threshold': instance.threshold,
  };

  void writeNotNull(String key, dynamic value) {
    if (value != null) {
      val[key] = value;
    }
  }

  writeNotNull('maxRecommendations', instance.maxRecommendations);
  val['model'] = instance.model.toJson();
  val['queryParameters'] = instance.queryParameters.toJson();
  return val;
}

const _$RecommendedForYouModelEnumMap = {
  RecommendedForYouModel.recommendedForYou: 'recommended-for-you',
};
