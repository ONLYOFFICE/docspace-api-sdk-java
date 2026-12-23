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
import org.openapitools.client.model.FormFieldDto;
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
 * The fields of a PDF form, and whether the caller can fill it now.
 */
@JsonPropertyOrder({
  FormFieldsDto.JSON_PROPERTY_YOUR_ROLES,
  FormFieldsDto.JSON_PROPERTY_CAN_FILL,
  FormFieldsDto.JSON_PROPERTY_FIELDS
})

public class FormFieldsDto {
  public static final String JSON_PROPERTY_YOUR_ROLES = "yourRoles";
  @javax.annotation.Nullable  private JsonNullable<List<String>> yourRoles = JsonNullable.<List<String>>undefined();

  public static final String JSON_PROPERTY_CAN_FILL = "canFill";
  @javax.annotation.Nonnull  private Boolean canFill;

  public static final String JSON_PROPERTY_FIELDS = "fields";
  @javax.annotation.Nullable  private List<FormFieldDto> fields;

  public FormFieldsDto() {
  }


  public FormFieldsDto yourRoles(@javax.annotation.Nullable List<String> yourRoles) {
    this.yourRoles = JsonNullable.<List<String>>of(yourRoles);
    
    return this;
  }

  public FormFieldsDto addYourRolesItem(String yourRolesItem) {
    if (this.yourRoles == null || !this.yourRoles.isPresent()) {
      this.yourRoles = JsonNullable.<List<String>>of(new ArrayList<>());
    }
    try {
      this.yourRoles.get().add(yourRolesItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * The roles of the form assigned to the caller in a virtual data room, whatever their turn. Empty when the form  has roles and none is the caller's; null when the form is filled without assigned roles, so every field is the  caller's.
   * @return yourRoles
   */
  @javax.annotation.Nullable  @JsonIgnore

  public List<String> getYourRoles() {
        return yourRoles.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_YOUR_ROLES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<String>> getYourRoles_JsonNullable() {
    return yourRoles;
  }
  
  @JsonProperty(JSON_PROPERTY_YOUR_ROLES)
  public void setYourRoles_JsonNullable(JsonNullable<List<String>> yourRoles) {
    this.yourRoles = yourRoles;
  }

  public void setYourRoles(@javax.annotation.Nullable List<String> yourRoles) {
    this.yourRoles = JsonNullable.<List<String>>of(yourRoles);
  }

  public FormFieldsDto canFill(@javax.annotation.Nonnull Boolean canFill) {
    
    this.canFill = canFill;
    return this;
  }

  /**
   * True when `POST api/2.0/docs/fillForm` without `submit` would accept this form from the caller now; false when it  would refuse it, for example when the caller has no right to fill it, another role has the turn, the filling is  stopped or done, the form is locked or open in the editor, or the form is a PDF from another editor whose roles the  fill cannot tell apart.
   * @return canFill
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_CAN_FILL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Boolean getCanFill() {
    return canFill;
  }


  @JsonProperty(value = JSON_PROPERTY_CAN_FILL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCanFill(@javax.annotation.Nonnull Boolean canFill) {
    this.canFill = canFill;
  }

  public FormFieldsDto fields(@javax.annotation.Nullable List<FormFieldDto> fields) {
    
    this.fields = fields;
    return this;
  }

  public FormFieldsDto addFieldsItem(FormFieldDto fieldsItem) {
    if (this.fields == null) {
      this.fields = new ArrayList<>();
    }
    this.fields.add(fieldsItem);
    return this;
  }

  /**
   * The fields in the order the form lays them out; empty for a PDF without form fields.
   * @return fields
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_FIELDS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<FormFieldDto> getFields() {
    return fields;
  }


  @JsonProperty(value = JSON_PROPERTY_FIELDS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setFields(@javax.annotation.Nullable List<FormFieldDto> fields) {
    this.fields = fields;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FormFieldsDto formFieldsDto = (FormFieldsDto) o;
    return equalsNullable(this.yourRoles, formFieldsDto.yourRoles) &&
        Objects.equals(this.canFill, formFieldsDto.canFill) &&
        Objects.equals(this.fields, formFieldsDto.fields);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(hashCodeNullable(yourRoles), canFill, fields);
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
    sb.append("class FormFieldsDto {\n");
    sb.append("    yourRoles: ").append(toIndentedString(yourRoles)).append("\n");
    sb.append("    canFill: ").append(toIndentedString(canFill)).append("\n");
    sb.append("    fields: ").append(toIndentedString(fields)).append("\n");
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

    // add `yourRoles` to the URL query string
    if (getYourRoles() != null) {
      for (int i = 0; i < getYourRoles().size(); i++) {
        try {
          joiner.add(String.format("%syourRoles%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
              URLEncoder.encode(String.valueOf(getYourRoles().get(i)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `canFill` to the URL query string
    if (getCanFill() != null) {
      try {
        joiner.add(String.format("%scanFill%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCanFill()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `fields` to the URL query string
    if (getFields() != null) {
      for (int i = 0; i < getFields().size(); i++) {
        if (getFields().get(i) != null) {
          joiner.add(getFields().get(i).toUrlQueryString(String.format("%sfields%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }

}

