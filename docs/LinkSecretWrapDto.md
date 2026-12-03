

# LinkSecretWrapDto

The secret of an external link of an item in a private room, wrapped for the user who reads the link.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**publicKeyId** | **UUID** | The id of the reader's public key the secret was wrapped for. When it is not the reader's current key, the wrap  opens only with the earlier private key. |  [optional] |
|**wrap** | **String** | The wrapped secret, which the reader's private key opens; the secret completes the address of the link after `#`. |  [optional] |



