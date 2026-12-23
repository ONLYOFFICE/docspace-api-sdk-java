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
import java.util.UUID;
import org.openapitools.client.model.QuotaUsageDto;
import org.openapitools.client.model.TenantIndustry;
import org.openapitools.client.model.TenantOwnerDto;
import org.openapitools.client.model.TenantWizardSettingsDto;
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
 * Tenant information response
 */
@JsonPropertyOrder({
  TenantResponseDto.JSON_PROPERTY_CREATED,
  TenantResponseDto.JSON_PROPERTY_DOMAIN,
  TenantResponseDto.JSON_PROPERTY_MAPPED_DOMAIN,
  TenantResponseDto.JSON_PROPERTY_HOSTED_REGION,
  TenantResponseDto.JSON_PROPERTY_INDUSTRY,
  TenantResponseDto.JSON_PROPERTY_LANGUAGE,
  TenantResponseDto.JSON_PROPERTY_NAME,
  TenantResponseDto.JSON_PROPERTY_OWNER_ID,
  TenantResponseDto.JSON_PROPERTY_PAYMENT_ID,
  TenantResponseDto.JSON_PROPERTY_PARTNER_ID,
  TenantResponseDto.JSON_PROPERTY_PORTAL_NAME,
  TenantResponseDto.JSON_PROPERTY_STATUS,
  TenantResponseDto.JSON_PROPERTY_TENANT_ID,
  TenantResponseDto.JSON_PROPERTY_TIME_ZONE_ID,
  TenantResponseDto.JSON_PROPERTY_TIME_ZONE_NAME,
  TenantResponseDto.JSON_PROPERTY_QUOTA_USAGE,
  TenantResponseDto.JSON_PROPERTY_CUSTOM_QUOTA,
  TenantResponseDto.JSON_PROPERTY_OWNER,
  TenantResponseDto.JSON_PROPERTY_WIZARD_SETTINGS
})

public class TenantResponseDto {
  public static final String JSON_PROPERTY_CREATED = "created";
  @javax.annotation.Nonnull  private OffsetDateTime created;

  public static final String JSON_PROPERTY_DOMAIN = "domain";
  @javax.annotation.Nullable  private String domain;

  public static final String JSON_PROPERTY_MAPPED_DOMAIN = "mappedDomain";
  @javax.annotation.Nullable  private JsonNullable<String> mappedDomain = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_HOSTED_REGION = "hostedRegion";
  @javax.annotation.Nullable  private JsonNullable<String> hostedRegion = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_INDUSTRY = "industry";
  @javax.annotation.Nonnull  private TenantIndustry industry;

  public static final String JSON_PROPERTY_LANGUAGE = "language";
  @javax.annotation.Nullable  private String language;

  public static final String JSON_PROPERTY_NAME = "name";
  @javax.annotation.Nullable  private String name;

  public static final String JSON_PROPERTY_OWNER_ID = "ownerId";
  @javax.annotation.Nonnull  private UUID ownerId;

  public static final String JSON_PROPERTY_PAYMENT_ID = "paymentId";
  @javax.annotation.Nullable  private JsonNullable<String> paymentId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PARTNER_ID = "partnerId";
  @javax.annotation.Nullable  private JsonNullable<String> partnerId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PORTAL_NAME = "portalName";
  @javax.annotation.Nullable  private String portalName;

  public static final String JSON_PROPERTY_STATUS = "status";
  @javax.annotation.Nullable  private String status;

  public static final String JSON_PROPERTY_TENANT_ID = "tenantId";
  @javax.annotation.Nonnull  private Integer tenantId;

  public static final String JSON_PROPERTY_TIME_ZONE_ID = "timeZoneId";
  @javax.annotation.Nullable  private String timeZoneId;

  public static final String JSON_PROPERTY_TIME_ZONE_NAME = "timeZoneName";
  @javax.annotation.Nullable  private String timeZoneName;

  public static final String JSON_PROPERTY_QUOTA_USAGE = "quotaUsage";
  @javax.annotation.Nullable  private QuotaUsageDto quotaUsage;

  public static final String JSON_PROPERTY_CUSTOM_QUOTA = "customQuota";
  @javax.annotation.Nonnull  private Long customQuota;

  public static final String JSON_PROPERTY_OWNER = "owner";
  @javax.annotation.Nullable  private TenantOwnerDto owner;

