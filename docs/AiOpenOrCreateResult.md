

# AiOpenOrCreateResult

The thread that was opened or created, with its stored messages.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**threadId** | **String** | The thread that was opened, or the one just created. |  |
|**title** | **String** | The title generated for a thread this call created; an empty string when it opened an existing thread. |  |
|**priorMessages** | [**List&lt;AiThreadMessageLike&gt;**](AiThreadMessageLike.md) | The messages already in the thread - empty for a thread that was just created. |  |



