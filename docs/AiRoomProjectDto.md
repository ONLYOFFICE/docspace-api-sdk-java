

# AiRoomProjectDto

An AI agent that uses a knowledge base or a skill set as a source.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Integer** | ID of the agent, the `id` that the AI agent calls take, such as `GET api/2.0/files/rooms/{id}/sources`. |  |
|**title** | **String** | Agent title. |  |
|**logo** | [**LogoDto**](LogoDto.md) | The addresses of the agent logo in four sizes, together with the colour and the built-in cover that are  drawn when no logo was uploaded. An agent without a logo answers with four empty addresses rather than with  null. |  [optional] |



