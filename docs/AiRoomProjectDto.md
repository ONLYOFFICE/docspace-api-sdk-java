

# AiRoomProjectDto

An AI project that uses a Knowledge or an Instructions room as a source.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Integer** | ID of the project, the `id` that the AI project calls take, such as `GET api/2.0/files/rooms/{id}/sources`. |  |
|**title** | **String** | Project title. |  |
|**logo** | [**LogoDto**](LogoDto.md) | The addresses of the project logo in four sizes, together with the colour and the built-in cover that are  drawn when no logo was uploaded. A project without a logo answers with four empty addresses rather than with  null. |  [optional] |



