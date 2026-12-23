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
 * A form in My documents, a form filling room or a virtual data room, and the values to fill its fields with.
 */
@JsonPropertyOrder({
  FillFormRequestDto.JSON_PROPERTY_FILE_ID,
  FillFormRequestDto.JSON_PROPERTY_FIELDS,
  FillFormRequestDto.JSON_PROPERTY_SUBMIT
})

public class FillFormRequestDto {
  public static final String JSON_PROPERTY_FILE_ID = "fileId";
  @javax.annotation.Nonnull  private Integer fileId;

  public static final String JSON_PROPERTY_FIELDS = "fields";
  @javax.annotation.Nonnull  private Map<String, String> fields = new HashMap<>();

  public static final String JSON_PROPERTY_SUBMIT = "submit";
  @javax.annotation.Nullable  private Boolean submit;

  public FillFormRequestDto() {
  }


  public FillFormRequestDto fileId(@javax.annotation.Nonnull Integer fileId) {
    
    this.fileId = fileId;
    return this;
  }

  /**
   * The id of the form, as reported by a listing of its folder such as `GET api/2.0/files/{folderId}`. In a form  filling room, the form the room offers or the caller's own draft of it in the In progress folder.
   * @return fileId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_FILE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getFileId() {
    return fileId;
  }


  @JsonProperty(value = JSON_PROPERTY_FILE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setFileId(@javax.annotation.Nonnull Integer fileId) {
    this.fileId = fileId;
  }

  public FillFormRequestDto fields(@javax.annotation.Nonnull Map<String, String> fields) {
    
    this.fields = fields;
    return this;
  }

  public FillFormRequestDto putFieldsItem(String key, String fieldsItem) {
    this.fields.put(key, fieldsItem);
    return this;
  }

  /**
   * Values keyed by the key of each field, as the form author set it. Text as it should appear; a date as  `yyyy-MM-dd` or an ISO 8601 date and time, read in the time zone of the document service when it has no offset; a list item or a radio button by its name; a check box as `true` or  `false`; a field made of several parts as one text per part, as many as it has, joined by dots, with no dot  inside a part, or an empty text for none.
   * @return fields
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_FIELDS, required = true)
  @JsonInclude(content = JsonInclude.Include.ALWAYS, value = JsonInclude.Include.ALWAYS)

  public Map<String, String> getFields() {
    return fields;
  }


  @JsonProperty(value = JSON_PROPERTY_FIELDS, required = true)
  @JsonInclude(content = JsonInclude.Include.ALWAYS, value = JsonInclude.Include.ALWAYS)
  public void setFields(@javax.annotation.Nonnull Map<String, String> fields) {
    this.fields = fields;
  }

  public FillFormRequestDto submit(@javax.annotation.Nullable Boolean submit) {
    
    this.submit = submit;
    return this;
  }

  /**
   * True submits the filled form, as the Submit button of the editor does; false only saves the values.
   * @return submit
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SUBMIT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getSubmit() {
    return submit;
  }


  @JsonProperty(value = JSON_PROPERTY_SUBMIT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSubmit(@javax.annotation.Nullable Boolean submit) {
    this.submit = submit;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FillFormRequestDto fillFormRequestDto = (FillFormRequestDto) o;
    return Objects.equals(this.fileId, fillFormRequestDto.fileId) &&
        Objects.equals(this.fields, fillFormRequestDto.fields) &&
        Objects.equals(this.submit, fillFormRequestDto.submit);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fileId, fields, submit);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FillFormRequestDto {\n");
    sb.append("    fileId: ").append(toIndentedString(fileId)).append("\n");
    sb.append("    fields: ").append(toIndentedString(fields)).append("\n");
    sb.append("    submit: ").append(toIndentedString(submit)).append("\n");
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

    // add `fileId` to the URL query string
    if (getFileId() != null) {
      try {
        joiner.add(String.format("%sfileId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getFileId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `fields` to the URL query string
    if (getFields() != null) {
      for (String _key : getFields().keySet()) {
        try {
          joiner.add(String.format("%sfields%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, _key, containerSuffix),
              getFields().get(_key), URLEncoder.encode(String.valueOf(getFields().get(_key)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `submit` to the URL query string
    if (getSubmit() != null) {
      try {
        joiner.add(String.format("%ssubmit%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getSubmit()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

