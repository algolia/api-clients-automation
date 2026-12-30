// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'base_external_provider_ordering.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

BaseExternalProviderOrdering _$BaseExternalProviderOrderingFromJson(
        Map<String, dynamic> json) =>
    $checkedCreate(
      'BaseExternalProviderOrdering',
      json,
      ($checkedConvert) {
        final val = BaseExternalProviderOrdering(
          ordering: $checkedConvert('ordering',
              (v) => $enumDecodeNullable(_$ExternalProviderOrderingEnumMap, v)),
        );
        return val;
      },
    );

Map<String, dynamic> _$BaseExternalProviderOrderingToJson(
    BaseExternalProviderOrdering instance) {
  final val = <String, dynamic>{};

  void writeNotNull(String key, dynamic value) {
    if (value != null) {
      val[key] = value;
    }
  }

  writeNotNull('ordering', instance.ordering?.toJson());
  return val;
}

const _$ExternalProviderOrderingEnumMap = {
  ExternalProviderOrdering.algoliaDefined: 'algoliaDefined',
  ExternalProviderOrdering.providerDefined: 'providerDefined',
};
