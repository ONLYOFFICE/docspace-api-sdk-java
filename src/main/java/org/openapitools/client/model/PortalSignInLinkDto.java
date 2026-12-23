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

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * A portal with a sign-in link for the account.
 */
@JsonPropertyOrder({
  PortalSignInLinkDto.JSON_PROPERTY_PORTAL_NAME,
  PortalSignInLinkDto.JSON_PROPERTY_PORTAL_LINK
})

public class PortalSignInLinkDto {
  public static final String JSON_PROPERTY_PORTAL_NAME = "portalName";
  @javax.annotation.Nullable  private String portalName;

  public static final String JSON_PROPERTY_PORTAL_LINK = "portalLink";
  @javax.annotation.Nullable  private String portalLink;

  public PortalSignInLinkDto() {
  }


  public PortalSignInLinkDto portalName(@javax.annotation.Nullable String portalName) {
    
    this.portalName = portalName;
    return this;
  }

  /**
   * The address of the portal with its scheme, not its short name.
   * @return portalName
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PORTAL_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getPortalName() {
    return portalName;
  }


  @JsonProperty(value = JSON_PROPERTY_PORTAL_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPortalName(@javax.annotation.Nullable String portalName) {
    this.portalName = portalName;
  }

  public PortalSignInLinkDto portalLink(@javax.annotation.Nullable String portalLink) {
    
    this.portalLink = portalLink;
    return this;
  }

  /**
   * The link that signs the account in to this portal.
   * @return portalLink
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PORTAL_LINK, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getPortalLink() {
    return portalLink;
  }


  @JsonProperty(value = JSON_PROPERTY_PORTAL_LINK, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPortalLink(@javax.annotation.Nullable String portalLink) {
    this.portalLink = portalLink;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PortalSignInLinkDto portalSignInLinkDto = (PortalSignInLinkDto) o;
    return Objects.equals(this.portalName, portalSignInLinkDto.portalName) &&
        Objects.equals(this.portalLink, portalSignInLinkDto.portalLink);
  }

  @Override
  public int hashCode() {
    return Objects.hash(portalName, portalLink);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PortalSignInLinkDto {\n");
    sb.append("    portalName: ").append(toIndentedString(portalName)).append("\n");
    sb.append("    portalLink: ").append(toIndentedString(portalLink)).append("\n");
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

    // add `portalLink` to the URL query string
    if (getPortalLink() != null) {
      try {
        joiner.add(String.format("%sportalLink%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPortalLink()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

