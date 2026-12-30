// GENERATED CODE - DO NOT MODIFY BY HAND

part of 'prompt_shortcut_response.dart';

// **************************************************************************
// JsonSerializableGenerator
// **************************************************************************

PromptShortcutResponse _$PromptShortcutResponseFromJson(
        Map<String, dynamic> json) =>
    $checkedCreate(
      'PromptShortcutResponse',
      json,
      ($checkedConvert) {
        final val = PromptShortcutResponse(
          id: $checkedConvert('id', (v) => v as String),
          promptText: $checkedConvert('promptText', (v) => v as String),
          filledPrompt: $checkedConvert('filledPrompt', (v) => v as String),
        );
        return val;
      },
    );

Map<String, dynamic> _$PromptShortcutResponseToJson(
        PromptShortcutResponse instance) =>
    <String, dynamic>{
      'id': instance.id,
      'promptText': instance.promptText,
      'filledPrompt': instance.filledPrompt,
    };
