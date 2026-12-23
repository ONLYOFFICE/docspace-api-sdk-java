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
 * The quota of a portal and how much of it is used.
 */
@JsonPropertyOrder({
  QuotaUsageDto.JSON_PROPERTY_TENANT_ID,
  QuotaUsageDto.JSON_PROPERTY_TENANT_ALIAS,
  QuotaUsageDto.JSON_PROPERTY_TENANT_DOMAIN,
  QuotaUsageDto.JSON_PROPERTY_STORAGE_SIZE,
  QuotaUsageDto.JSON_PROPERTY_USED_SIZE,
  QuotaUsageDto.JSON_PROPERTY_MAX_ROOM_ADMINS_COUNT,
  QuotaUsageDto.JSON_PROPERTY_ROOM_ADMIN_COUNT,
  QuotaUsageDto.JSON_PROPERTY_MAX_USERS,
  QuotaUsageDto.JSON_PROPERTY_USERS_COUNT,
  QuotaUsageDto.JSON_PROPERTY_MAX_ROOMS_COUNT,
  QuotaUsageDto.JSON_PROPERTY_ROOMS_COUNT,
  QuotaUsageDto.JSON_PROPERTY_MAX_A_I_AGENTS_COUNT,
  QuotaUsageDto.JSON_PROPERTY_AI_AGENTS_COUNT
})

public class QuotaUsageDto {
  public static final String JSON_PROPERTY_TENANT_ID = "tenantId";
  @javax.annotation.Nullable  private Integer tenantId;

  public static final String JSON_PROPERTY_TENANT_ALIAS = "tenantAlias";
  @javax.annotation.Nullable  private JsonNullable<String> tenantAlias = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_TENANT_DOMAIN = "tenantDomain";
  @javax.annotation.Nullable  private JsonNullable<String> tenantDomain = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_STORAGE_SIZE = "storageSize";
  @javax.annotation.Nullable  private Long storageSize;

  public static final String JSON_PROPERTY_USED_SIZE = "usedSize";
  @javax.annotation.Nullable  private Long usedSize;

  public static final String JSON_PROPERTY_MAX_ROOM_ADMINS_COUNT = "maxRoomAdminsCount";
  @javax.annotation.Nullable  private Integer maxRoomAdminsCount;

  public static final String JSON_PROPERTY_ROOM_ADMIN_COUNT = "roomAdminCount";
  @javax.annotation.Nullable  private Integer roomAdminCount;

  public static final String JSON_PROPERTY_MAX_USERS = "maxUsers";
  @javax.annotation.Nullable  private Long maxUsers;

  public static final String JSON_PROPERTY_USERS_COUNT = "usersCount";
  @javax.annotation.Nullable  private Long usersCount;

  public static final String JSON_PROPERTY_MAX_ROOMS_COUNT = "maxRoomsCount";
  @javax.annotation.Nullable  private Integer maxRoomsCount;

  public static final String JSON_PROPERTY_ROOMS_COUNT = "roomsCount";
  @javax.annotation.Nullable  private Integer roomsCount;

  public static final String JSON_PROPERTY_MAX_A_I_AGENTS_COUNT = "maxAIAgentsCount";
  @javax.annotation.Nullable  private Integer maxAIAgentsCount;

  public static final String JSON_PROPERTY_AI_AGENTS_COUNT = "aiAgentsCount";
  @javax.annotation.Nullable  private Integer aiAgentsCount;

  public QuotaUsageDto() {
  }


  public QuotaUsageDto tenantId(@javax.annotation.Nullable Integer tenantId) {
    
    this.tenantId = tenantId;
    return this;
  }

