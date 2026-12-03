

# AiTemplatesList200ResponseSkillSetsInner

A skill set or a knowledge base of the catalog.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The template's id: its path in the catalog. |  |
|**kind** | [**KindEnum**](#KindEnum) |  |  |
|**name** | **String** |  |  |
|**description** | **String** |  |  |
|**category** | **String** | The category the template is listed under. |  |
|**color** | **String** | The colour the room is drawn in, six hexadecimal digits without `#`, as `POST api/2.0/files/rooms` takes it. |  [optional] |
|**cover** | **String** | The id of the built-in room cover drawn on the room, one of `GET api/2.0/files/rooms/covers`. |  [optional] |
|**files** | **List&lt;String&gt;** | The names of the files the template holds, in the order they are uploaded. |  |



## Enum: KindEnum

| Name | Value |
|---- | -----|
| SKILL_SET | &quot;skillSet&quot; |
| KNOWLEDGE_BASE | &quot;knowledgeBase&quot; |



