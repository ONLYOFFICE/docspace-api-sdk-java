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
 * The secret of an external link of an item in a private room, wrapped by a manager's browser for one user who manages  the room's links.
 */
@JsonPropertyOrder({
  LinkSecretWrapRequest.JSON_PROPERTY_USER_ID,
  LinkSecretWrapRequest.JSON_PROPERTY_PUBLIC_KEY_ID,
  LinkSecretWrapRequest.JSON_PROPERTY_WRAP
})

public class LinkSecretWrapRequest {
  public static final String JSON_PROPERTY_USER_ID = "userId";
  @javax.annotation.Nullable  private UUID userId;

  public static final String JSON_PROPERTY_PUBLIC_KEY_ID = "publicKeyId";
  @javax.annotation.Nullable  private UUID publicKeyId;

  public static final String JSON_PROPERTY_WRAP = "wrap";
  @javax.annotation.Nullable  private JsonNullable<String> wrap = JsonNullable.<String>undefined();

  public LinkSecretWrapRequest() {
  }


  public LinkSecretWrapRequest userId(@javax.annotation.Nullable UUID userId) {
    
    this.userId = userId;
    return this;
  }

  /**
   * The room owner or a room manager the wrap is made for. Obtain the managers with `GET api/2.0/files/rooms/{id}/share`.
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

  public LinkSecretWrapRequest publicKeyId(@javax.annotation.Nullable UUID publicKeyId) {
    
    this.publicKeyId = publicKeyId;
    return this;
  }

  /**
   * The id of that user's public key the secret is wrapped for, as `GET api/2.0/privacyroom/{roomId}/access` lists it.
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

  public LinkSecretWrapRequest wrap(@javax.annotation.Nullable String wrap) {
    this.wrap = JsonNullable.<String>of(wrap);
    
    return this;
  }

  /**
   * The secret of the link wrapped for that public key by the browser.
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
    LinkSecretWrapRequest linkSecretWrapRequest = (LinkSecretWrapRequest) o;
    return Objects.equals(this.userId, linkSecretWrapRequest.userId) &&
        Objects.equals(this.publicKeyId, linkSecretWrapRequest.publicKeyId) &&
        equalsNullable(this.wrap, linkSecretWrapRequest.wrap);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(userId, publicKeyId, hashCodeNullable(wrap));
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
    sb.append("class LinkSecretWrapRequest {\n");
    sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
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

    // add `userId` to the URL query string
    if (getUserId() != null) {
      try {
        joiner.add(String.format("%suserId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getUserId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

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

