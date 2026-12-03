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
import org.openapitools.client.model.FileShare;
import org.openapitools.client.model.LinkSecretWrapRequest;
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
 * The link of a room to create, change or revoke.
 */
@JsonPropertyOrder({
  RoomLinkRequest.JSON_PROPERTY_LINK_ID,
  RoomLinkRequest.JSON_PROPERTY_ACCESS,
  RoomLinkRequest.JSON_PROPERTY_EXPIRATION_DATE,
  RoomLinkRequest.JSON_PROPERTY_INTERNAL,
  RoomLinkRequest.JSON_PROPERTY_TITLE,
  RoomLinkRequest.JSON_PROPERTY_LINK_TYPE,
  RoomLinkRequest.JSON_PROPERTY_PASSWORD,
  RoomLinkRequest.JSON_PROPERTY_LINK_PUBLIC_KEY,
  RoomLinkRequest.JSON_PROPERTY_LINK_PRIVATE_KEY_ENC,
  RoomLinkRequest.JSON_PROPERTY_LINK_PROOF_HASH,
  RoomLinkRequest.JSON_PROPERTY_PASSWORD_REQUIRED,
  RoomLinkRequest.JSON_PROPERTY_LINK_SECRET_WRAPS,
  RoomLinkRequest.JSON_PROPERTY_DENY_DOWNLOAD,
  RoomLinkRequest.JSON_PROPERTY_MAX_USE_COUNT,
  RoomLinkRequest.JSON_PROPERTY_CURRENT_USE_COUNT
})

public class RoomLinkRequest {
  public static final String JSON_PROPERTY_LINK_ID = "linkId";
  @javax.annotation.Nullable  private UUID linkId;

  public static final String JSON_PROPERTY_ACCESS = "access";
  @javax.annotation.Nullable  private FileShare access;

  public static final String JSON_PROPERTY_EXPIRATION_DATE = "expirationDate";
  @javax.annotation.Nullable  private ApiDateTime expirationDate;

  public static final String JSON_PROPERTY_INTERNAL = "internal";
  @javax.annotation.Nullable  private Boolean internal;

  public static final String JSON_PROPERTY_TITLE = "title";
  @javax.annotation.Nullable  private JsonNullable<String> title = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_LINK_TYPE = "linkType";
  @javax.annotation.Nullable  private LinkType linkType;

  public static final String JSON_PROPERTY_PASSWORD = "password";
  @javax.annotation.Nullable  private JsonNullable<String> password = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_LINK_PUBLIC_KEY = "linkPublicKey";
  @javax.annotation.Nullable  private JsonNullable<String> linkPublicKey = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_LINK_PRIVATE_KEY_ENC = "linkPrivateKeyEnc";
  @javax.annotation.Nullable  private JsonNullable<String> linkPrivateKeyEnc = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_LINK_PROOF_HASH = "linkProofHash";
  @javax.annotation.Nullable  private JsonNullable<String> linkProofHash = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PASSWORD_REQUIRED = "passwordRequired";
  @javax.annotation.Nullable  private JsonNullable<Boolean> passwordRequired = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_LINK_SECRET_WRAPS = "linkSecretWraps";
  @javax.annotation.Nullable  private JsonNullable<List<LinkSecretWrapRequest>> linkSecretWraps = JsonNullable.<List<LinkSecretWrapRequest>>undefined();

  public static final String JSON_PROPERTY_DENY_DOWNLOAD = "denyDownload";
  @javax.annotation.Nullable  private Boolean denyDownload;

  public static final String JSON_PROPERTY_MAX_USE_COUNT = "maxUseCount";
  @javax.annotation.Nullable  private JsonNullable<Integer> maxUseCount = JsonNullable.<Integer>undefined();

  public static final String JSON_PROPERTY_CURRENT_USE_COUNT = "currentUseCount";
  @javax.annotation.Nullable  private Integer currentUseCount;

  public RoomLinkRequest() {
  }


  public RoomLinkRequest linkId(@javax.annotation.Nullable UUID linkId) {
    
    this.linkId = linkId;
    return this;
  }

