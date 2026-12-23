

# KnowledgeBaseCreatingStatusDto

The progress of the job that makes a knowledge base from a room.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The ID of the job. Pass it as `id` to `GET api/2.0/files/rooms/knowledgebase/status` to read this job only. |  |
|**sourceRoomId** | **Integer** | The ID of the room the job takes the files from. |  |
|**roomId** | **Integer** | The ID of the knowledge base the job creates, or -1 when there is no such room. |  |
|**progress** | **Double** | How far the job has got, in percent. It grows with every file handled and reaches 100 only after a  successful job. |  |
|**error** | **String** | Why the job failed or stopped, as a text you can show to the user. Null while the job runs and after a  successful one. |  [optional] |
|**isCompleted** | **Boolean** | Whether the job has ended. True after a success and after a failure alike, so `error` tells the two apart. |  |
|**copiedCount** | **Integer** | The number of files copied into the knowledge base so far. |  |
|**skippedCount** | **Integer** | The number of files of the room left out so far: those a knowledge base does not accept, those the caller  may not copy, and those whose copy failed. |  |



