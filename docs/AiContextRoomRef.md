

# AiContextRoomRef

One Instructions room a round runs with as context: the account and room ID from `GET api/2.0/ai/context/get-context-folders`, plus the skills of the room the round may use.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**cloud** | **String** | The account the room belongs to; `docspace` for a room of this portal. |  |
|**id** | **String** | The room ID. |  |
|**skills** | [**List&lt;AiRoomSkill&gt;**](AiRoomSkill.md) | The skills of the room the round may use, as `GET api/2.0/ai/context/get-room-skills` lists them. |  [optional] |



