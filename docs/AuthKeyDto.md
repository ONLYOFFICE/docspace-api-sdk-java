

# AuthKeyDto

One key of an authorization provider or a storage, with how the settings form shows it.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | The authorization key name. |  |
|**value** | **String** | The authorization key value. |  |
|**title** | **String** | The authorization key title. |  [optional] |
|**type** | **String** | The field type: text, password, select, toggle. |  [optional] |
|**options** | **List&lt;String&gt;** | The list of options for select type fields. |  [optional] |
|**dependsOn** | **String** | The name of another key of the same form this field depends on for visibility; null when the field is always shown. |  [optional] |
|**dependsOnValue** | **String** | The first of `dependsOnValues`, kept for clients that read a single value; null when the field is always shown. |  [optional] |
|**dependsOnValues** | **List&lt;String&gt;** | Every value of the `dependsOn` key that makes this field visible; null when the field is always shown. Read this  list rather than `dependsOnValue`, which holds only its first value. |  [optional] |



