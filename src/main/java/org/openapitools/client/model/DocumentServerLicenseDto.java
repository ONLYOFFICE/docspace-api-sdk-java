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
 * The license of the Document Server.
 */
@JsonPropertyOrder({
  DocumentServerLicenseDto.JSON_PROPERTY_ORIGINAL_LICENSE,
  DocumentServerLicenseDto.JSON_PROPERTY_BRANDING,
  DocumentServerLicenseDto.JSON_PROPERTY_CUSTOMIZATION,
  DocumentServerLicenseDto.JSON_PROPERTY_TIME_LIMITED,
  DocumentServerLicenseDto.JSON_PROPERTY_START_DATE,
  DocumentServerLicenseDto.JSON_PROPERTY_END_DATE,
  DocumentServerLicenseDto.JSON_PROPERTY_TRIAL,
  DocumentServerLicenseDto.JSON_PROPERTY_CUSTOMER_ID,
  DocumentServerLicenseDto.JSON_PROPERTY_RESOURCE_KEY,
  DocumentServerLicenseDto.JSON_PROPERTY_USERS_COUNT,
  DocumentServerLicenseDto.JSON_PROPERTY_USERS_EXPIRE,
  DocumentServerLicenseDto.JSON_PROPERTY_CONNECTIONS,
  DocumentServerLicenseDto.JSON_PROPERTY_SIGNATURE,
  DocumentServerLicenseDto.JSON_PROPERTY_DOCSPACE_DEV,
  DocumentServerLicenseDto.JSON_PROPERTY_ADVANCED_API
})

public class DocumentServerLicenseDto {
  public static final String JSON_PROPERTY_ORIGINAL_LICENSE = "originalLicense";
  @javax.annotation.Nullable  private JsonNullable<String> originalLicense = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_BRANDING = "branding";
  @javax.annotation.Nullable  private Boolean branding;

  public static final String JSON_PROPERTY_CUSTOMIZATION = "customization";
  @javax.annotation.Nullable  private Boolean customization;

  public static final String JSON_PROPERTY_TIME_LIMITED = "timeLimited";
  @javax.annotation.Nullable  private Boolean timeLimited;

  public static final String JSON_PROPERTY_START_DATE = "start_date";
  @javax.annotation.Nullable  private OffsetDateTime startDate;

  public static final String JSON_PROPERTY_END_DATE = "end_date";
  @javax.annotation.Nullable  private OffsetDateTime endDate;

  public static final String JSON_PROPERTY_TRIAL = "trial";
  @javax.annotation.Nullable  private Boolean trial;

  public static final String JSON_PROPERTY_CUSTOMER_ID = "customer_id";
  @javax.annotation.Nullable  private JsonNullable<String> customerId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_RESOURCE_KEY = "resource_key";
  @javax.annotation.Nullable  private JsonNullable<String> resourceKey = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_USERS_COUNT = "users_count";
  @javax.annotation.Nullable  private Integer usersCount;

  public static final String JSON_PROPERTY_USERS_EXPIRE = "users_expire";
  @javax.annotation.Nullable  private Integer usersExpire;

  public static final String JSON_PROPERTY_CONNECTIONS = "connections";
  @javax.annotation.Nullable  private Integer connections;

  public static final String JSON_PROPERTY_SIGNATURE = "signature";
  @javax.annotation.Nullable  private JsonNullable<String> signature = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_DOCSPACE_DEV = "docspace_dev";
  @javax.annotation.Nullable  private Boolean docspaceDev;

  public static final String JSON_PROPERTY_ADVANCED_API = "advanced_api";
  @javax.annotation.Nullable  private Boolean advancedApi;

  public DocumentServerLicenseDto() {
  }


  public DocumentServerLicenseDto originalLicense(@javax.annotation.Nullable String originalLicense) {
    this.originalLicense = JsonNullable.<String>of(originalLicense);
    
    return this;
  }

