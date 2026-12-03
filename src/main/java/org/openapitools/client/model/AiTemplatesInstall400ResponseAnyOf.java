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
import org.openapitools.client.model.AiTemplatesInstall400ResponseAnyOfAgent;
import org.openapitools.client.model.AiTemplatesInstall400ResponseAnyOfSkillSetsInner;
import org.openapitools.client.model.AiTemplatesInstall400ResponseAnyOfUnconfirmed;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * AiTemplatesInstall400ResponseAnyOf
 */
@JsonPropertyOrder({
  AiTemplatesInstall400ResponseAnyOf.JSON_PROPERTY_ERROR,
  AiTemplatesInstall400ResponseAnyOf.JSON_PROPERTY_SKILL_SETS,
  AiTemplatesInstall400ResponseAnyOf.JSON_PROPERTY_KNOWLEDGE_BASES,
  AiTemplatesInstall400ResponseAnyOf.JSON_PROPERTY_AGENT,
  AiTemplatesInstall400ResponseAnyOf.JSON_PROPERTY_UNCONFIRMED,
  AiTemplatesInstall400ResponseAnyOf.JSON_PROPERTY_WARNING
})
@JsonTypeName("aiTemplatesInstall_400_response_anyOf")

public class AiTemplatesInstall400ResponseAnyOf {
  public static final String JSON_PROPERTY_ERROR = "error";
  @javax.annotation.Nonnull  private String error;

  public static final String JSON_PROPERTY_SKILL_SETS = "skillSets";
  @javax.annotation.Nonnull  private List<AiTemplatesInstall400ResponseAnyOfSkillSetsInner> skillSets = new ArrayList<>();

  public static final String JSON_PROPERTY_KNOWLEDGE_BASES = "knowledgeBases";
  @javax.annotation.Nonnull  private List<AiTemplatesInstall400ResponseAnyOfSkillSetsInner> knowledgeBases = new ArrayList<>();

  public static final String JSON_PROPERTY_AGENT = "agent";
  @javax.annotation.Nullable  private AiTemplatesInstall400ResponseAnyOfAgent agent;

  public static final String JSON_PROPERTY_UNCONFIRMED = "unconfirmed";
  @javax.annotation.Nullable  private AiTemplatesInstall400ResponseAnyOfUnconfirmed unconfirmed;

  /**
   * &#x60;installIncomplete&#x60;: the rooms listed exist and were not undone, and the &#x60;unconfirmed&#x60; room may exist.
   */
  public enum WarningEnum {
    INSTALL_INCOMPLETE(String.valueOf("installIncomplete"));

    private String value;

