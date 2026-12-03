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
import org.openapitools.client.model.ApiDateTime;
import org.openapitools.client.model.LinkSecretWrapDto;
import org.openapitools.client.model.LinkType;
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
 * A sharing link of a file, a folder or a room, with everything set on it.
 */
@JsonPropertyOrder({
  FileShareLink.JSON_PROPERTY_ID,
  FileShareLink.JSON_PROPERTY_TITLE,
  FileShareLink.JSON_PROPERTY_SHARE_LINK,
  FileShareLink.JSON_PROPERTY_EXPIRATION_DATE,
  FileShareLink.JSON_PROPERTY_LINK_TYPE,
  FileShareLink.JSON_PROPERTY_PASSWORD,
  FileShareLink.JSON_PROPERTY_PASSWORD_REQUIRED,
  FileShareLink.JSON_PROPERTY_LINK_PUBLIC_KEY,
  FileShareLink.JSON_PROPERTY_LINK_SECRET_WRAP,
  FileShareLink.JSON_PROPERTY_MANAGERS_WITHOUT_LINK_SECRET_WRAP,
  FileShareLink.JSON_PROPERTY_DENY_DOWNLOAD,
  FileShareLink.JSON_PROPERTY_IS_EXPIRED,
  FileShareLink.JSON_PROPERTY_PRIMARY,
  FileShareLink.JSON_PROPERTY_INTERNAL,
  FileShareLink.JSON_PROPERTY_REQUEST_TOKEN,
  FileShareLink.JSON_PROPERTY_MAX_USE_COUNT,
  FileShareLink.JSON_PROPERTY_CURRENT_USE_COUNT
})

public class FileShareLink {
  public static final String JSON_PROPERTY_ID = "id";
  @javax.annotation.Nullable  private UUID id;

  public static final String JSON_PROPERTY_TITLE = "title";
  @javax.annotation.Nullable  private JsonNullable<String> title = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_SHARE_LINK = "shareLink";
  @javax.annotation.Nullable  private JsonNullable<String> shareLink = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_EXPIRATION_DATE = "expirationDate";
  @javax.annotation.Nullable  private ApiDateTime expirationDate;

  public static final String JSON_PROPERTY_LINK_TYPE = "linkType";
  @javax.annotation.Nullable  private LinkType linkType;

  public static final String JSON_PROPERTY_PASSWORD = "password";
  @javax.annotation.Nullable  private JsonNullable<String> password = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PASSWORD_REQUIRED = "passwordRequired";
  @javax.annotation.Nullable  private JsonNullable<Boolean> passwordRequired = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_LINK_PUBLIC_KEY = "linkPublicKey";
  @javax.annotation.Nullable  private JsonNullable<String> linkPublicKey = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_LINK_SECRET_WRAP = "linkSecretWrap";
  @javax.annotation.Nullable  private LinkSecretWrapDto linkSecretWrap;

  public static final String JSON_PROPERTY_MANAGERS_WITHOUT_LINK_SECRET_WRAP = "managersWithoutLinkSecretWrap";
  @javax.annotation.Nullable  private JsonNullable<List<UUID>> managersWithoutLinkSecretWrap = JsonNullable.<List<UUID>>undefined();

  public static final String JSON_PROPERTY_DENY_DOWNLOAD = "denyDownload";
  @javax.annotation.Nullable  private JsonNullable<Boolean> denyDownload = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_IS_EXPIRED = "isExpired";
  @javax.annotation.Nullable  private JsonNullable<Boolean> isExpired = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_PRIMARY = "primary";
  @javax.annotation.Nullable  private Boolean primary;

  public static final String JSON_PROPERTY_INTERNAL = "internal";
  @javax.annotation.Nullable  private JsonNullable<Boolean> internal = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_REQUEST_TOKEN = "requestToken";
  @javax.annotation.Nullable  private JsonNullable<String> requestToken = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_MAX_USE_COUNT = "maxUseCount";
  @javax.annotation.Nullable  private JsonNullable<Integer> maxUseCount = JsonNullable.<Integer>undefined();

