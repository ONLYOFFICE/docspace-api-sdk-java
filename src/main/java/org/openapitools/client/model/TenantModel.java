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
import org.openapitools.client.model.RecaptchaType;
import org.openapitools.client.model.TenantStatus;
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
 * The request parameters for managing a portal.
 */
@JsonPropertyOrder({
  TenantModel.JSON_PROPERTY_PORTAL_NAME,
  TenantModel.JSON_PROPERTY_TENANT_ID,
  TenantModel.JSON_PROPERTY_AFFILIATE_ID,
  TenantModel.JSON_PROPERTY_PARTNER_ID,
  TenantModel.JSON_PROPERTY_CAMPAIGN,
  TenantModel.JSON_PROPERTY_FIRST_NAME,
  TenantModel.JSON_PROPERTY_EMAIL,
  TenantModel.JSON_PROPERTY_INDUSTRY,
  TenantModel.JSON_PROPERTY_LANGUAGE,
  TenantModel.JSON_PROPERTY_LAST_NAME,
  TenantModel.JSON_PROPERTY_MODULE,
  TenantModel.JSON_PROPERTY_PASSWORD,
  TenantModel.JSON_PROPERTY_PASSWORD_HASH,
  TenantModel.JSON_PROPERTY_PHONE,
  TenantModel.JSON_PROPERTY_RECAPTCHA_RESPONSE,
  TenantModel.JSON_PROPERTY_RECAPTCHA_TYPE,
  TenantModel.JSON_PROPERTY_REGION,
  TenantModel.JSON_PROPERTY_AWS_REGION,
  TenantModel.JSON_PROPERTY_STATUS,
  TenantModel.JSON_PROPERTY_SKIP_WELCOME,
  TenantModel.JSON_PROPERTY_TIME_ZONE_NAME,
  TenantModel.JSON_PROPERTY_SPAM,
  TenantModel.JSON_PROPERTY_CALLS,
  TenantModel.JSON_PROPERTY_APP_KEY,
  TenantModel.JSON_PROPERTY_LIMITED_ACCESS_SPACE,
  TenantModel.JSON_PROPERTY_THIRD_PARTY_PROFILE,
  TenantModel.JSON_PROPERTY_PROVIDER,
  TenantModel.JSON_PROPERTY_ACCESS_TOKEN,
  TenantModel.JSON_PROPERTY_CODE_O_AUTH
})

public class TenantModel {
  public static final String JSON_PROPERTY_PORTAL_NAME = "portalName";
  @javax.annotation.Nullable  private JsonNullable<String> portalName = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_TENANT_ID = "tenantId";
  @javax.annotation.Nullable  private JsonNullable<Integer> tenantId = JsonNullable.<Integer>undefined();

  public static final String JSON_PROPERTY_AFFILIATE_ID = "affiliateId";
  @javax.annotation.Nullable  private JsonNullable<String> affiliateId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PARTNER_ID = "partnerId";
  @javax.annotation.Nullable  private JsonNullable<String> partnerId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_CAMPAIGN = "campaign";
  @javax.annotation.Nullable  private JsonNullable<String> campaign = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_FIRST_NAME = "firstName";
  @javax.annotation.Nullable  private JsonNullable<String> firstName = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_EMAIL = "email";
  @javax.annotation.Nullable  private JsonNullable<String> email = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_INDUSTRY = "industry";
  @javax.annotation.Nullable  private Integer industry;

  public static final String JSON_PROPERTY_LANGUAGE = "language";
  @javax.annotation.Nullable  private JsonNullable<String> language = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_LAST_NAME = "lastName";
  @javax.annotation.Nullable  private JsonNullable<String> lastName = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_MODULE = "module";
  @javax.annotation.Nullable  private JsonNullable<String> module = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PASSWORD = "password";
  @javax.annotation.Nullable  private JsonNullable<String> password = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PASSWORD_HASH = "passwordHash";
  @javax.annotation.Nullable  private JsonNullable<String> passwordHash = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PHONE = "phone";
  @javax.annotation.Nullable  private JsonNullable<String> phone = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_RECAPTCHA_RESPONSE = "recaptchaResponse";
  @javax.annotation.Nullable  private JsonNullable<String> recaptchaResponse = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_RECAPTCHA_TYPE = "recaptchaType";
  @javax.annotation.Nullable  private RecaptchaType recaptchaType;

