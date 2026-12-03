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
import org.openapitools.client.model.AiAssignmentsExpanded;
import org.openapitools.client.model.AiDocspaceProfile;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * AiAssignmentsGetAllAssignments200Response
 */
@JsonPropertyOrder({
  AiAssignmentsGetAllAssignments200Response.JSON_PROPERTY_ASSIGNMENTS,
  AiAssignmentsGetAllAssignments200Response.JSON_PROPERTY_PROFILES_TOTAL,
  AiAssignmentsGetAllAssignments200Response.JSON_PROPERTY_CHAT_PROFILES_TOTAL
})
@JsonTypeName("aiAssignmentsGetAllAssignments_200_response")

public class AiAssignmentsGetAllAssignments200Response {
  public static final String JSON_PROPERTY_ASSIGNMENTS = "assignments";
  @javax.annotation.Nonnull  private Map<String, AiDocspaceProfile> assignments = new HashMap<>();

  public static final String JSON_PROPERTY_PROFILES_TOTAL = "profilesTotal";
  @javax.annotation.Nonnull  private Integer profilesTotal;

  public static final String JSON_PROPERTY_CHAT_PROFILES_TOTAL = "chatProfilesTotal";
  @javax.annotation.Nonnull  private Integer chatProfilesTotal;

  public AiAssignmentsGetAllAssignments200Response() {
  }


  public AiAssignmentsGetAllAssignments200Response assignments(@javax.annotation.Nonnull Map<String, AiDocspaceProfile> assignments) {
    
    this.assignments = assignments;
    return this;
  }

  public AiAssignmentsGetAllAssignments200Response putAssignmentsItem(String key, AiDocspaceProfile assignmentsItem) {
    this.assignments.put(key, assignmentsItem);
    return this;
  }

  /**
   * The bound profiles keyed by action type, as `GET api/2.0/ai/profiles/list` describes them. A binding whose profile no longer exists is left out.
   * @return assignments
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_ASSIGNMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Map<String, AiDocspaceProfile> getAssignments() {
    return assignments;
  }


  @JsonProperty(value = JSON_PROPERTY_ASSIGNMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setAssignments(@javax.annotation.Nonnull Map<String, AiDocspaceProfile> assignments) {
    this.assignments = assignments;
  }

  public AiAssignmentsGetAllAssignments200Response profilesTotal(@javax.annotation.Nonnull Integer profilesTotal) {
    
    this.profilesTotal = profilesTotal;
    return this;
  }

  /**
   * How many profiles the portal has.
   * @return profilesTotal
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_PROFILES_TOTAL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getProfilesTotal() {
    return profilesTotal;
  }


  @JsonProperty(value = JSON_PROPERTY_PROFILES_TOTAL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setProfilesTotal(@javax.annotation.Nonnull Integer profilesTotal) {
    this.profilesTotal = profilesTotal;
  }

  public AiAssignmentsGetAllAssignments200Response chatProfilesTotal(@javax.annotation.Nonnull Integer chatProfilesTotal) {
    
    this.chatProfilesTotal = chatProfilesTotal;
    return this;
  }

  /**
   * How many of those profiles can chat; a profile without declared capabilities counts as one that can.
   * @return chatProfilesTotal
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_CHAT_PROFILES_TOTAL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getChatProfilesTotal() {
    return chatProfilesTotal;
  }


  @JsonProperty(value = JSON_PROPERTY_CHAT_PROFILES_TOTAL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setChatProfilesTotal(@javax.annotation.Nonnull Integer chatProfilesTotal) {
    this.chatProfilesTotal = chatProfilesTotal;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiAssignmentsGetAllAssignments200Response aiAssignmentsGetAllAssignments200Response = (AiAssignmentsGetAllAssignments200Response) o;
    return Objects.equals(this.assignments, aiAssignmentsGetAllAssignments200Response.assignments) &&
        Objects.equals(this.profilesTotal, aiAssignmentsGetAllAssignments200Response.profilesTotal) &&
        Objects.equals(this.chatProfilesTotal, aiAssignmentsGetAllAssignments200Response.chatProfilesTotal);
  }

  @Override
  public int hashCode() {
    return Objects.hash(assignments, profilesTotal, chatProfilesTotal);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiAssignmentsGetAllAssignments200Response {\n");
    sb.append("    assignments: ").append(toIndentedString(assignments)).append("\n");
    sb.append("    profilesTotal: ").append(toIndentedString(profilesTotal)).append("\n");
    sb.append("    chatProfilesTotal: ").append(toIndentedString(chatProfilesTotal)).append("\n");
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

    // add `assignments` to the URL query string
    if (getAssignments() != null) {
      for (String _key : getAssignments().keySet()) {
        if (getAssignments().get(_key) != null) {
          joiner.add(getAssignments().get(_key).toUrlQueryString(String.format("%sassignments%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, _key, containerSuffix))));
        }
      }
    }

    // add `profilesTotal` to the URL query string
    if (getProfilesTotal() != null) {
      try {
        joiner.add(String.format("%sprofilesTotal%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getProfilesTotal()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `chatProfilesTotal` to the URL query string
    if (getChatProfilesTotal() != null) {
      try {
        joiner.add(String.format("%schatProfilesTotal%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getChatProfilesTotal()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

