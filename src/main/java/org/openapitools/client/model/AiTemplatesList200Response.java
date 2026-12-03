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
import org.openapitools.client.model.AiTemplatesList200ResponseAgentsInner;
import org.openapitools.client.model.AiTemplatesList200ResponseSkillSetsInner;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * AiTemplatesList200Response
 */
@JsonPropertyOrder({
  AiTemplatesList200Response.JSON_PROPERTY_AGENTS,
  AiTemplatesList200Response.JSON_PROPERTY_SKILL_SETS,
  AiTemplatesList200Response.JSON_PROPERTY_KNOWLEDGE_BASES
})
@JsonTypeName("aiTemplatesList_200_response")

public class AiTemplatesList200Response {
  public static final String JSON_PROPERTY_AGENTS = "agents";
  @javax.annotation.Nonnull  private List<AiTemplatesList200ResponseAgentsInner> agents = new ArrayList<>();

  public static final String JSON_PROPERTY_SKILL_SETS = "skillSets";
  @javax.annotation.Nonnull  private List<AiTemplatesList200ResponseSkillSetsInner> skillSets = new ArrayList<>();

  public static final String JSON_PROPERTY_KNOWLEDGE_BASES = "knowledgeBases";
  @javax.annotation.Nonnull  private List<AiTemplatesList200ResponseSkillSetsInner> knowledgeBases = new ArrayList<>();

  public AiTemplatesList200Response() {
  }


  public AiTemplatesList200Response agents(@javax.annotation.Nonnull List<AiTemplatesList200ResponseAgentsInner> agents) {
    
    this.agents = agents;
    return this;
  }

  public AiTemplatesList200Response addAgentsItem(AiTemplatesList200ResponseAgentsInner agentsItem) {
    if (this.agents == null) {
      this.agents = new ArrayList<>();
    }
    this.agents.add(agentsItem);
    return this;
  }

  /**
   * Get agents
   * @return agents
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_AGENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiTemplatesList200ResponseAgentsInner> getAgents() {
    return agents;
  }


  @JsonProperty(value = JSON_PROPERTY_AGENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setAgents(@javax.annotation.Nonnull List<AiTemplatesList200ResponseAgentsInner> agents) {
    this.agents = agents;
  }

  public AiTemplatesList200Response skillSets(@javax.annotation.Nonnull List<AiTemplatesList200ResponseSkillSetsInner> skillSets) {
    
    this.skillSets = skillSets;
    return this;
  }

  public AiTemplatesList200Response addSkillSetsItem(AiTemplatesList200ResponseSkillSetsInner skillSetsItem) {
    if (this.skillSets == null) {
      this.skillSets = new ArrayList<>();
    }
    this.skillSets.add(skillSetsItem);
    return this;
  }

  /**
   * Get skillSets
   * @return skillSets
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_SKILL_SETS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiTemplatesList200ResponseSkillSetsInner> getSkillSets() {
    return skillSets;
  }


  @JsonProperty(value = JSON_PROPERTY_SKILL_SETS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSkillSets(@javax.annotation.Nonnull List<AiTemplatesList200ResponseSkillSetsInner> skillSets) {
    this.skillSets = skillSets;
  }

  public AiTemplatesList200Response knowledgeBases(@javax.annotation.Nonnull List<AiTemplatesList200ResponseSkillSetsInner> knowledgeBases) {
    
    this.knowledgeBases = knowledgeBases;
    return this;
  }

  public AiTemplatesList200Response addKnowledgeBasesItem(AiTemplatesList200ResponseSkillSetsInner knowledgeBasesItem) {
    if (this.knowledgeBases == null) {
      this.knowledgeBases = new ArrayList<>();
    }
    this.knowledgeBases.add(knowledgeBasesItem);
    return this;
  }

  /**
   * Get knowledgeBases
   * @return knowledgeBases
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_BASES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiTemplatesList200ResponseSkillSetsInner> getKnowledgeBases() {
    return knowledgeBases;
  }


  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGE_BASES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setKnowledgeBases(@javax.annotation.Nonnull List<AiTemplatesList200ResponseSkillSetsInner> knowledgeBases) {
    this.knowledgeBases = knowledgeBases;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiTemplatesList200Response aiTemplatesList200Response = (AiTemplatesList200Response) o;
    return Objects.equals(this.agents, aiTemplatesList200Response.agents) &&
        Objects.equals(this.skillSets, aiTemplatesList200Response.skillSets) &&
        Objects.equals(this.knowledgeBases, aiTemplatesList200Response.knowledgeBases);
  }

  @Override
  public int hashCode() {
    return Objects.hash(agents, skillSets, knowledgeBases);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiTemplatesList200Response {\n");
    sb.append("    agents: ").append(toIndentedString(agents)).append("\n");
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

    // add `agents` to the URL query string
    if (getAgents() != null) {
      for (int i = 0; i < getAgents().size(); i++) {
        if (getAgents().get(i) != null) {
          joiner.add(getAgents().get(i).toUrlQueryString(String.format("%sagents%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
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

    return joiner.toString();
  }

}

