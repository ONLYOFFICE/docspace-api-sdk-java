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
 * The external link of a folder, as it is to be created or rewritten.
 */
@JsonPropertyOrder({
  FolderLinkRequest.JSON_PROPERTY_LINK_ID,
  FolderLinkRequest.JSON_PROPERTY_ACCESS,
  FolderLinkRequest.JSON_PROPERTY_EXPIRATION_DATE,
  FolderLinkRequest.JSON_PROPERTY_TITLE,
  FolderLinkRequest.JSON_PROPERTY_PASSWORD,
  FolderLinkRequest.JSON_PROPERTY_LINK_PUBLIC_KEY,
  FolderLinkRequest.JSON_PROPERTY_LINK_PRIVATE_KEY_ENC,
  FolderLinkRequest.JSON_PROPERTY_LINK_PROOF_HASH,
  FolderLinkRequest.JSON_PROPERTY_PASSWORD_REQUIRED,
  FolderLinkRequest.JSON_PROPERTY_LINK_SECRET_WRAPS,
  FolderLinkRequest.JSON_PROPERTY_DENY_DOWNLOAD,
  FolderLinkRequest.JSON_PROPERTY_INTERNAL,
  FolderLinkRequest.JSON_PROPERTY_PRIMARY
})

public class FolderLinkRequest {
  public static final String JSON_PROPERTY_LINK_ID = "linkId";
  @javax.annotation.Nullable  private UUID linkId;

  public static final String JSON_PROPERTY_ACCESS = "access";
  @javax.annotation.Nullable  private FileShare access;

  public static final String JSON_PROPERTY_EXPIRATION_DATE = "expirationDate";
  @javax.annotation.Nullable  private ApiDateTime expirationDate;

  public static final String JSON_PROPERTY_TITLE = "title";
  @javax.annotation.Nullable  private JsonNullable<String> title = JsonNullable.<String>undefined();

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

  public static final String JSON_PROPERTY_INTERNAL = "internal";
  @javax.annotation.Nullable  private Boolean internal;

  public static final String JSON_PROPERTY_PRIMARY = "primary";
  @javax.annotation.Nullable  private Boolean primary;

  public FolderLinkRequest() {
  }


  public FolderLinkRequest linkId(@javax.annotation.Nullable UUID linkId) {
    
    this.linkId = linkId;
    return this;
  }

