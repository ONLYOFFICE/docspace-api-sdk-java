

# RoomMissingFileKeysDto

One user who cannot open some encrypted files of a private room yet.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**userId** | **UUID** | The user the keys are missing for. |  |
|**fileIds** | **List&lt;Integer&gt;** | The encrypted files that hold no key for this user, anywhere in the room. Never empty: a user who has every key  is not listed at all. |  |
|**isLink** | **Boolean** | True when `userId` is the id of an external link, not of a user. Its `fileIds` are then the encrypted files the  link opens that hold no wrap for it. The field is absent for a user. |  [optional] |



