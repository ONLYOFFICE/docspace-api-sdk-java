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
import org.openapitools.client.model.AiSummaryModelDto;
import org.openapitools.client.model.AiSummaryRoomDto;
import org.openapitools.jackson.nullable.JsonNullable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.openapitools.jackson.nullable.JsonNullable;
import java.util.NoSuchElementException;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * What an AI project works with: its own chat model and the rooms linked to it.
 */
@JsonPropertyOrder({
  AiSummaryDto.JSON_PROPERTY_MODEL,
  AiSummaryDto.JSON_PROPERTY_SKILL_SETS,
  AiSummaryDto.JSON_PROPERTY_KNOWLEDGE_BASES
})

public class AiSummaryDto {
  public static final String JSON_PROPERTY_MODEL = "model";
  @javax.annotation.Nullable  private AiSummaryModelDto model;

  public static final String JSON_PROPERTY_SKILL_SETS = "skillSets";
  @javax.annotation.Nullable  private JsonNullable<List<AiSummaryRoomDto>> skillSets = JsonNullable.<List<AiSummaryRoomDto>>undefined();

  public static final String JSON_PROPERTY_KNOWLEDGE_BASES = "knowledgeBases";
  @javax.annotation.Nullable  private JsonNullable<List<AiSummaryRoomDto>> knowledgeBases = JsonNullable.<List<AiSummaryRoomDto>>undefined();

  public AiSummaryDto() {
  }


  public AiSummaryDto model(@javax.annotation.Nullable AiSummaryModelDto model) {
    
    this.model = model;
    return this;
  }

  /**
   * The chat model chosen for the project itself. Null when the project has no model of its own and chats with the  portal's default one, and also when the model chosen for it is no longer available, so that the project chats  with the default one as well. While the list of available models cannot be read, a model of its own is reported  with a null `name`, whether it is still available or not.
   * @return model
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_MODEL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public AiSummaryModelDto getModel() {
    return model;
  }


  @JsonProperty(value = JSON_PROPERTY_MODEL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setModel(@javax.annotation.Nullable AiSummaryModelDto model) {
    this.model = model;
  }

  public AiSummaryDto skillSets(@javax.annotation.Nullable List<AiSummaryRoomDto> skillSets) {
    this.skillSets = JsonNullable.<List<AiSummaryRoomDto>>of(skillSets);
    
    return this;
  }

  public AiSummaryDto addSkillSetsItem(AiSummaryRoomDto skillSetsItem) {
    if (this.skillSets == null || !this.skillSets.isPresent()) {
      this.skillSets = JsonNullable.<List<AiSummaryRoomDto>>of(new ArrayList<>());
    }
    try {
      this.skillSets.get().add(skillSetsItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * The Instructions rooms linked to the project, all of them, sorted by title and then by ID. Empty when no  Instructions room is linked.
   * @return skillSets
   */
  @javax.annotation.Nullable  @JsonIgnore

  public List<AiSummaryRoomDto> getSkillSets() {
        return skillSets.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_SKILL_SETS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<AiSummaryRoomDto>> getSkillSets_JsonNullable() {
    return skillSets;
  }
  
  @JsonProperty(JSON_PROPERTY_SKILL_SETS)
  public void setSkillSets_JsonNullable(JsonNullable<List<AiSummaryRoomDto>> skillSets) {
    this.skillSets = skillSets;
  }

  public void setSkillSets(@javax.annotation.Nullable List<AiSummaryRoomDto> skillSets) {
    this.skillSets = JsonNullable.<List<AiSummaryRoomDto>>of(skillSets);
  }

  public AiSummaryDto knowledgeBases(@javax.annotation.Nullable List<AiSummaryRoomDto> knowledgeBases) {
    this.knowledgeBases = JsonNullable.<List<AiSummaryRoomDto>>of(knowledgeBases);
    
    return this;
  }

  public AiSummaryDto addKnowledgeBasesItem(AiSummaryRoomDto knowledgeBasesItem) {
    if (this.knowledgeBases == null || !this.knowledgeBases.isPresent()) {
      this.knowledgeBases = JsonNullable.<List<AiSummaryRoomDto>>of(new ArrayList<>());
    }
    try {
      this.knowledgeBases.get().add(knowledgeBasesItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * The Knowledge rooms linked to the project, all of them, sorted by title and then by ID. Empty when no Knowledge  room is linked.
   * @return knowledgeBases
   */
  @javax.annotation.Nullable  @JsonIgnore

  public List<AiSummaryRoomDto> getKnowledgeBases() {
        return knowledgeBases.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_BASES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<AiSummaryRoomDto>> getKnowledgeBases_JsonNullable() {
    return knowledgeBases;
  }
  
  @JsonProperty(JSON_PROPERTY_KNOWLEDGE_BASES)
  public void setKnowledgeBases_JsonNullable(JsonNullable<List<AiSummaryRoomDto>> knowledgeBases) {
    this.knowledgeBases = knowledgeBases;
  }

  public void setKnowledgeBases(@javax.annotation.Nullable List<AiSummaryRoomDto> knowledgeBases) {
    this.knowledgeBases = JsonNullable.<List<AiSummaryRoomDto>>of(knowledgeBases);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiSummaryDto aiSummaryDto = (AiSummaryDto) o;
    return Objects.equals(this.model, aiSummaryDto.model) &&
        equalsNullable(this.skillSets, aiSummaryDto.skillSets) &&
        equalsNullable(this.knowledgeBases, aiSummaryDto.knowledgeBases);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(model, hashCodeNullable(skillSets), hashCodeNullable(knowledgeBases));
  }

  private static <T> int hashCodeNullable(JsonNullable<T> a) {
    if (a == null) {
      return 1;
    }
    return a.isPresent() ? Arrays.deepHashCode(new Object[]{a.get()}) : 31;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiSummaryDto {\n");
    sb.append("    model: ").append(toIndentedString(model)).append("\n");
    sb.append("    skillSets: ").append(toIndentedString(skillSets)).append("\n");
    sb.append("    knowledgeBases: ").append(toIndentedString(knowledgeBases)).append("\n");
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

    // add `model` to the URL query string
    if (getModel() != null) {
      joiner.add(getModel().toUrlQueryString(prefix + "model" + suffix));
    }

    // add `skillSets` to the URL query string
    if (getSkillSets() != null) {
      for (int i = 0; i < getSkillSets().size(); i++) {
        if (getSkillSets().get(i) != null) {
          joiner.add(getSkillSets().get(i).toUrlQueryString(String.format("%sskillSets%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `knowledgeBases` to the URL query string
    if (getKnowledgeBases() != null) {
      for (int i = 0; i < getKnowledgeBases().size(); i++) {
        if (getKnowledgeBases().get(i) != null) {
          joiner.add(getKnowledgeBases().get(i).toUrlQueryString(String.format("%sknowledgeBases%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }

}