  /**
   * Which link the request addresses: the identifier of an existing link rewrites that link, while an identifier  that is not in use, the empty one included, creates a new link. Take an existing identifier from  `GET api/2.0/files/folder/{id}/links`.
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

  public FolderLinkRequest access(@javax.annotation.Nullable FileShare access) {
    
    this.access = access;
    return this;
  }

  /**
   * The rights a visitor following the link is given. The value that grants nothing revokes the link instead of  setting it, and the answer is then empty.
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

  public FolderLinkRequest expirationDate(@javax.annotation.Nullable ApiDateTime expirationDate) {
    
    this.expirationDate = expirationDate;
    return this;
  }

  /**
   * The moment the link stops working, sent as an ISO-8601 stamp. A moment that lies in the past is ignored,  and leaving the field out gives the link no expiry.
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

  public FolderLinkRequest title(@javax.annotation.Nullable String title) {
    this.title = JsonNullable.<String>of(title);
    
    return this;
  }

  /**
   * The name the link is listed under for the people who manage the folder; a visitor following it never sees the  name.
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

  public FolderLinkRequest password(@javax.annotation.Nullable String password) {
    this.password = JsonNullable.<String>of(password);
    
    return this;
  }

  /**
   * The secret a visitor has to enter before the link opens. Leave it out for a link that opens without one; the  secret itself is never given back, only the fact that one is set.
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

  public FolderLinkRequest linkPublicKey(@javax.annotation.Nullable String linkPublicKey) {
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

  public FolderLinkRequest linkPrivateKeyEnc(@javax.annotation.Nullable String linkPrivateKeyEnc) {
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

  public FolderLinkRequest linkProofHash(@javax.annotation.Nullable String linkProofHash) {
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

  public FolderLinkRequest passwordRequired(@javax.annotation.Nullable Boolean passwordRequired) {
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

  public FolderLinkRequest linkSecretWraps(@javax.annotation.Nullable List<LinkSecretWrapRequest> linkSecretWraps) {
    this.linkSecretWraps = JsonNullable.<List<LinkSecretWrapRequest>>of(linkSecretWraps);
    
    return this;
  }

  public FolderLinkRequest addLinkSecretWrapsItem(LinkSecretWrapRequest linkSecretWrapsItem) {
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

  public FolderLinkRequest denyDownload(@javax.annotation.Nullable Boolean denyDownload) {
    
    this.denyDownload = denyDownload;
    return this;
  }

  /**
   * Whether visitors are left with viewing alone: with true downloading and copying through the link are blocked,  with false they are allowed.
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

  public FolderLinkRequest internal(@javax.annotation.Nullable Boolean internal) {
    
    this.internal = internal;
    return this;
  }

  /**
   * Whether the link admits signed-in portal members only: with true a visitor has to sign in before the link  opens, with false anyone holding the address may follow it.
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

  public FolderLinkRequest primary(@javax.annotation.Nullable Boolean primary) {
    
    this.primary = primary;
    return this;
  }

  /**
   * Whether this link becomes the primary link of the folder, the one the Copy link action of a client hands  out; a folder has one primary link at a time.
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

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FolderLinkRequest folderLinkRequest = (FolderLinkRequest) o;
    return Objects.equals(this.linkId, folderLinkRequest.linkId) &&
        Objects.equals(this.access, folderLinkRequest.access) &&
        Objects.equals(this.expirationDate, folderLinkRequest.expirationDate) &&
        equalsNullable(this.title, folderLinkRequest.title) &&
        equalsNullable(this.password, folderLinkRequest.password) &&
        equalsNullable(this.linkPublicKey, folderLinkRequest.linkPublicKey) &&
        equalsNullable(this.linkPrivateKeyEnc, folderLinkRequest.linkPrivateKeyEnc) &&
        equalsNullable(this.linkProofHash, folderLinkRequest.linkProofHash) &&
        equalsNullable(this.passwordRequired, folderLinkRequest.passwordRequired) &&
        equalsNullable(this.linkSecretWraps, folderLinkRequest.linkSecretWraps) &&
        Objects.equals(this.denyDownload, folderLinkRequest.denyDownload) &&
        Objects.equals(this.internal, folderLinkRequest.internal) &&
        Objects.equals(this.primary, folderLinkRequest.primary);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(linkId, access, expirationDate, hashCodeNullable(title), hashCodeNullable(password), hashCodeNullable(linkPublicKey), hashCodeNullable(linkPrivateKeyEnc), hashCodeNullable(linkProofHash), hashCodeNullable(passwordRequired), hashCodeNullable(linkSecretWraps), denyDownload, internal, primary);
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
    sb.append("class FolderLinkRequest {\n");
    sb.append("    linkId: ").append(toIndentedString(linkId)).append("\n");
    sb.append("    access: ").append(toIndentedString(access)).append("\n");
    sb.append("    expirationDate: ").append(toIndentedString(expirationDate)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    password: ").append(toIndentedString(password)).append("\n");
    sb.append("    linkPublicKey: ").append(toIndentedString(linkPublicKey)).append("\n");
    sb.append("    linkPrivateKeyEnc: ").append(toIndentedString(linkPrivateKeyEnc)).append("\n");
    sb.append("    linkProofHash: ").append(toIndentedString(linkProofHash)).append("\n");
    sb.append("    passwordRequired: ").append(toIndentedString(passwordRequired)).append("\n");
    sb.append("    linkSecretWraps: ").append(toIndentedString(linkSecretWraps)).append("\n");
    sb.append("    denyDownload: ").append(toIndentedString(denyDownload)).append("\n");
    sb.append("    internal: ").append(toIndentedString(internal)).append("\n");
    sb.append("    primary: ").append(toIndentedString(primary)).append("\n");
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

    // add `title` to the URL query string
    if (getTitle() != null) {
      try {
        joiner.add(String.format("%stitle%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTitle()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `internal` to the URL query string
    if (getInternal() != null) {
      try {
        joiner.add(String.format("%sinternal%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getInternal()), "UTF-8").replaceAll("\\+", "%20")));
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

    return joiner.toString();
  }

}

