// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'composition.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

Composition _$CompositionFromJson(Map<String, dynamic> json) => $checkedCreate(
      'Composition',
      json,
      ($checkedConvert) {
        final val = Composition(
          objectID: $checkedConvert('objectID', (v) => v as String),
          name: $checkedConvert('name', (v) => v as String),
          description: $checkedConvert('description', (v) => v as String?),
          behavior: $checkedConvert('behavior', (v) => v),
          sortingStrategy: $checkedConvert(
              'sortingStrategy',
              (v) => (v as Map<String, dynamic>?)?.map(
                    (k, e) => MapEntry(k, e as String),
                  )),
          metadata: $checkedConvert(
              '_metadata',
              (v) => v == null
                  ? null
                  : CompositionMetadata.fromJson(v as Map<String, dynamic>)),
        );
        return val;
      },
      fieldKeyMap: const {'metadata': '_metadata'},
    );

Map<String, dynamic> _$CompositionToJson(Composition instance) {
  final val = <String, dynamic>{
    'objectID': instance.objectID,
    'name': instance.name,
  };

  void writeNotNull(String key, dynamic value) {
    if (value != null) {
      val[key] = value;
    }
  }

  writeNotNull('description', instance.description);
  writeNotNull('behavior', instance.behavior);
  writeNotNull('sortingStrategy', instance.sortingStrategy);
  writeNotNull('_metadata', instance.metadata?.toJson());
  return val;
}
