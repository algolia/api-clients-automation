// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'feed_passthrough.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

FeedPassthrough _$FeedPassthroughFromJson(Map<String, dynamic> json) =>
    $checkedCreate(
      'FeedPassthrough',
      json,
      ($checkedConvert) {
        final val = FeedPassthrough(
          passthrough: $checkedConvert('passthrough',
              (v) => Passthrough.fromJson(v as Map<String, dynamic>)),
        );
        return val;
      },
    );

Map<String, dynamic> _$FeedPassthroughToJson(FeedPassthrough instance) =>
    <String, dynamic>{
      'passthrough': instance.passthrough.toJson(),
    };
