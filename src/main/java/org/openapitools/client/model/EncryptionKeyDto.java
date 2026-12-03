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
 * An encryption key pair as the portal reports it: the public half of some member's key, with the encrypted private  half filled in only when the pair belongs to the caller.
 */
@JsonPropertyOrder({
  EncryptionKeyDto.JSON_PROPERTY_ID,
  EncryptionKeyDto.JSON_PROPERTY_USER_ID,
  EncryptionKeyDto.JSON_PROPERTY_DATE,
  EncryptionKeyDto.JSON_PROPERTY_PUBLIC_KEY,
  EncryptionKeyDto.JSON_PROPERTY_PRIVATE_KEY_ENC,
  EncryptionKeyDto.JSON_PROPERTY_CRYPTO_ENGINE_ID,
  EncryptionKeyDto.JSON_PROPERTY_IS_LINK,
  EncryptionKeyDto.JSON_PROPERTY_FILE_KEY_ENC
})

public class EncryptionKeyDto {
  public static final String JSON_PROPERTY_ID = "id";
  @javax.annotation.Nullable  private UUID id;

  public static final String JSON_PROPERTY_USER_ID = "userId";
  @javax.annotation.Nullable  private UUID userId;

  public static final String JSON_PROPERTY_DATE = "date";
  @javax.annotation.Nullable  private OffsetDateTime date;

  public static final String JSON_PROPERTY_PUBLIC_KEY = "publicKey";
  @javax.annotation.Nullable  private JsonNullable<String> publicKey = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PRIVATE_KEY_ENC = "privateKeyEnc";
  @javax.annotation.Nullable  private JsonNullable<String> privateKeyEnc = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_CRYPTO_ENGINE_ID = "cryptoEngineId";
  @javax.annotation.Nullable  private JsonNullable<String> cryptoEngineId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_IS_LINK = "isLink";
  @javax.annotation.Nullable  private JsonNullable<Boolean> isLink = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_FILE_KEY_ENC = "fileKeyEnc";
  @javax.annotation.Nullable  private JsonNullable<String> fileKeyEnc = JsonNullable.<String>undefined();

  public EncryptionKeyDto() {
  }


  public EncryptionKeyDto id(@javax.annotation.Nullable UUID id) {
    
    this.id = id;
    return this;
  }