  /**
   * The ID of the portal.
   * @return tenantId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TENANT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getTenantId() {
    return tenantId;
  }


  @JsonProperty(value = JSON_PROPERTY_TENANT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTenantId(@javax.annotation.Nullable Integer tenantId) {
    this.tenantId = tenantId;
  }

  public QuotaUsageDto tenantAlias(@javax.annotation.Nullable String tenantAlias) {
    this.tenantAlias = JsonNullable.<String>of(tenantAlias);
    
    return this;
  }

  /**
   * The short name of the portal.
   * @return tenantAlias
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getTenantAlias() {
        return tenantAlias.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_TENANT_ALIAS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getTenantAlias_JsonNullable() {
    return tenantAlias;
  }
  
  @JsonProperty(JSON_PROPERTY_TENANT_ALIAS)
  public void setTenantAlias_JsonNullable(JsonNullable<String> tenantAlias) {
    this.tenantAlias = tenantAlias;
  }

  public void setTenantAlias(@javax.annotation.Nullable String tenantAlias) {
    this.tenantAlias = JsonNullable.<String>of(tenantAlias);
  }

  public QuotaUsageDto tenantDomain(@javax.annotation.Nullable String tenantDomain) {
    this.tenantDomain = JsonNullable.<String>of(tenantDomain);
    
    return this;
  }

  /**
   * The domain name of the portal: the custom domain if one is mapped to the portal.
   * @return tenantDomain
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getTenantDomain() {
        return tenantDomain.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_TENANT_DOMAIN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getTenantDomain_JsonNullable() {
    return tenantDomain;
  }
  
  @JsonProperty(JSON_PROPERTY_TENANT_DOMAIN)
  public void setTenantDomain_JsonNullable(JsonNullable<String> tenantDomain) {
    this.tenantDomain = tenantDomain;
  }

  public void setTenantDomain(@javax.annotation.Nullable String tenantDomain) {
    this.tenantDomain = JsonNullable.<String>of(tenantDomain);
  }

  public QuotaUsageDto storageSize(@javax.annotation.Nullable Long storageSize) {
    
    this.storageSize = storageSize;
    return this;
  }

  /**
   * The storage limit of the portal, in bytes. 9223372036854775807 if the plan sets no limit.
   * @return storageSize
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_STORAGE_SIZE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Long getStorageSize() {
    return storageSize;
  }


  @JsonProperty(value = JSON_PROPERTY_STORAGE_SIZE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStorageSize(@javax.annotation.Nullable Long storageSize) {
    this.storageSize = storageSize;
  }

  public QuotaUsageDto usedSize(@javax.annotation.Nullable Long usedSize) {
    
    this.usedSize = usedSize;
    return this;
  }

  /**
   * The storage the portal uses, in bytes.
   * @return usedSize
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_USED_SIZE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Long getUsedSize() {
    return usedSize;
  }


  @JsonProperty(value = JSON_PROPERTY_USED_SIZE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUsedSize(@javax.annotation.Nullable Long usedSize) {
    this.usedSize = usedSize;
  }

  public QuotaUsageDto maxRoomAdminsCount(@javax.annotation.Nullable Integer maxRoomAdminsCount) {
    
    this.maxRoomAdminsCount = maxRoomAdminsCount;
    return this;
  }

  /**
   * The largest allowed number of paid users: the owner, DocSpace admins and room admins.  2147483647 if the plan sets no limit.
   * @return maxRoomAdminsCount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_MAX_ROOM_ADMINS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getMaxRoomAdminsCount() {
    return maxRoomAdminsCount;
  }


  @JsonProperty(value = JSON_PROPERTY_MAX_ROOM_ADMINS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMaxRoomAdminsCount(@javax.annotation.Nullable Integer maxRoomAdminsCount) {
    this.maxRoomAdminsCount = maxRoomAdminsCount;
  }

  public QuotaUsageDto roomAdminCount(@javax.annotation.Nullable Integer roomAdminCount) {
    
    this.roomAdminCount = roomAdminCount;
    return this;
  }

  /**
   * The number of paid users: the owner, DocSpace admins and room admins. Disabled accounts are not counted.
   * @return roomAdminCount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ROOM_ADMIN_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getRoomAdminCount() {
    return roomAdminCount;
  }


  @JsonProperty(value = JSON_PROPERTY_ROOM_ADMIN_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRoomAdminCount(@javax.annotation.Nullable Integer roomAdminCount) {
    this.roomAdminCount = roomAdminCount;
  }

  public QuotaUsageDto maxUsers(@javax.annotation.Nullable Long maxUsers) {
    
    this.maxUsers = maxUsers;
    return this;
  }

  /**
   * The largest allowed number of guests. -1 means no limit.
   * @return maxUsers
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_MAX_USERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Long getMaxUsers() {
    return maxUsers;
  }


  @JsonProperty(value = JSON_PROPERTY_MAX_USERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMaxUsers(@javax.annotation.Nullable Long maxUsers) {
    this.maxUsers = maxUsers;
  }

  public QuotaUsageDto usersCount(@javax.annotation.Nullable Long usersCount) {
    
    this.usersCount = usersCount;
    return this;
  }

  /**
   * The number of guests. Disabled accounts are not counted, and neither are accounts of the user type.
   * @return usersCount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_USERS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Long getUsersCount() {
    return usersCount;
  }


  @JsonProperty(value = JSON_PROPERTY_USERS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUsersCount(@javax.annotation.Nullable Long usersCount) {
    this.usersCount = usersCount;
  }

  public QuotaUsageDto maxRoomsCount(@javax.annotation.Nullable Integer maxRoomsCount) {
    
    this.maxRoomsCount = maxRoomsCount;
    return this;
  }

  /**
   * The largest allowed number of rooms. -1 means no limit.
   * @return maxRoomsCount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_MAX_ROOMS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getMaxRoomsCount() {
    return maxRoomsCount;
  }


  @JsonProperty(value = JSON_PROPERTY_MAX_ROOMS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMaxRoomsCount(@javax.annotation.Nullable Integer maxRoomsCount) {
    this.maxRoomsCount = maxRoomsCount;
  }

  public QuotaUsageDto roomsCount(@javax.annotation.Nullable Integer roomsCount) {
    
    this.roomsCount = roomsCount;
    return this;
  }

  /**
   * The number of rooms, form rooms and private rooms included.  Archived rooms, room templates and the rooms counted in `aiAgentsCount` are left out.
   * @return roomsCount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ROOMS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getRoomsCount() {
    return roomsCount;
  }


  @JsonProperty(value = JSON_PROPERTY_ROOMS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRoomsCount(@javax.annotation.Nullable Integer roomsCount) {
    this.roomsCount = roomsCount;
  }

  public QuotaUsageDto maxAIAgentsCount(@javax.annotation.Nullable Integer maxAIAgentsCount) {
    
    this.maxAIAgentsCount = maxAIAgentsCount;
    return this;
  }

  /**
   * The largest allowed value of `aiAgentsCount`. -1 means no limit.
   * @return maxAIAgentsCount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_MAX_A_I_AGENTS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getMaxAIAgentsCount() {
    return maxAIAgentsCount;
  }


  @JsonProperty(value = JSON_PROPERTY_MAX_A_I_AGENTS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMaxAIAgentsCount(@javax.annotation.Nullable Integer maxAIAgentsCount) {
    this.maxAIAgentsCount = maxAIAgentsCount;
  }

  public QuotaUsageDto aiAgentsCount(@javax.annotation.Nullable Integer aiAgentsCount) {
    
    this.aiAgentsCount = aiAgentsCount;
    return this;
  }

  /**
   * The number of AI projects, Knowledge rooms and Instructions rooms.  The agents of the AI Agents section are not counted.
   * @return aiAgentsCount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_AI_AGENTS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getAiAgentsCount() {
    return aiAgentsCount;
  }


  @JsonProperty(value = JSON_PROPERTY_AI_AGENTS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAiAgentsCount(@javax.annotation.Nullable Integer aiAgentsCount) {
    this.aiAgentsCount = aiAgentsCount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    QuotaUsageDto quotaUsageDto = (QuotaUsageDto) o;
    return Objects.equals(this.tenantId, quotaUsageDto.tenantId) &&
        equalsNullable(this.tenantAlias, quotaUsageDto.tenantAlias) &&
        equalsNullable(this.tenantDomain, quotaUsageDto.tenantDomain) &&
        Objects.equals(this.storageSize, quotaUsageDto.storageSize) &&
        Objects.equals(this.usedSize, quotaUsageDto.usedSize) &&
        Objects.equals(this.maxRoomAdminsCount, quotaUsageDto.maxRoomAdminsCount) &&
        Objects.equals(this.roomAdminCount, quotaUsageDto.roomAdminCount) &&
        Objects.equals(this.maxUsers, quotaUsageDto.maxUsers) &&
        Objects.equals(this.usersCount, quotaUsageDto.usersCount) &&
        Objects.equals(this.maxRoomsCount, quotaUsageDto.maxRoomsCount) &&
        Objects.equals(this.roomsCount, quotaUsageDto.roomsCount) &&
        Objects.equals(this.maxAIAgentsCount, quotaUsageDto.maxAIAgentsCount) &&
        Objects.equals(this.aiAgentsCount, quotaUsageDto.aiAgentsCount);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(tenantId, hashCodeNullable(tenantAlias), hashCodeNullable(tenantDomain), storageSize, usedSize, maxRoomAdminsCount, roomAdminCount, maxUsers, usersCount, maxRoomsCount, roomsCount, maxAIAgentsCount, aiAgentsCount);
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
    sb.append("class QuotaUsageDto {\n");
    sb.append("    tenantId: ").append(toIndentedString(tenantId)).append("\n");
    sb.append("    tenantAlias: ").append(toIndentedString(tenantAlias)).append("\n");
    sb.append("    tenantDomain: ").append(toIndentedString(tenantDomain)).append("\n");
    sb.append("    storageSize: ").append(toIndentedString(storageSize)).append("\n");
    sb.append("    usedSize: ").append(toIndentedString(usedSize)).append("\n");
    sb.append("    maxRoomAdminsCount: ").append(toIndentedString(maxRoomAdminsCount)).append("\n");
    sb.append("    roomAdminCount: ").append(toIndentedString(roomAdminCount)).append("\n");
    sb.append("    maxUsers: ").append(toIndentedString(maxUsers)).append("\n");
    sb.append("    usersCount: ").append(toIndentedString(usersCount)).append("\n");
    sb.append("    maxRoomsCount: ").append(toIndentedString(maxRoomsCount)).append("\n");
    sb.append("    roomsCount: ").append(toIndentedString(roomsCount)).append("\n");
    sb.append("    maxAIAgentsCount: ").append(toIndentedString(maxAIAgentsCount)).append("\n");
    sb.append("    aiAgentsCount: ").append(toIndentedString(aiAgentsCount)).append("\n");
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

    // add `tenantId` to the URL query string
    if (getTenantId() != null) {
      try {
        joiner.add(String.format("%stenantId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTenantId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `tenantAlias` to the URL query string
    if (getTenantAlias() != null) {
      try {
        joiner.add(String.format("%stenantAlias%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTenantAlias()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `tenantDomain` to the URL query string
    if (getTenantDomain() != null) {
      try {
        joiner.add(String.format("%stenantDomain%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTenantDomain()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `storageSize` to the URL query string
    if (getStorageSize() != null) {
      try {
        joiner.add(String.format("%sstorageSize%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getStorageSize()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `usedSize` to the URL query string
    if (getUsedSize() != null) {
      try {
        joiner.add(String.format("%susedSize%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getUsedSize()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `maxRoomAdminsCount` to the URL query string
    if (getMaxRoomAdminsCount() != null) {
      try {
        joiner.add(String.format("%smaxRoomAdminsCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getMaxRoomAdminsCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `roomAdminCount` to the URL query string
    if (getRoomAdminCount() != null) {
      try {
        joiner.add(String.format("%sroomAdminCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRoomAdminCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `maxUsers` to the URL query string
    if (getMaxUsers() != null) {
      try {
        joiner.add(String.format("%smaxUsers%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getMaxUsers()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `usersCount` to the URL query string
    if (getUsersCount() != null) {
      try {
        joiner.add(String.format("%susersCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getUsersCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `maxRoomsCount` to the URL query string
    if (getMaxRoomsCount() != null) {
      try {
        joiner.add(String.format("%smaxRoomsCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getMaxRoomsCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `roomsCount` to the URL query string
    if (getRoomsCount() != null) {
      try {
        joiner.add(String.format("%sroomsCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRoomsCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `maxAIAgentsCount` to the URL query string
    if (getMaxAIAgentsCount() != null) {
      try {
        joiner.add(String.format("%smaxAIAgentsCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getMaxAIAgentsCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `aiAgentsCount` to the URL query string
    if (getAiAgentsCount() != null) {
      try {
        joiner.add(String.format("%saiAgentsCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAiAgentsCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

