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
import org.openapitools.client.model.FormFieldType;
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
 * One field of a PDF form, described the way `POST api/2.0/docs/fillForm` takes its value.
 */
@JsonPropertyOrder({
  FormFieldDto.JSON_PROPERTY_KEY,
  FormFieldDto.JSON_PROPERTY_TYPE,
  FormFieldDto.JSON_PROPERTY_FILLABLE,
  FormFieldDto.JSON_PROPERTY_ROLE,
  FormFieldDto.JSON_PROPERTY_MINE,
  FormFieldDto.JSON_PROPERTY_REQUIRED,
  FormFieldDto.JSON_PROPERTY_TIP,
  FormFieldDto.JSON_PROPERTY_PLACEHOLDER,
  FormFieldDto.JSON_PROPERTY_OPTIONS,
  FormFieldDto.JSON_PROPERTY_FORMAT,
  FormFieldDto.JSON_PROPERTY_MAX_LENGTH,
  FormFieldDto.JSON_PROPERTY_PARTS,
  FormFieldDto.JSON_PROPERTY_VALUE
})

public class FormFieldDto {
  public static final String JSON_PROPERTY_KEY = "key";
  @javax.annotation.Nullable  private String key;

  public static final String JSON_PROPERTY_TYPE = "type";
  @javax.annotation.Nonnull  private FormFieldType type;

  public static final String JSON_PROPERTY_FILLABLE = "fillable";
  @javax.annotation.Nullable  private Boolean fillable;

  public static final String JSON_PROPERTY_ROLE = "role";
  @javax.annotation.Nullable  private JsonNullable<String> role = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_MINE = "mine";
  @javax.annotation.Nullable  private Boolean mine;

  public static final String JSON_PROPERTY_REQUIRED = "required";
  @javax.annotation.Nonnull  private Boolean required;

  public static final String JSON_PROPERTY_TIP = "tip";
  @javax.annotation.Nullable  private JsonNullable<String> tip = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_PLACEHOLDER = "placeholder";
  @javax.annotation.Nullable  private JsonNullable<String> placeholder = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_OPTIONS = "options";
  @javax.annotation.Nullable  private JsonNullable<List<String>> options = JsonNullable.<List<String>>undefined();

  public static final String JSON_PROPERTY_FORMAT = "format";
  @javax.annotation.Nullable  private JsonNullable<String> format = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_MAX_LENGTH = "maxLength";
  @javax.annotation.Nullable  private JsonNullable<Integer> maxLength = JsonNullable.<Integer>undefined();

  public static final String JSON_PROPERTY_PARTS = "parts";
  @javax.annotation.Nullable  private JsonNullable<Integer> parts = JsonNullable.<Integer>undefined();

  public static final String JSON_PROPERTY_VALUE = "value";
  @javax.annotation.Nullable  private JsonNullable<String> value = JsonNullable.<String>undefined();

  public FormFieldDto() {
  }


  public FormFieldDto key(@javax.annotation.Nullable String key) {
    
    this.key = key;
    return this;
  }

