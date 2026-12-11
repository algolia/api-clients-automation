// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'passthrough_source.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

PassthroughSource _$PassthroughSourceFromJson(Map<String, dynamic> json) =>
    $checkedCreate(
      'PassthroughSource',
      json,
      ($checkedConvert) {
        final val = PassthroughSource(
          externalProvider: $checkedConvert(
              'externalProvider',
              (v) => PassthroughExternalProvider.fromJson(
                  v as Map<String, dynamic>)),
        );
        return val;
      },
    );

Map<String, dynamic> _$PassthroughSourceToJson(PassthroughSource instance) =>
    <String, dynamic>{
      'externalProvider': instance.externalProvider.toJson(),
    };
