/*
 * (c) Copyright Ascensio System SIA 2026
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


package org.openapitools.client.model;

import java.util.Objects;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openapitools.client.model.AiActionArgsPrompt;
import org.openapitools.client.model.AiContextRoomRef;
import org.openapitools.client.model.AiFolderContextRef;
import org.openapitools.client.model.AiKnowledgeRoomRef;
import org.openapitools.client.model.AiMCPItem;
import org.openapitools.client.model.AiReasoningLevel;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * Per-request options of an AI round: extra tools, the depth of reasoning, a system prompt override and the rooms and folder connected as context.
 */
@JsonPropertyOrder({
  AiActionArgs.JSON_PROPERTY_TOOLS,
  AiActionArgs.JSON_PROPERTY_IS_REASONING,
  AiActionArgs.JSON_PROPERTY_REASONING_LEVEL,
  AiActionArgs.JSON_PROPERTY_PROMPT,
  AiActionArgs.JSON_PROPERTY_TOOL_INSTRUCTIONS,
  AiActionArgs.JSON_PROPERTY_CONTEXT_ROOMS,
  AiActionArgs.JSON_PROPERTY_KNOWLEDGE_ROOMS,
  AiActionArgs.JSON_PROPERTY_KNOWLEDGE_ROOM,
  AiActionArgs.JSON_PROPERTY_FOLDER_CONTEXTS,
  AiActionArgs.JSON_PROPERTY_FOLDER_CONTEXT,
  AiActionArgs.JSON_PROPERTY_ENTITY_ID
})

public class AiActionArgs {
  public static final String JSON_PROPERTY_TOOLS = "tools";
  @javax.annotation.Nullable  private List<AiMCPItem> tools = new ArrayList<>();

  public static final String JSON_PROPERTY_IS_REASONING = "isReasoning";
  @javax.annotation.Nullable  private Boolean isReasoning;

  public static final String JSON_PROPERTY_REASONING_LEVEL = "reasoningLevel";
  @javax.annotation.Nullable  private AiReasoningLevel reasoningLevel;

  public static final String JSON_PROPERTY_PROMPT = "prompt";
  @javax.annotation.Nullable  private AiActionArgsPrompt prompt;

  public static final String JSON_PROPERTY_TOOL_INSTRUCTIONS = "toolInstructions";
  @javax.annotation.Nullable  private Map<String, String> toolInstructions = new HashMap<>();

  public static final String JSON_PROPERTY_CONTEXT_ROOMS = "contextRooms";
  @javax.annotation.Nullable  private List<AiContextRoomRef> contextRooms = new ArrayList<>();

  public static final String JSON_PROPERTY_KNOWLEDGE_ROOMS = "knowledgeRooms";
  @javax.annotation.Nullable  private List<AiKnowledgeRoomRef> knowledgeRooms = new ArrayList<>();

  public static final String JSON_PROPERTY_KNOWLEDGE_ROOM = "knowledgeRoom";
  @javax.annotation.Nullable  private AiKnowledgeRoomRef knowledgeRoom;

  public static final String JSON_PROPERTY_FOLDER_CONTEXTS = "folderContexts";
  @javax.annotation.Nullable  private List<AiFolderContextRef> folderContexts = new ArrayList<>();

  public static final String JSON_PROPERTY_FOLDER_CONTEXT = "folderContext";
  @javax.annotation.Nullable  private AiFolderContextRef folderContext;

  public static final String JSON_PROPERTY_ENTITY_ID = "entityId";
  @javax.annotation.Nullable  private String entityId;

  public AiActionArgs() {
  }


  public AiActionArgs tools(@javax.annotation.Nullable List<AiMCPItem> tools) {
    
    this.tools = tools;
    return this;
  }

  public AiActionArgs addToolsItem(AiMCPItem toolsItem) {
    if (this.tools == null) {
      this.tools = new ArrayList<>();
    }
    this.tools.add(toolsItem);
    return this;
  }

