// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'passthrough_external_provider_source.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

PassthroughExternalProviderSource _$PassthroughExternalProviderSourceFromJson(
        Map<String, dynamic> json) =>
    $checkedCreate(
      'PassthroughExternalProviderSource',
      json,
      ($checkedConvert) {
        final val = PassthroughExternalProviderSource(
          externalProvider: $checkedConvert(
              'externalProvider',
              (v) => PassthroughExternalProvider.fromJson(
                  v as Map<String, dynamic>)),
        );
        return val;
      },
    );

Map<String, dynamic> _$PassthroughExternalProviderSourceToJson(
        PassthroughExternalProviderSource instance) =>
    <String, dynamic>{
      'externalProvider': instance.externalProvider.toJson(),
    };
