// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'base_external_provider_index.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

BaseExternalProviderIndex _$BaseExternalProviderIndexFromJson(
        Map<String, dynamic> json) =>
    $checkedCreate(
      'BaseExternalProviderIndex',
      json,
      ($checkedConvert) {
        final val = BaseExternalProviderIndex(
          index: $checkedConvert('index', (v) => v as String),
        );
        return val;
      },
    );

Map<String, dynamic> _$BaseExternalProviderIndexToJson(
        BaseExternalProviderIndex instance) =>
    <String, dynamic>{
      'index': instance.index,
    };