  /**
   * Extra tools offered to the model for this request.
   * @return tools
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TOOLS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public List<AiMCPItem> getTools() {
    return tools;
  }


  @JsonProperty(value = JSON_PROPERTY_TOOLS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTools(@javax.annotation.Nullable List<AiMCPItem> tools) {
    this.tools = tools;
  }

  public AiActionArgs isReasoning(@javax.annotation.Nullable Boolean isReasoning) {
    
    this.isReasoning = isReasoning;
    return this;
  }

  /**
   * Legacy extended-thinking switch; stands for `medium`. `reasoningLevel` wins when both are set.
   * @return isReasoning
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_IS_REASONING, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getIsReasoning() {
    return isReasoning;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_REASONING, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIsReasoning(@javax.annotation.Nullable Boolean isReasoning) {
    this.isReasoning = isReasoning;
  }

  public AiActionArgs reasoningLevel(@javax.annotation.Nullable AiReasoningLevel reasoningLevel) {
    
    this.reasoningLevel = reasoningLevel;
    return this;
  }

  /**
   * Depth of extended thinking for the round; providers clamp it to what the model accepts.
   * @return reasoningLevel
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_REASONING_LEVEL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public AiReasoningLevel getReasoningLevel() {
    return reasoningLevel;
  }


  @JsonProperty(value = JSON_PROPERTY_REASONING_LEVEL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setReasoningLevel(@javax.annotation.Nullable AiReasoningLevel reasoningLevel) {
    this.reasoningLevel = reasoningLevel;
  }

  public AiActionArgs prompt(@javax.annotation.Nullable AiActionArgsPrompt prompt) {
    
    this.prompt = prompt;
    return this;
  }

  /**
   * Get prompt
   * @return prompt
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PROMPT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public AiActionArgsPrompt getPrompt() {
    return prompt;
  }


  @JsonProperty(value = JSON_PROPERTY_PROMPT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrompt(@javax.annotation.Nullable AiActionArgsPrompt prompt) {
    this.prompt = prompt;
  }

  public AiActionArgs toolInstructions(@javax.annotation.Nullable Map<String, String> toolInstructions) {
    
    this.toolInstructions = toolInstructions;
    return this;
  }

  public AiActionArgs putToolInstructionsItem(String key, String toolInstructionsItem) {
    if (this.toolInstructions == null) {
      this.toolInstructions = new HashMap<>();
    }
    this.toolInstructions.put(key, toolInstructionsItem);
    return this;
  }

  /**
   * Usage notes of the MCP servers the caller holds the connection to, keyed by server type; folded into the system prompt as advisory text.
   * @return toolInstructions
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TOOL_INSTRUCTIONS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Map<String, String> getToolInstructions() {
    return toolInstructions;
  }


  @JsonProperty(value = JSON_PROPERTY_TOOL_INSTRUCTIONS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setToolInstructions(@javax.annotation.Nullable Map<String, String> toolInstructions) {
    this.toolInstructions = toolInstructions;
  }

  public AiActionArgs contextRooms(@javax.annotation.Nullable List<AiContextRoomRef> contextRooms) {
    
    this.contextRooms = contextRooms;
    return this;
  }

  public AiActionArgs addContextRoomsItem(AiContextRoomRef contextRoomsItem) {
    if (this.contextRooms == null) {
      this.contextRooms = new ArrayList<>();
    }
    this.contextRooms.add(contextRoomsItem);
    return this;
  }

  /**
   * Instructions rooms connected to the chat as context, each with the skills the round may use.
   * @return contextRooms
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CONTEXT_ROOMS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public List<AiContextRoomRef> getContextRooms() {
    return contextRooms;
  }


  @JsonProperty(value = JSON_PROPERTY_CONTEXT_ROOMS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setContextRooms(@javax.annotation.Nullable List<AiContextRoomRef> contextRooms) {
    this.contextRooms = contextRooms;
  }

  public AiActionArgs knowledgeRooms(@javax.annotation.Nullable List<AiKnowledgeRoomRef> knowledgeRooms) {
    
    this.knowledgeRooms = knowledgeRooms;
    return this;
  }

  public AiActionArgs addKnowledgeRoomsItem(AiKnowledgeRoomRef knowledgeRoomsItem) {
    if (this.knowledgeRooms == null) {
      this.knowledgeRooms = new ArrayList<>();
    }
    this.knowledgeRooms.add(knowledgeRoomsItem);
    return this;
  }

  /**
   * Knowledge rooms connected to the chat; the knowledge search tool of the round is limited to them. Each `id` has to be a DocSpace room id. The first 20 distinct ids are used and any further entry is ignored.
   * @return knowledgeRooms
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_ROOMS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public List<AiKnowledgeRoomRef> getKnowledgeRooms() {
    return knowledgeRooms;
  }


  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_ROOMS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setKnowledgeRooms(@javax.annotation.Nullable List<AiKnowledgeRoomRef> knowledgeRooms) {
    this.knowledgeRooms = knowledgeRooms;
  }

  public AiActionArgs knowledgeRoom(@javax.annotation.Nullable AiKnowledgeRoomRef knowledgeRoom) {
    
    this.knowledgeRoom = knowledgeRoom;
    return this;
  }

  /**
   * A single knowledge room, as an older client sends it. Read only when `knowledgeRooms` is absent; send `knowledgeRooms` instead.
   * @return knowledgeRoom
   * @deprecated
   */
  @Deprecated
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_ROOM, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public AiKnowledgeRoomRef getKnowledgeRoom() {
    return knowledgeRoom;
  }


  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_ROOM, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setKnowledgeRoom(@javax.annotation.Nullable AiKnowledgeRoomRef knowledgeRoom) {
    this.knowledgeRoom = knowledgeRoom;
  }

