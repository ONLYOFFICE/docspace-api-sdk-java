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
import org.openapitools.client.model.AiContextRoom;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * The rooms of one account the caller can connect as context, grouped under the account.
 */
@JsonPropertyOrder({
  AiContextFolder.JSON_PROPERTY_CLOUD,
  AiContextFolder.JSON_PROPERTY_ROOMS
})

public class AiContextFolder {
  public static final String JSON_PROPERTY_CLOUD = "cloud";
  @javax.annotation.Nonnull  private String cloud;

  public static final String JSON_PROPERTY_ROOMS = "rooms";
  @javax.annotation.Nonnull  private List<AiContextRoom> rooms = new ArrayList<>();

  public AiContextFolder() {
  }


  public AiContextFolder cloud(@javax.annotation.Nonnull String cloud) {
    
    this.cloud = cloud;
    return this;
  }

  /**
   * The account the rooms belong to; `docspace` for this portal.
   * @return cloud
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_CLOUD, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getCloud() {
    return cloud;
  }


  @JsonProperty(value = JSON_PROPERTY_CLOUD, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCloud(@javax.annotation.Nonnull String cloud) {
    this.cloud = cloud;
  }

  public AiContextFolder rooms(@javax.annotation.Nonnull List<AiContextRoom> rooms) {
    
    this.rooms = rooms;
    return this;
  }

  public AiContextFolder addRoomsItem(AiContextRoom roomsItem) {
    if (this.rooms == null) {
      this.rooms = new ArrayList<>();
    }
    this.rooms.add(roomsItem);
    return this;
  }

  /**
   * The rooms of that account the caller can connect.
   * @return rooms
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_ROOMS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiContextRoom> getRooms() {
    return rooms;
  }


  @JsonProperty(value = JSON_PROPERTY_ROOMS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRooms(@javax.annotation.Nonnull List<AiContextRoom> rooms) {
    this.rooms = rooms;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiContextFolder aiContextFolder = (AiContextFolder) o;
    return Objects.equals(this.cloud, aiContextFolder.cloud) &&
        Objects.equals(this.rooms, aiContextFolder.rooms);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cloud, rooms);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiContextFolder {\n");
    sb.append("    cloud: ").append(toIndentedString(cloud)).append("\n");
    sb.append("    rooms: ").append(toIndentedString(rooms)).append("\n");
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

    // add `cloud` to the URL query string
    if (getCloud() != null) {
      try {
        joiner.add(String.format("%scloud%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCloud()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `rooms` to the URL query string
    if (getRooms() != null) {
      for (int i = 0; i < getRooms().size(); i++) {
        if (getRooms().get(i) != null) {
          joiner.add(getRooms().get(i).toUrlQueryString(String.format("%srooms%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }

}

