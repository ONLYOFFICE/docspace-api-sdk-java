

# AiImportResult

The outcome of a prompt bundle import: either every entry was stored, with counts, or none was and the errors are reported per entry.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**success** | **Boolean** | True when the whole bundle was imported. |  |
|**imported** | [**AiImportResultImported**](AiImportResultImported.md) |  |  [optional] |
|**errors** | [**List&lt;AiImportError&gt;**](AiImportError.md) | What was rejected, per entry. Present on failure - and then nothing was imported. |  [optional] |