  public AiActionArgs folderContexts(@javax.annotation.Nullable List<AiFolderContextRef> folderContexts) {
    
    this.folderContexts = folderContexts;
    return this;
  }

  public AiActionArgs addFolderContextsItem(AiFolderContextRef folderContextsItem) {
    if (this.folderContexts == null) {
      this.folderContexts = new ArrayList<>();
    }
    this.folderContexts.add(folderContextsItem);
    return this;
  }

  /**
   * The folders and rooms connected to the chat as the round's data sources. Each is read again under the caller's credentials, so only its `id` is trusted; one that is gone or that the caller cannot read is left out. The first 20 distinct ids are used and any further entry is ignored.
   * @return folderContexts
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_FOLDER_CONTEXTS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public List<AiFolderContextRef> getFolderContexts() {
    return folderContexts;
  }


  @JsonProperty(value = JSON_PROPERTY_FOLDER_CONTEXTS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setFolderContexts(@javax.annotation.Nullable List<AiFolderContextRef> folderContexts) {
    this.folderContexts = folderContexts;
  }

  public AiActionArgs folderContext(@javax.annotation.Nullable AiFolderContextRef folderContext) {
    
    this.folderContext = folderContext;
    return this;
  }

  /**
   * A single data source, as an older client sends it. Read as a list of one when `folderContexts` is absent; send `folderContexts` instead.
   * @return folderContext
   * @deprecated
   */
  @Deprecated
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_FOLDER_CONTEXT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public AiFolderContextRef getFolderContext() {
    return folderContext;
  }


