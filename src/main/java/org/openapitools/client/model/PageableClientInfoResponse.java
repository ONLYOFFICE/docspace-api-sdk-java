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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.client.model.ClientInfoResponse;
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
 * One page of consent-facing client info together with the next-page cursor.
 */
@JsonPropertyOrder({
  PageableClientInfoResponse.JSON_PROPERTY_DATA,
  PageableClientInfoResponse.JSON_PROPERTY_LIMIT,
  PageableClientInfoResponse.JSON_PROPERTY_LAST_CLIENT_ID,
  PageableClientInfoResponse.JSON_PROPERTY_LAST_CREATED_ON
})

public class PageableClientInfoResponse {
  public static final String JSON_PROPERTY_DATA = "data";
  @javax.annotation.Nullable  private List<ClientInfoResponse> data = new ArrayList<>();

  public static final String JSON_PROPERTY_LIMIT = "limit";
  @javax.annotation.Nullable  private Integer limit;

  public static final String JSON_PROPERTY_LAST_CLIENT_ID = "last_client_id";
  @javax.annotation.Nullable  private JsonNullable<String> lastClientId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_LAST_CREATED_ON = "last_created_on";
  @javax.annotation.Nullable  private JsonNullable<OffsetDateTime> lastCreatedOn = JsonNullable.<OffsetDateTime>undefined();

  public PageableClientInfoResponse() {
  }


  public PageableClientInfoResponse data(@javax.annotation.Nullable List<ClientInfoResponse> data) {
    
    this.data = data;
    return this;
  }

  public PageableClientInfoResponse addDataItem(ClientInfoResponse dataItem) {
    if (this.data == null) {
      this.data = new ArrayList<>();
    }
    this.data.add(dataItem);
    return this;
  }

  /**
   * The items on this page, at most as many as the requested limit. An empty array means there is nothing further to read.
   * @return data
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_DATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public List<ClientInfoResponse> getData() {
    return data;
  }


  @JsonProperty(value = JSON_PROPERTY_DATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setData(@javax.annotation.Nullable List<ClientInfoResponse> data) {
    this.data = data;
  }

  public PageableClientInfoResponse limit(@javax.annotation.Nullable Integer limit) {
    
    this.limit = limit;
    return this;
  }

  /**
   * The page size that was applied to this request, between 1 and 50.
   * @return limit
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LIMIT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getLimit() {
    return limit;
  }


  @JsonProperty(value = JSON_PROPERTY_LIMIT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLimit(@javax.annotation.Nullable Integer limit) {
    this.limit = limit;
  }

  public PageableClientInfoResponse lastClientId(@javax.annotation.Nullable String lastClientId) {
    this.lastClientId = JsonNullable.<String>of(lastClientId);
    
    return this;
  }

  /**
   * The cursor to send back as last_client_id to ask for the next page, together with last_created_on. It is null when the page is empty.
   * @return lastClientId
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getLastClientId() {
        return lastClientId.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_LAST_CLIENT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getLastClientId_JsonNullable() {
    return lastClientId;
  }
  
  @JsonProperty(JSON_PROPERTY_LAST_CLIENT_ID)
  public void setLastClientId_JsonNullable(JsonNullable<String> lastClientId) {
    this.lastClientId = lastClientId;
  }

  public void setLastClientId(@javax.annotation.Nullable String lastClientId) {
    this.lastClientId = JsonNullable.<String>of(lastClientId);
  }

  public PageableClientInfoResponse lastCreatedOn(@javax.annotation.Nullable OffsetDateTime lastCreatedOn) {
    this.lastCreatedOn = JsonNullable.<OffsetDateTime>of(lastCreatedOn);
    
    return this;
  }

  /**
   * The cursor to send back as last_created_on to ask for the next page, together with last_client_id. It is null when the page is empty.
   * @return lastCreatedOn
   */
  @javax.annotation.Nullable  @JsonIgnore

  public OffsetDateTime getLastCreatedOn() {
        return lastCreatedOn.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_LAST_CREATED_ON, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<OffsetDateTime> getLastCreatedOn_JsonNullable() {
    return lastCreatedOn;
  }
  
  @JsonProperty(JSON_PROPERTY_LAST_CREATED_ON)
  public void setLastCreatedOn_JsonNullable(JsonNullable<OffsetDateTime> lastCreatedOn) {
    this.lastCreatedOn = lastCreatedOn;
  }

  public void setLastCreatedOn(@javax.annotation.Nullable OffsetDateTime lastCreatedOn) {
    this.lastCreatedOn = JsonNullable.<OffsetDateTime>of(lastCreatedOn);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PageableClientInfoResponse pageableClientInfoResponse = (PageableClientInfoResponse) o;
    return Objects.equals(this.data, pageableClientInfoResponse.data) &&
        Objects.equals(this.limit, pageableClientInfoResponse.limit) &&
        equalsNullable(this.lastClientId, pageableClientInfoResponse.lastClientId) &&
        equalsNullable(this.lastCreatedOn, pageableClientInfoResponse.lastCreatedOn);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(data, limit, hashCodeNullable(lastClientId), hashCodeNullable(lastCreatedOn));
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
    sb.append("class PageableClientInfoResponse {\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
    sb.append("    lastClientId: ").append(toIndentedString(lastClientId)).append("\n");
    sb.append("    lastCreatedOn: ").append(toIndentedString(lastCreatedOn)).append("\n");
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

    // add `data` to the URL query string
    if (getData() != null) {
      for (int i = 0; i < getData().size(); i++) {
        if (getData().get(i) != null) {
          joiner.add(getData().get(i).toUrlQueryString(String.format("%sdata%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `limit` to the URL query string
    if (getLimit() != null) {
      try {
        joiner.add(String.format("%slimit%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLimit()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `last_client_id` to the URL query string
    if (getLastClientId() != null) {
      try {
        joiner.add(String.format("%slast_client_id%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLastClientId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `last_created_on` to the URL query string
    if (getLastCreatedOn() != null) {
      try {
        joiner.add(String.format("%slast_created_on%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLastCreatedOn()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

