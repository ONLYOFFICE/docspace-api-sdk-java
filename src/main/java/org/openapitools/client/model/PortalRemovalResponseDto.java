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
import org.openapitools.client.model.TenantResponseDto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * The result of a request to remove a portal.
 */
@JsonPropertyOrder({
  PortalRemovalResponseDto.JSON_PROPERTY_TENANT,
  PortalRemovalResponseDto.JSON_PROPERTY_REMOVED
})

public class PortalRemovalResponseDto {
  public static final String JSON_PROPERTY_TENANT = "tenant";
  @javax.annotation.Nullable  private TenantResponseDto tenant;

  public static final String JSON_PROPERTY_REMOVED = "removed";
  @javax.annotation.Nullable  private Boolean removed;

  public PortalRemovalResponseDto() {
  }


  public PortalRemovalResponseDto tenant(@javax.annotation.Nullable TenantResponseDto tenant) {
    
    this.tenant = tenant;
    return this;
  }

  /**
   * The portal the request names.
   * @return tenant
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TENANT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public TenantResponseDto getTenant() {
    return tenant;
  }


  @JsonProperty(value = JSON_PROPERTY_TENANT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTenant(@javax.annotation.Nullable TenantResponseDto tenant) {
    this.tenant = tenant;
  }

  public PortalRemovalResponseDto removed(@javax.annotation.Nullable Boolean removed) {
    
    this.removed = removed;
    return this;
  }

  /**
   * True if the portal is removed: its setup wizard was not completed yet. False if the portal still works  and was asked to send its owner a letter with the removal instructions. A failure to send is not reported.
   * @return removed
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_REMOVED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getRemoved() {
    return removed;
  }


  @JsonProperty(value = JSON_PROPERTY_REMOVED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRemoved(@javax.annotation.Nullable Boolean removed) {
    this.removed = removed;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PortalRemovalResponseDto portalRemovalResponseDto = (PortalRemovalResponseDto) o;
    return Objects.equals(this.tenant, portalRemovalResponseDto.tenant) &&
        Objects.equals(this.removed, portalRemovalResponseDto.removed);
  }

  @Override
  public int hashCode() {
    return Objects.hash(tenant, removed);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PortalRemovalResponseDto {\n");
    sb.append("    tenant: ").append(toIndentedString(tenant)).append("\n");
    sb.append("    removed: ").append(toIndentedString(removed)).append("\n");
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

    // add `tenant` to the URL query string
    if (getTenant() != null) {
      joiner.add(getTenant().toUrlQueryString(prefix + "tenant" + suffix));
    }

    // add `removed` to the URL query string
    if (getRemoved() != null) {
      try {
        joiner.add(String.format("%sremoved%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRemoved()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

