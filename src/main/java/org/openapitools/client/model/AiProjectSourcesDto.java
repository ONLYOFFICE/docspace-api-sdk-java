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
import java.util.List;
import org.openapitools.client.model.AiProjectSourceDto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * The sources of an AI project: the Instructions and Knowledge rooms linked to it.
 */
@JsonPropertyOrder({
  AiProjectSourcesDto.JSON_PROPERTY_INSTRUCTIONS_ROOMS,
  AiProjectSourcesDto.JSON_PROPERTY_KNOWLEDGE_ROOMS
})

public class AiProjectSourcesDto {
  public static final String JSON_PROPERTY_INSTRUCTIONS_ROOMS = "instructionsRooms";
  @javax.annotation.Nullable  private List<AiProjectSourceDto> instructionsRooms;

  public static final String JSON_PROPERTY_KNOWLEDGE_ROOMS = "knowledgeRooms";
  @javax.annotation.Nullable  private List<AiProjectSourceDto> knowledgeRooms;

  public AiProjectSourcesDto() {
  }


  public AiProjectSourcesDto instructionsRooms(@javax.annotation.Nullable List<AiProjectSourceDto> instructionsRooms) {
    
    this.instructionsRooms = instructionsRooms;
    return this;
  }

  public AiProjectSourcesDto addInstructionsRoomsItem(AiProjectSourceDto instructionsRoomsItem) {
    if (this.instructionsRooms == null) {
      this.instructionsRooms = new ArrayList<>();
    }
    this.instructionsRooms.add(instructionsRoomsItem);
    return this;
  }

  /**
   * Linked Instructions rooms, sorted by title.
   * @return instructionsRooms
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_INSTRUCTIONS_ROOMS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiProjectSourceDto> getInstructionsRooms() {
    return instructionsRooms;
  }


  @JsonProperty(value = JSON_PROPERTY_INSTRUCTIONS_ROOMS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setInstructionsRooms(@javax.annotation.Nullable List<AiProjectSourceDto> instructionsRooms) {
    this.instructionsRooms = instructionsRooms;
  }

  public AiProjectSourcesDto knowledgeRooms(@javax.annotation.Nullable List<AiProjectSourceDto> knowledgeRooms) {
    
    this.knowledgeRooms = knowledgeRooms;
    return this;
  }

  public AiProjectSourcesDto addKnowledgeRoomsItem(AiProjectSourceDto knowledgeRoomsItem) {
    if (this.knowledgeRooms == null) {
      this.knowledgeRooms = new ArrayList<>();
    }
    this.knowledgeRooms.add(knowledgeRoomsItem);
    return this;
  }

  /**
   * Linked Knowledge rooms, sorted by title.
   * @return knowledgeRooms
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_ROOMS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiProjectSourceDto> getKnowledgeRooms() {
    return knowledgeRooms;
  }


  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_ROOMS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setKnowledgeRooms(@javax.annotation.Nullable List<AiProjectSourceDto> knowledgeRooms) {
    this.knowledgeRooms = knowledgeRooms;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiProjectSourcesDto aiProjectSourcesDto = (AiProjectSourcesDto) o;
    return Objects.equals(this.instructionsRooms, aiProjectSourcesDto.instructionsRooms) &&
        Objects.equals(this.knowledgeRooms, aiProjectSourcesDto.knowledgeRooms);
  }

  @Override
  public int hashCode() {
    return Objects.hash(instructionsRooms, knowledgeRooms);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiProjectSourcesDto {\n");
    sb.append("    instructionsRooms: ").append(toIndentedString(instructionsRooms)).append("\n");
    sb.append("    knowledgeRooms: ").append(toIndentedString(knowledgeRooms)).append("\n");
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

    // add `instructionsRooms` to the URL query string
    if (getInstructionsRooms() != null) {
      for (int i = 0; i < getInstructionsRooms().size(); i++) {
        if (getInstructionsRooms().get(i) != null) {
          joiner.add(getInstructionsRooms().get(i).toUrlQueryString(String.format("%sinstructionsRooms%s%s", prefix, suffix,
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

    return joiner.toString();
  }

}

