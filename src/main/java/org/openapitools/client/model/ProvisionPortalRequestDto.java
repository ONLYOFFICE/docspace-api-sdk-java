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
import org.openapitools.client.model.ProvisionProviderDto;
import org.openapitools.client.model.RecaptchaType;
import org.openapitools.client.model.TenantStatus;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * The request parameters for provisioning a portal with an OAuth provider.
 */
@JsonPropertyOrder({
  ProvisionPortalRequestDto.JSON_PROPERTY_PORTAL_NAME,
  ProvisionPortalRequestDto.JSON_PROPERTY_TENANT_ID,
  ProvisionPortalRequestDto.JSON_PROPERTY_AFFILIATE_ID,
  ProvisionPortalRequestDto.JSON_PROPERTY_PARTNER_ID,
  ProvisionPortalRequestDto.JSON_PROPERTY_CAMPAIGN,
  ProvisionPortalRequestDto.JSON_PROPERTY_FIRST_NAME,
  ProvisionPortalRequestDto.JSON_PROPERTY_EMAIL,
  ProvisionPortalRequestDto.JSON_PROPERTY_INDUSTRY,
  ProvisionPortalRequestDto.JSON_PROPERTY_LANGUAGE,
  ProvisionPortalRequestDto.JSON_PROPERTY_LAST_NAME,
  ProvisionPortalRequestDto.JSON_PROPERTY_MODULE,
  ProvisionPortalRequestDto.JSON_PROPERTY_PASSWORD,
  ProvisionPortalRequestDto.JSON_PROPERTY_PASSWORD_HASH,
  ProvisionPortalRequestDto.JSON_PROPERTY_PHONE,
  ProvisionPortalRequestDto.JSON_PROPERTY_RECAPTCHA_RESPONSE,
  ProvisionPortalRequestDto.JSON_PROPERTY_RECAPTCHA_TYPE,
  ProvisionPortalRequestDto.JSON_PROPERTY_REGION,
  ProvisionPortalRequestDto.JSON_PROPERTY_AWS_REGION,
  ProvisionPortalRequestDto.JSON_PROPERTY_STATUS,
  ProvisionPortalRequestDto.JSON_PROPERTY_SKIP_WELCOME,
  ProvisionPortalRequestDto.JSON_PROPERTY_TIME_ZONE_NAME,
  ProvisionPortalRequestDto.JSON_PROPERTY_SPAM,
  ProvisionPortalRequestDto.JSON_PROPERTY_CALLS,
  ProvisionPortalRequestDto.JSON_PROPERTY_APP_KEY,
  ProvisionPortalRequestDto.JSON_PROPERTY_LIMITED_ACCESS_SPACE,
  ProvisionPortalRequestDto.JSON_PROPERTY_THIRD_PARTY_PROFILE,
  ProvisionPortalRequestDto.JSON_PROPERTY_PROVIDER,
  ProvisionPortalRequestDto.JSON_PROPERTY_ACCESS_TOKEN,
  ProvisionPortalRequestDto.JSON_PROPERTY_CODE_O_AUTH,
  ProvisionPortalRequestDto.JSON_PROPERTY_PROVISION_PROVIDER
})

public class ProvisionPortalRequestDto {
  public static final String JSON_PROPERTY_PORTAL_NAME = "portalName";
  @javax.annotation.Nullable  private String portalName;

  public static final String JSON_PROPERTY_TENANT_ID = "tenantId";
  @javax.annotation.Nullable  private Integer tenantId;

  public static final String JSON_PROPERTY_AFFILIATE_ID = "affiliateId";
  @javax.annotation.Nullable  private String affiliateId;

  public static final String JSON_PROPERTY_PARTNER_ID = "partnerId";
  @javax.annotation.Nullable  private String partnerId;

  public static final String JSON_PROPERTY_CAMPAIGN = "campaign";
  @javax.annotation.Nullable  private String campaign;

