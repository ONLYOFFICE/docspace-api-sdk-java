

# AiExportTextToDocxRequest


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**title** | **String** | Document title (also the file name). |  |
|**content** | **String** | Markdown content to convert. |  |
|**folderId** | [**AiExportTextToDocxRequestFolderId**](AiExportTextToDocxRequestFolderId.md) |  |  |
|**format** | [**FormatEnum**](#FormatEnum) | Output format: `Docx` (the default when omitted), `Pdf`, or `Md`, which stores the markdown verbatim instead of converting it. |  [optional] |



## Enum: FormatEnum

| Name | Value |
|---- | -----|
| DOCX | &quot;Docx&quot; |
| PDF | &quot;Pdf&quot; |
| MD | &quot;Md&quot; |



