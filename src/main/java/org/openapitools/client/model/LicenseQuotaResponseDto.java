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
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import org.openapitools.client.model.DocumentServerLicenseDto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * The use of the Document Server license.
 */
@JsonPropertyOrder({
  LicenseQuotaResponseDto.JSON_PROPERTY_USER_QUOTA,
  LicenseQuotaResponseDto.JSON_PROPERTY_LICENSE,
  LicenseQuotaResponseDto.JSON_PROPERTY_TOTAL_USERS,
  LicenseQuotaResponseDto.JSON_PROPERTY_PORTAL_USERS,
  LicenseQuotaResponseDto.JSON_PROPERTY_EXTERNAL_USERS,
  LicenseQuotaResponseDto.JSON_PROPERTY_LICENSE_TYPE_BY_USERS
})

public class LicenseQuotaResponseDto {
  public static final String JSON_PROPERTY_USER_QUOTA = "userQuota";
  @javax.annotation.Nullable  private Map<String, OffsetDateTime> userQuota = new HashMap<>();

  public static final String JSON_PROPERTY_LICENSE = "license";
  @javax.annotation.Nullable  private DocumentServerLicenseDto license;

  public static final String JSON_PROPERTY_TOTAL_USERS = "totalUsers";
  @javax.annotation.Nullable  private Integer totalUsers;

  public static final String JSON_PROPERTY_PORTAL_USERS = "portalUsers";
  @javax.annotation.Nullable  private Integer portalUsers;

  public static final String JSON_PROPERTY_EXTERNAL_USERS = "externalUsers";
  @javax.annotation.Nullable  private Integer externalUsers;

  public static final String JSON_PROPERTY_LICENSE_TYPE_BY_USERS = "licenseTypeByUsers";
  @javax.annotation.Nullable  private Boolean licenseTypeByUsers;

  public LicenseQuotaResponseDto() {
  }


  public LicenseQuotaResponseDto userQuota(@javax.annotation.Nullable Map<String, OffsetDateTime> userQuota) {
    
    this.userQuota = userQuota;
    return this;
  }

  public LicenseQuotaResponseDto putUserQuotaItem(String key, OffsetDateTime userQuotaItem) {
    if (this.userQuota == null) {
      this.userQuota = new HashMap<>();
    }
    this.userQuota.put(key, userQuotaItem);
    return this;
  }

