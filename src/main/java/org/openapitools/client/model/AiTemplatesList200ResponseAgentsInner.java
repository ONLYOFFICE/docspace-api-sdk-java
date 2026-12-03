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

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * An agent of the catalog.
 */
@JsonPropertyOrder({
  AiTemplatesList200ResponseAgentsInner.JSON_PROPERTY_ID,
  AiTemplatesList200ResponseAgentsInner.JSON_PROPERTY_KIND,
  AiTemplatesList200ResponseAgentsInner.JSON_PROPERTY_NAME,
  AiTemplatesList200ResponseAgentsInner.JSON_PROPERTY_DESCRIPTION,
  AiTemplatesList200ResponseAgentsInner.JSON_PROPERTY_CATEGORY,
  AiTemplatesList200ResponseAgentsInner.JSON_PROPERTY_COLOR,
  AiTemplatesList200ResponseAgentsInner.JSON_PROPERTY_COVER,
  AiTemplatesList200ResponseAgentsInner.JSON_PROPERTY_INSTRUCTIONS,
  AiTemplatesList200ResponseAgentsInner.JSON_PROPERTY_SKILLS,
  AiTemplatesList200ResponseAgentsInner.JSON_PROPERTY_KNOWLEDGES
})
@JsonTypeName("aiTemplatesList_200_response_agents_inner")

public class AiTemplatesList200ResponseAgentsInner {
  public static final String JSON_PROPERTY_ID = "id";
  @javax.annotation.Nonnull  private String id;

  /**
   * Gets or Sets kind
   */
  public enum KindEnum {
    AGENT(String.valueOf("agent"));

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

  public static final String JSON_PROPERTY_NAME = "name";
  @javax.annotation.Nonnull  private String name;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  @javax.annotation.Nonnull  private String description;

  public static final String JSON_PROPERTY_CATEGORY = "category";
  @javax.annotation.Nonnull  private String category;

  public static final String JSON_PROPERTY_COLOR = "color";
  @javax.annotation.Nullable  private String color;

  public static final String JSON_PROPERTY_COVER = "cover";
  @javax.annotation.Nullable  private String cover;

  public static final String JSON_PROPERTY_INSTRUCTIONS = "instructions";
  @javax.annotation.Nonnull  private String instructions;

  public static final String JSON_PROPERTY_SKILLS = "skills";
  @javax.annotation.Nonnull  private List<String> skills = new ArrayList<>();

  public static final String JSON_PROPERTY_KNOWLEDGES = "knowledges";
  @javax.annotation.Nonnull  private List<String> knowledges = new ArrayList<>();

  public AiTemplatesList200ResponseAgentsInner() {
  }


  public AiTemplatesList200ResponseAgentsInner id(@javax.annotation.Nonnull String id) {
    
    this.id = id;
    return this;
  }

