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
import org.openapitools.jackson.nullable.JsonNullable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.openapitools.jackson.nullable.JsonNullable;
import java.util.NoSuchElementException;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * One user who cannot open some encrypted files of a private room yet.
 */
@JsonPropertyOrder({
  RoomMissingFileKeysDto.JSON_PROPERTY_USER_ID,
  RoomMissingFileKeysDto.JSON_PROPERTY_FILE_IDS,
  RoomMissingFileKeysDto.JSON_PROPERTY_IS_LINK
})

public class RoomMissingFileKeysDto {
  public static final String JSON_PROPERTY_USER_ID = "userId";
  @javax.annotation.Nonnull  private UUID userId;

  public static final String JSON_PROPERTY_FILE_IDS = "fileIds";
  @javax.annotation.Nullable  private List<Integer> fileIds;

  public static final String JSON_PROPERTY_IS_LINK = "isLink";
  @javax.annotation.Nullable  private JsonNullable<Boolean> isLink = JsonNullable.<Boolean>undefined();

  public RoomMissingFileKeysDto() {
  }


  public RoomMissingFileKeysDto userId(@javax.annotation.Nonnull UUID userId) {
    
    this.userId = userId;
    return this;
  }

  /**
   * The user the keys are missing for.
   * @return userId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_USER_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public UUID getUserId() {
    return userId;
  }


  @JsonProperty(value = JSON_PROPERTY_USER_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setUserId(@javax.annotation.Nonnull UUID userId) {
    this.userId = userId;
  }

  public RoomMissingFileKeysDto fileIds(@javax.annotation.Nullable List<Integer> fileIds) {
    
    this.fileIds = fileIds;
    return this;
  }

  public RoomMissingFileKeysDto addFileIdsItem(Integer fileIdsItem) {
    if (this.fileIds == null) {
      this.fileIds = new ArrayList<>();
    }
    this.fileIds.add(fileIdsItem);
    return this;
  }

  /**
   * The encrypted files that hold no key for this user, anywhere in the room. Never empty: a user who has every key  is not listed at all.
   * @return fileIds
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_FILE_IDS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<Integer> getFileIds() {
    return fileIds;
  }


  @JsonProperty(value = JSON_PROPERTY_FILE_IDS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setFileIds(@javax.annotation.Nullable List<Integer> fileIds) {
    this.fileIds = fileIds;
  }

  public RoomMissingFileKeysDto isLink(@javax.annotation.Nullable Boolean isLink) {
    this.isLink = JsonNullable.<Boolean>of(isLink);
    
    return this;
  }

  /**
   * True when `userId` is the id of an external link, not of a user. Its `fileIds` are then the encrypted files the  link opens that hold no wrap for it. The field is absent for a user.
   * @return isLink
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Boolean getIsLink() {
        return isLink.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_IS_LINK, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Boolean> getIsLink_JsonNullable() {
    return isLink;
  }
  
  @JsonProperty(JSON_PROPERTY_IS_LINK)
  public void setIsLink_JsonNullable(JsonNullable<Boolean> isLink) {
    this.isLink = isLink;
  }

  public void setIsLink(@javax.annotation.Nullable Boolean isLink) {
    this.isLink = JsonNullable.<Boolean>of(isLink);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RoomMissingFileKeysDto roomMissingFileKeysDto = (RoomMissingFileKeysDto) o;
    return Objects.equals(this.userId, roomMissingFileKeysDto.userId) &&
        Objects.equals(this.fileIds, roomMissingFileKeysDto.fileIds) &&
        equalsNullable(this.isLink, roomMissingFileKeysDto.isLink);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(userId, fileIds, hashCodeNullable(isLink));
  }

  private static <T> int hashCodeNullable(JsonNullable<T> a) {
    if (a == null) {
      return 1;
    }
    return a.isPresent() ? Arrays.deepHashCode(new Object[]{a.get()}) : 31;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RoomMissingFileKeysDto {\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    fileIds: ").append(toIndentedString(fileIds)).append("\n");
    sb.append("    isLink: ").append(toIndentedString(isLink)).append("\n");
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

    // add `userId` to the URL query string
    if (getUserId() != null) {
      try {
        joiner.add(String.format("%suserId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getUserId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `fileIds` to the URL query string
    if (getFileIds() != null) {
      for (int i = 0; i < getFileIds().size(); i++) {
        try {
          joiner.add(String.format("%sfileIds%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
              URLEncoder.encode(String.valueOf(getFileIds().get(i)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `isLink` to the URL query string
    if (getIsLink() != null) {
      try {
        joiner.add(String.format("%sisLink%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIsLink()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

