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
import org.openapitools.client.model.DistributedTaskStatus;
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
 * The task progress response parameters.
 */
@JsonPropertyOrder({
  TaskProgressResponseDto.JSON_PROPERTY_ID,
  TaskProgressResponseDto.JSON_PROPERTY_ERROR,
  TaskProgressResponseDto.JSON_PROPERTY_PERCENTAGE,
  TaskProgressResponseDto.JSON_PROPERTY_IS_COMPLETED,
  TaskProgressResponseDto.JSON_PROPERTY_STATUS,
  TaskProgressResponseDto.JSON_PROPERTY_KEPT_PRIVATE_ROOM_IDS
})

public class TaskProgressResponseDto {
  public static final String JSON_PROPERTY_ID = "id";
  @javax.annotation.Nullable  private String id;

  public static final String JSON_PROPERTY_ERROR = "error";
  @javax.annotation.Nullable  private JsonNullable<String> error = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PERCENTAGE = "percentage";
  @javax.annotation.Nonnull  private Integer percentage;

  public static final String JSON_PROPERTY_IS_COMPLETED = "isCompleted";
  @javax.annotation.Nonnull  private Boolean isCompleted;

  public static final String JSON_PROPERTY_STATUS = "status";
  @javax.annotation.Nonnull  private DistributedTaskStatus status;

  public static final String JSON_PROPERTY_KEPT_PRIVATE_ROOM_IDS = "keptPrivateRoomIds";
  @javax.annotation.Nullable  private JsonNullable<List<Integer>> keptPrivateRoomIds = JsonNullable.<List<Integer>>undefined();

  public TaskProgressResponseDto() {
  }


  public TaskProgressResponseDto id(@javax.annotation.Nullable String id) {
    
    this.id = id;
    return this;
  }

  /**
   * The ID of the queued job. It identifies this run of the job and changes every time the job is started again.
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

  public TaskProgressResponseDto error(@javax.annotation.Nullable String error) {
    this.error = JsonNullable.<String>of(error);
    
    return this;
  }

  /**
   * The message of the error that stopped the job. It is empty while the job is running and after a job that  succeeded, and it is the only place where the reason for a failure is reported.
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

  public TaskProgressResponseDto percentage(@javax.annotation.Nonnull Integer percentage) {
    
    this.percentage = percentage;
    return this;
  }

  /**
   * The share of the job that is already done, from 0 to 100.
   * @return percentage
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_PERCENTAGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getPercentage() {
    return percentage;
  }


  @JsonProperty(value = JSON_PROPERTY_PERCENTAGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPercentage(@javax.annotation.Nonnull Integer percentage) {
    this.percentage = percentage;
  }

  public TaskProgressResponseDto isCompleted(@javax.annotation.Nonnull Boolean isCompleted) {
    
    this.isCompleted = isCompleted;
    return this;
  }

  /**
   * Specifies whether the job has stopped running. This is the field to poll: true means the job will not change  any more, whether it succeeded, failed or was cancelled, and `status` tells which of the three it is.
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

  public TaskProgressResponseDto status(@javax.annotation.Nonnull DistributedTaskStatus status) {
    
    this.status = status;
    return this;
  }

  /**
   * The state of the job: `Created` while it waits in the queue, `Running` while it works, `Completed` once it has  finished on its own, `Canceled` after a terminate operation, and `Failted` when it stopped on an error, in  which case `error` carries the reason.
   * @return status
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public DistributedTaskStatus getStatus() {
    return status;
  }


  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setStatus(@javax.annotation.Nonnull DistributedTaskStatus status) {
    this.status = status;
  }

  public TaskProgressResponseDto keptPrivateRoomIds(@javax.annotation.Nullable List<Integer> keptPrivateRoomIds) {
    this.keptPrivateRoomIds = JsonNullable.<List<Integer>>of(keptPrivateRoomIds);
    
    return this;
  }

  public TaskProgressResponseDto addKeptPrivateRoomIdsItem(Integer keptPrivateRoomIdsItem) {
    if (this.keptPrivateRoomIds == null || !this.keptPrivateRoomIds.isPresent()) {
      this.keptPrivateRoomIds = JsonNullable.<List<Integer>>of(new ArrayList<>());
    }
    try {
      this.keptPrivateRoomIds.get().add(keptPrivateRoomIdsItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * The IDs of the private rooms that a data deletion or transfer left with the account it took the data from. An  empty list means that every room moved. The field is absent while the job has not handed the rooms over yet, and  for a job that hands over no rooms.
   * @return keptPrivateRoomIds
   */
  @javax.annotation.Nullable  @JsonIgnore

  public List<Integer> getKeptPrivateRoomIds() {
        return keptPrivateRoomIds.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_KEPT_PRIVATE_ROOM_IDS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<Integer>> getKeptPrivateRoomIds_JsonNullable() {
    return keptPrivateRoomIds;
  }
  
  @JsonProperty(JSON_PROPERTY_KEPT_PRIVATE_ROOM_IDS)
  public void setKeptPrivateRoomIds_JsonNullable(JsonNullable<List<Integer>> keptPrivateRoomIds) {
    this.keptPrivateRoomIds = keptPrivateRoomIds;
  }

  public void setKeptPrivateRoomIds(@javax.annotation.Nullable List<Integer> keptPrivateRoomIds) {
    this.keptPrivateRoomIds = JsonNullable.<List<Integer>>of(keptPrivateRoomIds);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TaskProgressResponseDto taskProgressResponseDto = (TaskProgressResponseDto) o;
    return Objects.equals(this.id, taskProgressResponseDto.id) &&
        equalsNullable(this.error, taskProgressResponseDto.error) &&
        Objects.equals(this.percentage, taskProgressResponseDto.percentage) &&
        Objects.equals(this.isCompleted, taskProgressResponseDto.isCompleted) &&
        Objects.equals(this.status, taskProgressResponseDto.status) &&
        equalsNullable(this.keptPrivateRoomIds, taskProgressResponseDto.keptPrivateRoomIds);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, hashCodeNullable(error), percentage, isCompleted, status, hashCodeNullable(keptPrivateRoomIds));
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
    sb.append("class TaskProgressResponseDto {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    percentage: ").append(toIndentedString(percentage)).append("\n");
    sb.append("    isCompleted: ").append(toIndentedString(isCompleted)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    keptPrivateRoomIds: ").append(toIndentedString(keptPrivateRoomIds)).append("\n");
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

    // add `error` to the URL query string
    if (getError() != null) {
      try {
        joiner.add(String.format("%serror%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getError()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `percentage` to the URL query string
    if (getPercentage() != null) {
      try {
        joiner.add(String.format("%spercentage%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPercentage()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `status` to the URL query string
    if (getStatus() != null) {
      try {
        joiner.add(String.format("%sstatus%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getStatus()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `keptPrivateRoomIds` to the URL query string
    if (getKeptPrivateRoomIds() != null) {
      for (int i = 0; i < getKeptPrivateRoomIds().size(); i++) {
        try {
          joiner.add(String.format("%skeptPrivateRoomIds%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
              URLEncoder.encode(String.valueOf(getKeptPrivateRoomIds().get(i)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    return joiner.toString();
  }

}