  public static final String JSON_PROPERTY_FIRST_NAME = "firstName";
  @javax.annotation.Nullable  private String firstName;

  public static final String JSON_PROPERTY_EMAIL = "email";
  @javax.annotation.Nullable  private String email;

  public static final String JSON_PROPERTY_INDUSTRY = "industry";
  @javax.annotation.Nullable  private Integer industry;

  public static final String JSON_PROPERTY_LANGUAGE = "language";
  @javax.annotation.Nullable  private String language;

  public static final String JSON_PROPERTY_LAST_NAME = "lastName";
  @javax.annotation.Nullable  private String lastName;

  public static final String JSON_PROPERTY_MODULE = "module";
  @javax.annotation.Nullable  private String module;

  public static final String JSON_PROPERTY_PASSWORD = "password";
  @javax.annotation.Nullable  private String password;

  public static final String JSON_PROPERTY_PASSWORD_HASH = "passwordHash";
  @javax.annotation.Nullable  private String passwordHash;

  public static final String JSON_PROPERTY_PHONE = "phone";
  @javax.annotation.Nullable  private String phone;

  public static final String JSON_PROPERTY_RECAPTCHA_RESPONSE = "recaptchaResponse";
  @javax.annotation.Nullable  private String recaptchaResponse;

  public static final String JSON_PROPERTY_RECAPTCHA_TYPE = "recaptchaType";
  @javax.annotation.Nullable  private RecaptchaType recaptchaType;

  public static final String JSON_PROPERTY_REGION = "region";
  @javax.annotation.Nullable  private String region;

  public static final String JSON_PROPERTY_AWS_REGION = "awsRegion";
  @javax.annotation.Nullable  private String awsRegion;

  public static final String JSON_PROPERTY_STATUS = "status";
  @javax.annotation.Nullable  private TenantStatus status;

  public static final String JSON_PROPERTY_SKIP_WELCOME = "skipWelcome";
  @javax.annotation.Nullable  private Boolean skipWelcome;

  public static final String JSON_PROPERTY_TIME_ZONE_NAME = "timeZoneName";
  @javax.annotation.Nullable  private String timeZoneName;

  public static final String JSON_PROPERTY_SPAM = "spam";
  @javax.annotation.Nullable  private Boolean spam;

  public static final String JSON_PROPERTY_CALLS = "calls";
  @javax.annotation.Nullable  private Boolean calls;

  public static final String JSON_PROPERTY_APP_KEY = "appKey";
  @javax.annotation.Nullable  private String appKey;

  public static final String JSON_PROPERTY_LIMITED_ACCESS_SPACE = "limitedAccessSpace";
  @javax.annotation.Nullable  private Boolean limitedAccessSpace;

  public static final String JSON_PROPERTY_THIRD_PARTY_PROFILE = "thirdPartyProfile";
  @javax.annotation.Nullable  private String thirdPartyProfile;

  public static final String JSON_PROPERTY_PROVIDER = "provider";
  @javax.annotation.Nullable  private String provider;

  public static final String JSON_PROPERTY_ACCESS_TOKEN = "accessToken";
  @javax.annotation.Nullable  private String accessToken;

  public static final String JSON_PROPERTY_CODE_O_AUTH = "codeOAuth";
  @javax.annotation.Nullable  private String codeOAuth;

  public static final String JSON_PROPERTY_PROVISION_PROVIDER = "provisionProvider";
  @javax.annotation.Nonnull  private ProvisionProviderDto provisionProvider;

  public ProvisionPortalRequestDto() {
  }


  public ProvisionPortalRequestDto portalName(@javax.annotation.Nullable String portalName) {
    
    this.portalName = portalName;
    return this;
  }

