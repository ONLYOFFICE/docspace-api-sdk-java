

# AiTemplatesInstall400Response


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**error** | **String** | The error message, ready to be shown to the caller. |  |
|**skillSets** | [**List&lt;AiTemplatesInstall400ResponseAnyOfSkillSetsInner&gt;**](AiTemplatesInstall400ResponseAnyOfSkillSetsInner.md) | The Instructions rooms made before the failure, for skill sets. |  |
|**knowledgeBases** | [**List&lt;AiTemplatesInstall400ResponseAnyOfSkillSetsInner&gt;**](AiTemplatesInstall400ResponseAnyOfSkillSetsInner.md) | The Knowledge rooms made before the failure, for knowledge bases. |  |
|**agent** | [**AiTemplatesInstall400ResponseAnyOfAgent**](AiTemplatesInstall400ResponseAnyOfAgent.md) |  |  [optional] |
|**unconfirmed** | [**AiTemplatesInstall400ResponseAnyOfUnconfirmed**](AiTemplatesInstall400ResponseAnyOfUnconfirmed.md) |  |  [optional] |
|**warning** | [**WarningEnum**](#WarningEnum) | `installIncomplete`: the rooms listed exist and were not undone, and the `unconfirmed` room may exist. |  |



## Enum: WarningEnum

| Name | Value |
|---- | -----|
| INSTALL_INCOMPLETE | &quot;installIncomplete&quot; |