  /**
   * The template's id: its path in the catalog.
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

  public AiTemplatesList200ResponseAgentsInner kind(@javax.annotation.Nonnull KindEnum kind) {
    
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

  public AiTemplatesList200ResponseAgentsInner name(@javax.annotation.Nonnull String name) {
    
    this.name = name;
    return this;
  }

  /**
   * Get name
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

  public AiTemplatesList200ResponseAgentsInner description(@javax.annotation.Nonnull String description) {
    
    this.description = description;
    return this;
  }

  /**
   * Get description
   * @return description
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_DESCRIPTION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getDescription() {
    return description;
  }


  @JsonProperty(value = JSON_PROPERTY_DESCRIPTION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDescription(@javax.annotation.Nonnull String description) {
    this.description = description;
  }

  public AiTemplatesList200ResponseAgentsInner category(@javax.annotation.Nonnull String category) {
    
    this.category = category;
    return this;
  }

  /**
   * The category the template is listed under.
   * @return category
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_CATEGORY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getCategory() {
    return category;
  }


  @JsonProperty(value = JSON_PROPERTY_CATEGORY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCategory(@javax.annotation.Nonnull String category) {
    this.category = category;
  }

  public AiTemplatesList200ResponseAgentsInner color(@javax.annotation.Nullable String color) {
    
    this.color = color;
    return this;
  }

  /**
   * The colour the room is drawn in, six hexadecimal digits without `#`, as `POST api/2.0/files/rooms` takes it.
   * @return color
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_COLOR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getColor() {
    return color;
  }


  @JsonProperty(value = JSON_PROPERTY_COLOR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setColor(@javax.annotation.Nullable String color) {
    this.color = color;
  }

  public AiTemplatesList200ResponseAgentsInner cover(@javax.annotation.Nullable String cover) {
    
    this.cover = cover;
    return this;
  }

  /**
   * The id of the built-in room cover drawn on the room, one of `GET api/2.0/files/rooms/covers`.
   * @return cover
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_COVER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getCover() {
    return cover;
  }


  @JsonProperty(value = JSON_PROPERTY_COVER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCover(@javax.annotation.Nullable String cover) {
    this.cover = cover;
  }

  public AiTemplatesList200ResponseAgentsInner instructions(@javax.annotation.Nonnull String instructions) {
    
    this.instructions = instructions;
    return this;
  }

  /**
   * The agent's instructions to the chat.
   * @return instructions
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_INSTRUCTIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getInstructions() {
    return instructions;
  }


  @JsonProperty(value = JSON_PROPERTY_INSTRUCTIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setInstructions(@javax.annotation.Nonnull String instructions) {
    this.instructions = instructions;
  }

  public AiTemplatesList200ResponseAgentsInner skills(@javax.annotation.Nonnull List<String> skills) {
    
    this.skills = skills;
    return this;
  }

  public AiTemplatesList200ResponseAgentsInner addSkillsItem(String skillsItem) {
    if (this.skills == null) {
      this.skills = new ArrayList<>();
    }
    this.skills.add(skillsItem);
    return this;
  }

  /**
   * The ids of the skill set templates the agent is linked to.
   * @return skills
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_SKILLS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<String> getSkills() {
    return skills;
  }


  @JsonProperty(value = JSON_PROPERTY_SKILLS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSkills(@javax.annotation.Nonnull List<String> skills) {
    this.skills = skills;
  }

  public AiTemplatesList200ResponseAgentsInner knowledges(@javax.annotation.Nonnull List<String> knowledges) {
    
    this.knowledges = knowledges;
    return this;
  }

  public AiTemplatesList200ResponseAgentsInner addKnowledgesItem(String knowledgesItem) {
    if (this.knowledges == null) {
      this.knowledges = new ArrayList<>();
    }
    this.knowledges.add(knowledgesItem);
    return this;
  }

  /**
   * The ids of the knowledge base templates the agent is linked to.
   * @return knowledges
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<String> getKnowledges() {
    return knowledges;
  }


  @JsonProperty(value = JSON_PROPERTY_KNOWLEDGES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setKnowledges(@javax.annotation.Nonnull List<String> knowledges) {
    this.knowledges = knowledges;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiTemplatesList200ResponseAgentsInner aiTemplatesList200ResponseAgentsInner = (AiTemplatesList200ResponseAgentsInner) o;
    return Objects.equals(this.id, aiTemplatesList200ResponseAgentsInner.id) &&
        Objects.equals(this.kind, aiTemplatesList200ResponseAgentsInner.kind) &&
        Objects.equals(this.name, aiTemplatesList200ResponseAgentsInner.name) &&
        Objects.equals(this.description, aiTemplatesList200ResponseAgentsInner.description) &&
        Objects.equals(this.category, aiTemplatesList200ResponseAgentsInner.category) &&
        Objects.equals(this.color, aiTemplatesList200ResponseAgentsInner.color) &&
        Objects.equals(this.cover, aiTemplatesList200ResponseAgentsInner.cover) &&
        Objects.equals(this.instructions, aiTemplatesList200ResponseAgentsInner.instructions) &&
        Objects.equals(this.skills, aiTemplatesList200ResponseAgentsInner.skills) &&
        Objects.equals(this.knowledges, aiTemplatesList200ResponseAgentsInner.knowledges);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, kind, name, description, category, color, cover, instructions, skills, knowledges);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiTemplatesList200ResponseAgentsInner {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    color: ").append(toIndentedString(color)).append("\n");
    sb.append("    cover: ").append(toIndentedString(cover)).append("\n");
    sb.append("    instructions: ").append(toIndentedString(instructions)).append("\n");
    sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
    sb.append("    knowledges: ").append(toIndentedString(knowledges)).append("\n");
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

    // add `id` to the URL query string
    if (getId() != null) {
      try {
        joiner.add(String.format("%sid%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `kind` to the URL query string
    if (getKind() != null) {
      try {
        joiner.add(String.format("%skind%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getKind()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `name` to the URL query string
    if (getName() != null) {
      try {
        joiner.add(String.format("%sname%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getName()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `description` to the URL query string
    if (getDescription() != null) {
      try {
        joiner.add(String.format("%sdescription%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getDescription()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `category` to the URL query string
    if (getCategory() != null) {
      try {
        joiner.add(String.format("%scategory%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCategory()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `color` to the URL query string
    if (getColor() != null) {
      try {
        joiner.add(String.format("%scolor%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getColor()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `cover` to the URL query string
    if (getCover() != null) {
      try {
        joiner.add(String.format("%scover%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCover()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `instructions` to the URL query string
    if (getInstructions() != null) {
      try {
        joiner.add(String.format("%sinstructions%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getInstructions()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `skills` to the URL query string
    if (getSkills() != null) {
      for (int i = 0; i < getSkills().size(); i++) {
        try {
          joiner.add(String.format("%sskills%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
              URLEncoder.encode(String.valueOf(getSkills().get(i)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `knowledges` to the URL query string
    if (getKnowledges() != null) {
      for (int i = 0; i < getKnowledges().size(); i++) {
        try {
          joiner.add(String.format("%sknowledges%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
              URLEncoder.encode(String.valueOf(getKnowledges().get(i)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    return joiner.toString();
  }

}

