// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'passthrough_result.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

PassthroughResult _$PassthroughResultFromJson(Map<String, dynamic> json) =>
    $checkedCreate(
      'PassthroughResult',
      json,
      ($checkedConvert) {
        final val = PassthroughResult(
          feedID: $checkedConvert('feedID', (v) => v as String?),
          payload: $checkedConvert('payload', (v) => v),
        );
        return val;
      },
    );

Map<String, dynamic> _$PassthroughResultToJson(PassthroughResult instance) {
  final val = <String, dynamic>{};

  void writeNotNull(String key, dynamic value) {
    if (value != null) {
      val[key] = value;
    }
  }

  writeNotNull('feedID', instance.feedID);
  writeNotNull('payload', instance.payload);
  return val;
}
