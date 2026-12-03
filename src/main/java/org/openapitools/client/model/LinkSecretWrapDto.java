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
 * The secret of an external link of an item in a private room, wrapped for the user who reads the link.
 */
@JsonPropertyOrder({
  LinkSecretWrapDto.JSON_PROPERTY_PUBLIC_KEY_ID,
  LinkSecretWrapDto.JSON_PROPERTY_WRAP
})

public class LinkSecretWrapDto {
  public static final String JSON_PROPERTY_PUBLIC_KEY_ID = "publicKeyId";
  @javax.annotation.Nullable  private UUID publicKeyId;

  public static final String JSON_PROPERTY_WRAP = "wrap";
  @javax.annotation.Nullable  private JsonNullable<String> wrap = JsonNullable.<String>undefined();

  public LinkSecretWrapDto() {
  }


  public LinkSecretWrapDto publicKeyId(@javax.annotation.Nullable UUID publicKeyId) {
    
    this.publicKeyId = publicKeyId;
    return this;
  }

  /**
   * The id of the reader's public key the secret was wrapped for. When it is not the reader's current key, the wrap  opens only with the earlier private key.
   * @return publicKeyId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PUBLIC_KEY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public UUID getPublicKeyId() {
    return publicKeyId;
  }


  @JsonProperty(value = JSON_PROPERTY_PUBLIC_KEY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setPublicKeyId(@javax.annotation.Nullable UUID publicKeyId) {
    this.publicKeyId = publicKeyId;
  }

  public LinkSecretWrapDto wrap(@javax.annotation.Nullable String wrap) {
    this.wrap = JsonNullable.<String>of(wrap);
    
    return this;
  }

  /**
   * The wrapped secret, which the reader's private key opens; the secret completes the address of the link after `#`.
   * @return wrap
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getWrap() {
        return wrap.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_WRAP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getWrap_JsonNullable() {
    return wrap;
  }
  
  @JsonProperty(JSON_PROPERTY_WRAP)
  public void setWrap_JsonNullable(JsonNullable<String> wrap) {
    this.wrap = wrap;
  }

  public void setWrap(@javax.annotation.Nullable String wrap) {
    this.wrap = JsonNullable.<String>of(wrap);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    LinkSecretWrapDto linkSecretWrapDto = (LinkSecretWrapDto) o;
    return Objects.equals(this.publicKeyId, linkSecretWrapDto.publicKeyId) &&
        equalsNullable(this.wrap, linkSecretWrapDto.wrap);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(publicKeyId, hashCodeNullable(wrap));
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
    sb.append("class LinkSecretWrapDto {\n");
    sb.append("    publicKeyId: ").append(toIndentedString(publicKeyId)).append("\n");
    sb.append("    wrap: ").append(toIndentedString(wrap)).append("\n");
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

    // add `publicKeyId` to the URL query string
    if (getPublicKeyId() != null) {
      try {
        joiner.add(String.format("%spublicKeyId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPublicKeyId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `wrap` to the URL query string
    if (getWrap() != null) {
      try {
        joiner.add(String.format("%swrap%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getWrap()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

