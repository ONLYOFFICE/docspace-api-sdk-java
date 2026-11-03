

# AiSendStreamBody

Shared body of the two streaming send endpoints (`sendWithStream` and its OpenAI-framed twin) — the `Chat` action is implied, so there is no `actionType`.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**threadId** | **String** | Target thread; a new one is created (with an auto title) when omitted. |  [optional] |
|**userMessage** | [**AiThreadMessageLike**](AiThreadMessageLike.md) | The user turn to send. |  |
|**actionArgs** | [**AiActionArgs**](AiActionArgs.md) | Per-request options of the round: extra tools, reasoning, a prompt override and the connected context. |  [optional] |
|**entityId** | **String** | Optional entity (room) scope for profile resolution. |  [optional] |
|**contextEntityId** | **String** | The folder or room the user is in. Tools run against it and the model is told it is the user's location; falls back to `entityId` when omitted. |  [optional] |
|**profileId** | **String** | Session-level profile override for this request only. |  [optional] |



