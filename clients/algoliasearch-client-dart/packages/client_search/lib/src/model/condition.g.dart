// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'condition.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

Condition _$ConditionFromJson(Map<String, dynamic> json) => $checkedCreate(
      'Condition',
      json,
      ($checkedConvert) {
        final val = Condition(
          pattern: $checkedConvert('pattern', (v) => v as String?),
          anchoring: $checkedConvert(
              'anchoring', (v) => $enumDecodeNullable(_$AnchoringEnumMap, v)),
          alternatives: $checkedConvert('alternatives', (v) => v as bool?),
          context: $checkedConvert('context', (v) => v as String?),
          filters: $checkedConvert('filters', (v) => v as String?),
          excludeContexts: $checkedConvert('excludeContexts',
              (v) => (v as List<dynamic>?)?.map((e) => e as String).toList()),
        );
        return val;
      },
    );

Map<String, dynamic> _$ConditionToJson(Condition instance) {
  final val = <String, dynamic>{};

  void writeNotNull(String key, dynamic value) {
    if (value != null) {
      val[key] = value;
    }
  }

  writeNotNull('pattern', instance.pattern);
  writeNotNull('anchoring', instance.anchoring?.toJson());
  writeNotNull('alternatives', instance.alternatives);
  writeNotNull('context', instance.context);
  writeNotNull('filters', instance.filters);
  writeNotNull('excludeContexts', instance.excludeContexts);
  return val;
}

const _$AnchoringEnumMap = {
  Anchoring.is_: 'is',
  Anchoring.startsWith: 'startsWith',
  Anchoring.endsWith: 'endsWith',
  Anchoring.contains: 'contains',
};
