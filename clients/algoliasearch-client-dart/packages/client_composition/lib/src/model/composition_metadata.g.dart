// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'composition_metadata.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

CompositionMetadata _$CompositionMetadataFromJson(Map<String, dynamic> json) =>
    $checkedCreate(
      'CompositionMetadata',
      json,
      ($checkedConvert) {
        final val = CompositionMetadata(
          nbInnerQueries:
              $checkedConvert('nbInnerQueries', (v) => (v as num?)?.toInt()),
        );
        return val;
      },
    );

Map<String, dynamic> _$CompositionMetadataToJson(CompositionMetadata instance) {
  final val = <String, dynamic>{};

  void writeNotNull(String key, dynamic value) {
    if (value != null) {
      val[key] = value;
    }
  }

  writeNotNull('nbInnerQueries', instance.nbInnerQueries);
  return val;
}