  /**
   * Which link to change, taken from `GET api/2.0/files/rooms/{id}/links`. Leaving it out creates a link, and an  identifier the room does not know creates a link carrying that identifier.
   * @return linkId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LINK_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public UUID getLinkId() {
    return linkId;
  }


  @JsonProperty(value = JSON_PROPERTY_LINK_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLinkId(@javax.annotation.Nullable UUID linkId) {
    this.linkId = linkId;
  }

  public RoomLinkRequest access(@javax.annotation.Nullable FileShare access) {
    
    this.access = access;
    return this;
  }

  /**
   * What whoever opens the link may do in the room. The value 0 revokes the link instead of changing it, and the  levels a room accepts depend on its kind.
   * @return access
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ACCESS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public FileShare getAccess() {
    return access;
  }


  @JsonProperty(value = JSON_PROPERTY_ACCESS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAccess(@javax.annotation.Nullable FileShare access) {
    this.access = access;
  }

  public RoomLinkRequest expirationDate(@javax.annotation.Nullable ApiDateTime expirationDate) {
    
    this.expirationDate = expirationDate;
    return this;
  }

  /**
   * When the link stops working, written with the offset of the portal time zone. A date already past is ignored  for an external link and refused for an invitation link, and a date further ahead than the portal  allows is refused as well; leaving it out means the link does not expire.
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

  public RoomLinkRequest internal(@javax.annotation.Nullable Boolean internal) {
    
    this.internal = internal;
    return this;
  }

  /**
   * Whether the external link works only for people already signed in to the portal. With it off the link opens  the room for anyone who has the address, subject to the password.
   * @return internal
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_INTERNAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getInternal() {
    return internal;
  }


  @JsonProperty(value = JSON_PROPERTY_INTERNAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setInternal(@javax.annotation.Nullable Boolean internal) {
    this.internal = internal;
  }

  public RoomLinkRequest title(@javax.annotation.Nullable String title) {
    this.title = JsonNullable.<String>of(title);
    
    return this;
  }

  /**
   * The name the link is shown under in the room. An empty value is accepted and the portal names the link itself,  so the answer is what tells the caller the name in use.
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

  public RoomLinkRequest linkType(@javax.annotation.Nullable LinkType linkType) {
    
    this.linkType = linkType;
    return this;
  }

  /**
   * Which kind of link to create: an invitation link makes whoever opens it a member of the room, while an  external link opens the room without an account. It is fixed when the link is created and is ignored on later  changes.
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

  public RoomLinkRequest password(@javax.annotation.Nullable String password) {
    this.password = JsonNullable.<String>of(password);
    
    return this;
  }

  /**
   * The password an external link asks for before it opens the room. An empty value leaves the link open to anyone  who has the address, and the password is never returned when links are listed.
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

  public RoomLinkRequest linkPublicKey(@javax.annotation.Nullable String linkPublicKey) {
    this.linkPublicKey = JsonNullable.<String>of(linkPublicKey);
    
    return this;
  }

  /**
   * For an item of a private room: the public X25519 key of the link, made by the creator's browser, as base64 of  32 bytes.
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

  public RoomLinkRequest linkPrivateKeyEnc(@javax.annotation.Nullable String linkPrivateKeyEnc) {
    this.linkPrivateKeyEnc = JsonNullable.<String>of(linkPrivateKeyEnc);
    
    return this;
  }

  /**
   * For an item of a private room: the private key of the link, sealed by the creator's browser under the secret that  stays after `#` in the link's address, and with the password when the link has one.
   * @return linkPrivateKeyEnc
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getLinkPrivateKeyEnc() {
        return linkPrivateKeyEnc.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_LINK_PRIVATE_KEY_ENC, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getLinkPrivateKeyEnc_JsonNullable() {
    return linkPrivateKeyEnc;
  }
  
  @JsonProperty(JSON_PROPERTY_LINK_PRIVATE_KEY_ENC)
  public void setLinkPrivateKeyEnc_JsonNullable(JsonNullable<String> linkPrivateKeyEnc) {
    this.linkPrivateKeyEnc = linkPrivateKeyEnc;
  }

  public void setLinkPrivateKeyEnc(@javax.annotation.Nullable String linkPrivateKeyEnc) {
    this.linkPrivateKeyEnc = JsonNullable.<String>of(linkPrivateKeyEnc);
  }

  public RoomLinkRequest linkProofHash(@javax.annotation.Nullable String linkProofHash) {
    this.linkProofHash = JsonNullable.<String>of(linkProofHash);
    
    return this;
  }

  /**
   * For an item of a private room: SHA-256 of the proof value derived from the link's secret, as base64 of 32 bytes.
   * @return linkProofHash
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getLinkProofHash() {
        return linkProofHash.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_LINK_PROOF_HASH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getLinkProofHash_JsonNullable() {
    return linkProofHash;
  }
  
  @JsonProperty(JSON_PROPERTY_LINK_PROOF_HASH)
  public void setLinkProofHash_JsonNullable(JsonNullable<String> linkProofHash) {
    this.linkProofHash = linkProofHash;
  }

  public void setLinkProofHash(@javax.annotation.Nullable String linkProofHash) {
    this.linkProofHash = JsonNullable.<String>of(linkProofHash);
  }

  public RoomLinkRequest passwordRequired(@javax.annotation.Nullable Boolean passwordRequired) {
    this.passwordRequired = JsonNullable.<Boolean>of(passwordRequired);
    
    return this;
  }

  /**
   * For an item of a private room: whether a visitor has to type a password, which never reaches the server.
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

  public RoomLinkRequest linkSecretWraps(@javax.annotation.Nullable List<LinkSecretWrapRequest> linkSecretWraps) {
    this.linkSecretWraps = JsonNullable.<List<LinkSecretWrapRequest>>of(linkSecretWraps);
    
    return this;
  }

  public RoomLinkRequest addLinkSecretWrapsItem(LinkSecretWrapRequest linkSecretWrapsItem) {
    if (this.linkSecretWraps == null || !this.linkSecretWraps.isPresent()) {
      this.linkSecretWraps = JsonNullable.<List<LinkSecretWrapRequest>>of(new ArrayList<>());
    }
    try {
      this.linkSecretWraps.get().add(linkSecretWrapsItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * For an item of a private room: the link's secret wrapped by the browser for the room owner and room managers,  one wrap per user, so that each of them can copy the full address later.
   * @return linkSecretWraps
   */
  @javax.annotation.Nullable  @JsonIgnore

