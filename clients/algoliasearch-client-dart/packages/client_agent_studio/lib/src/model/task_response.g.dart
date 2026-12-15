// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'task_response.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

TaskResponse _$TaskResponseFromJson(Map<String, dynamic> json) =>
    $checkedCreate(
      'TaskResponse',
      json,
      ($checkedConvert) {
        final val = TaskResponse(
          output: $checkedConvert(
              'output',
              (v) => (v as Map<String, dynamic>).map(
                    (k, e) => MapEntry(k, e as Object),
                  )),
          probabilities: $checkedConvert(
              'probabilities',
              (v) => (v as Map<String, dynamic>?)?.map(
                    (k, e) => MapEntry(k, e as Object),
                  )),
        );
        return val;
      },
    );

Map<String, dynamic> _$TaskResponseToJson(TaskResponse instance) {
  final val = <String, dynamic>{
    'output': instance.output,
  };

  void writeNotNull(String key, dynamic value) {
    if (value != null) {
      val[key] = value;
    }
  }

  writeNotNull('probabilities', instance.probabilities);
  return val;
}
