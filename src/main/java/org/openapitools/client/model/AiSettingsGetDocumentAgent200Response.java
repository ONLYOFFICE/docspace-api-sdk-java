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
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * AiSettingsGetDocumentAgent200Response
 */
@JsonPropertyOrder({
  AiSettingsGetDocumentAgent200Response.JSON_PROPERTY_RESPONSE,
  AiSettingsGetDocumentAgent200Response.JSON_PROPERTY_COUNT,
  AiSettingsGetDocumentAgent200Response.JSON_PROPERTY_STATUS,
  AiSettingsGetDocumentAgent200Response.JSON_PROPERTY_STATUS_CODE
})
@JsonTypeName("aiSettingsGetDocumentAgent_200_response")

public class AiSettingsGetDocumentAgent200Response extends HashMap<String, Object> {
  public static final String JSON_PROPERTY_RESPONSE = "response";
  @javax.annotation.Nonnull  private Map<String, Object> response = new HashMap<>();

  public static final String JSON_PROPERTY_COUNT = "count";
  @javax.annotation.Nonnull  private Integer count;

  public static final String JSON_PROPERTY_STATUS = "status";
  @javax.annotation.Nonnull  private Integer status;

  public static final String JSON_PROPERTY_STATUS_CODE = "statusCode";
  @javax.annotation.Nonnull  private Integer statusCode;

  public AiSettingsGetDocumentAgent200Response() {

  }


  public AiSettingsGetDocumentAgent200Response response(@javax.annotation.Nonnull Map<String, Object> response) {
    
    this.response = response;
    return this;
  }

  public AiSettingsGetDocumentAgent200Response putResponseItem(String key, Object responseItem) {
    this.response.put(key, responseItem);
    return this;
  }

  /**
   * The document agent settings of the portal.
   * @return response
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_RESPONSE, required = true)
  @JsonInclude(content = JsonInclude.Include.ALWAYS, value = JsonInclude.Include.ALWAYS)

  public Map<String, Object> getResponse() {
    return response;
  }


  @JsonProperty(value = JSON_PROPERTY_RESPONSE, required = true)
  @JsonInclude(content = JsonInclude.Include.ALWAYS, value = JsonInclude.Include.ALWAYS)
  public void setResponse(@javax.annotation.Nonnull Map<String, Object> response) {
    this.response = response;
  }

  public AiSettingsGetDocumentAgent200Response count(@javax.annotation.Nonnull Integer count) {
    
    this.count = count;
    return this;
  }

  /**
   * Envelope field from the internal service.
   * @return count
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_COUNT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getCount() {
    return count;
  }


  @JsonProperty(value = JSON_PROPERTY_COUNT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCount(@javax.annotation.Nonnull Integer count) {
    this.count = count;
  }

  public AiSettingsGetDocumentAgent200Response status(@javax.annotation.Nonnull Integer status) {
    
    this.status = status;
    return this;
  }

  /**
   * Envelope status flag from the internal service.
   * @return status
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getStatus() {
    return status;
  }


  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setStatus(@javax.annotation.Nonnull Integer status) {
    this.status = status;
  }

  public AiSettingsGetDocumentAgent200Response statusCode(@javax.annotation.Nonnull Integer statusCode) {
    
    this.statusCode = statusCode;
    return this;
  }

  /**
   * HTTP status the internal service answered with.
   * @return statusCode
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_STATUS_CODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getStatusCode() {
    return statusCode;
  }


  @JsonProperty(value = JSON_PROPERTY_STATUS_CODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setStatusCode(@javax.annotation.Nonnull Integer statusCode) {
    this.statusCode = statusCode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiSettingsGetDocumentAgent200Response aiSettingsGetDocumentAgent200Response = (AiSettingsGetDocumentAgent200Response) o;
    return Objects.equals(this.response, aiSettingsGetDocumentAgent200Response.response) &&
        Objects.equals(this.count, aiSettingsGetDocumentAgent200Response.count) &&
        Objects.equals(this.status, aiSettingsGetDocumentAgent200Response.status) &&
        Objects.equals(this.statusCode, aiSettingsGetDocumentAgent200Response.statusCode) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(response, count, status, statusCode, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiSettingsGetDocumentAgent200Response {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    response: ").append(toIndentedString(response)).append("\n");
    sb.append("    count: ").append(toIndentedString(count)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    statusCode: ").append(toIndentedString(statusCode)).append("\n");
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

    // add `response` to the URL query string
    if (getResponse() != null) {
      for (String _key : getResponse().keySet()) {
        try {
          joiner.add(String.format("%sresponse%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, _key, containerSuffix),
              getResponse().get(_key), URLEncoder.encode(String.valueOf(getResponse().get(_key)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `count` to the URL query string
    if (getCount() != null) {
      try {
        joiner.add(String.format("%scount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCount()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `statusCode` to the URL query string
    if (getStatusCode() != null) {
      try {
        joiner.add(String.format("%sstatusCode%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getStatusCode()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

