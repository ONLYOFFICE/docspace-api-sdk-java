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
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * The outcome of issuing file keys.
 */
@JsonPropertyOrder({
  FileKeysWrittenDto.JSON_PROPERTY_SKIPPED_USER_IDS
})

public class FileKeysWrittenDto {
  public static final String JSON_PROPERTY_SKIPPED_USER_IDS = "skippedUserIds";
  @javax.annotation.Nullable  private List<UUID> skippedUserIds;

  public FileKeysWrittenDto() {
  }


  public FileKeysWrittenDto skippedUserIds(@javax.annotation.Nullable List<UUID> skippedUserIds) {
    
    this.skippedUserIds = skippedUserIds;
    return this;
  }

  public FileKeysWrittenDto addSkippedUserIdsItem(UUID skippedUserIdsItem) {
    if (this.skippedUserIds == null) {
      this.skippedUserIds = new ArrayList<>();
    }
    this.skippedUserIds.add(skippedUserIdsItem);
    return this;
  }

  /**
   * The recipients whose key was not stored, because they can no longer read the file. Empty when every key was  stored.
   * @return skippedUserIds
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SKIPPED_USER_IDS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<UUID> getSkippedUserIds() {
    return skippedUserIds;
  }


  @JsonProperty(value = JSON_PROPERTY_SKIPPED_USER_IDS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSkippedUserIds(@javax.annotation.Nullable List<UUID> skippedUserIds) {
    this.skippedUserIds = skippedUserIds;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FileKeysWrittenDto fileKeysWrittenDto = (FileKeysWrittenDto) o;
    return Objects.equals(this.skippedUserIds, fileKeysWrittenDto.skippedUserIds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(skippedUserIds);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FileKeysWrittenDto {\n");
    sb.append("    skippedUserIds: ").append(toIndentedString(skippedUserIds)).append("\n");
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

    // add `skippedUserIds` to the URL query string
    if (getSkippedUserIds() != null) {
      for (int i = 0; i < getSkippedUserIds().size(); i++) {
        if (getSkippedUserIds().get(i) != null) {
          try {
            joiner.add(String.format("%sskippedUserIds%s%s=%s", prefix, suffix,
                "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
                URLEncoder.encode(String.valueOf(getSkippedUserIds().get(i)), "UTF-8").replaceAll("\\+", "%20")));
          } catch (UnsupportedEncodingException e) {
            // Should never happen, UTF-8 is always supported
            throw new RuntimeException(e);
          }
        }
      }
    }

    return joiner.toString();
  }

}

