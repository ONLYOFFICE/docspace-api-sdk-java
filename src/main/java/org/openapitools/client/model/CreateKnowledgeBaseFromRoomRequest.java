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

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * The parameters of a knowledge base made from a room.
 */
@JsonPropertyOrder({
  CreateKnowledgeBaseFromRoomRequest.JSON_PROPERTY_TITLE,
  CreateKnowledgeBaseFromRoomRequest.JSON_PROPERTY_CONFIRM_PROTECTED
})

public class CreateKnowledgeBaseFromRoomRequest {
  public static final String JSON_PROPERTY_TITLE = "title";
  @javax.annotation.Nullable  private String title;

  public static final String JSON_PROPERTY_CONFIRM_PROTECTED = "confirmProtected";
  @javax.annotation.Nullable  private Boolean confirmProtected;

  public CreateKnowledgeBaseFromRoomRequest() {
  }


  public CreateKnowledgeBaseFromRoomRequest title(@javax.annotation.Nullable String title) {
    
    this.title = title;
    return this;
  }

  /**
   * The name of the knowledge base to create. The title of the source room is not reused, so pass it here to keep  it; a blank value is rejected.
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

  public CreateKnowledgeBaseFromRoomRequest confirmProtected(@javax.annotation.Nullable Boolean confirmProtected) {
    
    this.confirmProtected = confirmProtected;
    return this;
  }

  /**
   * Confirms that the knowledge base may be made from a room that protects its content, as `protected` of  `GET api/2.0/files/rooms/{id}/knowledgebase/summary` shows. True starts the job for such a room; false or no  value makes the call refuse it. The value is ignored for a room that is not protected.
   * @return confirmProtected
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CONFIRM_PROTECTED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getConfirmProtected() {
    return confirmProtected;
  }


  @JsonProperty(value = JSON_PROPERTY_CONFIRM_PROTECTED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setConfirmProtected(@javax.annotation.Nullable Boolean confirmProtected) {
    this.confirmProtected = confirmProtected;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateKnowledgeBaseFromRoomRequest createKnowledgeBaseFromRoomRequest = (CreateKnowledgeBaseFromRoomRequest) o;
    return Objects.equals(this.title, createKnowledgeBaseFromRoomRequest.title) &&
        Objects.equals(this.confirmProtected, createKnowledgeBaseFromRoomRequest.confirmProtected);
  }

  @Override
  public int hashCode() {
    return Objects.hash(title, confirmProtected);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateKnowledgeBaseFromRoomRequest {\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    confirmProtected: ").append(toIndentedString(confirmProtected)).append("\n");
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

    // add `title` to the URL query string
    if (getTitle() != null) {
      try {
        joiner.add(String.format("%stitle%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTitle()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `confirmProtected` to the URL query string
    if (getConfirmProtected() != null) {
      try {
        joiner.add(String.format("%sconfirmProtected%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getConfirmProtected()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

