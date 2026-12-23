

# DocumentServerLicenseDto

The license of the Document Server.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**originalLicense** | **String** | The text of the license file. Missing if only the license fields are known. |  [optional] |
|**branding** | **Boolean** | Whether the license allows branding. |  [optional] |
|**customization** | **Boolean** | Whether the license allows customization. |  [optional] |
|**timeLimited** | **Boolean** | The `timelimited` flag of the license. It can be false for a license that has an end date, such as a trial. |  [optional] |
|**startDate** | **OffsetDateTime** | The date when the license starts, in UTC. |  [optional] |
|**endDate** | **OffsetDateTime** | The date when the license ends, in UTC. |  [optional] |
|**trial** | **Boolean** | Whether the license is a trial. |  [optional] |
|**customerId** | **String** | The ID of the customer that owns the license. |  [optional] |
|**resourceKey** | **String** | The key that identifies the license. |  [optional] |
|**usersCount** | **Integer** | The number of users the license allows. 0 if the license does not count users. |  [optional] |
|**usersExpire** | **Integer** | The number of days after which a user frees the place in the license. |  [optional] |
|**connections** | **Integer** | The number of simultaneous connections the license allows. 0 if the license does not count them. |  [optional] |
|**signature** | **String** | The signature of the license. |  [optional] |
|**docspaceDev** | **Boolean** | The `docspace_dev` flag of the license. False if the license has no such flag, which can be the case for  a Docs Developer license too. |  [optional] |
|**advancedApi** | **Boolean** | Whether the license allows the Automation API. |  [optional] |



