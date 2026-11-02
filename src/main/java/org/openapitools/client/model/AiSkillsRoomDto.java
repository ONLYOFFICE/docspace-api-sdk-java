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
import org.openapitools.client.model.AiSkillDto;
import org.openapitools.client.model.LogoDto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * An Instructions room with its skills.
 */
@JsonPropertyOrder({
  AiSkillsRoomDto.JSON_PROPERTY_ID,
  AiSkillsRoomDto.JSON_PROPERTY_TITLE,
  AiSkillsRoomDto.JSON_PROPERTY_LOGO,
  AiSkillsRoomDto.JSON_PROPERTY_SKILLS
})

public class AiSkillsRoomDto {
  public static final String JSON_PROPERTY_ID = "id";
  @javax.annotation.Nonnull  private Integer id;

  public static final String JSON_PROPERTY_TITLE = "title";
  @javax.annotation.Nullable  private String title;

  public static final String JSON_PROPERTY_LOGO = "logo";
  @javax.annotation.Nonnull  private LogoDto logo;

  public static final String JSON_PROPERTY_SKILLS = "skills";
  @javax.annotation.Nullable  private List<AiSkillDto> skills;

  public AiSkillsRoomDto() {
  }


  public AiSkillsRoomDto id(@javax.annotation.Nonnull Integer id) {
    
    this.id = id;
    return this;
  }

  /**
   * ID of the room.
   * @return id
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getId() {
    return id;
  }


  @JsonProperty(value = JSON_PROPERTY_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setId(@javax.annotation.Nonnull Integer id) {
    this.id = id;
  }

  public AiSkillsRoomDto title(@javax.annotation.Nullable String title) {
    
    this.title = title;
    return this;
  }

  /**
   * Room title.
   * @return title
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TITLE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getTitle() {
    return title;
  }


  @JsonProperty(value = JSON_PROPERTY_TITLE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTitle(@javax.annotation.Nullable String title) {
    this.title = title;
  }

  public AiSkillsRoomDto logo(@javax.annotation.Nonnull LogoDto logo) {
    
    this.logo = logo;
    return this;
  }

  /**
   * Room logo.
   * @return logo
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_LOGO, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public LogoDto getLogo() {
    return logo;
  }


  @JsonProperty(value = JSON_PROPERTY_LOGO, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setLogo(@javax.annotation.Nonnull LogoDto logo) {
    this.logo = logo;
  }

  public AiSkillsRoomDto skills(@javax.annotation.Nullable List<AiSkillDto> skills) {
    
    this.skills = skills;
    return this;
  }

  public AiSkillsRoomDto addSkillsItem(AiSkillDto skillsItem) {
    if (this.skills == null) {
      this.skills = new ArrayList<>();
    }
    this.skills.add(skillsItem);
    return this;
  }

  /**
   * Skills of the room, sorted by file title.
   * @return skills
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SKILLS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiSkillDto> getSkills() {
    return skills;
  }


  @JsonProperty(value = JSON_PROPERTY_SKILLS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSkills(@javax.annotation.Nullable List<AiSkillDto> skills) {
    this.skills = skills;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiSkillsRoomDto aiSkillsRoomDto = (AiSkillsRoomDto) o;
    return Objects.equals(this.id, aiSkillsRoomDto.id) &&
        Objects.equals(this.title, aiSkillsRoomDto.title) &&
        Objects.equals(this.logo, aiSkillsRoomDto.logo) &&
        Objects.equals(this.skills, aiSkillsRoomDto.skills);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, title, logo, skills);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiSkillsRoomDto {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    logo: ").append(toIndentedString(logo)).append("\n");
    sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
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

    // add `title` to the URL query string
    if (getTitle() != null) {
      try {
        joiner.add(String.format("%stitle%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTitle()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `logo` to the URL query string
    if (getLogo() != null) {
      joiner.add(getLogo().toUrlQueryString(prefix + "logo" + suffix));
    }

    // add `skills` to the URL query string
    if (getSkills() != null) {
      for (int i = 0; i < getSkills().size(); i++) {
        if (getSkills().get(i) != null) {
          joiner.add(getSkills().get(i).toUrlQueryString(String.format("%sskills%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }

}

