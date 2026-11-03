

# AiWebSearchMutationResult

The outcome of storing a web-search configuration: the stored configuration, or an error naming the field that was refused.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**success** | **Boolean** | True when the configuration was persisted. |  |
|**config** | [**AiWebSearchConfig**](AiWebSearchConfig.md) | The persisted web-search configuration. Present on success. |  [optional] |
|**error** | [**AiErrorData**](AiErrorData.md) | Why the configuration was rejected. Present on failure. |  [optional] |