  /**
   * The portal name.
   * @return portalName
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PORTAL_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getPortalName() {
    return portalName;
  }


  @JsonProperty(value = JSON_PROPERTY_PORTAL_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPortalName(@javax.annotation.Nullable String portalName) {
    this.portalName = portalName;
  }

  public ProvisionPortalRequestDto tenantId(@javax.annotation.Nullable Integer tenantId) {
    
    this.tenantId = tenantId;
    return this;
  }

  /**
   * The tenant ID.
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

  public ProvisionPortalRequestDto affiliateId(@javax.annotation.Nullable String affiliateId) {
    
    this.affiliateId = affiliateId;
    return this;
  }

  /**
   * The affiliate ID.
   * @return affiliateId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_AFFILIATE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getAffiliateId() {
    return affiliateId;
  }


  @JsonProperty(value = JSON_PROPERTY_AFFILIATE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAffiliateId(@javax.annotation.Nullable String affiliateId) {
    this.affiliateId = affiliateId;
  }

  public ProvisionPortalRequestDto partnerId(@javax.annotation.Nullable String partnerId) {
    
    this.partnerId = partnerId;
    return this;
  }

  /**
   * The partner ID.
   * @return partnerId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PARTNER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getPartnerId() {
    return partnerId;
  }


  @JsonProperty(value = JSON_PROPERTY_PARTNER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPartnerId(@javax.annotation.Nullable String partnerId) {
    this.partnerId = partnerId;
  }

  public ProvisionPortalRequestDto campaign(@javax.annotation.Nullable String campaign) {
    
    this.campaign = campaign;
    return this;
  }

  /**
   * The portal campaign.
   * @return campaign
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CAMPAIGN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getCampaign() {
    return campaign;
  }


  @JsonProperty(value = JSON_PROPERTY_CAMPAIGN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCampaign(@javax.annotation.Nullable String campaign) {
    this.campaign = campaign;
  }

  public ProvisionPortalRequestDto firstName(@javax.annotation.Nullable String firstName) {
    
    this.firstName = firstName;
    return this;
  }

  /**
   * The first name of the portal owner.
   * @return firstName
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_FIRST_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getFirstName() {
    return firstName;
  }


  @JsonProperty(value = JSON_PROPERTY_FIRST_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setFirstName(@javax.annotation.Nullable String firstName) {
    this.firstName = firstName;
  }

  public ProvisionPortalRequestDto email(@javax.annotation.Nullable String email) {
    
    this.email = email;
    return this;
  }

  /**
   * The email address of the portal owner.
   * @return email
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_EMAIL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getEmail() {
    return email;
  }


  @JsonProperty(value = JSON_PROPERTY_EMAIL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEmail(@javax.annotation.Nullable String email) {
    this.email = email;
  }

  public ProvisionPortalRequestDto industry(@javax.annotation.Nullable Integer industry) {
    
    this.industry = industry;
    return this;
  }

  /**
   * The tenant industry.
   * @return industry
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_INDUSTRY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getIndustry() {
    return industry;
  }


  @JsonProperty(value = JSON_PROPERTY_INDUSTRY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIndustry(@javax.annotation.Nullable Integer industry) {
    this.industry = industry;
  }

  public ProvisionPortalRequestDto language(@javax.annotation.Nullable String language) {
    
    this.language = language;
    return this;
  }

  /**
   * The portal language.
   * @return language
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LANGUAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getLanguage() {
    return language;
  }


  @JsonProperty(value = JSON_PROPERTY_LANGUAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLanguage(@javax.annotation.Nullable String language) {
    this.language = language;
  }

  public ProvisionPortalRequestDto lastName(@javax.annotation.Nullable String lastName) {
    
    this.lastName = lastName;
    return this;
  }

  /**
   * The last name of the portal owner.
   * @return lastName
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LAST_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getLastName() {
    return lastName;
  }


  @JsonProperty(value = JSON_PROPERTY_LAST_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLastName(@javax.annotation.Nullable String lastName) {
    this.lastName = lastName;
  }

  public ProvisionPortalRequestDto module(@javax.annotation.Nullable String module) {
    
    this.module = module;
    return this;
  }

  /**
   * The name for the storage module to be configured.
   * @return module
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_MODULE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getModule() {
    return module;
  }


  @JsonProperty(value = JSON_PROPERTY_MODULE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setModule(@javax.annotation.Nullable String module) {
    this.module = module;
  }

  public ProvisionPortalRequestDto password(@javax.annotation.Nullable String password) {
    
    this.password = password;
    return this;
  }

  /**
   * The password of the portal owner.
   * @return password
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PASSWORD, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getPassword() {
    return password;
  }


  @JsonProperty(value = JSON_PROPERTY_PASSWORD, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPassword(@javax.annotation.Nullable String password) {
    this.password = password;
  }

  public ProvisionPortalRequestDto passwordHash(@javax.annotation.Nullable String passwordHash) {
    
    this.passwordHash = passwordHash;
    return this;
  }

  /**
   * The password hash.
   * @return passwordHash
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PASSWORD_HASH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getPasswordHash() {
    return passwordHash;
  }


  @JsonProperty(value = JSON_PROPERTY_PASSWORD_HASH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPasswordHash(@javax.annotation.Nullable String passwordHash) {
    this.passwordHash = passwordHash;
  }

  public ProvisionPortalRequestDto phone(@javax.annotation.Nullable String phone) {
    
    this.phone = phone;
    return this;
  }

  /**
   * The phone numberr of the portal owner.
   * @return phone
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PHONE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getPhone() {
    return phone;
  }


  @JsonProperty(value = JSON_PROPERTY_PHONE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPhone(@javax.annotation.Nullable String phone) {
    this.phone = phone;
  }

  public ProvisionPortalRequestDto recaptchaResponse(@javax.annotation.Nullable String recaptchaResponse) {
    
    this.recaptchaResponse = recaptchaResponse;
    return this;
  }

  /**
   * The user's response to the CAPTCHA challenge.
   * @return recaptchaResponse
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_RECAPTCHA_RESPONSE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getRecaptchaResponse() {
    return recaptchaResponse;
  }


  @JsonProperty(value = JSON_PROPERTY_RECAPTCHA_RESPONSE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRecaptchaResponse(@javax.annotation.Nullable String recaptchaResponse) {
    this.recaptchaResponse = recaptchaResponse;
  }

  public ProvisionPortalRequestDto recaptchaType(@javax.annotation.Nullable RecaptchaType recaptchaType) {
    
    this.recaptchaType = recaptchaType;
    return this;
  }

  /**
   * The type of CAPTCHA validation used.
   * @return recaptchaType
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_RECAPTCHA_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public RecaptchaType getRecaptchaType() {
    return recaptchaType;
  }


  @JsonProperty(value = JSON_PROPERTY_RECAPTCHA_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRecaptchaType(@javax.annotation.Nullable RecaptchaType recaptchaType) {
    this.recaptchaType = recaptchaType;
  }

  public ProvisionPortalRequestDto region(@javax.annotation.Nullable String region) {
    
    this.region = region;
    return this;
  }

  /**
   * The portal region.
   * @return region
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_REGION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getRegion() {
    return region;
  }


  @JsonProperty(value = JSON_PROPERTY_REGION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRegion(@javax.annotation.Nullable String region) {
    this.region = region;
  }

  public ProvisionPortalRequestDto awsRegion(@javax.annotation.Nullable String awsRegion) {
    
    this.awsRegion = awsRegion;
    return this;
  }

  /**
   * The portal AWS region.
   * @return awsRegion
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_AWS_REGION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getAwsRegion() {
    return awsRegion;
  }


  @JsonProperty(value = JSON_PROPERTY_AWS_REGION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAwsRegion(@javax.annotation.Nullable String awsRegion) {
    this.awsRegion = awsRegion;
  }

  public ProvisionPortalRequestDto status(@javax.annotation.Nullable TenantStatus status) {
    
    this.status = status;
    return this;
  }

  /**
   * The tenant status.
   * @return status
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_STATUS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public TenantStatus getStatus() {
    return status;
  }


  @JsonProperty(value = JSON_PROPERTY_STATUS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStatus(@javax.annotation.Nullable TenantStatus status) {
    this.status = status;
  }

  public ProvisionPortalRequestDto skipWelcome(@javax.annotation.Nullable Boolean skipWelcome) {
    
    this.skipWelcome = skipWelcome;
    return this;
  }

  /**
   * Specifies whether to send the welcome email to the user or not.
   * @return skipWelcome
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SKIP_WELCOME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getSkipWelcome() {
    return skipWelcome;
  }


  @JsonProperty(value = JSON_PROPERTY_SKIP_WELCOME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSkipWelcome(@javax.annotation.Nullable Boolean skipWelcome) {
    this.skipWelcome = skipWelcome;
  }

  public ProvisionPortalRequestDto timeZoneName(@javax.annotation.Nullable String timeZoneName) {
    
    this.timeZoneName = timeZoneName;
    return this;
  }

  /**
   * The portal time zone name.
   * @return timeZoneName
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TIME_ZONE_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getTimeZoneName() {
    return timeZoneName;
  }


  @JsonProperty(value = JSON_PROPERTY_TIME_ZONE_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTimeZoneName(@javax.annotation.Nullable String timeZoneName) {
    this.timeZoneName = timeZoneName;
  }

  public ProvisionPortalRequestDto spam(@javax.annotation.Nullable Boolean spam) {
    
    this.spam = spam;
    return this;
  }

  /**
   * Specifies if the ONLYOFFICE newsletter is allowed or not.
   * @return spam
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SPAM, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getSpam() {
    return spam;
  }


  @JsonProperty(value = JSON_PROPERTY_SPAM, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSpam(@javax.annotation.Nullable Boolean spam) {
    this.spam = spam;
  }

  public ProvisionPortalRequestDto calls(@javax.annotation.Nullable Boolean calls) {
    
    this.calls = calls;
    return this;
  }

  /**
   * Specifies if the calls are available for the current tenant or not.
   * @return calls
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CALLS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getCalls() {
    return calls;
  }


  @JsonProperty(value = JSON_PROPERTY_CALLS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCalls(@javax.annotation.Nullable Boolean calls) {
    this.calls = calls;
  }

  public ProvisionPortalRequestDto appKey(@javax.annotation.Nullable String appKey) {
    
    this.appKey = appKey;
    return this;
  }

  /**
   * The application key.
   * @return appKey
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_APP_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getAppKey() {
    return appKey;
  }


  @JsonProperty(value = JSON_PROPERTY_APP_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAppKey(@javax.annotation.Nullable String appKey) {
    this.appKey = appKey;
  }

  public ProvisionPortalRequestDto limitedAccessSpace(@javax.annotation.Nullable Boolean limitedAccessSpace) {
    
    this.limitedAccessSpace = limitedAccessSpace;
    return this;
  }

  /**
   * Specifies whether the access to the space management is limited or not.
   * @return limitedAccessSpace
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LIMITED_ACCESS_SPACE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getLimitedAccessSpace() {
    return limitedAccessSpace;
  }


  @JsonProperty(value = JSON_PROPERTY_LIMITED_ACCESS_SPACE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLimitedAccessSpace(@javax.annotation.Nullable Boolean limitedAccessSpace) {
    this.limitedAccessSpace = limitedAccessSpace;
  }

  public ProvisionPortalRequestDto thirdPartyProfile(@javax.annotation.Nullable String thirdPartyProfile) {
    
    this.thirdPartyProfile = thirdPartyProfile;
    return this;
  }

  /**
   * The serialized third party profile.
   * @return thirdPartyProfile
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_THIRD_PARTY_PROFILE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getThirdPartyProfile() {
    return thirdPartyProfile;
  }


  @JsonProperty(value = JSON_PROPERTY_THIRD_PARTY_PROFILE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setThirdPartyProfile(@javax.annotation.Nullable String thirdPartyProfile) {
    this.thirdPartyProfile = thirdPartyProfile;
  }

  public ProvisionPortalRequestDto provider(@javax.annotation.Nullable String provider) {
    
    this.provider = provider;
    return this;
  }

  /**
   * The type of authentication provider (e.g., internal, Google, Azure).
   * @return provider
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PROVIDER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getProvider() {
    return provider;
  }


  @JsonProperty(value = JSON_PROPERTY_PROVIDER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setProvider(@javax.annotation.Nullable String provider) {
    this.provider = provider;
  }

  public ProvisionPortalRequestDto accessToken(@javax.annotation.Nullable String accessToken) {
    
    this.accessToken = accessToken;
    return this;
  }

  /**
   * The access token used for authentication with external providers.
   * @return accessToken
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ACCESS_TOKEN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getAccessToken() {
    return accessToken;
  }


  @JsonProperty(value = JSON_PROPERTY_ACCESS_TOKEN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAccessToken(@javax.annotation.Nullable String accessToken) {
    this.accessToken = accessToken;
  }

  public ProvisionPortalRequestDto codeOAuth(@javax.annotation.Nullable String codeOAuth) {
    
    this.codeOAuth = codeOAuth;
    return this;
  }

  /**
   * The authorization code used for obtaining OAuth tokens.
   * @return codeOAuth
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CODE_O_AUTH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getCodeOAuth() {
    return codeOAuth;
  }


  @JsonProperty(value = JSON_PROPERTY_CODE_O_AUTH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCodeOAuth(@javax.annotation.Nullable String codeOAuth) {
    this.codeOAuth = codeOAuth;
  }

  public ProvisionPortalRequestDto provisionProvider(@javax.annotation.Nonnull ProvisionProviderDto provisionProvider) {
    
    this.provisionProvider = provisionProvider;
    return this;
  }

  /**
   * The OAuth provider configuration.
   * @return provisionProvider
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_PROVISION_PROVIDER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public ProvisionProviderDto getProvisionProvider() {
    return provisionProvider;
  }


  @JsonProperty(value = JSON_PROPERTY_PROVISION_PROVIDER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setProvisionProvider(@javax.annotation.Nonnull ProvisionProviderDto provisionProvider) {
    this.provisionProvider = provisionProvider;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProvisionPortalRequestDto provisionPortalRequestDto = (ProvisionPortalRequestDto) o;
    return Objects.equals(this.portalName, provisionPortalRequestDto.portalName) &&
        Objects.equals(this.tenantId, provisionPortalRequestDto.tenantId) &&
        Objects.equals(this.affiliateId, provisionPortalRequestDto.affiliateId) &&
        Objects.equals(this.partnerId, provisionPortalRequestDto.partnerId) &&
        Objects.equals(this.campaign, provisionPortalRequestDto.campaign) &&
        Objects.equals(this.firstName, provisionPortalRequestDto.firstName) &&
        Objects.equals(this.email, provisionPortalRequestDto.email) &&
        Objects.equals(this.industry, provisionPortalRequestDto.industry) &&
        Objects.equals(this.language, provisionPortalRequestDto.language) &&
        Objects.equals(this.lastName, provisionPortalRequestDto.lastName) &&
        Objects.equals(this.module, provisionPortalRequestDto.module) &&
        Objects.equals(this.password, provisionPortalRequestDto.password) &&
        Objects.equals(this.passwordHash, provisionPortalRequestDto.passwordHash) &&
        Objects.equals(this.phone, provisionPortalRequestDto.phone) &&
        Objects.equals(this.recaptchaResponse, provisionPortalRequestDto.recaptchaResponse) &&
        Objects.equals(this.recaptchaType, provisionPortalRequestDto.recaptchaType) &&
        Objects.equals(this.region, provisionPortalRequestDto.region) &&
        Objects.equals(this.awsRegion, provisionPortalRequestDto.awsRegion) &&
        Objects.equals(this.status, provisionPortalRequestDto.status) &&
        Objects.equals(this.skipWelcome, provisionPortalRequestDto.skipWelcome) &&
        Objects.equals(this.timeZoneName, provisionPortalRequestDto.timeZoneName) &&
        Objects.equals(this.spam, provisionPortalRequestDto.spam) &&
        Objects.equals(this.calls, provisionPortalRequestDto.calls) &&
        Objects.equals(this.appKey, provisionPortalRequestDto.appKey) &&
        Objects.equals(this.limitedAccessSpace, provisionPortalRequestDto.limitedAccessSpace) &&
        Objects.equals(this.thirdPartyProfile, provisionPortalRequestDto.thirdPartyProfile) &&
        Objects.equals(this.provider, provisionPortalRequestDto.provider) &&
        Objects.equals(this.accessToken, provisionPortalRequestDto.accessToken) &&
        Objects.equals(this.codeOAuth, provisionPortalRequestDto.codeOAuth) &&
        Objects.equals(this.provisionProvider, provisionPortalRequestDto.provisionProvider);
  }

  @Override
  public int hashCode() {
    return Objects.hash(portalName, tenantId, affiliateId, partnerId, campaign, firstName, email, industry, language, lastName, module, password, passwordHash, phone, recaptchaResponse, recaptchaType, region, awsRegion, status, skipWelcome, timeZoneName, spam, calls, appKey, limitedAccessSpace, thirdPartyProfile, provider, accessToken, codeOAuth, provisionProvider);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProvisionPortalRequestDto {\n");
    sb.append("    portalName: ").append(toIndentedString(portalName)).append("\n");
    sb.append("    tenantId: ").append(toIndentedString(tenantId)).append("\n");
    sb.append("    affiliateId: ").append(toIndentedString(affiliateId)).append("\n");
    sb.append("    partnerId: ").append(toIndentedString(partnerId)).append("\n");
    sb.append("    campaign: ").append(toIndentedString(campaign)).append("\n");
    sb.append("    firstName: ").append(toIndentedString(firstName)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    industry: ").append(toIndentedString(industry)).append("\n");
    sb.append("    language: ").append(toIndentedString(language)).append("\n");
    sb.append("    lastName: ").append(toIndentedString(lastName)).append("\n");
    sb.append("    module: ").append(toIndentedString(module)).append("\n");
    sb.append("    password: ").append(toIndentedString(password)).append("\n");
    sb.append("    passwordHash: ").append(toIndentedString(passwordHash)).append("\n");
    sb.append("    phone: ").append(toIndentedString(phone)).append("\n");
    sb.append("    recaptchaResponse: ").append(toIndentedString(recaptchaResponse)).append("\n");
    sb.append("    recaptchaType: ").append(toIndentedString(recaptchaType)).append("\n");
    sb.append("    region: ").append(toIndentedString(region)).append("\n");
    sb.append("    awsRegion: ").append(toIndentedString(awsRegion)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    skipWelcome: ").append(toIndentedString(skipWelcome)).append("\n");
    sb.append("    timeZoneName: ").append(toIndentedString(timeZoneName)).append("\n");
    sb.append("    spam: ").append(toIndentedString(spam)).append("\n");
    sb.append("    calls: ").append(toIndentedString(calls)).append("\n");
    sb.append("    appKey: ").append(toIndentedString(appKey)).append("\n");
    sb.append("    limitedAccessSpace: ").append(toIndentedString(limitedAccessSpace)).append("\n");
    sb.append("    thirdPartyProfile: ").append(toIndentedString(thirdPartyProfile)).append("\n");
    sb.append("    provider: ").append(toIndentedString(provider)).append("\n");
    sb.append("    accessToken: ").append(toIndentedString(accessToken)).append("\n");
    sb.append("    codeOAuth: ").append(toIndentedString(codeOAuth)).append("\n");
    sb.append("    provisionProvider: ").append(toIndentedString(provisionProvider)).append("\n");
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

    // add `portalName` to the URL query string
    if (getPortalName() != null) {
      try {
        joiner.add(String.format("%sportalName%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPortalName()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `affiliateId` to the URL query string
    if (getAffiliateId() != null) {
      try {
        joiner.add(String.format("%saffiliateId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAffiliateId()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `campaign` to the URL query string
    if (getCampaign() != null) {
      try {
        joiner.add(String.format("%scampaign%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCampaign()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `firstName` to the URL query string
    if (getFirstName() != null) {
      try {
        joiner.add(String.format("%sfirstName%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getFirstName()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `email` to the URL query string
    if (getEmail() != null) {
      try {
        joiner.add(String.format("%semail%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getEmail()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `lastName` to the URL query string
    if (getLastName() != null) {
      try {
        joiner.add(String.format("%slastName%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLastName()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `module` to the URL query string
    if (getModule() != null) {
      try {
        joiner.add(String.format("%smodule%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getModule()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `password` to the URL query string
    if (getPassword() != null) {
      try {
        joiner.add(String.format("%spassword%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPassword()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `passwordHash` to the URL query string
    if (getPasswordHash() != null) {
      try {
        joiner.add(String.format("%spasswordHash%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPasswordHash()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `phone` to the URL query string
    if (getPhone() != null) {
      try {
        joiner.add(String.format("%sphone%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPhone()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `recaptchaResponse` to the URL query string
    if (getRecaptchaResponse() != null) {
      try {
        joiner.add(String.format("%srecaptchaResponse%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRecaptchaResponse()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `recaptchaType` to the URL query string
    if (getRecaptchaType() != null) {
      try {
        joiner.add(String.format("%srecaptchaType%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRecaptchaType()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `region` to the URL query string
    if (getRegion() != null) {
      try {
        joiner.add(String.format("%sregion%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRegion()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `awsRegion` to the URL query string
    if (getAwsRegion() != null) {
      try {
        joiner.add(String.format("%sawsRegion%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAwsRegion()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `skipWelcome` to the URL query string
    if (getSkipWelcome() != null) {
      try {
        joiner.add(String.format("%sskipWelcome%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getSkipWelcome()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `spam` to the URL query string
    if (getSpam() != null) {
      try {
        joiner.add(String.format("%sspam%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getSpam()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `calls` to the URL query string
    if (getCalls() != null) {
      try {
        joiner.add(String.format("%scalls%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCalls()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `appKey` to the URL query string
    if (getAppKey() != null) {
      try {
        joiner.add(String.format("%sappKey%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAppKey()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `limitedAccessSpace` to the URL query string
    if (getLimitedAccessSpace() != null) {
      try {
        joiner.add(String.format("%slimitedAccessSpace%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLimitedAccessSpace()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `thirdPartyProfile` to the URL query string
    if (getThirdPartyProfile() != null) {
      try {
        joiner.add(String.format("%sthirdPartyProfile%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getThirdPartyProfile()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `provider` to the URL query string
    if (getProvider() != null) {
      try {
        joiner.add(String.format("%sprovider%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getProvider()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `accessToken` to the URL query string
    if (getAccessToken() != null) {
      try {
        joiner.add(String.format("%saccessToken%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAccessToken()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `codeOAuth` to the URL query string
    if (getCodeOAuth() != null) {
      try {
        joiner.add(String.format("%scodeOAuth%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCodeOAuth()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `provisionProvider` to the URL query string
    if (getProvisionProvider() != null) {
      joiner.add(getProvisionProvider().toUrlQueryString(prefix + "provisionProvider" + suffix));
    }

    return joiner.toString();
  }

}

