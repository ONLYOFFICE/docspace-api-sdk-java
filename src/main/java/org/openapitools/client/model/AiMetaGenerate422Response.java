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
import org.openapitools.client.model.AiErrorResponse;
import org.openapitools.client.model.AiMetaGenerate422ResponseAnyOf;
import org.openapitools.client.model.AiMetaGenerate422ResponseAnyOfSkippedInner;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * AiMetaGenerate422Response
 */
@JsonPropertyOrder({
  AiMetaGenerate422Response.JSON_PROPERTY_ERROR,
  AiMetaGenerate422Response.JSON_PROPERTY_SKIPPED
})
@JsonTypeName("aiMetaGenerate_422_response")

public class AiMetaGenerate422Response {
  public static final String JSON_PROPERTY_ERROR = "error";
  @javax.annotation.Nonnull  private String error;

  public static final String JSON_PROPERTY_SKIPPED = "skipped";
  @javax.annotation.Nonnull  private List<AiMetaGenerate422ResponseAnyOfSkippedInner> skipped = new ArrayList<>();

  public AiMetaGenerate422Response() {
  }


  public AiMetaGenerate422Response error(@javax.annotation.Nonnull String error) {
    
    this.error = error;
    return this;
  }

  /**
   * The error message, ready to be shown to the caller.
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

  public AiMetaGenerate422Response skipped(@javax.annotation.Nonnull List<AiMetaGenerate422ResponseAnyOfSkippedInner> skipped) {
    
    this.skipped = skipped;
    return this;
  }

  public AiMetaGenerate422Response addSkippedItem(AiMetaGenerate422ResponseAnyOfSkippedInner skippedItem) {
    if (this.skipped == null) {
      this.skipped = new ArrayList<>();
    }
    this.skipped.add(skippedItem);
    return this;
  }

  /**
   * The entries that were left out, each with the reason.
   * @return skipped
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_SKIPPED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiMetaGenerate422ResponseAnyOfSkippedInner> getSkipped() {
    return skipped;
  }


  @JsonProperty(value = JSON_PROPERTY_SKIPPED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSkipped(@javax.annotation.Nonnull List<AiMetaGenerate422ResponseAnyOfSkippedInner> skipped) {
    this.skipped = skipped;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiMetaGenerate422Response aiMetaGenerate422Response = (AiMetaGenerate422Response) o;
    return Objects.equals(this.error, aiMetaGenerate422Response.error) &&
        Objects.equals(this.skipped, aiMetaGenerate422Response.skipped);
  }

  @Override
  public int hashCode() {
    return Objects.hash(error, skipped);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiMetaGenerate422Response {\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    skipped: ").append(toIndentedString(skipped)).append("\n");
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

    // add `skipped` to the URL query string
    if (getSkipped() != null) {
      for (int i = 0; i < getSkipped().size(); i++) {
        if (getSkipped().get(i) != null) {
          joiner.add(getSkipped().get(i).toUrlQueryString(String.format("%sskipped%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }

}

