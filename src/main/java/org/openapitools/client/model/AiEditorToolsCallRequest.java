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
import org.openapitools.client.model.AiEditorToolsCallRequestKnowledgeRoomIdsInner;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * AiEditorToolsCallRequest
 */
@JsonPropertyOrder({
  AiEditorToolsCallRequest.JSON_PROPERTY_NAME,
  AiEditorToolsCallRequest.JSON_PROPERTY_ARGUMENTS,
  AiEditorToolsCallRequest.JSON_PROPERTY_ENTITY_ID,
  AiEditorToolsCallRequest.JSON_PROPERTY_KNOWLEDGE_ROOM_IDS
})

public class AiEditorToolsCallRequest {
  public static final String JSON_PROPERTY_NAME = "name";
  @javax.annotation.Nonnull  private String name;

  public static final String JSON_PROPERTY_ARGUMENTS = "arguments";
  @javax.annotation.Nullable  private Map<String, Object> arguments = new HashMap<>();

  public static final String JSON_PROPERTY_ENTITY_ID = "entityId";
  @javax.annotation.Nullable  private String entityId;

  public static final String JSON_PROPERTY_KNOWLEDGE_ROOM_IDS = "knowledgeRoomIds";
  @javax.annotation.Nullable  private List<AiEditorToolsCallRequestKnowledgeRoomIdsInner> knowledgeRoomIds = new ArrayList<>();

  public AiEditorToolsCallRequest() {
  }


  public AiEditorToolsCallRequest name(@javax.annotation.Nonnull String name) {
    
    this.name = name;
    return this;
  }

  /**
   * Name of the tool to run, as listed by the tools endpoint. A name that is unknown or excluded from the editor is rejected with 400.
   * @return name
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getName() {
    return name;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setName(@javax.annotation.Nonnull String name) {
    this.name = name;
  }

  public AiEditorToolsCallRequest arguments(@javax.annotation.Nullable Map<String, Object> arguments) {
    
    this.arguments = arguments;
    return this;
  }

  public AiEditorToolsCallRequest putArgumentsItem(String key, Object argumentsItem) {
    if (this.arguments == null) {
      this.arguments = new HashMap<>();
    }
    this.arguments.put(key, argumentsItem);
    return this;
  }

  /**
   * Arguments for the tool, shaped by that tool's own input schema. Treated as empty when it is not an object.
   * @return arguments
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ARGUMENTS, required = false)
  @JsonInclude(content = JsonInclude.Include.ALWAYS, value = JsonInclude.Include.USE_DEFAULTS)

  public Map<String, Object> getArguments() {
    return arguments;
  }


  @JsonProperty(value = JSON_PROPERTY_ARGUMENTS, required = false)
  @JsonInclude(content = JsonInclude.Include.ALWAYS, value = JsonInclude.Include.USE_DEFAULTS)
  public void setArguments(@javax.annotation.Nullable Map<String, Object> arguments) {
    this.arguments = arguments;
  }

  public AiEditorToolsCallRequest entityId(@javax.annotation.Nullable String entityId) {
    
    this.entityId = entityId;
    return this;
  }

  /**
   * Room the call is scoped to. Left out for a portal-wide call.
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

  public AiEditorToolsCallRequest knowledgeRoomIds(@javax.annotation.Nullable List<AiEditorToolsCallRequestKnowledgeRoomIdsInner> knowledgeRoomIds) {
    
    this.knowledgeRoomIds = knowledgeRoomIds;
    return this;
  }

  public AiEditorToolsCallRequest addKnowledgeRoomIdsItem(AiEditorToolsCallRequestKnowledgeRoomIdsInner knowledgeRoomIdsItem) {
    if (this.knowledgeRoomIds == null) {
      this.knowledgeRoomIds = new ArrayList<>();
    }
    this.knowledgeRoomIds.add(knowledgeRoomIdsItem);
    return this;
  }

  /**
   * Knowledge rooms the editor's chat has connected, the same ones it passed to the tools endpoint. They scope the knowledge search: without them that tool is not known here and its call is rejected with 400. Values that are not positive integer ids are skipped, duplicates count once, and only the first 20 are read.
   * @return knowledgeRoomIds
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_ROOM_IDS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public List<AiEditorToolsCallRequestKnowledgeRoomIdsInner> getKnowledgeRoomIds() {
    return knowledgeRoomIds;
  }


  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_ROOM_IDS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setKnowledgeRoomIds(@javax.annotation.Nullable List<AiEditorToolsCallRequestKnowledgeRoomIdsInner> knowledgeRoomIds) {
    this.knowledgeRoomIds = knowledgeRoomIds;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiEditorToolsCallRequest aiEditorToolsCallRequest = (AiEditorToolsCallRequest) o;
    return Objects.equals(this.name, aiEditorToolsCallRequest.name) &&
        Objects.equals(this.arguments, aiEditorToolsCallRequest.arguments) &&
        Objects.equals(this.entityId, aiEditorToolsCallRequest.entityId) &&
        Objects.equals(this.knowledgeRoomIds, aiEditorToolsCallRequest.knowledgeRoomIds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, arguments, entityId, knowledgeRoomIds);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiEditorToolsCallRequest {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    arguments: ").append(toIndentedString(arguments)).append("\n");
    sb.append("    entityId: ").append(toIndentedString(entityId)).append("\n");
    sb.append("    knowledgeRoomIds: ").append(toIndentedString(knowledgeRoomIds)).append("\n");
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

    // add `name` to the URL query string
    if (getName() != null) {
      try {
        joiner.add(String.format("%sname%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getName()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `arguments` to the URL query string
    if (getArguments() != null) {
      for (String _key : getArguments().keySet()) {
        try {
          joiner.add(String.format("%sarguments%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, _key, containerSuffix),
              getArguments().get(_key), URLEncoder.encode(String.valueOf(getArguments().get(_key)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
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

    // add `knowledgeRoomIds` to the URL query string
    if (getKnowledgeRoomIds() != null) {
      for (int i = 0; i < getKnowledgeRoomIds().size(); i++) {
        if (getKnowledgeRoomIds().get(i) != null) {
          joiner.add(getKnowledgeRoomIds().get(i).toUrlQueryString(String.format("%sknowledgeRoomIds%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }

}

