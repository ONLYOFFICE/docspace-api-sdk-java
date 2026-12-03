

# AiPromptsImportBundle400Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**success** | **Boolean** | True when the whole bundle was imported. |  |
|**imported** | [**AiImportResultImported**](AiImportResultImported.md) |  |  [optional] |
|**errors** | [**List&lt;AiImportError&gt;**](AiImportError.md) | What was rejected, per entry. Present on failure - and then nothing was imported. |  [optional] |
|**error** | **String** | The error message, ready to be shown to the caller. |  |



