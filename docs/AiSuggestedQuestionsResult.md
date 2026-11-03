

# AiSuggestedQuestionsResult

The starter questions of an attached form, and whether they are ready.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) | `ready` - the questions are there; `pending` - they are being generated and arrive over the socket, ask again later; `unavailable` - the attachment is not a form that can have any. |  |
|**questions** | [**List&lt;AiSuggestedQuestion&gt;**](AiSuggestedQuestion.md) | The questions; empty unless `status` is `ready`. |  |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| READY | &quot;ready&quot; |
| PENDING | &quot;pending&quot; |
| UNAVAILABLE | &quot;unavailable&quot; |