  public static final String JSON_PROPERTY_WIZARD_SETTINGS = "wizardSettings";
  @javax.annotation.Nullable  private TenantWizardSettingsDto wizardSettings;

  public TenantResponseDto() {
  }


  public TenantResponseDto created(@javax.annotation.Nonnull OffsetDateTime created) {
    
    this.created = created;
    return this;
  }

  /**
   * Gets the date and time when the tenant was created, in UTC.
   * @return created
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_CREATED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public OffsetDateTime getCreated() {
    return created;
  }


  @JsonProperty(value = JSON_PROPERTY_CREATED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCreated(@javax.annotation.Nonnull OffsetDateTime created) {
    this.created = created;
  }

  public TenantResponseDto domain(@javax.annotation.Nullable String domain) {
    
    this.domain = domain;
    return this;
  }

  /**
   * Gets the tenant domain name.
   * @return domain
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_DOMAIN, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getDomain() {
    return domain;
  }


  @JsonProperty(value = JSON_PROPERTY_DOMAIN, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDomain(@javax.annotation.Nullable String domain) {
    this.domain = domain;
  }

  public TenantResponseDto mappedDomain(@javax.annotation.Nullable String mappedDomain) {
    this.mappedDomain = JsonNullable.<String>of(mappedDomain);
    
    return this;
  }

  /**
   * Gets or initializes the custom domain name that is mapped to this tenant.
   * @return mappedDomain
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getMappedDomain() {
        return mappedDomain.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_MAPPED_DOMAIN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getMappedDomain_JsonNullable() {
    return mappedDomain;
  }
  
  @JsonProperty(JSON_PROPERTY_MAPPED_DOMAIN)
  public void setMappedDomain_JsonNullable(JsonNullable<String> mappedDomain) {
    this.mappedDomain = mappedDomain;
  }

  public void setMappedDomain(@javax.annotation.Nullable String mappedDomain) {
    this.mappedDomain = JsonNullable.<String>of(mappedDomain);
  }

  public TenantResponseDto hostedRegion(@javax.annotation.Nullable String hostedRegion) {
    this.hostedRegion = JsonNullable.<String>of(hostedRegion);
    
    return this;
  }

  /**
   * Gets or initializes the region where the tenant is hosted.
   * @return hostedRegion
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getHostedRegion() {
        return hostedRegion.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_HOSTED_REGION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getHostedRegion_JsonNullable() {
    return hostedRegion;
  }
  
  @JsonProperty(JSON_PROPERTY_HOSTED_REGION)
  public void setHostedRegion_JsonNullable(JsonNullable<String> hostedRegion) {
    this.hostedRegion = hostedRegion;
  }

  public void setHostedRegion(@javax.annotation.Nullable String hostedRegion) {
    this.hostedRegion = JsonNullable.<String>of(hostedRegion);
  }

  public TenantResponseDto industry(@javax.annotation.Nonnull TenantIndustry industry) {
    
    this.industry = industry;
    return this;
  }

  /**
   * Gets the industry type associated with the tenant.  Represents the business or organizational sector that the tenant operates in.
   * @return industry
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_INDUSTRY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public TenantIndustry getIndustry() {
    return industry;
  }


  @JsonProperty(value = JSON_PROPERTY_INDUSTRY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setIndustry(@javax.annotation.Nonnull TenantIndustry industry) {
    this.industry = industry;
  }

  public TenantResponseDto language(@javax.annotation.Nullable String language) {
    
    this.language = language;
    return this;
  }

  /**
   * Gets the language code of the tenant.
   * @return language
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LANGUAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getLanguage() {
    return language;
  }


  @JsonProperty(value = JSON_PROPERTY_LANGUAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setLanguage(@javax.annotation.Nullable String language) {
    this.language = language;
  }

  public TenantResponseDto name(@javax.annotation.Nullable String name) {
    
    this.name = name;
    return this;
  }

  /**
   * Gets or sets the name of the tenant.
   * @return name
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getName() {
    return name;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setName(@javax.annotation.Nullable String name) {
    this.name = name;
  }

  public TenantResponseDto ownerId(@javax.annotation.Nonnull UUID ownerId) {
    
    this.ownerId = ownerId;
    return this;
  }

  /**
   * Gets the unique identifier of the tenant owner.
   * @return ownerId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_OWNER_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public UUID getOwnerId() {
    return ownerId;
  }


  @JsonProperty(value = JSON_PROPERTY_OWNER_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOwnerId(@javax.annotation.Nonnull UUID ownerId) {
    this.ownerId = ownerId;
  }

  public TenantResponseDto paymentId(@javax.annotation.Nullable String paymentId) {
    this.paymentId = JsonNullable.<String>of(paymentId);
    
    return this;
  }

  /**
   * Gets or sets the unique identifier for the payment associated with the tenant.
   * @return paymentId
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getPaymentId() {
        return paymentId.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PAYMENT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getPaymentId_JsonNullable() {
    return paymentId;
  }
  
  @JsonProperty(JSON_PROPERTY_PAYMENT_ID)
  public void setPaymentId_JsonNullable(JsonNullable<String> paymentId) {
    this.paymentId = paymentId;
  }

  public void setPaymentId(@javax.annotation.Nullable String paymentId) {
    this.paymentId = JsonNullable.<String>of(paymentId);
  }

  public TenantResponseDto partnerId(@javax.annotation.Nullable String partnerId) {
    this.partnerId = JsonNullable.<String>of(partnerId);
    
    return this;
  }

  /**
   * Gets or initializes the identifier of the partner associated with the tenant.
   * @return partnerId
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getPartnerId() {
        return partnerId.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PARTNER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getPartnerId_JsonNullable() {
    return partnerId;
  }
  
  @JsonProperty(JSON_PROPERTY_PARTNER_ID)
  public void setPartnerId_JsonNullable(JsonNullable<String> partnerId) {
    this.partnerId = partnerId;
  }

  public void setPartnerId(@javax.annotation.Nullable String partnerId) {
    this.partnerId = JsonNullable.<String>of(partnerId);
  }

  public TenantResponseDto portalName(@javax.annotation.Nullable String portalName) {
    
    this.portalName = portalName;
    return this;
  }

  /**
   * Gets the portal alias name used to identify and access the tenant.  This is the subdomain or unique identifier portion of the portal URL.
   * @return portalName
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PORTAL_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getPortalName() {
    return portalName;
  }


  @JsonProperty(value = JSON_PROPERTY_PORTAL_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPortalName(@javax.annotation.Nullable String portalName) {
    this.portalName = portalName;
  }

  public TenantResponseDto status(@javax.annotation.Nullable String status) {
    
    this.status = status;
    return this;
  }

  /**
   * Gets the tenant status.
   * @return status
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_STATUS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getStatus() {
    return status;
  }


  @JsonProperty(value = JSON_PROPERTY_STATUS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setStatus(@javax.annotation.Nullable String status) {
    this.status = status;
  }

  public TenantResponseDto tenantId(@javax.annotation.Nonnull Integer tenantId) {
    
    this.tenantId = tenantId;
    return this;
  }

  /**
   * Gets the unique identifier of the tenant.
   * @return tenantId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_TENANT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getTenantId() {
    return tenantId;
  }


  @JsonProperty(value = JSON_PROPERTY_TENANT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTenantId(@javax.annotation.Nonnull Integer tenantId) {
    this.tenantId = tenantId;
  }

  public TenantResponseDto timeZoneId(@javax.annotation.Nullable String timeZoneId) {
    
    this.timeZoneId = timeZoneId;
    return this;
  }

  /**
   * Gets or initializes the IANA time zone identifier for the tenant.
   * @return timeZoneId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TIME_ZONE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getTimeZoneId() {
    return timeZoneId;
  }


  @JsonProperty(value = JSON_PROPERTY_TIME_ZONE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTimeZoneId(@javax.annotation.Nullable String timeZoneId) {
    this.timeZoneId = timeZoneId;
  }

  public TenantResponseDto timeZoneName(@javax.annotation.Nullable String timeZoneName) {
    
    this.timeZoneName = timeZoneName;
    return this;
  }

  /**
   * Gets the display name of the tenant's time zone.
   * @return timeZoneName
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TIME_ZONE_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getTimeZoneName() {
    return timeZoneName;
  }


  @JsonProperty(value = JSON_PROPERTY_TIME_ZONE_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTimeZoneName(@javax.annotation.Nullable String timeZoneName) {
    this.timeZoneName = timeZoneName;
  }

  public TenantResponseDto quotaUsage(@javax.annotation.Nullable QuotaUsageDto quotaUsage) {
    
    this.quotaUsage = quotaUsage;
    return this;
  }

  /**
   * Gets or sets the quota usage information for the tenant.  Contains details about storage, paid users, guests, rooms, AI rooms, and their respective limits.  Filled only when `portal/get` is called with `statistics` set to true; missing otherwise.
   * @return quotaUsage
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_QUOTA_USAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public QuotaUsageDto getQuotaUsage() {
    return quotaUsage;
  }


  @JsonProperty(value = JSON_PROPERTY_QUOTA_USAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setQuotaUsage(@javax.annotation.Nullable QuotaUsageDto quotaUsage) {
    this.quotaUsage = quotaUsage;
  }

  public TenantResponseDto customQuota(@javax.annotation.Nonnull Long customQuota) {
    
    this.customQuota = customQuota;
    return this;
  }

  /**
   * Gets the custom quota value for the tenant in bytes.  Returns -1 if the quota is unlimited (when MaxTotalSize is long.MaxValue).  Returns the custom quota if it's enabled and less than or equal to the tariff's maximum total size.  Otherwise, returns the tariff's maximum total size.
   * @return customQuota
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_CUSTOM_QUOTA, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Long getCustomQuota() {
    return customQuota;
  }


  @JsonProperty(value = JSON_PROPERTY_CUSTOM_QUOTA, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCustomQuota(@javax.annotation.Nonnull Long customQuota) {
    this.customQuota = customQuota;
  }

  public TenantResponseDto owner(@javax.annotation.Nullable TenantOwnerDto owner) {
    
    this.owner = owner;
    return this;
  }

  /**
   * Gets or initializes the tenant owner information.  Filled only when `portal/get` is called with `statistics` set to true; missing otherwise.  Also missing if the account of the owner is not found.
   * @return owner
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_OWNER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public TenantOwnerDto getOwner() {
    return owner;
  }


  @JsonProperty(value = JSON_PROPERTY_OWNER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setOwner(@javax.annotation.Nullable TenantOwnerDto owner) {
    this.owner = owner;
  }

  public TenantResponseDto wizardSettings(@javax.annotation.Nullable TenantWizardSettingsDto wizardSettings) {
    
    this.wizardSettings = wizardSettings;
    return this;
  }

  /**
   * Gets or initializes the wizard settings for the tenant.  Contains the completion status of the setup wizard and its date.  Filled only when `portal/get` is called with `statistics` set to true; missing otherwise.
   * @return wizardSettings
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_WIZARD_SETTINGS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public TenantWizardSettingsDto getWizardSettings() {
    return wizardSettings;
  }


  @JsonProperty(value = JSON_PROPERTY_WIZARD_SETTINGS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setWizardSettings(@javax.annotation.Nullable TenantWizardSettingsDto wizardSettings) {
    this.wizardSettings = wizardSettings;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TenantResponseDto tenantResponseDto = (TenantResponseDto) o;
    return Objects.equals(this.created, tenantResponseDto.created) &&
        Objects.equals(this.domain, tenantResponseDto.domain) &&
        equalsNullable(this.mappedDomain, tenantResponseDto.mappedDomain) &&
        equalsNullable(this.hostedRegion, tenantResponseDto.hostedRegion) &&
        Objects.equals(this.industry, tenantResponseDto.industry) &&
        Objects.equals(this.language, tenantResponseDto.language) &&
        Objects.equals(this.name, tenantResponseDto.name) &&
        Objects.equals(this.ownerId, tenantResponseDto.ownerId) &&
        equalsNullable(this.paymentId, tenantResponseDto.paymentId) &&
        equalsNullable(this.partnerId, tenantResponseDto.partnerId) &&
        Objects.equals(this.portalName, tenantResponseDto.portalName) &&
        Objects.equals(this.status, tenantResponseDto.status) &&
        Objects.equals(this.tenantId, tenantResponseDto.tenantId) &&
        Objects.equals(this.timeZoneId, tenantResponseDto.timeZoneId) &&
        Objects.equals(this.timeZoneName, tenantResponseDto.timeZoneName) &&
        Objects.equals(this.quotaUsage, tenantResponseDto.quotaUsage) &&
        Objects.equals(this.customQuota, tenantResponseDto.customQuota) &&
        Objects.equals(this.owner, tenantResponseDto.owner) &&
        Objects.equals(this.wizardSettings, tenantResponseDto.wizardSettings);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(created, domain, hashCodeNullable(mappedDomain), hashCodeNullable(hostedRegion), industry, language, name, ownerId, hashCodeNullable(paymentId), hashCodeNullable(partnerId), portalName, status, tenantId, timeZoneId, timeZoneName, quotaUsage, customQuota, owner, wizardSettings);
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
    sb.append("class TenantResponseDto {\n");
    sb.append("    created: ").append(toIndentedString(created)).append("\n");
    sb.append("    domain: ").append(toIndentedString(domain)).append("\n");
    sb.append("    mappedDomain: ").append(toIndentedString(mappedDomain)).append("\n");
    sb.append("    hostedRegion: ").append(toIndentedString(hostedRegion)).append("\n");
    sb.append("    industry: ").append(toIndentedString(industry)).append("\n");
    sb.append("    language: ").append(toIndentedString(language)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    ownerId: ").append(toIndentedString(ownerId)).append("\n");
    sb.append("    paymentId: ").append(toIndentedString(paymentId)).append("\n");
    sb.append("    partnerId: ").append(toIndentedString(partnerId)).append("\n");
    sb.append("    portalName: ").append(toIndentedString(portalName)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    tenantId: ").append(toIndentedString(tenantId)).append("\n");
    sb.append("    timeZoneId: ").append(toIndentedString(timeZoneId)).append("\n");
    sb.append("    timeZoneName: ").append(toIndentedString(timeZoneName)).append("\n");
    sb.append("    quotaUsage: ").append(toIndentedString(quotaUsage)).append("\n");
    sb.append("    customQuota: ").append(toIndentedString(customQuota)).append("\n");
    sb.append("    owner: ").append(toIndentedString(owner)).append("\n");
    sb.append("    wizardSettings: ").append(toIndentedString(wizardSettings)).append("\n");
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

    // add `created` to the URL query string
    if (getCreated() != null) {
      try {
        joiner.add(String.format("%screated%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCreated()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `domain` to the URL query string
    if (getDomain() != null) {
      try {
        joiner.add(String.format("%sdomain%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getDomain()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `mappedDomain` to the URL query string
    if (getMappedDomain() != null) {
      try {
        joiner.add(String.format("%smappedDomain%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getMappedDomain()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `hostedRegion` to the URL query string
    if (getHostedRegion() != null) {
      try {
        joiner.add(String.format("%shostedRegion%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getHostedRegion()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `industry` to the URL query string
    if (getIndustry() != null) {
      try {
        joiner.add(String.format("%sindustry%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIndustry()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `language` to the URL query string
    if (getLanguage() != null) {
      try {
        joiner.add(String.format("%slanguage%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLanguage()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `name` to the URL query string
    if (getName() != null) {
      try {
        joiner.add(String.format("%sname%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getName()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `ownerId` to the URL query string
    if (getOwnerId() != null) {
      try {
        joiner.add(String.format("%sownerId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getOwnerId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `paymentId` to the URL query string
    if (getPaymentId() != null) {
      try {
        joiner.add(String.format("%spaymentId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPaymentId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `partnerId` to the URL query string
    if (getPartnerId() != null) {
      try {
        joiner.add(String.format("%spartnerId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPartnerId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `portalName` to the URL query string
    if (getPortalName() != null) {
      try {
        joiner.add(String.format("%sportalName%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPortalName()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `tenantId` to the URL query string
    if (getTenantId() != null) {
      try {
        joiner.add(String.format("%stenantId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTenantId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `timeZoneId` to the URL query string
    if (getTimeZoneId() != null) {
      try {
        joiner.add(String.format("%stimeZoneId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTimeZoneId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `timeZoneName` to the URL query string
    if (getTimeZoneName() != null) {
      try {
        joiner.add(String.format("%stimeZoneName%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTimeZoneName()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `quotaUsage` to the URL query string
    if (getQuotaUsage() != null) {
      joiner.add(getQuotaUsage().toUrlQueryString(prefix + "quotaUsage" + suffix));
    }

    // add `customQuota` to the URL query string
    if (getCustomQuota() != null) {
      try {
        joiner.add(String.format("%scustomQuota%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCustomQuota()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `owner` to the URL query string
    if (getOwner() != null) {
      joiner.add(getOwner().toUrlQueryString(prefix + "owner" + suffix));
    }

    // add `wizardSettings` to the URL query string
    if (getWizardSettings() != null) {
      joiner.add(getWizardSettings().toUrlQueryString(prefix + "wizardSettings" + suffix));
    }

    return joiner.toString();
  }

}

