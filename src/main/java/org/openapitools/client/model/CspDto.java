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

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * The Content Security Policy of the portal: the domains an administrator allowed, and the header built from them.
 */
@JsonPropertyOrder({
  CspDto.JSON_PROPERTY_DOMAINS,
  CspDto.JSON_PROPERTY_HEADER,
  CspDto.JSON_PROPERTY_PRIVATE_LINK_HEADER
})

public class CspDto {
  public static final String JSON_PROPERTY_DOMAINS = "domains";
  @javax.annotation.Nullable  private List<String> domains;

  public static final String JSON_PROPERTY_HEADER = "header";
  @javax.annotation.Nullable  private String header;

  public static final String JSON_PROPERTY_PRIVATE_LINK_HEADER = "privateLinkHeader";
  @javax.annotation.Nullable  private String privateLinkHeader;

  public CspDto() {
  }


  public CspDto domains(@javax.annotation.Nullable List<String> domains) {
    
    this.domains = domains;
    return this;
  }

  public CspDto addDomainsItem(String domainsItem) {
    if (this.domains == null) {
      this.domains = new ArrayList<>();
    }
    this.domains.add(domainsItem);
    return this;
  }

  /**
   * The external hosts an administrator has allowed, each in the form it was saved in - a bare host, a host  with a scheme, or a wildcard such as `*.example.com`. An empty list means nobody has added one, not that  the portal serves no policy.
   * @return domains
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_DOMAINS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<String> getDomains() {
    return domains;
  }


  @JsonProperty(value = JSON_PROPERTY_DOMAINS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDomains(@javax.annotation.Nullable List<String> domains) {
    this.domains = domains;
  }

  public CspDto header(@javax.annotation.Nullable String header) {
    
    this.header = header;
    return this;
  }

  /**
   * The complete policy value the portal sends to browsers, assembled from `domains` together with the  portal's own sources and the integrations it has switched on. It is therefore wider than `domains` alone,  and is filled in even while that list is empty. In the answer of `GET api/2.0/security/csp` to a signed-in  member with the `asc_personal_csp` cookie it also holds the domains of the member's enabled personal plugins,  unless a portal or installation-wide plugin hides them or the header would pass its size limit. A guest gets  none of them, and nobody does while the installation turns off personal plugins.
   * @return header
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_HEADER, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getHeader() {
    return header;
  }


  @JsonProperty(value = JSON_PROPERTY_HEADER, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setHeader(@javax.annotation.Nullable String header) {
    this.header = header;
  }

  public CspDto privateLinkHeader(@javax.annotation.Nullable String privateLinkHeader) {
    
    this.privateLinkHeader = privateLinkHeader;
    return this;
  }

  /**
   * The policy value of the page that opens a link of an item of a private room: only the portal's own sources, its  storage and its Document Server, without `domains`, plugins or integrations, so no third-party script can read  the secret that the address of such a link carries after `#`. The portal's other pages use `header`.
   * @return privateLinkHeader
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PRIVATE_LINK_HEADER, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getPrivateLinkHeader() {
    return privateLinkHeader;
  }


  @JsonProperty(value = JSON_PROPERTY_PRIVATE_LINK_HEADER, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPrivateLinkHeader(@javax.annotation.Nullable String privateLinkHeader) {
    this.privateLinkHeader = privateLinkHeader;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CspDto cspDto = (CspDto) o;
    return Objects.equals(this.domains, cspDto.domains) &&
        Objects.equals(this.header, cspDto.header) &&
        Objects.equals(this.privateLinkHeader, cspDto.privateLinkHeader);
  }

  @Override
  public int hashCode() {
    return Objects.hash(domains, header, privateLinkHeader);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CspDto {\n");
    sb.append("    domains: ").append(toIndentedString(domains)).append("\n");
    sb.append("    header: ").append(toIndentedString(header)).append("\n");
    sb.append("    privateLinkHeader: ").append(toIndentedString(privateLinkHeader)).append("\n");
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

    // add `domains` to the URL query string
    if (getDomains() != null) {
      for (int i = 0; i < getDomains().size(); i++) {
        try {
          joiner.add(String.format("%sdomains%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
              URLEncoder.encode(String.valueOf(getDomains().get(i)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `header` to the URL query string
    if (getHeader() != null) {
      try {
        joiner.add(String.format("%sheader%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getHeader()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `privateLinkHeader` to the URL query string
    if (getPrivateLinkHeader() != null) {
      try {
        joiner.add(String.format("%sprivateLinkHeader%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPrivateLinkHeader()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