  /**
   * Names the pair inside its owner's key set. Pass it back to rotate the pair or to delete it; the all-zero value  belongs to a client that stores its keys without sending an identifier.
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

  public EncryptionKeyDto userId(@javax.annotation.Nullable UUID userId) {
    
    this.userId = userId;
    return this;
  }

  /**
   * The member the pair belongs to. In the key set of a room or of a file this is how the caller tells its own  entries, the ones carrying a private half, from those of the other members.
   * @return userId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_USER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public UUID getUserId() {
    return userId;
  }


  @JsonProperty(value = JSON_PROPERTY_USER_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUserId(@javax.annotation.Nullable UUID userId) {
    this.userId = userId;
  }

  public EncryptionKeyDto date(@javax.annotation.Nullable OffsetDateTime date) {
    
    this.date = date;
    return this;
  }

  /**
   * When this key material was written. Rotating the pair refreshes it, so it dates the material that is being  reported rather than the first appearance of the identifier. A pair stored before key sets existed (the one with  the all-zero identifier) has no recorded date and reports `0001-01-01T00:00:00` until it is rotated. The entry  of a link (`isLink` true) has no date of its own and reports the time of the answer.
   * @return date
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_DATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public OffsetDateTime getDate() {
    return date;
  }


  @JsonProperty(value = JSON_PROPERTY_DATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDate(@javax.annotation.Nullable OffsetDateTime date) {
    this.date = date;
  }

  public EncryptionKeyDto publicKey(@javax.annotation.Nullable String publicKey) {
    this.publicKey = JsonNullable.<String>of(publicKey);
    
    return this;
  }

  /**
   * The public half of the pair, the half a client encrypts file keys with. A pair whose public half is missing  is treated as no access and left out of a room's or a file's key set.
   * @return publicKey
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getPublicKey() {
        return publicKey.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PUBLIC_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getPublicKey_JsonNullable() {
    return publicKey;
  }
  
  @JsonProperty(JSON_PROPERTY_PUBLIC_KEY)
  public void setPublicKey_JsonNullable(JsonNullable<String> publicKey) {
    this.publicKey = publicKey;
  }

  public void setPublicKey(@javax.annotation.Nullable String publicKey) {
    this.publicKey = JsonNullable.<String>of(publicKey);
  }

  public EncryptionKeyDto privateKeyEnc(@javax.annotation.Nullable String privateKeyEnc) {
    this.privateKeyEnc = JsonNullable.<String>of(privateKeyEnc);
    
    return this;
  }

  /**
   * The private half, encrypted with its owner's password. It is filled in only when the pair belongs to the  calling user; on another member's entry it comes back empty, because the private half is not handed out.
   * @return privateKeyEnc
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getPrivateKeyEnc() {
        return privateKeyEnc.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PRIVATE_KEY_ENC, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getPrivateKeyEnc_JsonNullable() {
    return privateKeyEnc;
  }
  
  @JsonProperty(JSON_PROPERTY_PRIVATE_KEY_ENC)
  public void setPrivateKeyEnc_JsonNullable(JsonNullable<String> privateKeyEnc) {
    this.privateKeyEnc = privateKeyEnc;
  }

  public void setPrivateKeyEnc(@javax.annotation.Nullable String privateKeyEnc) {
    this.privateKeyEnc = JsonNullable.<String>of(privateKeyEnc);
  }

  public EncryptionKeyDto cryptoEngineId(@javax.annotation.Nullable String cryptoEngineId) {
    this.cryptoEngineId = JsonNullable.<String>of(cryptoEngineId);
    
    return this;
  }

  /**
   * The crypto engine this material was issued for, as a braced GUID. The engine is portal-wide, so the same value  comes back for every key of every member.
   * @return cryptoEngineId
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getCryptoEngineId() {
        return cryptoEngineId.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_CRYPTO_ENGINE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getCryptoEngineId_JsonNullable() {
    return cryptoEngineId;
  }
  
  @JsonProperty(JSON_PROPERTY_CRYPTO_ENGINE_ID)
  public void setCryptoEngineId_JsonNullable(JsonNullable<String> cryptoEngineId) {
    this.cryptoEngineId = cryptoEngineId;
  }

  public void setCryptoEngineId(@javax.annotation.Nullable String cryptoEngineId) {
    this.cryptoEngineId = JsonNullable.<String>of(cryptoEngineId);
  }

  public EncryptionKeyDto isLink(@javax.annotation.Nullable Boolean isLink) {
    this.isLink = JsonNullable.<Boolean>of(isLink);
    
    return this;
  }

  /**
   * True when the entry is an external link of a private room or of an item in it, not a member's key. Then  `id` and `userId` are the link's id, `publicKey` is its public key, and there is never a private half. A client  wraps the key of a file for each link that covers the file. The field is absent for a member's key.
   * @return isLink
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Boolean getIsLink() {
        return isLink.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_IS_LINK, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Boolean> getIsLink_JsonNullable() {
    return isLink;
  }
  
  @JsonProperty(JSON_PROPERTY_IS_LINK)
  public void setIsLink_JsonNullable(JsonNullable<Boolean> isLink) {
    this.isLink = isLink;
  }

  public void setIsLink(@javax.annotation.Nullable Boolean isLink) {
    this.isLink = JsonNullable.<Boolean>of(isLink);
  }

  public EncryptionKeyDto fileKeyEnc(@javax.annotation.Nullable String fileKeyEnc) {
    this.fileKeyEnc = JsonNullable.<String>of(fileKeyEnc);
    
    return this;
  }

  /**
   * The key of the file, wrapped for the link by the member who issued it. It is present only on the link entry that  a visitor of a link gets for a file. Null means that no member has wrapped the key for the link yet, so the file  cannot be opened through the link for now.
   * @return fileKeyEnc
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getFileKeyEnc() {
        return fileKeyEnc.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_FILE_KEY_ENC, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getFileKeyEnc_JsonNullable() {
    return fileKeyEnc;
  }
  
  @JsonProperty(JSON_PROPERTY_FILE_KEY_ENC)
  public void setFileKeyEnc_JsonNullable(JsonNullable<String> fileKeyEnc) {
    this.fileKeyEnc = fileKeyEnc;
  }

  public void setFileKeyEnc(@javax.annotation.Nullable String fileKeyEnc) {
    this.fileKeyEnc = JsonNullable.<String>of(fileKeyEnc);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EncryptionKeyDto encryptionKeyDto = (EncryptionKeyDto) o;
    return Objects.equals(this.id, encryptionKeyDto.id) &&
        Objects.equals(this.userId, encryptionKeyDto.userId) &&
        Objects.equals(this.date, encryptionKeyDto.date) &&
        equalsNullable(this.publicKey, encryptionKeyDto.publicKey) &&
        equalsNullable(this.privateKeyEnc, encryptionKeyDto.privateKeyEnc) &&
        equalsNullable(this.cryptoEngineId, encryptionKeyDto.cryptoEngineId) &&
        equalsNullable(this.isLink, encryptionKeyDto.isLink) &&
        equalsNullable(this.fileKeyEnc, encryptionKeyDto.fileKeyEnc);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, userId, date, hashCodeNullable(publicKey), hashCodeNullable(privateKeyEnc), hashCodeNullable(cryptoEngineId), hashCodeNullable(isLink), hashCodeNullable(fileKeyEnc));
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
    sb.append("class EncryptionKeyDto {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
    sb.append("    date: ").append(toIndentedString(date)).append("\n");
    sb.append("    publicKey: ").append(toIndentedString(publicKey)).append("\n");
    sb.append("    privateKeyEnc: ").append(toIndentedString(privateKeyEnc)).append("\n");
    sb.append("    cryptoEngineId: ").append(toIndentedString(cryptoEngineId)).append("\n");
    sb.append("    isLink: ").append(toIndentedString(isLink)).append("\n");
    sb.append("    fileKeyEnc: ").append(toIndentedString(fileKeyEnc)).append("\n");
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

    // add `userId` to the URL query string
    if (getUserId() != null) {
      try {
        joiner.add(String.format("%suserId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getUserId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `date` to the URL query string
    if (getDate() != null) {
      try {
        joiner.add(String.format("%sdate%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getDate()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `publicKey` to the URL query string
    if (getPublicKey() != null) {
      try {
        joiner.add(String.format("%spublicKey%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPublicKey()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `privateKeyEnc` to the URL query string
    if (getPrivateKeyEnc() != null) {
      try {
        joiner.add(String.format("%sprivateKeyEnc%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPrivateKeyEnc()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `cryptoEngineId` to the URL query string
    if (getCryptoEngineId() != null) {
      try {
        joiner.add(String.format("%scryptoEngineId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCryptoEngineId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `isLink` to the URL query string
    if (getIsLink() != null) {
      try {
        joiner.add(String.format("%sisLink%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIsLink()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `fileKeyEnc` to the URL query string
    if (getFileKeyEnc() != null) {
      try {
        joiner.add(String.format("%sfileKeyEnc%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getFileKeyEnc()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

