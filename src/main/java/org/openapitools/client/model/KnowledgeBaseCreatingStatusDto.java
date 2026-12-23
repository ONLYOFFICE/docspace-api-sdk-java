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
 * The progress of the job that makes a knowledge base from a room.
 */
@JsonPropertyOrder({
  KnowledgeBaseCreatingStatusDto.JSON_PROPERTY_ID,
  KnowledgeBaseCreatingStatusDto.JSON_PROPERTY_SOURCE_ROOM_ID,
  KnowledgeBaseCreatingStatusDto.JSON_PROPERTY_ROOM_ID,
  KnowledgeBaseCreatingStatusDto.JSON_PROPERTY_PROGRESS,
  KnowledgeBaseCreatingStatusDto.JSON_PROPERTY_ERROR,
  KnowledgeBaseCreatingStatusDto.JSON_PROPERTY_IS_COMPLETED,
  KnowledgeBaseCreatingStatusDto.JSON_PROPERTY_COPIED_COUNT,
  KnowledgeBaseCreatingStatusDto.JSON_PROPERTY_SKIPPED_COUNT
})

public class KnowledgeBaseCreatingStatusDto {
  public static final String JSON_PROPERTY_ID = "id";
  @javax.annotation.Nullable  private String id;

  public static final String JSON_PROPERTY_SOURCE_ROOM_ID = "sourceRoomId";
  @javax.annotation.Nonnull  private Integer sourceRoomId;

  public static final String JSON_PROPERTY_ROOM_ID = "roomId";
  @javax.annotation.Nonnull  private Integer roomId;

  public static final String JSON_PROPERTY_PROGRESS = "progress";
  @javax.annotation.Nonnull  private Double progress;

  public static final String JSON_PROPERTY_ERROR = "error";
  @javax.annotation.Nullable  private JsonNullable<String> error = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_IS_COMPLETED = "isCompleted";
  @javax.annotation.Nonnull  private Boolean isCompleted;

  public static final String JSON_PROPERTY_COPIED_COUNT = "copiedCount";
  @javax.annotation.Nonnull  private Integer copiedCount;

  public static final String JSON_PROPERTY_SKIPPED_COUNT = "skippedCount";
  @javax.annotation.Nonnull  private Integer skippedCount;

  public KnowledgeBaseCreatingStatusDto() {
  }


  public KnowledgeBaseCreatingStatusDto id(@javax.annotation.Nullable String id) {
    
    this.id = id;
    return this;
  }

