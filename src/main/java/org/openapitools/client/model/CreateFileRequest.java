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
import org.openapitools.client.model.CreateFileRequestTemplateId;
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
 * The parameters of a file that the portal creates from a template or a blank document.
 */
@JsonPropertyOrder({
  CreateFileRequest.JSON_PROPERTY_TITLE,
  CreateFileRequest.JSON_PROPERTY_TEMPLATE_ID,
  CreateFileRequest.JSON_PROPERTY_ENABLE_EXTERNAL_EXT,
  CreateFileRequest.JSON_PROPERTY_FORM_URL,
  CreateFileRequest.JSON_PROPERTY_FORM_ID
})

public class CreateFileRequest {
  public static final String JSON_PROPERTY_TITLE = "title";
  @javax.annotation.Nullable  private String title;

  public static final String JSON_PROPERTY_TEMPLATE_ID = "templateId";
  @javax.annotation.Nullable  private CreateFileRequestTemplateId templateId;

  public static final String JSON_PROPERTY_ENABLE_EXTERNAL_EXT = "enableExternalExt";
  @javax.annotation.Nullable  private Boolean enableExternalExt;

  public static final String JSON_PROPERTY_FORM_URL = "formUrl";
  @javax.annotation.Nullable  private JsonNullable<String> formUrl = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_FORM_ID = "formId";
  @javax.annotation.Nullable  private Integer formId;

  public CreateFileRequest() {
  }


  public CreateFileRequest title(@javax.annotation.Nullable String title) {
    
    this.title = title;
    return this;
  }

  /**
   * The title of the new file. The extension in it decides the format, and one of a known text, spreadsheet or  presentation format is rewritten to the DOCX, XLSX or PPTX of the portal unless `enableExternalExt` says  otherwise; a title with no extension gets DOCX added.
   * @return title
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TITLE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getTitle() {
    return title;
  }


  @JsonProperty(value = JSON_PROPERTY_TITLE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTitle(@javax.annotation.Nullable String title) {
    this.title = title;
  }

  public CreateFileRequest templateId(@javax.annotation.Nullable CreateFileRequestTemplateId templateId) {
    
    this.templateId = templateId;
    return this;
  }

  /**
   * Get templateId
   * @return templateId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TEMPLATE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public CreateFileRequestTemplateId getTemplateId() {
    return templateId;
  }


  @JsonProperty(value = JSON_PROPERTY_TEMPLATE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTemplateId(@javax.annotation.Nullable CreateFileRequestTemplateId templateId) {
    this.templateId = templateId;
  }

  public CreateFileRequest enableExternalExt(@javax.annotation.Nullable Boolean enableExternalExt) {
    
    this.enableExternalExt = enableExternalExt;
    return this;
  }

  /**
   * Whether the extension of the title is kept as it is: `true` stores the title verbatim, `false` rewrites a  known foreign format to the format the portal edits itself.
   * @return enableExternalExt
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ENABLE_EXTERNAL_EXT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getEnableExternalExt() {
    return enableExternalExt;
  }


  @JsonProperty(value = JSON_PROPERTY_ENABLE_EXTERNAL_EXT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEnableExternalExt(@javax.annotation.Nullable Boolean enableExternalExt) {
    this.enableExternalExt = enableExternalExt;
  }

  public CreateFileRequest formUrl(@javax.annotation.Nullable String formUrl) {
    this.formUrl = JsonNullable.<String>of(formUrl);
    
    return this;
  }

  /**
   * The absolute address of a template file of the template gallery of the installation. It comes from the  gallery's catalog, which names it when a template is picked there.
   * @return formUrl
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getFormUrl() {
        return formUrl.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_FORM_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getFormUrl_JsonNullable() {
    return formUrl;
  }
  
  @JsonProperty(JSON_PROPERTY_FORM_URL)
  public void setFormUrl_JsonNullable(JsonNullable<String> formUrl) {
    this.formUrl = formUrl;
  }

  public void setFormUrl(@javax.annotation.Nullable String formUrl) {
    this.formUrl = JsonNullable.<String>of(formUrl);
  }

  public CreateFileRequest formId(@javax.annotation.Nullable Integer formId) {
    
    this.formId = formId;
    return this;
  }

  /**
   * Not used: the id of a template of the template gallery, which older versions took. A value other than 0  returns 400; send the address of the template file in `formUrl` instead.
   * @return formId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_FORM_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getFormId() {
    return formId;
  }


  @JsonProperty(value = JSON_PROPERTY_FORM_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setFormId(@javax.annotation.Nullable Integer formId) {
    this.formId = formId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateFileRequest createFileRequest = (CreateFileRequest) o;
    return Objects.equals(this.title, createFileRequest.title) &&
        Objects.equals(this.templateId, createFileRequest.templateId) &&
        Objects.equals(this.enableExternalExt, createFileRequest.enableExternalExt) &&
        equalsNullable(this.formUrl, createFileRequest.formUrl) &&
        Objects.equals(this.formId, createFileRequest.formId);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(title, templateId, enableExternalExt, hashCodeNullable(formUrl), formId);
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
    sb.append("class CreateFileRequest {\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    templateId: ").append(toIndentedString(templateId)).append("\n");
    sb.append("    enableExternalExt: ").append(toIndentedString(enableExternalExt)).append("\n");
    sb.append("    formUrl: ").append(toIndentedString(formUrl)).append("\n");
    sb.append("    formId: ").append(toIndentedString(formId)).append("\n");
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

    // add `title` to the URL query string
    if (getTitle() != null) {
      try {
        joiner.add(String.format("%stitle%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTitle()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `templateId` to the URL query string
    if (getTemplateId() != null) {
      joiner.add(getTemplateId().toUrlQueryString(prefix + "templateId" + suffix));
    }

    // add `enableExternalExt` to the URL query string
    if (getEnableExternalExt() != null) {
      try {
        joiner.add(String.format("%senableExternalExt%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getEnableExternalExt()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `formUrl` to the URL query string
    if (getFormUrl() != null) {
      try {
        joiner.add(String.format("%sformUrl%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getFormUrl()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `formId` to the URL query string
    if (getFormId() != null) {
      try {
        joiner.add(String.format("%sformId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getFormId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