  public static final String JSON_PROPERTY_REGION = "region";
  @javax.annotation.Nullable  private JsonNullable<String> region = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_AWS_REGION = "awsRegion";
  @javax.annotation.Nullable  private JsonNullable<String> awsRegion = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_STATUS = "status";
  @javax.annotation.Nullable  private TenantStatus status;

  public static final String JSON_PROPERTY_SKIP_WELCOME = "skipWelcome";
  @javax.annotation.Nullable  private Boolean skipWelcome;

  public static final String JSON_PROPERTY_TIME_ZONE_NAME = "timeZoneName";
  @javax.annotation.Nullable  private JsonNullable<String> timeZoneName = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_SPAM = "spam";
  @javax.annotation.Nullable  private Boolean spam;

  public static final String JSON_PROPERTY_CALLS = "calls";
  @javax.annotation.Nullable  private Boolean calls;

  public static final String JSON_PROPERTY_APP_KEY = "appKey";
  @javax.annotation.Nullable  private JsonNullable<String> appKey = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_LIMITED_ACCESS_SPACE = "limitedAccessSpace";
  @javax.annotation.Nullable  private Boolean limitedAccessSpace;

  public static final String JSON_PROPERTY_THIRD_PARTY_PROFILE = "thirdPartyProfile";
  @javax.annotation.Nullable  private JsonNullable<String> thirdPartyProfile = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PROVIDER = "provider";
  @javax.annotation.Nullable  private JsonNullable<String> provider = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_ACCESS_TOKEN = "accessToken";
  @javax.annotation.Nullable  private JsonNullable<String> accessToken = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_CODE_O_AUTH = "codeOAuth";
  @javax.annotation.Nullable  private JsonNullable<String> codeOAuth = JsonNullable.<String>undefined();

  public TenantModel() {
  }


  public TenantModel portalName(@javax.annotation.Nullable String portalName) {
    this.portalName = JsonNullable.<String>of(portalName);
    
    return this;
  }