  /**
   * The users that take a place in the license: the user ID and the date when the place becomes free, in UTC.  Empty if there are none or the Document Server gave no data.
   * @return userQuota
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_USER_QUOTA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Map<String, OffsetDateTime> getUserQuota() {
    return userQuota;
  }


  @JsonProperty(value = JSON_PROPERTY_USER_QUOTA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUserQuota(@javax.annotation.Nullable Map<String, OffsetDateTime> userQuota) {
    this.userQuota = userQuota;
  }

  public LicenseQuotaResponseDto license(@javax.annotation.Nullable DocumentServerLicenseDto license) {
    
    this.license = license;
    return this;
  }

  /**
   * The Document Server license. Missing if the Document Server gave no license data.
   * @return license
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LICENSE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public DocumentServerLicenseDto getLicense() {
    return license;
  }


  @JsonProperty(value = JSON_PROPERTY_LICENSE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLicense(@javax.annotation.Nullable DocumentServerLicenseDto license) {
    this.license = license;
  }

  public LicenseQuotaResponseDto totalUsers(@javax.annotation.Nullable Integer totalUsers) {
    
    this.totalUsers = totalUsers;
    return this;
  }

  /**
   * The number of entries in `userQuota`.
   * @return totalUsers
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TOTAL_USERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getTotalUsers() {
    return totalUsers;
  }


  @JsonProperty(value = JSON_PROPERTY_TOTAL_USERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTotalUsers(@javax.annotation.Nullable Integer totalUsers) {
    this.totalUsers = totalUsers;
  }

  public LicenseQuotaResponseDto portalUsers(@javax.annotation.Nullable Integer portalUsers) {
    
    this.portalUsers = portalUsers;
    return this;
  }

  /**
   * The number of `userQuota` entries whose ID is a GUID, as the IDs of portal accounts are.
   * @return portalUsers
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PORTAL_USERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getPortalUsers() {
    return portalUsers;
  }


  @JsonProperty(value = JSON_PROPERTY_PORTAL_USERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPortalUsers(@javax.annotation.Nullable Integer portalUsers) {
    this.portalUsers = portalUsers;
  }

  public LicenseQuotaResponseDto externalUsers(@javax.annotation.Nullable Integer externalUsers) {
    
    this.externalUsers = externalUsers;
    return this;
  }

  /**
   * The number of `userQuota` entries with any other ID, such as anonymous users of an external link.
   * @return externalUsers
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_EXTERNAL_USERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getExternalUsers() {
    return externalUsers;
  }


  @JsonProperty(value = JSON_PROPERTY_EXTERNAL_USERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setExternalUsers(@javax.annotation.Nullable Integer externalUsers) {
    this.externalUsers = externalUsers;
  }

  public LicenseQuotaResponseDto licenseTypeByUsers(@javax.annotation.Nullable Boolean licenseTypeByUsers) {
    
    this.licenseTypeByUsers = licenseTypeByUsers;
    return this;
  }

  /**
   * True if the license sets a number of users and no number of connections. False in every other case,  also when there is no license data.
   * @return licenseTypeByUsers
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LICENSE_TYPE_BY_USERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getLicenseTypeByUsers() {
    return licenseTypeByUsers;
  }


  @JsonProperty(value = JSON_PROPERTY_LICENSE_TYPE_BY_USERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLicenseTypeByUsers(@javax.annotation.Nullable Boolean licenseTypeByUsers) {
    this.licenseTypeByUsers = licenseTypeByUsers;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LicenseQuotaResponseDto licenseQuotaResponseDto = (LicenseQuotaResponseDto) o;
    return Objects.equals(this.userQuota, licenseQuotaResponseDto.userQuota) &&
        Objects.equals(this.license, licenseQuotaResponseDto.license) &&
        Objects.equals(this.totalUsers, licenseQuotaResponseDto.totalUsers) &&
        Objects.equals(this.portalUsers, licenseQuotaResponseDto.portalUsers) &&
        Objects.equals(this.externalUsers, licenseQuotaResponseDto.externalUsers) &&
        Objects.equals(this.licenseTypeByUsers, licenseQuotaResponseDto.licenseTypeByUsers);
  }

  @Override
  public int hashCode() {
    return Objects.hash(userQuota, license, totalUsers, portalUsers, externalUsers, licenseTypeByUsers);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class LicenseQuotaResponseDto {\n");
    sb.append("    userQuota: ").append(toIndentedString(userQuota)).append("\n");
    sb.append("    license: ").append(toIndentedString(license)).append("\n");
    sb.append("    totalUsers: ").append(toIndentedString(totalUsers)).append("\n");
    sb.append("    portalUsers: ").append(toIndentedString(portalUsers)).append("\n");
    sb.append("    externalUsers: ").append(toIndentedString(externalUsers)).append("\n");
    sb.append("    licenseTypeByUsers: ").append(toIndentedString(licenseTypeByUsers)).append("\n");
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

    // add `userQuota` to the URL query string
    if (getUserQuota() != null) {
      for (String _key : getUserQuota().keySet()) {
        try {
          joiner.add(String.format("%suserQuota%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, _key, containerSuffix),
              getUserQuota().get(_key), URLEncoder.encode(String.valueOf(getUserQuota().get(_key)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `license` to the URL query string
    if (getLicense() != null) {
      joiner.add(getLicense().toUrlQueryString(prefix + "license" + suffix));
    }

    // add `totalUsers` to the URL query string
    if (getTotalUsers() != null) {
      try {
        joiner.add(String.format("%stotalUsers%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTotalUsers()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `portalUsers` to the URL query string
    if (getPortalUsers() != null) {
      try {
        joiner.add(String.format("%sportalUsers%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPortalUsers()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `externalUsers` to the URL query string
    if (getExternalUsers() != null) {
      try {
        joiner.add(String.format("%sexternalUsers%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getExternalUsers()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `licenseTypeByUsers` to the URL query string
    if (getLicenseTypeByUsers() != null) {
      try {
        joiner.add(String.format("%slicenseTypeByUsers%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLicenseTypeByUsers()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

