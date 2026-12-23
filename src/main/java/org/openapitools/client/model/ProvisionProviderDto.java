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
 * The OAuth provider configuration for portal provisioning.
 */
@JsonPropertyOrder({
  ProvisionProviderDto.JSON_PROPERTY_NAME,
  ProvisionProviderDto.JSON_PROPERTY_CLIENT_ID,
  ProvisionProviderDto.JSON_PROPERTY_CLIENT_SECRET,
  ProvisionProviderDto.JSON_PROPERTY_BASE_URL,
  ProvisionProviderDto.JSON_PROPERTY_REDIRECT_URI,
  ProvisionProviderDto.JSON_PROPERTY_CSP_DOMAIN
})

public class ProvisionProviderDto {
  public static final String JSON_PROPERTY_NAME = "name";
  @javax.annotation.Nonnull  private String name;

  public static final String JSON_PROPERTY_CLIENT_ID = "clientId";
  @javax.annotation.Nonnull  private String clientId;

  public static final String JSON_PROPERTY_CLIENT_SECRET = "clientSecret";
  @javax.annotation.Nonnull  private String clientSecret;

  public static final String JSON_PROPERTY_BASE_URL = "baseUrl";
  @javax.annotation.Nullable  private JsonNullable<String> baseUrl = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_REDIRECT_URI = "redirectUri";
  @javax.annotation.Nullable  private JsonNullable<String> redirectUri = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_CSP_DOMAIN = "cspDomain";
  @javax.annotation.Nullable  private JsonNullable<String> cspDomain = JsonNullable.<String>undefined();

  public ProvisionProviderDto() {
  }


  public ProvisionProviderDto name(@javax.annotation.Nonnull String name) {
    
    this.name = name;
    return this;
  }

  /**
   * The provider name.
   * @return name
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getName() {
    return name;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setName(@javax.annotation.Nonnull String name) {
    this.name = name;
  }

  public ProvisionProviderDto clientId(@javax.annotation.Nonnull String clientId) {
    
    this.clientId = clientId;
    return this;
  }

  /**
   * The OAuth client ID.
   * @return clientId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_CLIENT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getClientId() {
    return clientId;
  }


  @JsonProperty(value = JSON_PROPERTY_CLIENT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setClientId(@javax.annotation.Nonnull String clientId) {
    this.clientId = clientId;
  }

  public ProvisionProviderDto clientSecret(@javax.annotation.Nonnull String clientSecret) {
    
    this.clientSecret = clientSecret;
    return this;
  }

  /**
   * The OAuth client secret.
   * @return clientSecret
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_CLIENT_SECRET, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getClientSecret() {
    return clientSecret;
  }


  @JsonProperty(value = JSON_PROPERTY_CLIENT_SECRET, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setClientSecret(@javax.annotation.Nonnull String clientSecret) {
    this.clientSecret = clientSecret;
  }

  public ProvisionProviderDto baseUrl(@javax.annotation.Nullable String baseUrl) {
    this.baseUrl = JsonNullable.<String>of(baseUrl);
    
    return this;
  }

  /**
   * The base URL of the provider instance.
   * @return baseUrl
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getBaseUrl() {
        return baseUrl.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_BASE_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getBaseUrl_JsonNullable() {
    return baseUrl;
  }
  
  @JsonProperty(JSON_PROPERTY_BASE_URL)
  public void setBaseUrl_JsonNullable(JsonNullable<String> baseUrl) {
    this.baseUrl = baseUrl;
  }

  public void setBaseUrl(@javax.annotation.Nullable String baseUrl) {
    this.baseUrl = JsonNullable.<String>of(baseUrl);
  }

  public ProvisionProviderDto redirectUri(@javax.annotation.Nullable String redirectUri) {
    this.redirectUri = JsonNullable.<String>of(redirectUri);
    
    return this;
  }

  /**
   * The OAuth redirect URI registered on the provider side.
   * @return redirectUri
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getRedirectUri() {
        return redirectUri.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_REDIRECT_URI, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getRedirectUri_JsonNullable() {
    return redirectUri;
  }
  
  @JsonProperty(JSON_PROPERTY_REDIRECT_URI)
  public void setRedirectUri_JsonNullable(JsonNullable<String> redirectUri) {
    this.redirectUri = redirectUri;
  }

  public void setRedirectUri(@javax.annotation.Nullable String redirectUri) {
    this.redirectUri = JsonNullable.<String>of(redirectUri);
  }

  public ProvisionProviderDto cspDomain(@javax.annotation.Nullable String cspDomain) {
    this.cspDomain = JsonNullable.<String>of(cspDomain);
    
    return this;
  }

  /**
   * The domain to add to the portal's Content Security Policy whitelist.
   * @return cspDomain
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getCspDomain() {
        return cspDomain.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_CSP_DOMAIN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getCspDomain_JsonNullable() {
    return cspDomain;
  }
  
  @JsonProperty(JSON_PROPERTY_CSP_DOMAIN)
  public void setCspDomain_JsonNullable(JsonNullable<String> cspDomain) {
    this.cspDomain = cspDomain;
  }

  public void setCspDomain(@javax.annotation.Nullable String cspDomain) {
    this.cspDomain = JsonNullable.<String>of(cspDomain);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProvisionProviderDto provisionProviderDto = (ProvisionProviderDto) o;
    return Objects.equals(this.name, provisionProviderDto.name) &&
        Objects.equals(this.clientId, provisionProviderDto.clientId) &&
        Objects.equals(this.clientSecret, provisionProviderDto.clientSecret) &&
        equalsNullable(this.baseUrl, provisionProviderDto.baseUrl) &&
        equalsNullable(this.redirectUri, provisionProviderDto.redirectUri) &&
        equalsNullable(this.cspDomain, provisionProviderDto.cspDomain);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, clientId, clientSecret, hashCodeNullable(baseUrl), hashCodeNullable(redirectUri), hashCodeNullable(cspDomain));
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
    sb.append("class ProvisionProviderDto {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    clientId: ").append(toIndentedString(clientId)).append("\n");
    sb.append("    clientSecret: ").append(toIndentedString(clientSecret)).append("\n");
    sb.append("    baseUrl: ").append(toIndentedString(baseUrl)).append("\n");
    sb.append("    redirectUri: ").append(toIndentedString(redirectUri)).append("\n");
    sb.append("    cspDomain: ").append(toIndentedString(cspDomain)).append("\n");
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

    // add `name` to the URL query string
    if (getName() != null) {
      try {
        joiner.add(String.format("%sname%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getName()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `clientId` to the URL query string
    if (getClientId() != null) {
      try {
        joiner.add(String.format("%sclientId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getClientId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `clientSecret` to the URL query string
    if (getClientSecret() != null) {
      try {
        joiner.add(String.format("%sclientSecret%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getClientSecret()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `baseUrl` to the URL query string
    if (getBaseUrl() != null) {
      try {
        joiner.add(String.format("%sbaseUrl%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getBaseUrl()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `redirectUri` to the URL query string
    if (getRedirectUri() != null) {
      try {
        joiner.add(String.format("%sredirectUri%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRedirectUri()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `cspDomain` to the URL query string
    if (getCspDomain() != null) {
      try {
        joiner.add(String.format("%scspDomain%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCspDomain()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