  public static final String JSON_PROPERTY_CURRENT_USE_COUNT = "currentUseCount";
  @javax.annotation.Nullable  private JsonNullable<Integer> currentUseCount = JsonNullable.<Integer>undefined();

  public FileShareLink() {
  }


  public FileShareLink id(@javax.annotation.Nullable UUID id) {
    
    this.id = id;
    return this;
  }

  /**
   * The identifier of the link, the one to send back as `linkId` to change or delete it.
   * @return id
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public UUID getId() {
    return id;
  }


  @JsonProperty(value = JSON_PROPERTY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setId(@javax.annotation.Nullable UUID id) {
    this.id = id;
  }

  public FileShareLink title(@javax.annotation.Nullable String title) {
    this.title = JsonNullable.<String>of(title);
    
    return this;
  }

  /**
   * The name the link is listed under, which its author is free to choose and to leave empty.
   * @return title
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getTitle() {
        return title.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_TITLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getTitle_JsonNullable() {
    return title;
  }
  
  @JsonProperty(JSON_PROPERTY_TITLE)
  public void setTitle_JsonNullable(JsonNullable<String> title) {
    this.title = title;
  }

  public void setTitle(@javax.annotation.Nullable String title) {
    this.title = JsonNullable.<String>of(title);
  }

  public FileShareLink shareLink(@javax.annotation.Nullable String shareLink) {
    this.shareLink = JsonNullable.<String>of(shareLink);
    
    return this;
  }

  /**
   * The shortened address to hand out. Opening it is what turns the link into access; the address stays the same  while the link exists.
   * @return shareLink
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getShareLink() {
        return shareLink.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_SHARE_LINK, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getShareLink_JsonNullable() {
    return shareLink;
  }
  
  @JsonProperty(JSON_PROPERTY_SHARE_LINK)
  public void setShareLink_JsonNullable(JsonNullable<String> shareLink) {
    this.shareLink = shareLink;
  }

  public void setShareLink(@javax.annotation.Nullable String shareLink) {
    this.shareLink = JsonNullable.<String>of(shareLink);
  }

  public FileShareLink expirationDate(@javax.annotation.Nullable ApiDateTime expirationDate) {
    
    this.expirationDate = expirationDate;
    return this;
  }

  /**
   * The moment the link stops working, written with the offset of the portal time zone. Null when the link was  left without an end.
   * @return expirationDate
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_EXPIRATION_DATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public ApiDateTime getExpirationDate() {
    return expirationDate;
  }


  @JsonProperty(value = JSON_PROPERTY_EXPIRATION_DATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setExpirationDate(@javax.annotation.Nullable ApiDateTime expirationDate) {
    this.expirationDate = expirationDate;
  }

  public FileShareLink linkType(@javax.annotation.Nullable LinkType linkType) {
    
    this.linkType = linkType;
    return this;
  }

  /**
   * Which of the two jobs the link does: letting somebody into the room as a member, or handing out the entry  itself. The counters of uses are filled in for the first kind only.
   * @return linkType
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LINK_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public LinkType getLinkType() {
    return linkType;
  }


  @JsonProperty(value = JSON_PROPERTY_LINK_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLinkType(@javax.annotation.Nullable LinkType linkType) {
    this.linkType = linkType;
  }

  public FileShareLink password(@javax.annotation.Nullable String password) {
    this.password = JsonNullable.<String>of(password);
    
    return this;
  }

  /**
   * The password a visitor has to send before the link resolves, readable only by those who may manage the link.  Empty when the link asks for none.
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

  public FileShareLink passwordRequired(@javax.annotation.Nullable Boolean passwordRequired) {
    this.passwordRequired = JsonNullable.<Boolean>of(passwordRequired);
    
    return this;
  }

  /**
   * For an external link of an item in a private room, whether its visitor has to type a password. Such a link  never has `password`: the password stays in the browser of whoever set it. Null on every other link.
   * @return passwordRequired
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Boolean getPasswordRequired() {
        return passwordRequired.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PASSWORD_REQUIRED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Boolean> getPasswordRequired_JsonNullable() {
    return passwordRequired;
  }
  
  @JsonProperty(JSON_PROPERTY_PASSWORD_REQUIRED)
  public void setPasswordRequired_JsonNullable(JsonNullable<Boolean> passwordRequired) {
    this.passwordRequired = passwordRequired;
  }

  public void setPasswordRequired(@javax.annotation.Nullable Boolean passwordRequired) {
    this.passwordRequired = JsonNullable.<Boolean>of(passwordRequired);
  }

  public FileShareLink linkPublicKey(@javax.annotation.Nullable String linkPublicKey) {
    this.linkPublicKey = JsonNullable.<String>of(linkPublicKey);
    
    return this;
  }

  /**
   * For an external link of an item in a private room, the public X25519 key of the link as base64 of 32 bytes: the  key that file keys are wrapped for when they are issued to the link. Null on every other link.
   * @return linkPublicKey
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getLinkPublicKey() {
        return linkPublicKey.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_LINK_PUBLIC_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getLinkPublicKey_JsonNullable() {
    return linkPublicKey;
  }
  
  @JsonProperty(JSON_PROPERTY_LINK_PUBLIC_KEY)
  public void setLinkPublicKey_JsonNullable(JsonNullable<String> linkPublicKey) {
    this.linkPublicKey = linkPublicKey;
  }

  public void setLinkPublicKey(@javax.annotation.Nullable String linkPublicKey) {
    this.linkPublicKey = JsonNullable.<String>of(linkPublicKey);
  }

  public FileShareLink linkSecretWrap(@javax.annotation.Nullable LinkSecretWrapDto linkSecretWrap) {
    
    this.linkSecretWrap = linkSecretWrap;
    return this;
  }

  /**
   * For an external link of an item in a private room: the link's secret wrapped for the caller, who manages the  room's links. Null when no manager has wrapped it for the caller yet, and on every other link.
   * @return linkSecretWrap
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LINK_SECRET_WRAP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public LinkSecretWrapDto getLinkSecretWrap() {
    return linkSecretWrap;
  }


  @JsonProperty(value = JSON_PROPERTY_LINK_SECRET_WRAP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLinkSecretWrap(@javax.annotation.Nullable LinkSecretWrapDto linkSecretWrap) {
    this.linkSecretWrap = linkSecretWrap;
  }

  public FileShareLink managersWithoutLinkSecretWrap(@javax.annotation.Nullable List<UUID> managersWithoutLinkSecretWrap) {
    this.managersWithoutLinkSecretWrap = JsonNullable.<List<UUID>>of(managersWithoutLinkSecretWrap);
    
    return this;
  }

  public FileShareLink addManagersWithoutLinkSecretWrapItem(UUID managersWithoutLinkSecretWrapItem) {
    if (this.managersWithoutLinkSecretWrap == null || !this.managersWithoutLinkSecretWrap.isPresent()) {
      this.managersWithoutLinkSecretWrap = JsonNullable.<List<UUID>>of(new ArrayList<>());
    }
    try {
      this.managersWithoutLinkSecretWrap.get().add(managersWithoutLinkSecretWrapItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * For an external link of an item in a private room: the room owner and room managers the link's secret is not  wrapped for, ordered by id; a manager who has the address can wrap it for them. Empty when every one has a wrap,  null on every other link.
   * @return managersWithoutLinkSecretWrap
   */
  @javax.annotation.Nullable  @JsonIgnore

