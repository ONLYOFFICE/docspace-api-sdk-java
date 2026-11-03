

# AiToolsBulkResult

The outcome of replacing the custom MCP servers: either every entry was stored, or none was and the errors are reported per server.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**success** | **Boolean** | True when every custom MCP server was persisted. |  |
|**errors** | [**List&lt;AiToolsBulkResultErrorsInner&gt;**](AiToolsBulkResultErrorsInner.md) | What was rejected, per server. Present on failure - and then no server was persisted. |  [optional] |