  @JsonProperty(value = JSON_PROPERTY_FOLDER_CONTEXT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setFolderContext(@javax.annotation.Nullable AiFolderContextRef folderContext) {
    this.folderContext = folderContext;
  }

  public AiActionArgs entityId(@javax.annotation.Nullable String entityId) {
    
    this.entityId = entityId;
    return this;
  }

  /**
   * The entry the round is attributed to. A hint, resolved against the caller's own access.
   * @return entityId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ENTITY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getEntityId() {
    return entityId;
  }


  @JsonProperty(value = JSON_PROPERTY_ENTITY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEntityId(@javax.annotation.Nullable String entityId) {
    this.entityId = entityId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiActionArgs aiActionArgs = (AiActionArgs) o;
    return Objects.equals(this.tools, aiActionArgs.tools) &&
        Objects.equals(this.isReasoning, aiActionArgs.isReasoning) &&
        Objects.equals(this.reasoningLevel, aiActionArgs.reasoningLevel) &&
        Objects.equals(this.prompt, aiActionArgs.prompt) &&
        Objects.equals(this.toolInstructions, aiActionArgs.toolInstructions) &&
        Objects.equals(this.contextRooms, aiActionArgs.contextRooms) &&
        Objects.equals(this.knowledgeRooms, aiActionArgs.knowledgeRooms) &&
        Objects.equals(this.knowledgeRoom, aiActionArgs.knowledgeRoom) &&
        Objects.equals(this.folderContexts, aiActionArgs.folderContexts) &&
        Objects.equals(this.folderContext, aiActionArgs.folderContext) &&
        Objects.equals(this.entityId, aiActionArgs.entityId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(tools, isReasoning, reasoningLevel, prompt, toolInstructions, contextRooms, knowledgeRooms, knowledgeRoom, folderContexts, folderContext, entityId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiActionArgs {\n");
    sb.append("    tools: ").append(toIndentedString(tools)).append("\n");
    sb.append("    isReasoning: ").append(toIndentedString(isReasoning)).append("\n");
    sb.append("    reasoningLevel: ").append(toIndentedString(reasoningLevel)).append("\n");
    sb.append("    prompt: ").append(toIndentedString(prompt)).append("\n");
    sb.append("    toolInstructions: ").append(toIndentedString(toolInstructions)).append("\n");
    sb.append("    contextRooms: ").append(toIndentedString(contextRooms)).append("\n");
    sb.append("    knowledgeRooms: ").append(toIndentedString(knowledgeRooms)).append("\n");
    sb.append("    knowledgeRoom: ").append(toIndentedString(knowledgeRoom)).append("\n");
    sb.append("    folderContexts: ").append(toIndentedString(folderContexts)).append("\n");
    sb.append("    folderContext: ").append(toIndentedString(folderContext)).append("\n");
    sb.append("    entityId: ").append(toIndentedString(entityId)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }

  /**
   * Convert the instance into URL query string.
   *
   * @return URL query string
   */
  public String toUrlQueryString() {
    return toUrlQueryString(null);
  }

  /**
   * Convert the instance into URL query string.
   *
   * @param prefix prefix of the query string
   * @return URL query string
   */
  public String toUrlQueryString(String prefix) {
    String suffix = "";
    String containerSuffix = "";
    String containerPrefix = "";
    if (prefix == null) {
      // style=form, explode=true, e.g. /pet?name=cat&type=manx
      prefix = "";
    } else {
      // deepObject style e.g. /pet?id[name]=cat&id[type]=manx
      prefix = prefix + "[";
      suffix = "]";
      containerSuffix = "]";
      containerPrefix = "[";
    }

    StringJoiner joiner = new StringJoiner("&");

    // add `tools` to the URL query string
    if (getTools() != null) {
      for (int i = 0; i < getTools().size(); i++) {
        if (getTools().get(i) != null) {
          joiner.add(getTools().get(i).toUrlQueryString(String.format("%stools%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `isReasoning` to the URL query string
    if (getIsReasoning() != null) {
      try {
        joiner.add(String.format("%sisReasoning%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIsReasoning()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `reasoningLevel` to the URL query string
    if (getReasoningLevel() != null) {
      try {
        joiner.add(String.format("%sreasoningLevel%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getReasoningLevel()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `prompt` to the URL query string
    if (getPrompt() != null) {
      joiner.add(getPrompt().toUrlQueryString(prefix + "prompt" + suffix));
    }

    // add `toolInstructions` to the URL query string
    if (getToolInstructions() != null) {
      for (String _key : getToolInstructions().keySet()) {
        try {
          joiner.add(String.format("%stoolInstructions%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, _key, containerSuffix),
              getToolInstructions().get(_key), URLEncoder.encode(String.valueOf(getToolInstructions().get(_key)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `contextRooms` to the URL query string
    if (getContextRooms() != null) {
      for (int i = 0; i < getContextRooms().size(); i++) {
        if (getContextRooms().get(i) != null) {
          joiner.add(getContextRooms().get(i).toUrlQueryString(String.format("%scontextRooms%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `knowledgeRooms` to the URL query string
    if (getKnowledgeRooms() != null) {
      for (int i = 0; i < getKnowledgeRooms().size(); i++) {
        if (getKnowledgeRooms().get(i) != null) {
          joiner.add(getKnowledgeRooms().get(i).toUrlQueryString(String.format("%sknowledgeRooms%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `knowledgeRoom` to the URL query string
    if (getKnowledgeRoom() != null) {
      joiner.add(getKnowledgeRoom().toUrlQueryString(prefix + "knowledgeRoom" + suffix));
    }

    // add `folderContexts` to the URL query string
    if (getFolderContexts() != null) {
      for (int i = 0; i < getFolderContexts().size(); i++) {
        if (getFolderContexts().get(i) != null) {
          joiner.add(getFolderContexts().get(i).toUrlQueryString(String.format("%sfolderContexts%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `folderContext` to the URL query string
    if (getFolderContext() != null) {
      joiner.add(getFolderContext().toUrlQueryString(prefix + "folderContext" + suffix));
    }

    // add `entityId` to the URL query string
    if (getEntityId() != null) {
      try {
        joiner.add(String.format("%sentityId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getEntityId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

