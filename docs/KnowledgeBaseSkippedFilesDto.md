

# KnowledgeBaseSkippedFilesDto

The files of a room that a knowledge base would leave out, by the reason.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**unsupportedFormat** | **Integer** | The number of files in a format that a knowledge base does not index. |  |
|**tooLarge** | **Integer** | The number of files in an indexed format that are over the size limit of a knowledge base. |  |
|**noAccess** | **Integer** | The number of files the calling account may read in a room whose files it may not copy or download. They are  counted here whatever their format and size. A file the account may not read is not counted anywhere. |  |