  public List<UUID> getManagersWithoutLinkSecretWrap() {
        return managersWithoutLinkSecretWrap.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_MANAGERS_WITHOUT_LINK_SECRET_WRAP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<UUID>> getManagersWithoutLinkSecretWrap_JsonNullable() {
    return managersWithoutLinkSecretWrap;
  }
  
  @JsonProperty(JSON_PROPERTY_MANAGERS_WITHOUT_LINK_SECRET_WRAP)
  public void setManagersWithoutLinkSecretWrap_JsonNullable(JsonNullable<List<UUID>> managersWithoutLinkSecretWrap) {
    this.managersWithoutLinkSecretWrap = managersWithoutLinkSecretWrap;
  }

  public void setManagersWithoutLinkSecretWrap(@javax.annotation.Nullable List<UUID> managersWithoutLinkSecretWrap) {
    this.managersWithoutLinkSecretWrap = JsonNullable.<List<UUID>>of(managersWithoutLinkSecretWrap);
  }

  public FileShareLink denyDownload(@javax.annotation.Nullable Boolean denyDownload) {
    this.denyDownload = JsonNullable.<Boolean>of(denyDownload);
    
    return this;
  }

  /**
   * Whether visitors coming through this link may only read the entry in the editor and not download or print it.
   * @return denyDownload
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Boolean getDenyDownload() {
        return denyDownload.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_DENY_DOWNLOAD, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Boolean> getDenyDownload_JsonNullable() {
    return denyDownload;
  }
  
  @JsonProperty(JSON_PROPERTY_DENY_DOWNLOAD)
  public void setDenyDownload_JsonNullable(JsonNullable<Boolean> denyDownload) {
    this.denyDownload = denyDownload;
  }

  public void setDenyDownload(@javax.annotation.Nullable Boolean denyDownload) {
    this.denyDownload = JsonNullable.<Boolean>of(denyDownload);
  }

  public FileShareLink isExpired(@javax.annotation.Nullable Boolean isExpired) {
    this.isExpired = JsonNullable.<Boolean>of(isExpired);
    
    return this;
  }

  /**
   * Whether the moment in `expirationDate` has already passed, which leaves the link in place but refuses  everybody who opens it.
   * @return isExpired
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Boolean getIsExpired() {
        return isExpired.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_IS_EXPIRED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Boolean> getIsExpired_JsonNullable() {
    return isExpired;
  }
  
  @JsonProperty(JSON_PROPERTY_IS_EXPIRED)
  public void setIsExpired_JsonNullable(JsonNullable<Boolean> isExpired) {
    this.isExpired = isExpired;
  }

  public void setIsExpired(@javax.annotation.Nullable Boolean isExpired) {
    this.isExpired = JsonNullable.<Boolean>of(isExpired);
  }

  public FileShareLink primary(@javax.annotation.Nullable Boolean primary) {
    
    this.primary = primary;
    return this;
  }

  /**
   * Whether this is the one link the entry always keeps: a public or a form-filling room is given it at creation,  and deleting it there only makes a new one.
   * @return primary
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PRIMARY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getPrimary() {
    return primary;
  }


  @JsonProperty(value = JSON_PROPERTY_PRIMARY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPrimary(@javax.annotation.Nullable Boolean primary) {
    this.primary = primary;
  }

  public FileShareLink internal(@javax.annotation.Nullable Boolean internal) {
    this.internal = JsonNullable.<Boolean>of(internal);
    
    return this;
  }

  /**
   * Whether the visitor has to sign in to the portal before the link resolves, as opposed to it being open to  anybody who has the address.
   * @return internal
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Boolean getInternal() {
        return internal.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_INTERNAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Boolean> getInternal_JsonNullable() {
    return internal;
  }
  
  @JsonProperty(JSON_PROPERTY_INTERNAL)
  public void setInternal_JsonNullable(JsonNullable<Boolean> internal) {
    this.internal = internal;
  }

  public void setInternal(@javax.annotation.Nullable Boolean internal) {
    this.internal = JsonNullable.<Boolean>of(internal);
  }

  public FileShareLink requestToken(@javax.annotation.Nullable String requestToken) {
    this.requestToken = JsonNullable.<String>of(requestToken);
    
    return this;
  }

  /**
   * The key that stands for this link in the calls that resolve it, such as `GET api/2.0/files/share/{key}`. It is  filled in for links that hand out the entry, and empty for the ones that invite into a room.
   * @return requestToken
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getRequestToken() {
        return requestToken.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_REQUEST_TOKEN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getRequestToken_JsonNullable() {
    return requestToken;
  }
  
  @JsonProperty(JSON_PROPERTY_REQUEST_TOKEN)
  public void setRequestToken_JsonNullable(JsonNullable<String> requestToken) {
    this.requestToken = requestToken;
  }

  public void setRequestToken(@javax.annotation.Nullable String requestToken) {
    this.requestToken = JsonNullable.<String>of(requestToken);
  }

  public FileShareLink maxUseCount(@javax.annotation.Nullable Integer maxUseCount) {
    this.maxUseCount = JsonNullable.<Integer>of(maxUseCount);
    
    return this;
  }

  /**
   * How many accounts may still join the room through this invitation link in total. Null on a link that hands out  the entry, where nothing is counted.
   * @return maxUseCount
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Integer getMaxUseCount() {
        return maxUseCount.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_MAX_USE_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Integer> getMaxUseCount_JsonNullable() {
    return maxUseCount;
  }
  
  @JsonProperty(JSON_PROPERTY_MAX_USE_COUNT)
  public void setMaxUseCount_JsonNullable(JsonNullable<Integer> maxUseCount) {
    this.maxUseCount = maxUseCount;
  }

  public void setMaxUseCount(@javax.annotation.Nullable Integer maxUseCount) {
    this.maxUseCount = JsonNullable.<Integer>of(maxUseCount);
  }

  public FileShareLink currentUseCount(@javax.annotation.Nullable Integer currentUseCount) {
    this.currentUseCount = JsonNullable.<Integer>of(currentUseCount);
    
    return this;
  }

  /**
   * How many accounts have already joined through this invitation link. Once it reaches `maxUseCount` the link  stops letting anybody else in. Null on a link that hands out the entry.
   * @return currentUseCount
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Integer getCurrentUseCount() {
        return currentUseCount.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_CURRENT_USE_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Integer> getCurrentUseCount_JsonNullable() {
    return currentUseCount;
  }
  
  @JsonProperty(JSON_PROPERTY_CURRENT_USE_COUNT)
  public void setCurrentUseCount_JsonNullable(JsonNullable<Integer> currentUseCount) {
    this.currentUseCount = currentUseCount;
  }

  public void setCurrentUseCount(@javax.annotation.Nullable Integer currentUseCount) {
    this.currentUseCount = JsonNullable.<Integer>of(currentUseCount);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FileShareLink fileShareLink = (FileShareLink) o;
    return Objects.equals(this.id, fileShareLink.id) &&
        equalsNullable(this.title, fileShareLink.title) &&
        equalsNullable(this.shareLink, fileShareLink.shareLink) &&
        Objects.equals(this.expirationDate, fileShareLink.expirationDate) &&
        Objects.equals(this.linkType, fileShareLink.linkType) &&
        equalsNullable(this.password, fileShareLink.password) &&
        equalsNullable(this.passwordRequired, fileShareLink.passwordRequired) &&
        equalsNullable(this.linkPublicKey, fileShareLink.linkPublicKey) &&
        Objects.equals(this.linkSecretWrap, fileShareLink.linkSecretWrap) &&
        equalsNullable(this.managersWithoutLinkSecretWrap, fileShareLink.managersWithoutLinkSecretWrap) &&
        equalsNullable(this.denyDownload, fileShareLink.denyDownload) &&
        equalsNullable(this.isExpired, fileShareLink.isExpired) &&
        Objects.equals(this.primary, fileShareLink.primary) &&
        equalsNullable(this.internal, fileShareLink.internal) &&
        equalsNullable(this.requestToken, fileShareLink.requestToken) &&
        equalsNullable(this.maxUseCount, fileShareLink.maxUseCount) &&
        equalsNullable(this.currentUseCount, fileShareLink.currentUseCount);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, hashCodeNullable(title), hashCodeNullable(shareLink), expirationDate, linkType, hashCodeNullable(password), hashCodeNullable(passwordRequired), hashCodeNullable(linkPublicKey), linkSecretWrap, hashCodeNullable(managersWithoutLinkSecretWrap), hashCodeNullable(denyDownload), hashCodeNullable(isExpired), primary, hashCodeNullable(internal), hashCodeNullable(requestToken), hashCodeNullable(maxUseCount), hashCodeNullable(currentUseCount));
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
    sb.append("class FileShareLink {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    shareLink: ").append(toIndentedString(shareLink)).append("\n");
    sb.append("    expirationDate: ").append(toIndentedString(expirationDate)).append("\n");
    sb.append("    linkType: ").append(toIndentedString(linkType)).append("\n");
    sb.append("    password: ").append(toIndentedString(password)).append("\n");
    sb.append("    passwordRequired: ").append(toIndentedString(passwordRequired)).append("\n");
    sb.append("    linkPublicKey: ").append(toIndentedString(linkPublicKey)).append("\n");
    sb.append("    linkSecretWrap: ").append(toIndentedString(linkSecretWrap)).append("\n");
    sb.append("    managersWithoutLinkSecretWrap: ").append(toIndentedString(managersWithoutLinkSecretWrap)).append("\n");
    sb.append("    denyDownload: ").append(toIndentedString(denyDownload)).append("\n");
    sb.append("    isExpired: ").append(toIndentedString(isExpired)).append("\n");
    sb.append("    primary: ").append(toIndentedString(primary)).append("\n");
    sb.append("    internal: ").append(toIndentedString(internal)).append("\n");
    sb.append("    requestToken: ").append(toIndentedString(requestToken)).append("\n");
    sb.append("    maxUseCount: ").append(toIndentedString(maxUseCount)).append("\n");
    sb.append("    currentUseCount: ").append(toIndentedString(currentUseCount)).append("\n");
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

    // add `title` to the URL query string
    if (getTitle() != null) {
      try {
        joiner.add(String.format("%stitle%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTitle()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `shareLink` to the URL query string
    if (getShareLink() != null) {
      try {
        joiner.add(String.format("%sshareLink%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getShareLink()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `expirationDate` to the URL query string
    if (getExpirationDate() != null) {
      joiner.add(getExpirationDate().toUrlQueryString(prefix + "expirationDate" + suffix));
    }

    // add `linkType` to the URL query string
    if (getLinkType() != null) {
      try {
        joiner.add(String.format("%slinkType%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLinkType()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `passwordRequired` to the URL query string
    if (getPasswordRequired() != null) {
      try {
        joiner.add(String.format("%spasswordRequired%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPasswordRequired()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `linkPublicKey` to the URL query string
    if (getLinkPublicKey() != null) {
      try {
        joiner.add(String.format("%slinkPublicKey%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLinkPublicKey()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `linkSecretWrap` to the URL query string
    if (getLinkSecretWrap() != null) {
      joiner.add(getLinkSecretWrap().toUrlQueryString(prefix + "linkSecretWrap" + suffix));
    }

    // add `managersWithoutLinkSecretWrap` to the URL query string
    if (getManagersWithoutLinkSecretWrap() != null) {
      for (int i = 0; i < getManagersWithoutLinkSecretWrap().size(); i++) {
        if (getManagersWithoutLinkSecretWrap().get(i) != null) {
          try {
            joiner.add(String.format("%smanagersWithoutLinkSecretWrap%s%s=%s", prefix, suffix,
                "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
                URLEncoder.encode(String.valueOf(getManagersWithoutLinkSecretWrap().get(i)), "UTF-8").replaceAll("\\+", "%20")));
          } catch (UnsupportedEncodingException e) {
            // Should never happen, UTF-8 is always supported
            throw new RuntimeException(e);
          }
        }
      }
    }

    // add `denyDownload` to the URL query string
    if (getDenyDownload() != null) {
      try {
        joiner.add(String.format("%sdenyDownload%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getDenyDownload()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `isExpired` to the URL query string
    if (getIsExpired() != null) {
      try {
        joiner.add(String.format("%sisExpired%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIsExpired()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `primary` to the URL query string
    if (getPrimary() != null) {
      try {
        joiner.add(String.format("%sprimary%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPrimary()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `internal` to the URL query string
    if (getInternal() != null) {
      try {
        joiner.add(String.format("%sinternal%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getInternal()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `requestToken` to the URL query string
    if (getRequestToken() != null) {
      try {
        joiner.add(String.format("%srequestToken%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRequestToken()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `maxUseCount` to the URL query string
    if (getMaxUseCount() != null) {
      try {
        joiner.add(String.format("%smaxUseCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getMaxUseCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `currentUseCount` to the URL query string
    if (getCurrentUseCount() != null) {
      try {
        joiner.add(String.format("%scurrentUseCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCurrentUseCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

