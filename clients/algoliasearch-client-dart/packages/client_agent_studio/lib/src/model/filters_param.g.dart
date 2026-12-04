// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'filters_param.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

FiltersParam _$FiltersParamFromJson(Map<String, dynamic> json) =>
    $checkedCreate(
      'FiltersParam',
      json,
      ($checkedConvert) {
        final val = FiltersParam(
          merge: $checkedConvert('merge', (v) => v as bool?),
        );
        return val;
      },
    );

Map<String, dynamic> _$FiltersParamToJson(FiltersParam instance) {
  final val = <String, dynamic>{};

  void writeNotNull(String key, dynamic value) {
    if (value != null) {
      val[key] = value;
    }
  }

  writeNotNull('merge', instance.merge);
  return val;
}
