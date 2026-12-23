

# LicenseQuotaResponseDto

The use of the Document Server license.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**userQuota** | **Map&lt;String, OffsetDateTime&gt;** | The users that take a place in the license: the user ID and the date when the place becomes free, in UTC.  Empty if there are none or the Document Server gave no data. |  [optional] |
|**license** | [**DocumentServerLicenseDto**](DocumentServerLicenseDto.md) | The Document Server license. Missing if the Document Server gave no license data. |  [optional] |
|**totalUsers** | **Integer** | The number of entries in `userQuota`. |  [optional] |
|**portalUsers** | **Integer** | The number of `userQuota` entries whose ID is a GUID, as the IDs of portal accounts are. |  [optional] |
|**externalUsers** | **Integer** | The number of `userQuota` entries with any other ID, such as anonymous users of an external link. |  [optional] |
|**licenseTypeByUsers** | **Boolean** | True if the license sets a number of users and no number of connections. False in every other case,  also when there is no license data. |  [optional] |



