// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'passthrough.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

Passthrough _$PassthroughFromJson(Map<String, dynamic> json) => $checkedCreate(
      'Passthrough',
      json,
      ($checkedConvert) {
        final val = Passthrough(
          source: $checkedConvert('source',
              (v) => PassthroughSource.fromJson(v as Map<String, dynamic>)),
        );
        return val;
      },
    );

Map<String, dynamic> _$PassthroughToJson(Passthrough instance) =>
    <String, dynamic>{
      'source': instance.source.toJson(),
    };
