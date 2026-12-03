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
import org.openapitools.client.model.AiTemplatesInstall200ResponseSkillSetsInner;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * AiTemplatesInstall200Response
 */
@JsonPropertyOrder({
  AiTemplatesInstall200Response.JSON_PROPERTY_KIND,
  AiTemplatesInstall200Response.JSON_PROPERTY_SKILL_SETS,
  AiTemplatesInstall200Response.JSON_PROPERTY_KNOWLEDGE_BASES,
  AiTemplatesInstall200Response.JSON_PROPERTY_WARNINGS,
  AiTemplatesInstall200Response.JSON_PROPERTY_TEMPLATE_ID,
  AiTemplatesInstall200Response.JSON_PROPERTY_ID,
  AiTemplatesInstall200Response.JSON_PROPERTY_TITLE
})
@JsonTypeName("aiTemplatesInstall_200_response")

public class AiTemplatesInstall200Response {
  /**
   * Gets or Sets kind
   */
  public enum KindEnum {
    AGENT(String.valueOf("agent")),
    
    SKILL_SET(String.valueOf("skillSet")),
    
    KNOWLEDGE_BASE(String.valueOf("knowledgeBase"));

    private String value;

    KindEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static KindEnum fromValue(String value) {
      for (KindEnum b : KindEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }
  public static final String JSON_PROPERTY_KIND = "kind";
  @javax.annotation.Nonnull  private KindEnum kind;

  public static final String JSON_PROPERTY_SKILL_SETS = "skillSets";
  @javax.annotation.Nonnull  private List<AiTemplatesInstall200ResponseSkillSetsInner> skillSets = new ArrayList<>();

  public static final String JSON_PROPERTY_KNOWLEDGE_BASES = "knowledgeBases";
  @javax.annotation.Nonnull  private List<AiTemplatesInstall200ResponseSkillSetsInner> knowledgeBases = new ArrayList<>();

  public static final String JSON_PROPERTY_WARNINGS = "warnings";
  @javax.annotation.Nonnull  private List<String> warnings = new ArrayList<>();

  public static final String JSON_PROPERTY_TEMPLATE_ID = "templateId";
  @javax.annotation.Nonnull  private String templateId;

  public static final String JSON_PROPERTY_ID = "id";
  @javax.annotation.Nonnull  private String id;

  public static final String JSON_PROPERTY_TITLE = "title";
  @javax.annotation.Nonnull  private String title;

  public AiTemplatesInstall200Response() {
  }


  public AiTemplatesInstall200Response kind(@javax.annotation.Nonnull KindEnum kind) {
    
    this.kind = kind;
    return this;
  }

  /**
   * Get kind
   * @return kind
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_KIND, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public KindEnum getKind() {
    return kind;
  }


  @JsonProperty(value = JSON_PROPERTY_KIND, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setKind(@javax.annotation.Nonnull KindEnum kind) {
    this.kind = kind;
  }

  public AiTemplatesInstall200Response skillSets(@javax.annotation.Nonnull List<AiTemplatesInstall200ResponseSkillSetsInner> skillSets) {
    
    this.skillSets = skillSets;
    return this;
  }

  public AiTemplatesInstall200Response addSkillSetsItem(AiTemplatesInstall200ResponseSkillSetsInner skillSetsItem) {
    if (this.skillSets == null) {
      this.skillSets = new ArrayList<>();
    }
    this.skillSets.add(skillSetsItem);
    return this;
  }

  /**
   * The Instructions rooms made for an agent's skill sets; empty for the other kinds.
   * @return skillSets
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_SKILL_SETS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiTemplatesInstall200ResponseSkillSetsInner> getSkillSets() {
    return skillSets;
  }


  @JsonProperty(value = JSON_PROPERTY_SKILL_SETS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSkillSets(@javax.annotation.Nonnull List<AiTemplatesInstall200ResponseSkillSetsInner> skillSets) {
    this.skillSets = skillSets;
  }

  public AiTemplatesInstall200Response knowledgeBases(@javax.annotation.Nonnull List<AiTemplatesInstall200ResponseSkillSetsInner> knowledgeBases) {
    
    this.knowledgeBases = knowledgeBases;
    return this;
  }

  public AiTemplatesInstall200Response addKnowledgeBasesItem(AiTemplatesInstall200ResponseSkillSetsInner knowledgeBasesItem) {
    if (this.knowledgeBases == null) {
      this.knowledgeBases = new ArrayList<>();
    }
    this.knowledgeBases.add(knowledgeBasesItem);
    return this;
  }

  /**
   * The Knowledge rooms made for an agent's knowledge bases; empty for the other kinds.
   * @return knowledgeBases
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_BASES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiTemplatesInstall200ResponseSkillSetsInner> getKnowledgeBases() {
    return knowledgeBases;
  }


  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_BASES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setKnowledgeBases(@javax.annotation.Nonnull List<AiTemplatesInstall200ResponseSkillSetsInner> knowledgeBases) {
    this.knowledgeBases = knowledgeBases;
  }

  public AiTemplatesInstall200Response warnings(@javax.annotation.Nonnull List<String> warnings) {
    
    this.warnings = warnings;
    return this;
  }

  public AiTemplatesInstall200Response addWarningsItem(String warningsItem) {
    if (this.warnings == null) {
      this.warnings = new ArrayList<>();
    }
    this.warnings.add(warningsItem);
    return this;
  }

  /**
   * What was skipped: `modelNotSaved` when the agent could not be given the portal's chat model, `modelUnconfirmed` when the write of that model got no usable answer (a timeout, a dropped connection, a 5xx) and the model may be stored, `instructionsNotSaved` for every agent, as its instructions are not installed yet.
   * @return warnings
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_WARNINGS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<String> getWarnings() {
    return warnings;
  }


  @JsonProperty(value = JSON_PROPERTY_WARNINGS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setWarnings(@javax.annotation.Nonnull List<String> warnings) {
    this.warnings = warnings;
  }

  public AiTemplatesInstall200Response templateId(@javax.annotation.Nonnull String templateId) {
    
    this.templateId = templateId;
    return this;
  }

  /**
   * The id of the template the room was made from.
   * @return templateId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_TEMPLATE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getTemplateId() {
    return templateId;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPLATE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTemplateId(@javax.annotation.Nonnull String templateId) {
    this.templateId = templateId;
  }

  public AiTemplatesInstall200Response id(@javax.annotation.Nonnull String id) {
    
    this.id = id;
    return this;
  }

  /**
   * The ID of the new room.
   * @return id
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getId() {
    return id;
  }


  @JsonProperty(value = JSON_PROPERTY_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setId(@javax.annotation.Nonnull String id) {
    this.id = id;
  }

  public AiTemplatesInstall200Response title(@javax.annotation.Nonnull String title) {
    
    this.title = title;
    return this;
  }

  /**
   * The title the room was created with.
   * @return title
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_TITLE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getTitle() {
    return title;
  }


  @JsonProperty(value = JSON_PROPERTY_TITLE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTitle(@javax.annotation.Nonnull String title) {
    this.title = title;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiTemplatesInstall200Response aiTemplatesInstall200Response = (AiTemplatesInstall200Response) o;
    return Objects.equals(this.kind, aiTemplatesInstall200Response.kind) &&
        Objects.equals(this.skillSets, aiTemplatesInstall200Response.skillSets) &&
        Objects.equals(this.knowledgeBases, aiTemplatesInstall200Response.knowledgeBases) &&
        Objects.equals(this.warnings, aiTemplatesInstall200Response.warnings) &&
        Objects.equals(this.templateId, aiTemplatesInstall200Response.templateId) &&
        Objects.equals(this.id, aiTemplatesInstall200Response.id) &&
        Objects.equals(this.title, aiTemplatesInstall200Response.title);
  }

  @Override
  public int hashCode() {
    return Objects.hash(kind, skillSets, knowledgeBases, warnings, templateId, id, title);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiTemplatesInstall200Response {\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    skillSets: ").append(toIndentedString(skillSets)).append("\n");
    sb.append("    knowledgeBases: ").append(toIndentedString(knowledgeBases)).append("\n");
    sb.append("    warnings: ").append(toIndentedString(warnings)).append("\n");
    sb.append("    templateId: ").append(toIndentedString(templateId)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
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

    // add `kind` to the URL query string
    if (getKind() != null) {
      try {
        joiner.add(String.format("%skind%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getKind()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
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

    // add `warnings` to the URL query string
    if (getWarnings() != null) {
      for (int i = 0; i < getWarnings().size(); i++) {
        try {
          joiner.add(String.format("%swarnings%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
              URLEncoder.encode(String.valueOf(getWarnings().get(i)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `templateId` to the URL query string
    if (getTemplateId() != null) {
      try {
        joiner.add(String.format("%stemplateId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTemplateId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `id` to the URL query string
    if (getId() != null) {
      try {
        joiner.add(String.format("%sid%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `title` to the URL query string
    if (getTitle() != null) {
      try {
        joiner.add(String.format("%stitle%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTitle()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