  /**
   * The portal name.
   * @return portalName
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getPortalName() {
        return portalName.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PORTAL_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getPortalName_JsonNullable() {
    return portalName;
  }
  
  @JsonProperty(JSON_PROPERTY_PORTAL_NAME)
  public void setPortalName_JsonNullable(JsonNullable<String> portalName) {
    this.portalName = portalName;
  }

  public void setPortalName(@javax.annotation.Nullable String portalName) {
    this.portalName = JsonNullable.<String>of(portalName);
  }

  public TenantModel tenantId(@javax.annotation.Nullable Integer tenantId) {
    this.tenantId = JsonNullable.<Integer>of(tenantId);
    
    return this;
  }

  /**
   * The tenant ID.
   * @return tenantId
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Integer getTenantId() {
        return tenantId.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_TENANT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Integer> getTenantId_JsonNullable() {
    return tenantId;
  }
  
  @JsonProperty(JSON_PROPERTY_TENANT_ID)
  public void setTenantId_JsonNullable(JsonNullable<Integer> tenantId) {
    this.tenantId = tenantId;
  }

  public void setTenantId(@javax.annotation.Nullable Integer tenantId) {
    this.tenantId = JsonNullable.<Integer>of(tenantId);
  }

  public TenantModel affiliateId(@javax.annotation.Nullable String affiliateId) {
    this.affiliateId = JsonNullable.<String>of(affiliateId);
    
    return this;
  }

  /**
   * The affiliate ID.
   * @return affiliateId
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getAffiliateId() {
        return affiliateId.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_AFFILIATE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getAffiliateId_JsonNullable() {
    return affiliateId;
  }
  
  @JsonProperty(JSON_PROPERTY_AFFILIATE_ID)
  public void setAffiliateId_JsonNullable(JsonNullable<String> affiliateId) {
    this.affiliateId = affiliateId;
  }

  public void setAffiliateId(@javax.annotation.Nullable String affiliateId) {
    this.affiliateId = JsonNullable.<String>of(affiliateId);
  }

  public TenantModel partnerId(@javax.annotation.Nullable String partnerId) {
    this.partnerId = JsonNullable.<String>of(partnerId);
    
    return this;
  }

  /**
   * The partner ID.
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

  public TenantModel campaign(@javax.annotation.Nullable String campaign) {
    this.campaign = JsonNullable.<String>of(campaign);
    
    return this;
  }

  /**
   * The portal campaign.
   * @return campaign
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getCampaign() {
        return campaign.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_CAMPAIGN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getCampaign_JsonNullable() {
    return campaign;
  }
  
  @JsonProperty(JSON_PROPERTY_CAMPAIGN)
  public void setCampaign_JsonNullable(JsonNullable<String> campaign) {
    this.campaign = campaign;
  }

  public void setCampaign(@javax.annotation.Nullable String campaign) {
    this.campaign = JsonNullable.<String>of(campaign);
  }

  public TenantModel firstName(@javax.annotation.Nullable String firstName) {
    this.firstName = JsonNullable.<String>of(firstName);
    
    return this;
  }

  /**
   * The first name of the portal owner.
   * @return firstName
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getFirstName() {
        return firstName.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_FIRST_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getFirstName_JsonNullable() {
    return firstName;
  }
  
  @JsonProperty(JSON_PROPERTY_FIRST_NAME)
  public void setFirstName_JsonNullable(JsonNullable<String> firstName) {
    this.firstName = firstName;
  }

  public void setFirstName(@javax.annotation.Nullable String firstName) {
    this.firstName = JsonNullable.<String>of(firstName);
  }

  public TenantModel email(@javax.annotation.Nullable String email) {
    this.email = JsonNullable.<String>of(email);
    
    return this;
  }

  /**
   * The email address of the portal owner.
   * @return email
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getEmail() {
        return email.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_EMAIL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getEmail_JsonNullable() {
    return email;
  }
  
  @JsonProperty(JSON_PROPERTY_EMAIL)
  public void setEmail_JsonNullable(JsonNullable<String> email) {
    this.email = email;
  }

  public void setEmail(@javax.annotation.Nullable String email) {
    this.email = JsonNullable.<String>of(email);
  }

  public TenantModel industry(@javax.annotation.Nullable Integer industry) {
    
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

  public TenantModel language(@javax.annotation.Nullable String language) {
    this.language = JsonNullable.<String>of(language);
    
    return this;
  }

  /**
   * The portal language.
   * @return language
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getLanguage() {
        return language.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_LANGUAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getLanguage_JsonNullable() {
    return language;
  }
  
  @JsonProperty(JSON_PROPERTY_LANGUAGE)
  public void setLanguage_JsonNullable(JsonNullable<String> language) {
    this.language = language;
  }

  public void setLanguage(@javax.annotation.Nullable String language) {
    this.language = JsonNullable.<String>of(language);
  }

  public TenantModel lastName(@javax.annotation.Nullable String lastName) {
    this.lastName = JsonNullable.<String>of(lastName);
    
    return this;
  }

  /**
   * The last name of the portal owner.
   * @return lastName
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getLastName() {
        return lastName.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_LAST_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getLastName_JsonNullable() {
    return lastName;
  }
  
  @JsonProperty(JSON_PROPERTY_LAST_NAME)
  public void setLastName_JsonNullable(JsonNullable<String> lastName) {
    this.lastName = lastName;
  }

  public void setLastName(@javax.annotation.Nullable String lastName) {
    this.lastName = JsonNullable.<String>of(lastName);
  }

  public TenantModel module(@javax.annotation.Nullable String module) {
    this.module = JsonNullable.<String>of(module);
    
    return this;
  }

  /**
   * The name for the storage module to be configured.
   * @return module
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getModule() {
        return module.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_MODULE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getModule_JsonNullable() {
    return module;
  }
  
  @JsonProperty(JSON_PROPERTY_MODULE)
  public void setModule_JsonNullable(JsonNullable<String> module) {
    this.module = module;
  }

  public void setModule(@javax.annotation.Nullable String module) {
    this.module = JsonNullable.<String>of(module);
  }

  public TenantModel password(@javax.annotation.Nullable String password) {
    this.password = JsonNullable.<String>of(password);
    
    return this;
  }

  /**
   * The password of the portal owner.
   * @return password
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getPassword() {
        return password.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PASSWORD, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getPassword_JsonNullable() {
    return password;
  }
  
  @JsonProperty(JSON_PROPERTY_PASSWORD)
  public void setPassword_JsonNullable(JsonNullable<String> password) {
    this.password = password;
  }

  public void setPassword(@javax.annotation.Nullable String password) {
    this.password = JsonNullable.<String>of(password);
  }

  public TenantModel passwordHash(@javax.annotation.Nullable String passwordHash) {
    this.passwordHash = JsonNullable.<String>of(passwordHash);
    
    return this;
  }

  /**
   * The password hash.
   * @return passwordHash
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getPasswordHash() {
        return passwordHash.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PASSWORD_HASH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getPasswordHash_JsonNullable() {
    return passwordHash;
  }
  
  @JsonProperty(JSON_PROPERTY_PASSWORD_HASH)
  public void setPasswordHash_JsonNullable(JsonNullable<String> passwordHash) {
    this.passwordHash = passwordHash;
  }

  public void setPasswordHash(@javax.annotation.Nullable String passwordHash) {
    this.passwordHash = JsonNullable.<String>of(passwordHash);
  }

  public TenantModel phone(@javax.annotation.Nullable String phone) {
    this.phone = JsonNullable.<String>of(phone);
    
    return this;
  }

  /**
   * The phone numberr of the portal owner.
   * @return phone
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getPhone() {
        return phone.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PHONE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getPhone_JsonNullable() {
    return phone;
  }
  
  @JsonProperty(JSON_PROPERTY_PHONE)
  public void setPhone_JsonNullable(JsonNullable<String> phone) {
    this.phone = phone;
  }

  public void setPhone(@javax.annotation.Nullable String phone) {
    this.phone = JsonNullable.<String>of(phone);
  }

  public TenantModel recaptchaResponse(@javax.annotation.Nullable String recaptchaResponse) {
    this.recaptchaResponse = JsonNullable.<String>of(recaptchaResponse);
    
    return this;
  }

  /**
   * The user's response to the CAPTCHA challenge.
   * @return recaptchaResponse
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getRecaptchaResponse() {
        return recaptchaResponse.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_RECAPTCHA_RESPONSE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getRecaptchaResponse_JsonNullable() {
    return recaptchaResponse;
  }
  
  @JsonProperty(JSON_PROPERTY_RECAPTCHA_RESPONSE)
  public void setRecaptchaResponse_JsonNullable(JsonNullable<String> recaptchaResponse) {
    this.recaptchaResponse = recaptchaResponse;
  }

  public void setRecaptchaResponse(@javax.annotation.Nullable String recaptchaResponse) {
    this.recaptchaResponse = JsonNullable.<String>of(recaptchaResponse);
  }

  public TenantModel recaptchaType(@javax.annotation.Nullable RecaptchaType recaptchaType) {
    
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

  public TenantModel region(@javax.annotation.Nullable String region) {
    this.region = JsonNullable.<String>of(region);
    
    return this;
  }

  /**
   * The portal region.
   * @return region
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getRegion() {
        return region.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_REGION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getRegion_JsonNullable() {
    return region;
  }
  
  @JsonProperty(JSON_PROPERTY_REGION)
  public void setRegion_JsonNullable(JsonNullable<String> region) {
    this.region = region;
  }

  public void setRegion(@javax.annotation.Nullable String region) {
    this.region = JsonNullable.<String>of(region);
  }

  public TenantModel awsRegion(@javax.annotation.Nullable String awsRegion) {
    this.awsRegion = JsonNullable.<String>of(awsRegion);
    
    return this;
  }

  /**
   * The portal AWS region.
   * @return awsRegion
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getAwsRegion() {
        return awsRegion.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_AWS_REGION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getAwsRegion_JsonNullable() {
    return awsRegion;
  }
  
  @JsonProperty(JSON_PROPERTY_AWS_REGION)
  public void setAwsRegion_JsonNullable(JsonNullable<String> awsRegion) {
    this.awsRegion = awsRegion;
  }

  public void setAwsRegion(@javax.annotation.Nullable String awsRegion) {
    this.awsRegion = JsonNullable.<String>of(awsRegion);
  }

  public TenantModel status(@javax.annotation.Nullable TenantStatus status) {
    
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

  public TenantModel skipWelcome(@javax.annotation.Nullable Boolean skipWelcome) {
    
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

  public TenantModel timeZoneName(@javax.annotation.Nullable String timeZoneName) {
    this.timeZoneName = JsonNullable.<String>of(timeZoneName);
    
    return this;
  }

  /**
   * The portal time zone name.
   * @return timeZoneName
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getTimeZoneName() {
        return timeZoneName.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_TIME_ZONE_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getTimeZoneName_JsonNullable() {
    return timeZoneName;
  }
  
  @JsonProperty(JSON_PROPERTY_TIME_ZONE_NAME)
  public void setTimeZoneName_JsonNullable(JsonNullable<String> timeZoneName) {
    this.timeZoneName = timeZoneName;
  }

  public void setTimeZoneName(@javax.annotation.Nullable String timeZoneName) {
    this.timeZoneName = JsonNullable.<String>of(timeZoneName);
  }

  public TenantModel spam(@javax.annotation.Nullable Boolean spam) {
    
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

  public TenantModel calls(@javax.annotation.Nullable Boolean calls) {
    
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

  public TenantModel appKey(@javax.annotation.Nullable String appKey) {
    this.appKey = JsonNullable.<String>of(appKey);
    
    return this;
  }

  /**
   * The application key.
   * @return appKey
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getAppKey() {
        return appKey.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_APP_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getAppKey_JsonNullable() {
    return appKey;
  }
  
  @JsonProperty(JSON_PROPERTY_APP_KEY)
  public void setAppKey_JsonNullable(JsonNullable<String> appKey) {
    this.appKey = appKey;
  }

  public void setAppKey(@javax.annotation.Nullable String appKey) {
    this.appKey = JsonNullable.<String>of(appKey);
  }

  public TenantModel limitedAccessSpace(@javax.annotation.Nullable Boolean limitedAccessSpace) {
    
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

  public TenantModel thirdPartyProfile(@javax.annotation.Nullable String thirdPartyProfile) {
    this.thirdPartyProfile = JsonNullable.<String>of(thirdPartyProfile);
    
    return this;
  }

  /**
   * The serialized third party profile.
   * @return thirdPartyProfile
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getThirdPartyProfile() {
        return thirdPartyProfile.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_THIRD_PARTY_PROFILE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getThirdPartyProfile_JsonNullable() {
    return thirdPartyProfile;
  }
  
  @JsonProperty(JSON_PROPERTY_THIRD_PARTY_PROFILE)
  public void setThirdPartyProfile_JsonNullable(JsonNullable<String> thirdPartyProfile) {
    this.thirdPartyProfile = thirdPartyProfile;
  }

  public void setThirdPartyProfile(@javax.annotation.Nullable String thirdPartyProfile) {
    this.thirdPartyProfile = JsonNullable.<String>of(thirdPartyProfile);
  }

  public TenantModel provider(@javax.annotation.Nullable String provider) {
    this.provider = JsonNullable.<String>of(provider);
    
    return this;
  }

  /**
   * The type of authentication provider (e.g., internal, Google, Azure).
   * @return provider
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getProvider() {
        return provider.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PROVIDER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getProvider_JsonNullable() {
    return provider;
  }
  
  @JsonProperty(JSON_PROPERTY_PROVIDER)
  public void setProvider_JsonNullable(JsonNullable<String> provider) {
    this.provider = provider;
  }

  public void setProvider(@javax.annotation.Nullable String provider) {
    this.provider = JsonNullable.<String>of(provider);
  }

  public TenantModel accessToken(@javax.annotation.Nullable String accessToken) {
    this.accessToken = JsonNullable.<String>of(accessToken);
    
    return this;
  }

  /**
   * The access token used for authentication with external providers.
   * @return accessToken
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getAccessToken() {
        return accessToken.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_ACCESS_TOKEN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getAccessToken_JsonNullable() {
    return accessToken;
  }
  
  @JsonProperty(JSON_PROPERTY_ACCESS_TOKEN)
  public void setAccessToken_JsonNullable(JsonNullable<String> accessToken) {
    this.accessToken = accessToken;
  }

  public void setAccessToken(@javax.annotation.Nullable String accessToken) {
    this.accessToken = JsonNullable.<String>of(accessToken);
  }

  public TenantModel codeOAuth(@javax.annotation.Nullable String codeOAuth) {
    this.codeOAuth = JsonNullable.<String>of(codeOAuth);
    
    return this;
  }

  /**
   * The authorization code used for obtaining OAuth tokens.
   * @return codeOAuth
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getCodeOAuth() {
        return codeOAuth.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_CODE_O_AUTH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getCodeOAuth_JsonNullable() {
    return codeOAuth;
  }
  
  @JsonProperty(JSON_PROPERTY_CODE_O_AUTH)
  public void setCodeOAuth_JsonNullable(JsonNullable<String> codeOAuth) {
    this.codeOAuth = codeOAuth;
  }

  public void setCodeOAuth(@javax.annotation.Nullable String codeOAuth) {
    this.codeOAuth = JsonNullable.<String>of(codeOAuth);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TenantModel tenantModel = (TenantModel) o;
    return equalsNullable(this.portalName, tenantModel.portalName) &&
        equalsNullable(this.tenantId, tenantModel.tenantId) &&
        equalsNullable(this.affiliateId, tenantModel.affiliateId) &&
        equalsNullable(this.partnerId, tenantModel.partnerId) &&
        equalsNullable(this.campaign, tenantModel.campaign) &&
        equalsNullable(this.firstName, tenantModel.firstName) &&
        equalsNullable(this.email, tenantModel.email) &&
        Objects.equals(this.industry, tenantModel.industry) &&
        equalsNullable(this.language, tenantModel.language) &&
        equalsNullable(this.lastName, tenantModel.lastName) &&
        equalsNullable(this.module, tenantModel.module) &&
        equalsNullable(this.password, tenantModel.password) &&
        equalsNullable(this.passwordHash, tenantModel.passwordHash) &&
        equalsNullable(this.phone, tenantModel.phone) &&
        equalsNullable(this.recaptchaResponse, tenantModel.recaptchaResponse) &&
        Objects.equals(this.recaptchaType, tenantModel.recaptchaType) &&
        equalsNullable(this.region, tenantModel.region) &&
        equalsNullable(this.awsRegion, tenantModel.awsRegion) &&
        Objects.equals(this.status, tenantModel.status) &&
        Objects.equals(this.skipWelcome, tenantModel.skipWelcome) &&
        equalsNullable(this.timeZoneName, tenantModel.timeZoneName) &&
        Objects.equals(this.spam, tenantModel.spam) &&
        Objects.equals(this.calls, tenantModel.calls) &&
        equalsNullable(this.appKey, tenantModel.appKey) &&
        Objects.equals(this.limitedAccessSpace, tenantModel.limitedAccessSpace) &&
        equalsNullable(this.thirdPartyProfile, tenantModel.thirdPartyProfile) &&
        equalsNullable(this.provider, tenantModel.provider) &&
        equalsNullable(this.accessToken, tenantModel.accessToken) &&
        equalsNullable(this.codeOAuth, tenantModel.codeOAuth);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(hashCodeNullable(portalName), hashCodeNullable(tenantId), hashCodeNullable(affiliateId), hashCodeNullable(partnerId), hashCodeNullable(campaign), hashCodeNullable(firstName), hashCodeNullable(email), industry, hashCodeNullable(language), hashCodeNullable(lastName), hashCodeNullable(module), hashCodeNullable(password), hashCodeNullable(passwordHash), hashCodeNullable(phone), hashCodeNullable(recaptchaResponse), recaptchaType, hashCodeNullable(region), hashCodeNullable(awsRegion), status, skipWelcome, hashCodeNullable(timeZoneName), spam, calls, hashCodeNullable(appKey), limitedAccessSpace, hashCodeNullable(thirdPartyProfile), hashCodeNullable(provider), hashCodeNullable(accessToken), hashCodeNullable(codeOAuth));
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
    sb.append("class TenantModel {\n");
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

    return joiner.toString();
  }

}

