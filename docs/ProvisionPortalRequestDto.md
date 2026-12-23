

# ProvisionPortalRequestDto

The request parameters for provisioning a portal with an OAuth provider.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**portalName** | **String** | The portal name. |  [optional] |
|**tenantId** | **Integer** | The tenant ID. |  [optional] |
|**affiliateId** | **String** | The affiliate ID. |  [optional] |
|**partnerId** | **String** | The partner ID. |  [optional] |
|**campaign** | **String** | The portal campaign. |  [optional] |
|**firstName** | **String** | The first name of the portal owner. |  [optional] |
|**email** | **String** | The email address of the portal owner. |  [optional] |
|**industry** | **Integer** | The tenant industry. |  [optional] |
|**language** | **String** | The portal language. |  [optional] |
|**lastName** | **String** | The last name of the portal owner. |  [optional] |
|**module** | **String** | The name for the storage module to be configured. |  [optional] |
|**password** | **String** | The password of the portal owner. |  [optional] |
|**passwordHash** | **String** | The password hash. |  [optional] |
|**phone** | **String** | The phone numberr of the portal owner. |  [optional] |
|**recaptchaResponse** | **String** | The user's response to the CAPTCHA challenge. |  [optional] |
|**recaptchaType** | **RecaptchaType** | The type of CAPTCHA validation used. |  [optional] |
|**region** | **String** | The portal region. |  [optional] |
|**awsRegion** | **String** | The portal AWS region. |  [optional] |
|**status** | **TenantStatus** | The tenant status. |  [optional] |
|**skipWelcome** | **Boolean** | Specifies whether to send the welcome email to the user or not. |  [optional] |
|**timeZoneName** | **String** | The portal time zone name. |  [optional] |
|**spam** | **Boolean** | Specifies if the ONLYOFFICE newsletter is allowed or not. |  [optional] |
|**calls** | **Boolean** | Specifies if the calls are available for the current tenant or not. |  [optional] |
|**appKey** | **String** | The application key. |  [optional] |
|**limitedAccessSpace** | **Boolean** | Specifies whether the access to the space management is limited or not. |  [optional] |
|**thirdPartyProfile** | **String** | The serialized third party profile. |  [optional] |
|**provider** | **String** | The type of authentication provider (e.g., internal, Google, Azure). |  [optional] |
|**accessToken** | **String** | The access token used for authentication with external providers. |  [optional] |
|**codeOAuth** | **String** | The authorization code used for obtaining OAuth tokens. |  [optional] |
|**provisionProvider** | [**ProvisionProviderDto**](ProvisionProviderDto.md) | The OAuth provider configuration. |  |



