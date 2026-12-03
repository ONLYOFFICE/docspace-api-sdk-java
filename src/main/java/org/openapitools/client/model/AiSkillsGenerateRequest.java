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
import org.openapitools.client.model.AiSkillsGenerateRequestDestId;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * AiSkillsGenerateRequest
 */
@JsonPropertyOrder({
  AiSkillsGenerateRequest.JSON_PROPERTY_DEST_ID,
  AiSkillsGenerateRequest.JSON_PROPERTY_TITLE,
  AiSkillsGenerateRequest.JSON_PROPERTY_DESCRIPTION
})

public class AiSkillsGenerateRequest {
  public static final String JSON_PROPERTY_DEST_ID = "destId";
  @javax.annotation.Nonnull  private AiSkillsGenerateRequestDestId destId;

  public static final String JSON_PROPERTY_TITLE = "title";
  @javax.annotation.Nullable  private String title;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  @javax.annotation.Nonnull  private String description;

  public AiSkillsGenerateRequest() {
  }


  public AiSkillsGenerateRequest destId(@javax.annotation.Nonnull AiSkillsGenerateRequestDestId destId) {
    
    this.destId = destId;
    return this;
  }

  /**
   * Get destId
   * @return destId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_DEST_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public AiSkillsGenerateRequestDestId getDestId() {
    return destId;
  }


  @JsonProperty(value = JSON_PROPERTY_DEST_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDestId(@javax.annotation.Nonnull AiSkillsGenerateRequestDestId destId) {
    this.destId = destId;
  }

  public AiSkillsGenerateRequest title(@javax.annotation.Nullable String title) {
    
    this.title = title;
    return this;
  }

  /**
   * The skill's title, at most 64 characters; its kebab-case form is the skill's name. Optional: the model titles the skill when it is absent or empty.
   * @return title
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TITLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getTitle() {
    return title;
  }


  @JsonProperty(value = JSON_PROPERTY_TITLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTitle(@javax.annotation.Nullable String title) {
    this.title = title;
  }

  public AiSkillsGenerateRequest description(@javax.annotation.Nonnull String description) {
    
    this.description = description;
    return this;
  }

  /**
   * What the skill should do, at most 2000 characters; a specification for the model.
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

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiSkillsGenerateRequest aiSkillsGenerateRequest = (AiSkillsGenerateRequest) o;
    return Objects.equals(this.destId, aiSkillsGenerateRequest.destId) &&
        Objects.equals(this.title, aiSkillsGenerateRequest.title) &&
        Objects.equals(this.description, aiSkillsGenerateRequest.description);
  }

  @Override
  public int hashCode() {
    return Objects.hash(destId, title, description);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiSkillsGenerateRequest {\n");
    sb.append("    destId: ").append(toIndentedString(destId)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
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

    // add `destId` to the URL query string
    if (getDestId() != null) {
      joiner.add(getDestId().toUrlQueryString(prefix + "destId" + suffix));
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

    // add `description` to the URL query string
    if (getDescription() != null) {
      try {
        joiner.add(String.format("%sdescription%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getDescription()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

