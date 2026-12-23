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
 * The files of a room that a knowledge base would leave out, by the reason.
 */
@JsonPropertyOrder({
  KnowledgeBaseSkippedFilesDto.JSON_PROPERTY_UNSUPPORTED_FORMAT,
  KnowledgeBaseSkippedFilesDto.JSON_PROPERTY_TOO_LARGE,
  KnowledgeBaseSkippedFilesDto.JSON_PROPERTY_NO_ACCESS
})

public class KnowledgeBaseSkippedFilesDto {
  public static final String JSON_PROPERTY_UNSUPPORTED_FORMAT = "unsupportedFormat";
  @javax.annotation.Nonnull  private Integer unsupportedFormat;

  public static final String JSON_PROPERTY_TOO_LARGE = "tooLarge";
  @javax.annotation.Nonnull  private Integer tooLarge;

  public static final String JSON_PROPERTY_NO_ACCESS = "noAccess";
  @javax.annotation.Nonnull  private Integer noAccess;

  public KnowledgeBaseSkippedFilesDto() {
  }


  public KnowledgeBaseSkippedFilesDto unsupportedFormat(@javax.annotation.Nonnull Integer unsupportedFormat) {
    
    this.unsupportedFormat = unsupportedFormat;
    return this;
  }

  /**
   * The number of files in a format that a knowledge base does not index.
   * @return unsupportedFormat
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_UNSUPPORTED_FORMAT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getUnsupportedFormat() {
    return unsupportedFormat;
  }


  @JsonProperty(value = JSON_PROPERTY_UNSUPPORTED_FORMAT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setUnsupportedFormat(@javax.annotation.Nonnull Integer unsupportedFormat) {
    this.unsupportedFormat = unsupportedFormat;
  }

  public KnowledgeBaseSkippedFilesDto tooLarge(@javax.annotation.Nonnull Integer tooLarge) {
    
    this.tooLarge = tooLarge;
    return this;
  }

  /**
   * The number of files in an indexed format that are over the size limit of a knowledge base.
   * @return tooLarge
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_TOO_LARGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getTooLarge() {
    return tooLarge;
  }


  @JsonProperty(value = JSON_PROPERTY_TOO_LARGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTooLarge(@javax.annotation.Nonnull Integer tooLarge) {
    this.tooLarge = tooLarge;
  }

  public KnowledgeBaseSkippedFilesDto noAccess(@javax.annotation.Nonnull Integer noAccess) {
    
    this.noAccess = noAccess;
    return this;
  }

  /**
   * The number of files the calling account may read in a room whose files it may not copy or download. They are  counted here whatever their format and size. A file the account may not read is not counted anywhere.
   * @return noAccess
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_NO_ACCESS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getNoAccess() {
    return noAccess;
  }


  @JsonProperty(value = JSON_PROPERTY_NO_ACCESS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setNoAccess(@javax.annotation.Nonnull Integer noAccess) {
    this.noAccess = noAccess;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    KnowledgeBaseSkippedFilesDto knowledgeBaseSkippedFilesDto = (KnowledgeBaseSkippedFilesDto) o;
    return Objects.equals(this.unsupportedFormat, knowledgeBaseSkippedFilesDto.unsupportedFormat) &&
        Objects.equals(this.tooLarge, knowledgeBaseSkippedFilesDto.tooLarge) &&
        Objects.equals(this.noAccess, knowledgeBaseSkippedFilesDto.noAccess);
  }

  @Override
  public int hashCode() {
    return Objects.hash(unsupportedFormat, tooLarge, noAccess);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class KnowledgeBaseSkippedFilesDto {\n");
    sb.append("    unsupportedFormat: ").append(toIndentedString(unsupportedFormat)).append("\n");
    sb.append("    tooLarge: ").append(toIndentedString(tooLarge)).append("\n");
    sb.append("    noAccess: ").append(toIndentedString(noAccess)).append("\n");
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

    // add `unsupportedFormat` to the URL query string
    if (getUnsupportedFormat() != null) {
      try {
        joiner.add(String.format("%sunsupportedFormat%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getUnsupportedFormat()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `tooLarge` to the URL query string
    if (getTooLarge() != null) {
      try {
        joiner.add(String.format("%stooLarge%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTooLarge()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `noAccess` to the URL query string
    if (getNoAccess() != null) {
      try {
        joiner.add(String.format("%snoAccess%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getNoAccess()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