  /**
   * The key the form author gave the field: the key of its value in the `fields` of a fill.
   * @return key
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getKey() {
    return key;
  }


  @JsonProperty(value = JSON_PROPERTY_KEY, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setKey(@javax.annotation.Nullable String key) {
    this.key = key;
  }

  public FormFieldDto type(@javax.annotation.Nonnull FormFieldType type) {
    
    this.type = type;
    return this;
  }

  /**
   * What kind of field it is, which decides what value it takes.
   * @return type
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public FormFieldType getType() {
    return type;
  }


  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setType(@javax.annotation.Nonnull FormFieldType type) {
    this.type = type;
  }

  public FormFieldDto fillable(@javax.annotation.Nullable Boolean fillable) {
    
    this.fillable = fillable;
    return this;
  }

  /**
   * True when a fill can set the field; false for a picture, a signature, a button, a kind the portal does not know,  a field that a PDF from another editor marks read-only, and a field with a blank key.
   * @return fillable
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_FILLABLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getFillable() {
    return fillable;
  }


  @JsonProperty(value = JSON_PROPERTY_FILLABLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setFillable(@javax.annotation.Nullable Boolean fillable) {
    this.fillable = fillable;
  }

  public FormFieldDto role(@javax.annotation.Nullable String role) {
    this.role = JsonNullable.<String>of(role);
    
    return this;
  }

  /**
   * The role the field belongs to; null for a field of no role and for every field of a PDF without the ONLYOFFICE  form layer.
   * @return role
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getRole() {
        return role.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_ROLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getRole_JsonNullable() {
    return role;
  }
  
  @JsonProperty(JSON_PROPERTY_ROLE)
  public void setRole_JsonNullable(JsonNullable<String> role) {
    this.role = role;
  }

  public void setRole(@javax.annotation.Nullable String role) {
    this.role = JsonNullable.<String>of(role);
  }

  public FormFieldDto mine(@javax.annotation.Nullable Boolean mine) {
    
    this.mine = mine;
    return this;
  }

  /**
   * True when the field is the caller's to fill: the form is filled without assigned roles, or the field belongs to  the caller's role whose turn it is. With no turn of the caller's roles, a field of any of them.
   * @return mine
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_MINE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getMine() {
    return mine;
  }


  @JsonProperty(value = JSON_PROPERTY_MINE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMine(@javax.annotation.Nullable Boolean mine) {
    this.mine = mine;
  }

  public FormFieldDto required(@javax.annotation.Nonnull Boolean required) {
    
    this.required = required;
    return this;
  }

  /**
   * True when a submission needs a value in the field.
   * @return required
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_REQUIRED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Boolean getRequired() {
    return required;
  }


  @JsonProperty(value = JSON_PROPERTY_REQUIRED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRequired(@javax.annotation.Nonnull Boolean required) {
    this.required = required;
  }

  public FormFieldDto tip(@javax.annotation.Nullable String tip) {
    this.tip = JsonNullable.<String>of(tip);
    
    return this;
  }

  /**
   * The hint the form author wrote for the field, which tells what to enter; null when there is none.
   * @return tip
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getTip() {
        return tip.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_TIP, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getTip_JsonNullable() {
    return tip;
  }
  
  @JsonProperty(JSON_PROPERTY_TIP)
  public void setTip_JsonNullable(JsonNullable<String> tip) {
    this.tip = tip;
  }

  public void setTip(@javax.annotation.Nullable String tip) {
    this.tip = JsonNullable.<String>of(tip);
  }

  public FormFieldDto placeholder(@javax.annotation.Nullable String placeholder) {
    this.placeholder = JsonNullable.<String>of(placeholder);
    
    return this;
  }

  /**
   * The text an empty field shows; null when there is none.
   * @return placeholder
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getPlaceholder() {
        return placeholder.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PLACEHOLDER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getPlaceholder_JsonNullable() {
    return placeholder;
  }
  
  @JsonProperty(JSON_PROPERTY_PLACEHOLDER)
  public void setPlaceholder_JsonNullable(JsonNullable<String> placeholder) {
    this.placeholder = placeholder;
  }

  public void setPlaceholder(@javax.annotation.Nullable String placeholder) {
    this.placeholder = JsonNullable.<String>of(placeholder);
  }

  public FormFieldDto options(@javax.annotation.Nullable List<String> options) {
    this.options = JsonNullable.<List<String>>of(options);
    
    return this;
  }

  public FormFieldDto addOptionsItem(String optionsItem) {
    if (this.options == null || !this.options.isPresent()) {
      this.options = JsonNullable.<List<String>>of(new ArrayList<>());
    }
    try {
      this.options.get().add(optionsItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * The names a list or a group of radio buttons offers, one of which is the value; null for other kinds. A PDF  without the ONLYOFFICE form layer lists every item it stores, which may include the hint an empty list shows.
   * @return options
   */
  @javax.annotation.Nullable  @JsonIgnore

