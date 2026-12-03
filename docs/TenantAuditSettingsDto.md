

# TenantAuditSettingsDto

The lifetimes of the portal's two security logs: how long login events are kept, and how far back the recent audit  events and the audit trail report reach.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**loginHistoryLifeTime** | **Integer** | How many days login events are kept, from 1 to 180; 180 when the portal never changed it. |  [optional] |
|**auditTrailLifeTime** | **Integer** | How many days back the recent audit events and the audit trail report reach, from 1 to 180; 180 when the portal  never changed it. |  [optional] |
|**lastModified** | **OffsetDateTime** | When the pair was last stored; when it never was, the moment it was read instead. |  [optional] |



