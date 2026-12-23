

# AiChatEvent

One event of a chat stream, told apart by `type`: `message-start`, `message-delta` and `message-end` frame the assistant reply, `message-incomplete` reports a provider error or an unfinished answer, `thread-title` carries a generated title, and `tool-call-pending` pauses the round until the call is approved (`POST api/2.0/ai/ai/approve-tool-call`) or denied (`POST api/2.0/ai/ai/deny-tool-call`).

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) | Emitted once per `sendWithStream` call, immediately after the user message has been persisted by storage and before the assistant stream starts. Carries the storage-assigned `id` and `createdAt`. The UI uses it to render the user bubble — no client-side optimistic placeholder is needed, which keeps the runtime tree free of phantom nodes from index-fallback ids. |  |
|**message** | [**AiThreadMessageLike**](AiThreadMessageLike.md) | The message the event is about, in the state it has reached. |  [optional] |
|**messageId** | **String** | The storage identifier of that message. |  [optional] |
|**clientMessageId** | **String** | Client `id` of a queued message (see `QueuedMessages`) that was stored: the consumer takes it out of its queue and shows it in the thread. Absent for the round's own `userMessage`. |  [optional] |
|**idx** | **BigDecimal** | The zero-based position of the pending tool call within the message. |  [optional] |
|**threadId** | **String** | The thread the event belongs to. |  [optional] |
|**autoAllow** | **Boolean** | The tool runs without asking the user, as the user's tool permission mode decides: under `ask` never - the always-allow list, `requireApproval` and the annotations are all ignored; under `auto` a tool on the always-allow list, one with `requireApproval: false`, or one annotated `readOnlyHint: true` or `destructiveHint: false`; under `allow` every tool. |  [optional] |
|**serverExecuted** | **Boolean** | The tool is run by the service itself: the client must not run it, only ask for approval (unless `autoAllow`) and approve or deny the call - an approval needs no `result`. |  [optional] |
|**hostCall** | **Boolean** | Set for the call a round was opened with through `SendStreamInput.seedCall`: no tool list names it, so the consumer runs the host's own function for it, without an approval dialog or tool middleware. |  [optional] |
|**title** | **String** | The generated thread title. |  [optional] |
|**profileId** | **String** | The profile that generated the title, when one was used. |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| USER_MESSAGE_STORED | &quot;user-message-stored&quot; |
| MESSAGE_START | &quot;message-start&quot; |
| MESSAGE_DELTA | &quot;message-delta&quot; |
| MESSAGE_END | &quot;message-end&quot; |
| MESSAGE_INCOMPLETE | &quot;message-incomplete&quot; |
| TOOL_CALL_PENDING | &quot;tool-call-pending&quot; |
| THREAD_TITLE | &quot;thread-title&quot; |
| CONTEXT_COMPACTED | &quot;context-compacted&quot; |