  /**
   * The ID of the job. Pass it as `id` to `GET api/2.0/files/rooms/knowledgebase/status` to read this job only.
   * @return id
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getId() {
    return id;
  }


  @JsonProperty(value = JSON_PROPERTY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setId(@javax.annotation.Nullable String id) {
    this.id = id;
  }

  public KnowledgeBaseCreatingStatusDto sourceRoomId(@javax.annotation.Nonnull Integer sourceRoomId) {
    
    this.sourceRoomId = sourceRoomId;
    return this;
  }

  /**
   * The ID of the room the job takes the files from.
   * @return sourceRoomId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_SOURCE_ROOM_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getSourceRoomId() {
    return sourceRoomId;
  }


  @JsonProperty(value = JSON_PROPERTY_SOURCE_ROOM_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSourceRoomId(@javax.annotation.Nonnull Integer sourceRoomId) {
    this.sourceRoomId = sourceRoomId;
  }

  public KnowledgeBaseCreatingStatusDto roomId(@javax.annotation.Nonnull Integer roomId) {
    
    this.roomId = roomId;
    return this;
  }

  /**
   * The ID of the knowledge base the job creates, or -1 when there is no such room.
   * @return roomId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_ROOM_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getRoomId() {
    return roomId;
  }


  @JsonProperty(value = JSON_PROPERTY_ROOM_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRoomId(@javax.annotation.Nonnull Integer roomId) {
    this.roomId = roomId;
  }

  public KnowledgeBaseCreatingStatusDto progress(@javax.annotation.Nonnull Double progress) {
    
    this.progress = progress;
    return this;
  }

  /**
   * How far the job has got, in percent. It grows with every file handled and reaches 100 only after a  successful job.
   * @return progress
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_PROGRESS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Double getProgress() {
    return progress;
  }


  @JsonProperty(value = JSON_PROPERTY_PROGRESS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setProgress(@javax.annotation.Nonnull Double progress) {
    this.progress = progress;
  }

  public KnowledgeBaseCreatingStatusDto error(@javax.annotation.Nullable String error) {
    this.error = JsonNullable.<String>of(error);
    
    return this;
  }

  /**
   * Why the job failed or stopped, as a text you can show to the user. Null while the job runs and after a  successful one.
   * @return error
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getError() {
        return error.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_ERROR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getError_JsonNullable() {
    return error;
  }
  
  @JsonProperty(JSON_PROPERTY_ERROR)
  public void setError_JsonNullable(JsonNullable<String> error) {
    this.error = error;
  }

  public void setError(@javax.annotation.Nullable String error) {
    this.error = JsonNullable.<String>of(error);
  }

  public KnowledgeBaseCreatingStatusDto isCompleted(@javax.annotation.Nonnull Boolean isCompleted) {
    
    this.isCompleted = isCompleted;
    return this;
  }

  /**
   * Whether the job has ended. True after a success and after a failure alike, so `error` tells the two apart.
   * @return isCompleted
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_IS_COMPLETED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Boolean getIsCompleted() {
    return isCompleted;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_COMPLETED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setIsCompleted(@javax.annotation.Nonnull Boolean isCompleted) {
    this.isCompleted = isCompleted;
  }

  public KnowledgeBaseCreatingStatusDto copiedCount(@javax.annotation.Nonnull Integer copiedCount) {
    
    this.copiedCount = copiedCount;
    return this;
  }

  /**
   * The number of files copied into the knowledge base so far.
   * @return copiedCount
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_COPIED_COUNT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getCopiedCount() {
    return copiedCount;
  }


  @JsonProperty(value = JSON_PROPERTY_COPIED_COUNT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCopiedCount(@javax.annotation.Nonnull Integer copiedCount) {
    this.copiedCount = copiedCount;
  }

  public KnowledgeBaseCreatingStatusDto skippedCount(@javax.annotation.Nonnull Integer skippedCount) {
    
    this.skippedCount = skippedCount;
    return this;
  }

  /**
   * The number of files of the room left out so far: those a knowledge base does not accept, those the caller  may not copy, and those whose copy failed.
   * @return skippedCount
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_SKIPPED_COUNT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getSkippedCount() {
    return skippedCount;
  }


  @JsonProperty(value = JSON_PROPERTY_SKIPPED_COUNT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSkippedCount(@javax.annotation.Nonnull Integer skippedCount) {
    this.skippedCount = skippedCount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    KnowledgeBaseCreatingStatusDto knowledgeBaseCreatingStatusDto = (KnowledgeBaseCreatingStatusDto) o;
    return Objects.equals(this.id, knowledgeBaseCreatingStatusDto.id) &&
        Objects.equals(this.sourceRoomId, knowledgeBaseCreatingStatusDto.sourceRoomId) &&
        Objects.equals(this.roomId, knowledgeBaseCreatingStatusDto.roomId) &&
        Objects.equals(this.progress, knowledgeBaseCreatingStatusDto.progress) &&
        equalsNullable(this.error, knowledgeBaseCreatingStatusDto.error) &&
        Objects.equals(this.isCompleted, knowledgeBaseCreatingStatusDto.isCompleted) &&
        Objects.equals(this.copiedCount, knowledgeBaseCreatingStatusDto.copiedCount) &&
        Objects.equals(this.skippedCount, knowledgeBaseCreatingStatusDto.skippedCount);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, sourceRoomId, roomId, progress, hashCodeNullable(error), isCompleted, copiedCount, skippedCount);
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
    sb.append("class KnowledgeBaseCreatingStatusDto {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    sourceRoomId: ").append(toIndentedString(sourceRoomId)).append("\n");
    sb.append("    roomId: ").append(toIndentedString(roomId)).append("\n");
    sb.append("    progress: ").append(toIndentedString(progress)).append("\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    isCompleted: ").append(toIndentedString(isCompleted)).append("\n");
    sb.append("    copiedCount: ").append(toIndentedString(copiedCount)).append("\n");
    sb.append("    skippedCount: ").append(toIndentedString(skippedCount)).append("\n");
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

    // add `sourceRoomId` to the URL query string
    if (getSourceRoomId() != null) {
      try {
        joiner.add(String.format("%ssourceRoomId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getSourceRoomId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `roomId` to the URL query string
    if (getRoomId() != null) {
      try {
        joiner.add(String.format("%sroomId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRoomId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `progress` to the URL query string
    if (getProgress() != null) {
      try {
        joiner.add(String.format("%sprogress%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getProgress()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `error` to the URL query string
    if (getError() != null) {
      try {
        joiner.add(String.format("%serror%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getError()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `isCompleted` to the URL query string
    if (getIsCompleted() != null) {
      try {
        joiner.add(String.format("%sisCompleted%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIsCompleted()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `copiedCount` to the URL query string
    if (getCopiedCount() != null) {
      try {
        joiner.add(String.format("%scopiedCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCopiedCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `skippedCount` to the URL query string
    if (getSkippedCount() != null) {
      try {
        joiner.add(String.format("%sskippedCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getSkippedCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

