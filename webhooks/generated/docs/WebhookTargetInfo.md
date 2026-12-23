

# WebhookTargetInfo

The entity the subscription is scoped to. Present only when the subscription is scoped to one entity.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | [**WebhookTargetId**](WebhookTargetId.md) |  |  [optional] |
|**type** | **String** | The prefix of the trigger the delivery is for: user, group, file, folder, room, form, agent, skillSet or knowledgeBase today. Deliberately not an enum: every new trigger family adds a value, and a receiver built against an older contract must keep parsing it. |  [optional] |



