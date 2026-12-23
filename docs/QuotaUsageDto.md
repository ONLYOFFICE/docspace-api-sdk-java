

# QuotaUsageDto

The quota of a portal and how much of it is used.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**tenantId** | **Integer** | The ID of the portal. |  [optional] |
|**tenantAlias** | **String** | The short name of the portal. |  [optional] |
|**tenantDomain** | **String** | The domain name of the portal: the custom domain if one is mapped to the portal. |  [optional] |
|**storageSize** | **Long** | The storage limit of the portal, in bytes. 9223372036854775807 if the plan sets no limit. |  [optional] |
|**usedSize** | **Long** | The storage the portal uses, in bytes. |  [optional] |
|**maxRoomAdminsCount** | **Integer** | The largest allowed number of paid users: the owner, DocSpace admins and room admins.  2147483647 if the plan sets no limit. |  [optional] |
|**roomAdminCount** | **Integer** | The number of paid users: the owner, DocSpace admins and room admins. Disabled accounts are not counted. |  [optional] |
|**maxUsers** | **Long** | The largest allowed number of guests. -1 means no limit. |  [optional] |
|**usersCount** | **Long** | The number of guests. Disabled accounts are not counted, and neither are accounts of the user type. |  [optional] |
|**maxRoomsCount** | **Integer** | The largest allowed number of rooms. -1 means no limit. |  [optional] |
|**roomsCount** | **Integer** | The number of rooms, form rooms and private rooms included.  Archived rooms, room templates and the rooms counted in `aiAgentsCount` are left out. |  [optional] |
|**maxAIAgentsCount** | **Integer** | The largest allowed value of `aiAgentsCount`. -1 means no limit. |  [optional] |
|**aiAgentsCount** | **Integer** | The number of AI projects, Knowledge rooms and Instructions rooms.  The agents of the AI Agents section are not counted. |  [optional] |