  /**
   * The text of the license file. Missing if only the license fields are known.
   * @return originalLicense
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getOriginalLicense() {
        return originalLicense.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_ORIGINAL_LICENSE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getOriginalLicense_JsonNullable() {
    return originalLicense;
  }
  
  @JsonProperty(JSON_PROPERTY_ORIGINAL_LICENSE)
  public void setOriginalLicense_JsonNullable(JsonNullable<String> originalLicense) {
    this.originalLicense = originalLicense;
  }

  public void setOriginalLicense(@javax.annotation.Nullable String originalLicense) {
    this.originalLicense = JsonNullable.<String>of(originalLicense);
  }

  public DocumentServerLicenseDto branding(@javax.annotation.Nullable Boolean branding) {
    
    this.branding = branding;
    return this;
  }

  /**
   * Whether the license allows branding.
   * @return branding
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_BRANDING, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getBranding() {
    return branding;
  }


  @JsonProperty(value = JSON_PROPERTY_BRANDING, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setBranding(@javax.annotation.Nullable Boolean branding) {
    this.branding = branding;
  }

  public DocumentServerLicenseDto customization(@javax.annotation.Nullable Boolean customization) {
    
    this.customization = customization;
    return this;
  }

  /**
   * Whether the license allows customization.
   * @return customization
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CUSTOMIZATION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getCustomization() {
    return customization;
  }


  @JsonProperty(value = JSON_PROPERTY_CUSTOMIZATION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCustomization(@javax.annotation.Nullable Boolean customization) {
    this.customization = customization;
  }

  public DocumentServerLicenseDto timeLimited(@javax.annotation.Nullable Boolean timeLimited) {
    
    this.timeLimited = timeLimited;
    return this;
  }

  /**
   * The `timelimited` flag of the license. It can be false for a license that has an end date, such as a trial.
   * @return timeLimited
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TIME_LIMITED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getTimeLimited() {
    return timeLimited;
  }


  @JsonProperty(value = JSON_PROPERTY_TIME_LIMITED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTimeLimited(@javax.annotation.Nullable Boolean timeLimited) {
    this.timeLimited = timeLimited;
  }

  public DocumentServerLicenseDto startDate(@javax.annotation.Nullable OffsetDateTime startDate) {
    
    this.startDate = startDate;
    return this;
  }

  /**
   * The date when the license starts, in UTC.
   * @return startDate
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_START_DATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public OffsetDateTime getStartDate() {
    return startDate;
  }


  @JsonProperty(value = JSON_PROPERTY_START_DATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStartDate(@javax.annotation.Nullable OffsetDateTime startDate) {
    this.startDate = startDate;
  }

  public DocumentServerLicenseDto endDate(@javax.annotation.Nullable OffsetDateTime endDate) {
    
    this.endDate = endDate;
    return this;
  }

  /**
   * The date when the license ends, in UTC.
   * @return endDate
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_END_DATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public OffsetDateTime getEndDate() {
    return endDate;
  }


  @JsonProperty(value = JSON_PROPERTY_END_DATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEndDate(@javax.annotation.Nullable OffsetDateTime endDate) {
    this.endDate = endDate;
  }

  public DocumentServerLicenseDto trial(@javax.annotation.Nullable Boolean trial) {
    
    this.trial = trial;
    return this;
  }

  /**
   * Whether the license is a trial.
   * @return trial
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TRIAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getTrial() {
    return trial;
  }


  @JsonProperty(value = JSON_PROPERTY_TRIAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTrial(@javax.annotation.Nullable Boolean trial) {
    this.trial = trial;
  }

  public DocumentServerLicenseDto customerId(@javax.annotation.Nullable String customerId) {
    this.customerId = JsonNullable.<String>of(customerId);
    
    return this;
  }

  /**
   * The ID of the customer that owns the license.
   * @return customerId
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getCustomerId() {
        return customerId.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_CUSTOMER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getCustomerId_JsonNullable() {
    return customerId;
  }
  
  @JsonProperty(JSON_PROPERTY_CUSTOMER_ID)
  public void setCustomerId_JsonNullable(JsonNullable<String> customerId) {
    this.customerId = customerId;
  }

  public void setCustomerId(@javax.annotation.Nullable String customerId) {
    this.customerId = JsonNullable.<String>of(customerId);
  }

  public DocumentServerLicenseDto resourceKey(@javax.annotation.Nullable String resourceKey) {
    this.resourceKey = JsonNullable.<String>of(resourceKey);
    
    return this;
  }

  /**
   * The key that identifies the license.
   * @return resourceKey
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getResourceKey() {
        return resourceKey.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_RESOURCE_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getResourceKey_JsonNullable() {
    return resourceKey;
  }
  
  @JsonProperty(JSON_PROPERTY_RESOURCE_KEY)
  public void setResourceKey_JsonNullable(JsonNullable<String> resourceKey) {
    this.resourceKey = resourceKey;
  }

  public void setResourceKey(@javax.annotation.Nullable String resourceKey) {
    this.resourceKey = JsonNullable.<String>of(resourceKey);
  }

  public DocumentServerLicenseDto usersCount(@javax.annotation.Nullable Integer usersCount) {
    
    this.usersCount = usersCount;
    return this;
  }

  /**
   * The number of users the license allows. 0 if the license does not count users.
   * @return usersCount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_USERS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getUsersCount() {
    return usersCount;
  }


  @JsonProperty(value = JSON_PROPERTY_USERS_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUsersCount(@javax.annotation.Nullable Integer usersCount) {
    this.usersCount = usersCount;
  }

  public DocumentServerLicenseDto usersExpire(@javax.annotation.Nullable Integer usersExpire) {
    
    this.usersExpire = usersExpire;
    return this;
  }

  /**
   * The number of days after which a user frees the place in the license.
   * @return usersExpire
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_USERS_EXPIRE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getUsersExpire() {
    return usersExpire;
  }


  @JsonProperty(value = JSON_PROPERTY_USERS_EXPIRE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUsersExpire(@javax.annotation.Nullable Integer usersExpire) {
    this.usersExpire = usersExpire;
  }

  public DocumentServerLicenseDto connections(@javax.annotation.Nullable Integer connections) {
    
    this.connections = connections;
    return this;
  }

  /**
   * The number of simultaneous connections the license allows. 0 if the license does not count them.
   * @return connections
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CONNECTIONS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getConnections() {
    return connections;
  }


  @JsonProperty(value = JSON_PROPERTY_CONNECTIONS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setConnections(@javax.annotation.Nullable Integer connections) {
    this.connections = connections;
  }

  public DocumentServerLicenseDto signature(@javax.annotation.Nullable String signature) {
    this.signature = JsonNullable.<String>of(signature);
    
    return this;
  }

  /**
   * The signature of the license.
   * @return signature
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getSignature() {
        return signature.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_SIGNATURE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getSignature_JsonNullable() {
    return signature;
  }
  
  @JsonProperty(JSON_PROPERTY_SIGNATURE)
  public void setSignature_JsonNullable(JsonNullable<String> signature) {
    this.signature = signature;
  }

  public void setSignature(@javax.annotation.Nullable String signature) {
    this.signature = JsonNullable.<String>of(signature);
  }

  public DocumentServerLicenseDto docspaceDev(@javax.annotation.Nullable Boolean docspaceDev) {
    
    this.docspaceDev = docspaceDev;
    return this;
  }

  /**
   * The `docspace_dev` flag of the license. False if the license has no such flag, which can be the case for  a Docs Developer license too.
   * @return docspaceDev
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_DOCSPACE_DEV, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getDocspaceDev() {
    return docspaceDev;
  }


  @JsonProperty(value = JSON_PROPERTY_DOCSPACE_DEV, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDocspaceDev(@javax.annotation.Nullable Boolean docspaceDev) {
    this.docspaceDev = docspaceDev;
  }

  public DocumentServerLicenseDto advancedApi(@javax.annotation.Nullable Boolean advancedApi) {
    
    this.advancedApi = advancedApi;
    return this;
  }

  /**
   * Whether the license allows the Automation API.
   * @return advancedApi
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ADVANCED_API, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getAdvancedApi() {
    return advancedApi;
  }


  @JsonProperty(value = JSON_PROPERTY_ADVANCED_API, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAdvancedApi(@javax.annotation.Nullable Boolean advancedApi) {
    this.advancedApi = advancedApi;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DocumentServerLicenseDto documentServerLicenseDto = (DocumentServerLicenseDto) o;
    return equalsNullable(this.originalLicense, documentServerLicenseDto.originalLicense) &&
        Objects.equals(this.branding, documentServerLicenseDto.branding) &&
        Objects.equals(this.customization, documentServerLicenseDto.customization) &&
        Objects.equals(this.timeLimited, documentServerLicenseDto.timeLimited) &&
        Objects.equals(this.startDate, documentServerLicenseDto.startDate) &&
        Objects.equals(this.endDate, documentServerLicenseDto.endDate) &&
        Objects.equals(this.trial, documentServerLicenseDto.trial) &&
        equalsNullable(this.customerId, documentServerLicenseDto.customerId) &&
        equalsNullable(this.resourceKey, documentServerLicenseDto.resourceKey) &&
        Objects.equals(this.usersCount, documentServerLicenseDto.usersCount) &&
        Objects.equals(this.usersExpire, documentServerLicenseDto.usersExpire) &&
        Objects.equals(this.connections, documentServerLicenseDto.connections) &&
        equalsNullable(this.signature, documentServerLicenseDto.signature) &&
        Objects.equals(this.docspaceDev, documentServerLicenseDto.docspaceDev) &&
        Objects.equals(this.advancedApi, documentServerLicenseDto.advancedApi);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(hashCodeNullable(originalLicense), branding, customization, timeLimited, startDate, endDate, trial, hashCodeNullable(customerId), hashCodeNullable(resourceKey), usersCount, usersExpire, connections, hashCodeNullable(signature), docspaceDev, advancedApi);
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
    sb.append("class DocumentServerLicenseDto {\n");
    sb.append("    originalLicense: ").append(toIndentedString(originalLicense)).append("\n");
    sb.append("    branding: ").append(toIndentedString(branding)).append("\n");
    sb.append("    customization: ").append(toIndentedString(customization)).append("\n");
    sb.append("    timeLimited: ").append(toIndentedString(timeLimited)).append("\n");
    sb.append("    startDate: ").append(toIndentedString(startDate)).append("\n");
    sb.append("    endDate: ").append(toIndentedString(endDate)).append("\n");
    sb.append("    trial: ").append(toIndentedString(trial)).append("\n");
    sb.append("    customerId: ").append(toIndentedString(customerId)).append("\n");
    sb.append("    resourceKey: ").append(toIndentedString(resourceKey)).append("\n");
    sb.append("    usersCount: ").append(toIndentedString(usersCount)).append("\n");
    sb.append("    usersExpire: ").append(toIndentedString(usersExpire)).append("\n");
    sb.append("    connections: ").append(toIndentedString(connections)).append("\n");
    sb.append("    signature: ").append(toIndentedString(signature)).append("\n");
    sb.append("    docspaceDev: ").append(toIndentedString(docspaceDev)).append("\n");
    sb.append("    advancedApi: ").append(toIndentedString(advancedApi)).append("\n");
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

    // add `originalLicense` to the URL query string
    if (getOriginalLicense() != null) {
      try {
        joiner.add(String.format("%soriginalLicense%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getOriginalLicense()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `branding` to the URL query string
    if (getBranding() != null) {
      try {
        joiner.add(String.format("%sbranding%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getBranding()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `customization` to the URL query string
    if (getCustomization() != null) {
      try {
        joiner.add(String.format("%scustomization%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCustomization()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `timeLimited` to the URL query string
    if (getTimeLimited() != null) {
      try {
        joiner.add(String.format("%stimeLimited%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTimeLimited()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `start_date` to the URL query string
    if (getStartDate() != null) {
      try {
        joiner.add(String.format("%sstart_date%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getStartDate()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `end_date` to the URL query string
    if (getEndDate() != null) {
      try {
        joiner.add(String.format("%send_date%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getEndDate()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `trial` to the URL query string
    if (getTrial() != null) {
      try {
        joiner.add(String.format("%strial%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTrial()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `customer_id` to the URL query string
    if (getCustomerId() != null) {
      try {
        joiner.add(String.format("%scustomer_id%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCustomerId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `resource_key` to the URL query string
    if (getResourceKey() != null) {
      try {
        joiner.add(String.format("%sresource_key%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getResourceKey()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `users_count` to the URL query string
    if (getUsersCount() != null) {
      try {
        joiner.add(String.format("%susers_count%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getUsersCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `users_expire` to the URL query string
    if (getUsersExpire() != null) {
      try {
        joiner.add(String.format("%susers_expire%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getUsersExpire()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `connections` to the URL query string
    if (getConnections() != null) {
      try {
        joiner.add(String.format("%sconnections%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getConnections()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `signature` to the URL query string
    if (getSignature() != null) {
      try {
        joiner.add(String.format("%ssignature%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getSignature()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `docspace_dev` to the URL query string
    if (getDocspaceDev() != null) {
      try {
        joiner.add(String.format("%sdocspace_dev%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getDocspaceDev()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `advanced_api` to the URL query string
    if (getAdvancedApi() != null) {
      try {
        joiner.add(String.format("%sadvanced_api%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAdvancedApi()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