  public List<String> getOptions() {
        return options.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_OPTIONS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<String>> getOptions_JsonNullable() {
    return options;
  }
  
  @JsonProperty(JSON_PROPERTY_OPTIONS)
  public void setOptions_JsonNullable(JsonNullable<List<String>> options) {
    this.options = options;
  }

  public void setOptions(@javax.annotation.Nullable List<String> options) {
    this.options = JsonNullable.<List<String>>of(options);
  }

  public FormFieldDto format(@javax.annotation.Nullable String format) {
    this.format = JsonNullable.<String>of(format);
    
    return this;
  }

  /**
   * The display format of a date field, such as `dd.MM.yyyy`; null for other kinds.
   * @return format
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getFormat() {
        return format.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_FORMAT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getFormat_JsonNullable() {
    return format;
  }
  
  @JsonProperty(JSON_PROPERTY_FORMAT)
  public void setFormat_JsonNullable(JsonNullable<String> format) {
    this.format = format;
  }

  public void setFormat(@javax.annotation.Nullable String format) {
    this.format = JsonNullable.<String>of(format);
  }

  public FormFieldDto maxLength(@javax.annotation.Nullable Integer maxLength) {
    this.maxLength = JsonNullable.<Integer>of(maxLength);
    
    return this;
  }

  /**
   * The most characters a text field takes; null when it has no limit.
   * @return maxLength
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Integer getMaxLength() {
        return maxLength.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_MAX_LENGTH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Integer> getMaxLength_JsonNullable() {
    return maxLength;
  }
  
  @JsonProperty(JSON_PROPERTY_MAX_LENGTH)
  public void setMaxLength_JsonNullable(JsonNullable<Integer> maxLength) {
    this.maxLength = maxLength;
  }

  public void setMaxLength(@javax.annotation.Nullable Integer maxLength) {
    this.maxLength = JsonNullable.<Integer>of(maxLength);
  }

  public FormFieldDto parts(@javax.annotation.Nullable Integer parts) {
    this.parts = JsonNullable.<Integer>of(parts);
    
    return this;
  }

  /**
   * The number of parts of a field made of several parts, whose value is the parts joined by dots; null for other  kinds.
   * @return parts
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Integer getParts() {
        return parts.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PARTS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Integer> getParts_JsonNullable() {
    return parts;
  }
  
  @JsonProperty(JSON_PROPERTY_PARTS)
  public void setParts_JsonNullable(JsonNullable<Integer> parts) {
    this.parts = parts;
  }

  public void setParts(@javax.annotation.Nullable Integer parts) {
    this.parts = JsonNullable.<Integer>of(parts);
  }

  public FormFieldDto value(@javax.annotation.Nullable String value) {
    this.value = JsonNullable.<String>of(value);
    
    return this;
  }

  /**
   * The value the field holds now: text as shown, a date in its display format, `true` or `false` for a check box,  the chosen name for a list or radio buttons. Null when the field is empty, for a picture or a signature, and for  every field when the caller may not copy the file or its room puts a watermark on it.
   * @return value
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getValue() {
        return value.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_VALUE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getValue_JsonNullable() {
    return value;
  }
  
  @JsonProperty(JSON_PROPERTY_VALUE)
  public void setValue_JsonNullable(JsonNullable<String> value) {
    this.value = value;
  }

  public void setValue(@javax.annotation.Nullable String value) {
    this.value = JsonNullable.<String>of(value);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FormFieldDto formFieldDto = (FormFieldDto) o;
    return Objects.equals(this.key, formFieldDto.key) &&
        Objects.equals(this.type, formFieldDto.type) &&
        Objects.equals(this.fillable, formFieldDto.fillable) &&
        equalsNullable(this.role, formFieldDto.role) &&
        Objects.equals(this.mine, formFieldDto.mine) &&
        Objects.equals(this.required, formFieldDto.required) &&
        equalsNullable(this.tip, formFieldDto.tip) &&
        equalsNullable(this.placeholder, formFieldDto.placeholder) &&
        equalsNullable(this.options, formFieldDto.options) &&
        equalsNullable(this.format, formFieldDto.format) &&
        equalsNullable(this.maxLength, formFieldDto.maxLength) &&
        equalsNullable(this.parts, formFieldDto.parts) &&
        equalsNullable(this.value, formFieldDto.value);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(key, type, fillable, hashCodeNullable(role), mine, required, hashCodeNullable(tip), hashCodeNullable(placeholder), hashCodeNullable(options), hashCodeNullable(format), hashCodeNullable(maxLength), hashCodeNullable(parts), hashCodeNullable(value));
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
    sb.append("class FormFieldDto {\n");
    sb.append("    key: ").append(toIndentedString(key)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    fillable: ").append(toIndentedString(fillable)).append("\n");
    sb.append("    role: ").append(toIndentedString(role)).append("\n");
    sb.append("    mine: ").append(toIndentedString(mine)).append("\n");
    sb.append("    required: ").append(toIndentedString(required)).append("\n");
    sb.append("    tip: ").append(toIndentedString(tip)).append("\n");
    sb.append("    placeholder: ").append(toIndentedString(placeholder)).append("\n");
    sb.append("    options: ").append(toIndentedString(options)).append("\n");
    sb.append("    format: ").append(toIndentedString(format)).append("\n");
    sb.append("    maxLength: ").append(toIndentedString(maxLength)).append("\n");
    sb.append("    parts: ").append(toIndentedString(parts)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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

    // add `key` to the URL query string
    if (getKey() != null) {
      try {
        joiner.add(String.format("%skey%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getKey()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `type` to the URL query string
    if (getType() != null) {
      try {
        joiner.add(String.format("%stype%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getType()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `fillable` to the URL query string
    if (getFillable() != null) {
      try {
        joiner.add(String.format("%sfillable%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getFillable()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `role` to the URL query string
    if (getRole() != null) {
      try {
        joiner.add(String.format("%srole%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRole()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `mine` to the URL query string
    if (getMine() != null) {
      try {
        joiner.add(String.format("%smine%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getMine()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `required` to the URL query string
    if (getRequired() != null) {
      try {
        joiner.add(String.format("%srequired%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRequired()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `tip` to the URL query string
    if (getTip() != null) {
      try {
        joiner.add(String.format("%stip%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTip()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `placeholder` to the URL query string
    if (getPlaceholder() != null) {
      try {
        joiner.add(String.format("%splaceholder%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPlaceholder()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `options` to the URL query string
    if (getOptions() != null) {
      for (int i = 0; i < getOptions().size(); i++) {
        try {
          joiner.add(String.format("%soptions%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
              URLEncoder.encode(String.valueOf(getOptions().get(i)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `format` to the URL query string
    if (getFormat() != null) {
      try {
        joiner.add(String.format("%sformat%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getFormat()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `maxLength` to the URL query string
    if (getMaxLength() != null) {
      try {
        joiner.add(String.format("%smaxLength%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getMaxLength()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `parts` to the URL query string
    if (getParts() != null) {
      try {
        joiner.add(String.format("%sparts%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getParts()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `value` to the URL query string
    if (getValue() != null) {
      try {
        joiner.add(String.format("%svalue%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getValue()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

