// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'composition_passthrough_behavior.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

CompositionPassthroughBehavior _$CompositionPassthroughBehaviorFromJson(
        Map<String, dynamic> json) =>
    $checkedCreate(
      'CompositionPassthroughBehavior',
      json,
      ($checkedConvert) {
        final val = CompositionPassthroughBehavior(
          passthrough: $checkedConvert('passthrough',
              (v) => Passthrough.fromJson(v as Map<String, dynamic>)),
        );
        return val;
      },
    );

Map<String, dynamic> _$CompositionPassthroughBehaviorToJson(
        CompositionPassthroughBehavior instance) =>
    <String, dynamic>{
      'passthrough': instance.passthrough.toJson(),
    };
