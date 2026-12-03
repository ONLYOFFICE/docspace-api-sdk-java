

# AiTemplatesList200ResponseAgentsInner

An agent of the catalog.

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
|**instructions** | **String** | The agent's instructions to the chat. |  |
|**skills** | **List&lt;String&gt;** | The ids of the skill set templates the agent is linked to. |  |
|**knowledges** | **List&lt;String&gt;** | The ids of the knowledge base templates the agent is linked to. |  |



## Enum: KindEnum

| Name | Value |
|---- | -----|
| AGENT | &quot;agent&quot; |



