// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'passthrough_external_provider.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

PassthroughExternalProvider _$PassthroughExternalProviderFromJson(
        Map<String, dynamic> json) =>
    $checkedCreate(
      'PassthroughExternalProvider',
      json,
      ($checkedConvert) {
        final val = PassthroughExternalProvider(
          configurationID:
              $checkedConvert('configurationID', (v) => v as String),
          configurationParams: $checkedConvert(
              'configurationParams',
              (v) => (v as Map<String, dynamic>?)?.map(
                    (k, e) => MapEntry(k, e as Object),
                  )),
          params: $checkedConvert(
              'params',
              (v) => v == null
                  ? null
                  : MainInjectionQueryParameters.fromJson(
                      v as Map<String, dynamic>)),
        );
        return val;
      },
    );

Map<String, dynamic> _$PassthroughExternalProviderToJson(
    PassthroughExternalProvider instance) {
  final val = <String, dynamic>{
    'configurationID': instance.configurationID,
  };

  void writeNotNull(String key, dynamic value) {
    if (value != null) {
      val[key] = value;
    }
  }

  writeNotNull('configurationParams', instance.configurationParams);
  writeNotNull('params', instance.params?.toJson());
  return val;
}
