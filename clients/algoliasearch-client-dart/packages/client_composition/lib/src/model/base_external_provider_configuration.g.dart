// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'base_external_provider_configuration.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

BaseExternalProviderConfiguration _$BaseExternalProviderConfigurationFromJson(
        Map<String, dynamic> json) =>
    $checkedCreate(
      'BaseExternalProviderConfiguration',
      json,
      ($checkedConvert) {
        final val = BaseExternalProviderConfiguration(
          configurationID:
              $checkedConvert('configurationID', (v) => v as String),
          configurationParams: $checkedConvert(
              'configurationParams',
              (v) => (v as Map<String, dynamic>?)?.map(
                    (k, e) => MapEntry(k, e as Object),
                  )),
        );
        return val;
      },
    );

Map<String, dynamic> _$BaseExternalProviderConfigurationToJson(
    BaseExternalProviderConfiguration instance) {
  final val = <String, dynamic>{
    'configurationID': instance.configurationID,
  };

  void writeNotNull(String key, dynamic value) {
    if (value != null) {
      val[key] = value;
    }
  }

  writeNotNull('configurationParams', instance.configurationParams);
  return val;
}
