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
import org.openapitools.client.model.FormFieldKeyChangeRequest;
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
 * The field keys the user changed in the editor.
 */
@JsonPropertyOrder({
  SetFormFieldChangesRequest.JSON_PROPERTY_VERSION,
  SetFormFieldChangesRequest.JSON_PROPERTY_SEQUENCE,
  SetFormFieldChangesRequest.JSON_PROPERTY_SESSION_ID,
  SetFormFieldChangesRequest.JSON_PROPERTY_RENAMES
})

public class SetFormFieldChangesRequest {
  public static final String JSON_PROPERTY_VERSION = "version";
  @javax.annotation.Nullable  private Integer version;

  public static final String JSON_PROPERTY_SEQUENCE = "sequence";
  @javax.annotation.Nullable  private Long sequence;

  public static final String JSON_PROPERTY_SESSION_ID = "sessionId";
  @javax.annotation.Nullable  private JsonNullable<String> sessionId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_RENAMES = "renames";
  @javax.annotation.Nonnull  private List<FormFieldKeyChangeRequest> renames = new ArrayList<>();

  public SetFormFieldChangesRequest() {
  }


  public SetFormFieldChangesRequest version(@javax.annotation.Nullable Integer version) {
    
    this.version = version;
    return this;
  }

  /**
   * The version of the form the editor opened; the old keys are the keys of that version.
   * minimum: 1
   * maximum: 2147483647
   * @return version
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getVersion() {
    return version;
  }


  @JsonProperty(value = JSON_PROPERTY_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setVersion(@javax.annotation.Nullable Integer version) {
    this.version = version;
  }

  public SetFormFieldChangesRequest sequence(@javax.annotation.Nullable Long sequence) {
    
    this.sequence = sequence;
    return this;
  }

  /**
   * The number of this report within the editor session, growing with each one, such as the time it was taken in  milliseconds.
   * minimum: 0
   * maximum: 9007199254740991
   * @return sequence
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SEQUENCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Long getSequence() {
    return sequence;
  }


  @JsonProperty(value = JSON_PROPERTY_SEQUENCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSequence(@javax.annotation.Nullable Long sequence) {
    this.sequence = sequence;
  }

  public SetFormFieldChangesRequest sessionId(@javax.annotation.Nullable String sessionId) {
    this.sessionId = JsonNullable.<String>of(sessionId);
    
    return this;
  }

  /**
   * The editor session the report comes from: an id the editor makes up once each time it opens the form, such as a  GUID, of letters, digits, hyphens and underscores.
   * @return sessionId
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getSessionId() {
        return sessionId.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_SESSION_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getSessionId_JsonNullable() {
    return sessionId;
  }
  
  @JsonProperty(JSON_PROPERTY_SESSION_ID)
  public void setSessionId_JsonNullable(JsonNullable<String> sessionId) {
    this.sessionId = sessionId;
  }

  public void setSessionId(@javax.annotation.Nullable String sessionId) {
    this.sessionId = JsonNullable.<String>of(sessionId);
  }

  public SetFormFieldChangesRequest renames(@javax.annotation.Nonnull List<FormFieldKeyChangeRequest> renames) {
    
    this.renames = renames;
    return this;
  }

  public SetFormFieldChangesRequest addRenamesItem(FormFieldKeyChangeRequest renamesItem) {
    if (this.renames == null) {
      this.renames = new ArrayList<>();
    }
    this.renames.add(renamesItem);
    return this;
  }

  /**
   * Every field whose key the user changed since the editor opened the form, told apart by the field id the editor  keeps, with the key it had in the opened version and the key it has now; empty when no key changed.
   * @return renames
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_RENAMES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<FormFieldKeyChangeRequest> getRenames() {
    return renames;
  }


  @JsonProperty(value = JSON_PROPERTY_RENAMES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRenames(@javax.annotation.Nonnull List<FormFieldKeyChangeRequest> renames) {
    this.renames = renames;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SetFormFieldChangesRequest setFormFieldChangesRequest = (SetFormFieldChangesRequest) o;
    return Objects.equals(this.version, setFormFieldChangesRequest.version) &&
        Objects.equals(this.sequence, setFormFieldChangesRequest.sequence) &&
        equalsNullable(this.sessionId, setFormFieldChangesRequest.sessionId) &&
        Objects.equals(this.renames, setFormFieldChangesRequest.renames);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(version, sequence, hashCodeNullable(sessionId), renames);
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
    sb.append("class SetFormFieldChangesRequest {\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    sequence: ").append(toIndentedString(sequence)).append("\n");
    sb.append("    sessionId: ").append(toIndentedString(sessionId)).append("\n");
    sb.append("    renames: ").append(toIndentedString(renames)).append("\n");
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

    // add `version` to the URL query string
    if (getVersion() != null) {
      try {
        joiner.add(String.format("%sversion%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getVersion()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `sequence` to the URL query string
    if (getSequence() != null) {
      try {
        joiner.add(String.format("%ssequence%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getSequence()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `sessionId` to the URL query string
    if (getSessionId() != null) {
      try {
        joiner.add(String.format("%ssessionId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getSessionId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `renames` to the URL query string
    if (getRenames() != null) {
      for (int i = 0; i < getRenames().size(); i++) {
        if (getRenames().get(i) != null) {
          joiner.add(getRenames().get(i).toUrlQueryString(String.format("%srenames%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }

}