  public List<LinkSecretWrapRequest> getLinkSecretWraps() {
        return linkSecretWraps.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_LINK_SECRET_WRAPS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<LinkSecretWrapRequest>> getLinkSecretWraps_JsonNullable() {
    return linkSecretWraps;
  }
  
  @JsonProperty(JSON_PROPERTY_LINK_SECRET_WRAPS)
  public void setLinkSecretWraps_JsonNullable(JsonNullable<List<LinkSecretWrapRequest>> linkSecretWraps) {
    this.linkSecretWraps = linkSecretWraps;
  }

  public void setLinkSecretWraps(@javax.annotation.Nullable List<LinkSecretWrapRequest> linkSecretWraps) {
    this.linkSecretWraps = JsonNullable.<List<LinkSecretWrapRequest>>of(linkSecretWraps);
  }

  public RoomLinkRequest denyDownload(@javax.annotation.Nullable Boolean denyDownload) {
    
    this.denyDownload = denyDownload;
    return this;
  }

  /**
   * Whether people arriving through the link are stopped from downloading and printing what they open. They can  still read the documents in the editor.
   * @return denyDownload
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_DENY_DOWNLOAD, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getDenyDownload() {
    return denyDownload;
  }


  @JsonProperty(value = JSON_PROPERTY_DENY_DOWNLOAD, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDenyDownload(@javax.annotation.Nullable Boolean denyDownload) {
    this.denyDownload = denyDownload;
  }

  public RoomLinkRequest maxUseCount(@javax.annotation.Nullable Integer maxUseCount) {
    this.maxUseCount = JsonNullable.<Integer>of(maxUseCount);
    
    return this;
  }

  /**
   * How many people an invitation link may still let in before it stops working. A value below the number of  people who already used it is refused, and leaving it out puts no ceiling on the link.
   * minimum: 1
   * maximum: 1000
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

  public RoomLinkRequest currentUseCount(@javax.annotation.Nullable Integer currentUseCount) {
    
    this.currentUseCount = currentUseCount;
    return this;
  }

  /**
   * How many people have already joined through this invitation link. The value is kept by the portal: it is  reported back when links are listed and anything sent here is ignored.
   * @return currentUseCount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CURRENT_USE_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getCurrentUseCount() {
    return currentUseCount;
  }


  @JsonProperty(value = JSON_PROPERTY_CURRENT_USE_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCurrentUseCount(@javax.annotation.Nullable Integer currentUseCount) {
    this.currentUseCount = currentUseCount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RoomLinkRequest roomLinkRequest = (RoomLinkRequest) o;
    return Objects.equals(this.linkId, roomLinkRequest.linkId) &&
        Objects.equals(this.access, roomLinkRequest.access) &&
        Objects.equals(this.expirationDate, roomLinkRequest.expirationDate) &&
        Objects.equals(this.internal, roomLinkRequest.internal) &&
        equalsNullable(this.title, roomLinkRequest.title) &&
        Objects.equals(this.linkType, roomLinkRequest.linkType) &&
        equalsNullable(this.password, roomLinkRequest.password) &&
        equalsNullable(this.linkPublicKey, roomLinkRequest.linkPublicKey) &&
        equalsNullable(this.linkPrivateKeyEnc, roomLinkRequest.linkPrivateKeyEnc) &&
        equalsNullable(this.linkProofHash, roomLinkRequest.linkProofHash) &&
        equalsNullable(this.passwordRequired, roomLinkRequest.passwordRequired) &&
        equalsNullable(this.linkSecretWraps, roomLinkRequest.linkSecretWraps) &&
        Objects.equals(this.denyDownload, roomLinkRequest.denyDownload) &&
        equalsNullable(this.maxUseCount, roomLinkRequest.maxUseCount) &&
        Objects.equals(this.currentUseCount, roomLinkRequest.currentUseCount);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(linkId, access, expirationDate, internal, hashCodeNullable(title), linkType, hashCodeNullable(password), hashCodeNullable(linkPublicKey), hashCodeNullable(linkPrivateKeyEnc), hashCodeNullable(linkProofHash), hashCodeNullable(passwordRequired), hashCodeNullable(linkSecretWraps), denyDownload, hashCodeNullable(maxUseCount), currentUseCount);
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
    sb.append("class RoomLinkRequest {\n");
    sb.append("    linkId: ").append(toIndentedString(linkId)).append("\n");
    sb.append("    access: ").append(toIndentedString(access)).append("\n");
    sb.append("    expirationDate: ").append(toIndentedString(expirationDate)).append("\n");
    sb.append("    internal: ").append(toIndentedString(internal)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    linkType: ").append(toIndentedString(linkType)).append("\n");
    sb.append("    password: ").append(toIndentedString(password)).append("\n");
    sb.append("    linkPublicKey: ").append(toIndentedString(linkPublicKey)).append("\n");
    sb.append("    linkPrivateKeyEnc: ").append(toIndentedString(linkPrivateKeyEnc)).append("\n");
    sb.append("    linkProofHash: ").append(toIndentedString(linkProofHash)).append("\n");
    sb.append("    passwordRequired: ").append(toIndentedString(passwordRequired)).append("\n");
    sb.append("    linkSecretWraps: ").append(toIndentedString(linkSecretWraps)).append("\n");
    sb.append("    denyDownload: ").append(toIndentedString(denyDownload)).append("\n");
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

    // add `linkId` to the URL query string
    if (getLinkId() != null) {
      try {
        joiner.add(String.format("%slinkId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLinkId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `access` to the URL query string
    if (getAccess() != null) {
      try {
        joiner.add(String.format("%saccess%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAccess()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `expirationDate` to the URL query string
    if (getExpirationDate() != null) {
      joiner.add(getExpirationDate().toUrlQueryString(prefix + "expirationDate" + suffix));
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

    // add `title` to the URL query string
    if (getTitle() != null) {
      try {
        joiner.add(String.format("%stitle%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTitle()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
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

    // add `linkPublicKey` to the URL query string
    if (getLinkPublicKey() != null) {
      try {
        joiner.add(String.format("%slinkPublicKey%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLinkPublicKey()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `linkPrivateKeyEnc` to the URL query string
    if (getLinkPrivateKeyEnc() != null) {
      try {
        joiner.add(String.format("%slinkPrivateKeyEnc%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLinkPrivateKeyEnc()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `linkProofHash` to the URL query string
    if (getLinkProofHash() != null) {
      try {
        joiner.add(String.format("%slinkProofHash%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLinkProofHash()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `linkSecretWraps` to the URL query string
    if (getLinkSecretWraps() != null) {
      for (int i = 0; i < getLinkSecretWraps().size(); i++) {
        if (getLinkSecretWraps().get(i) != null) {
          joiner.add(getLinkSecretWraps().get(i).toUrlQueryString(String.format("%slinkSecretWraps%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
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

