

# CreateMetadataTemplateRequestDto

The request parameters for creating a metadata template.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | The template name. |  |
|**visible** | **Boolean** | Specifies if the template is visible in the UI pickers. |  [optional] |
|**fields** | [**List&lt;MetadataFieldRequest&gt;**](MetadataFieldRequest.md) | The template metadata fields. At least one field is required: a template without fields is not created. |  [optional] |



