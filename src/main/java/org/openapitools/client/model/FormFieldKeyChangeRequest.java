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
 * A field whose key the user changed in the editor.
 */
@JsonPropertyOrder({
  FormFieldKeyChangeRequest.JSON_PROPERTY_OLD_KEY,
  FormFieldKeyChangeRequest.JSON_PROPERTY_NEW_KEY
})

public class FormFieldKeyChangeRequest {
  public static final String JSON_PROPERTY_OLD_KEY = "oldKey";
  @javax.annotation.Nonnull  private String oldKey;

  public static final String JSON_PROPERTY_NEW_KEY = "newKey";
  @javax.annotation.Nonnull  private String newKey;

  public FormFieldKeyChangeRequest() {
  }


  public FormFieldKeyChangeRequest oldKey(@javax.annotation.Nonnull String oldKey) {
    
    this.oldKey = oldKey;
    return this;
  }

  /**
   * The key the field had when the editor opened the form.
   * @return oldKey
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_OLD_KEY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getOldKey() {
    return oldKey;
  }


  @JsonProperty(value = JSON_PROPERTY_OLD_KEY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOldKey(@javax.annotation.Nonnull String oldKey) {
    this.oldKey = oldKey;
  }

  public FormFieldKeyChangeRequest newKey(@javax.annotation.Nonnull String newKey) {
    
    this.newKey = newKey;
    return this;
  }

  /**
   * The key the field has now.
   * @return newKey
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_NEW_KEY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getNewKey() {
    return newKey;
  }


  @JsonProperty(value = JSON_PROPERTY_NEW_KEY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setNewKey(@javax.annotation.Nonnull String newKey) {
    this.newKey = newKey;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FormFieldKeyChangeRequest formFieldKeyChangeRequest = (FormFieldKeyChangeRequest) o;
    return Objects.equals(this.oldKey, formFieldKeyChangeRequest.oldKey) &&
        Objects.equals(this.newKey, formFieldKeyChangeRequest.newKey);
  }

  @Override
  public int hashCode() {
    return Objects.hash(oldKey, newKey);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FormFieldKeyChangeRequest {\n");
    sb.append("    oldKey: ").append(toIndentedString(oldKey)).append("\n");
    sb.append("    newKey: ").append(toIndentedString(newKey)).append("\n");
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

    // add `oldKey` to the URL query string
    if (getOldKey() != null) {
      try {
        joiner.add(String.format("%soldKey%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getOldKey()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `newKey` to the URL query string
    if (getNewKey() != null) {
      try {
        joiner.add(String.format("%snewKey%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getNewKey()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

