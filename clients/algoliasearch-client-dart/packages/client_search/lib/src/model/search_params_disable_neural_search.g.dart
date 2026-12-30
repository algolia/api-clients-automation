// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'search_params_disable_neural_search.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

SearchParamsDisableNeuralSearch _$SearchParamsDisableNeuralSearchFromJson(
        Map<String, dynamic> json) =>
    $checkedCreate(
      'SearchParamsDisableNeuralSearch',
      json,
      ($checkedConvert) {
        final val = SearchParamsDisableNeuralSearch(
          disableNeuralSearch:
              $checkedConvert('disableNeuralSearch', (v) => v as bool?),
        );
        return val;
      },
    );

Map<String, dynamic> _$SearchParamsDisableNeuralSearchToJson(
    SearchParamsDisableNeuralSearch instance) {
  final val = <String, dynamic>{};

  void writeNotNull(String key, dynamic value) {
    if (value != null) {
      val[key] = value;
    }
  }

  writeNotNull('disableNeuralSearch', instance.disableNeuralSearch);
  return val;
}