    WarningEnum(String value) {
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
    public static WarningEnum fromValue(String value) {
      for (WarningEnum b : WarningEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }
  public static final String JSON_PROPERTY_WARNING = "warning";
  @javax.annotation.Nonnull  private WarningEnum warning;

  public AiTemplatesInstall400ResponseAnyOf() {
  }


  public AiTemplatesInstall400ResponseAnyOf error(@javax.annotation.Nonnull String error) {
    
    this.error = error;
    return this;
  }

  /**
   * The reason phrase of the step that failed, as a plain refusal carries it.
   * @return error
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_ERROR, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getError() {
    return error;
  }


  @JsonProperty(value = JSON_PROPERTY_ERROR, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setError(@javax.annotation.Nonnull String error) {
    this.error = error;
  }

  public AiTemplatesInstall400ResponseAnyOf skillSets(@javax.annotation.Nonnull List<AiTemplatesInstall400ResponseAnyOfSkillSetsInner> skillSets) {
    
    this.skillSets = skillSets;
    return this;
  }

  public AiTemplatesInstall400ResponseAnyOf addSkillSetsItem(AiTemplatesInstall400ResponseAnyOfSkillSetsInner skillSetsItem) {
    if (this.skillSets == null) {
      this.skillSets = new ArrayList<>();
    }
    this.skillSets.add(skillSetsItem);
    return this;
  }

  /**
   * The Instructions rooms made before the failure, for skill sets.
   * @return skillSets
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_SKILL_SETS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiTemplatesInstall400ResponseAnyOfSkillSetsInner> getSkillSets() {
    return skillSets;
  }


  @JsonProperty(value = JSON_PROPERTY_SKILL_SETS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSkillSets(@javax.annotation.Nonnull List<AiTemplatesInstall400ResponseAnyOfSkillSetsInner> skillSets) {
    this.skillSets = skillSets;
  }

  public AiTemplatesInstall400ResponseAnyOf knowledgeBases(@javax.annotation.Nonnull List<AiTemplatesInstall400ResponseAnyOfSkillSetsInner> knowledgeBases) {
    
    this.knowledgeBases = knowledgeBases;
    return this;
  }

  public AiTemplatesInstall400ResponseAnyOf addKnowledgeBasesItem(AiTemplatesInstall400ResponseAnyOfSkillSetsInner knowledgeBasesItem) {
    if (this.knowledgeBases == null) {
      this.knowledgeBases = new ArrayList<>();
    }
    this.knowledgeBases.add(knowledgeBasesItem);
    return this;
  }

  /**
   * The Knowledge rooms made before the failure, for knowledge bases.
   * @return knowledgeBases
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_BASES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiTemplatesInstall400ResponseAnyOfSkillSetsInner> getKnowledgeBases() {
    return knowledgeBases;
  }


  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_BASES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setKnowledgeBases(@javax.annotation.Nonnull List<AiTemplatesInstall400ResponseAnyOfSkillSetsInner> knowledgeBases) {
    this.knowledgeBases = knowledgeBases;
  }

  public AiTemplatesInstall400ResponseAnyOf agent(@javax.annotation.Nullable AiTemplatesInstall400ResponseAnyOfAgent agent) {
    
    this.agent = agent;
    return this;
  }

  /**
   * Get agent
   * @return agent
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_AGENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public AiTemplatesInstall400ResponseAnyOfAgent getAgent() {
    return agent;
  }


  @JsonProperty(value = JSON_PROPERTY_AGENT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAgent(@javax.annotation.Nullable AiTemplatesInstall400ResponseAnyOfAgent agent) {
    this.agent = agent;
  }

  public AiTemplatesInstall400ResponseAnyOf unconfirmed(@javax.annotation.Nullable AiTemplatesInstall400ResponseAnyOfUnconfirmed unconfirmed) {
    
    this.unconfirmed = unconfirmed;
    return this;
  }

  /**
   * Get unconfirmed
   * @return unconfirmed
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_UNCONFIRMED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public AiTemplatesInstall400ResponseAnyOfUnconfirmed getUnconfirmed() {
    return unconfirmed;
  }


  @JsonProperty(value = JSON_PROPERTY_UNCONFIRMED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUnconfirmed(@javax.annotation.Nullable AiTemplatesInstall400ResponseAnyOfUnconfirmed unconfirmed) {
    this.unconfirmed = unconfirmed;
  }

  public AiTemplatesInstall400ResponseAnyOf warning(@javax.annotation.Nonnull WarningEnum warning) {
    
    this.warning = warning;
    return this;
  }

  /**
   * `installIncomplete`: the rooms listed exist and were not undone, and the `unconfirmed` room may exist.
   * @return warning
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_WARNING, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public WarningEnum getWarning() {
    return warning;
  }


  @JsonProperty(value = JSON_PROPERTY_WARNING, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setWarning(@javax.annotation.Nonnull WarningEnum warning) {
    this.warning = warning;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiTemplatesInstall400ResponseAnyOf aiTemplatesInstall400ResponseAnyOf = (AiTemplatesInstall400ResponseAnyOf) o;
    return Objects.equals(this.error, aiTemplatesInstall400ResponseAnyOf.error) &&
        Objects.equals(this.skillSets, aiTemplatesInstall400ResponseAnyOf.skillSets) &&
        Objects.equals(this.knowledgeBases, aiTemplatesInstall400ResponseAnyOf.knowledgeBases) &&
        Objects.equals(this.agent, aiTemplatesInstall400ResponseAnyOf.agent) &&
        Objects.equals(this.unconfirmed, aiTemplatesInstall400ResponseAnyOf.unconfirmed) &&
        Objects.equals(this.warning, aiTemplatesInstall400ResponseAnyOf.warning);
  }

  @Override
  public int hashCode() {
    return Objects.hash(error, skillSets, knowledgeBases, agent, unconfirmed, warning);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiTemplatesInstall400ResponseAnyOf {\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    skillSets: ").append(toIndentedString(skillSets)).append("\n");
    sb.append("    knowledgeBases: ").append(toIndentedString(knowledgeBases)).append("\n");
    sb.append("    agent: ").append(toIndentedString(agent)).append("\n");
    sb.append("    unconfirmed: ").append(toIndentedString(unconfirmed)).append("\n");
    sb.append("    warning: ").append(toIndentedString(warning)).append("\n");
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

    // add `error` to the URL query string
    if (getError() != null) {
      try {
        joiner.add(String.format("%serror%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getError()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `agent` to the URL query string
    if (getAgent() != null) {
      joiner.add(getAgent().toUrlQueryString(prefix + "agent" + suffix));
    }

    // add `unconfirmed` to the URL query string
    if (getUnconfirmed() != null) {
      joiner.add(getUnconfirmed().toUrlQueryString(prefix + "unconfirmed" + suffix));
    }

    // add `warning` to the URL query string
    if (getWarning() != null) {
      try {
        joiner.add(String.format("%swarning%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getWarning()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

