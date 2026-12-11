// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'recommended_for_you_query_parameters.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

RecommendedForYouQueryParameters _$RecommendedForYouQueryParametersFromJson(
        Map<String, dynamic> json) =>
    $checkedCreate(
      'RecommendedForYouQueryParameters',
      json,
      ($checkedConvert) {
        final val = RecommendedForYouQueryParameters(
          userToken: $checkedConvert('userToken', (v) => v as String),
          filters: $checkedConvert('filters', (v) => v as String?),
          facetFilters: $checkedConvert('facetFilters', (v) => v),
          numericFilters: $checkedConvert('numericFilters', (v) => v),
          tagFilters: $checkedConvert('tagFilters', (v) => v),
          attributesToRetrieve: $checkedConvert('attributesToRetrieve',
              (v) => (v as List<dynamic>?)?.map((e) => e as String).toList()),
          analytics: $checkedConvert('analytics', (v) => v as bool?),
          clickAnalytics: $checkedConvert('clickAnalytics', (v) => v as bool?),
          analyticsTags: $checkedConvert('analyticsTags',
              (v) => (v as List<dynamic>?)?.map((e) => e as String).toList()),
          enableRules: $checkedConvert('enableRules', (v) => v as bool?),
          ruleContexts: $checkedConvert('ruleContexts',
              (v) => (v as List<dynamic>?)?.map((e) => e as String).toList()),
          getRankingInfo: $checkedConvert('getRankingInfo', (v) => v as bool?),
        );
        return val;
      },
    );

Map<String, dynamic> _$RecommendedForYouQueryParametersToJson(
    RecommendedForYouQueryParameters instance) {
  final val = <String, dynamic>{
    'userToken': instance.userToken,
  };

  void writeNotNull(String key, dynamic value) {
    if (value != null) {
      val[key] = value;
    }
  }

  writeNotNull('filters', instance.filters);
  writeNotNull('facetFilters', instance.facetFilters);
  writeNotNull('numericFilters', instance.numericFilters);
  writeNotNull('tagFilters', instance.tagFilters);
  writeNotNull('attributesToRetrieve', instance.attributesToRetrieve);
  writeNotNull('analytics', instance.analytics);
  writeNotNull('clickAnalytics', instance.clickAnalytics);
  writeNotNull('analyticsTags', instance.analyticsTags);
  writeNotNull('enableRules', instance.enableRules);
  writeNotNull('ruleContexts', instance.ruleContexts);
  writeNotNull('getRankingInfo', instance.getRankingInfo);
  return val;
}
