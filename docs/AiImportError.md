

# AiImportError

One refused entry of a prompt bundle import.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**kind** | [**KindEnum**](#KindEnum) | `folder` or `prompt`, plus the offending name or id. |  |
|**ref** | **String** | The offending entry - its name or its id. |  |
|**error** | [**AiErrorData**](AiErrorData.md) | Why the entry was rejected. |  |



## Enum: KindEnum

| Name | Value |
|---- | -----|
| FOLDER | &quot;folder&quot; |
| PROMPT | &quot;prompt&quot; |



