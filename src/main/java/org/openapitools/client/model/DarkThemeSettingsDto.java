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
import org.openapitools.client.model.DarkThemeSettingsType;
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
 * The interface theme the calling account has chosen.
 */
@JsonPropertyOrder({
  DarkThemeSettingsDto.JSON_PROPERTY_THEME,
  DarkThemeSettingsDto.JSON_PROPERTY_PLUGIN_THEME,
  DarkThemeSettingsDto.JSON_PROPERTY_LAST_MODIFIED
})

public class DarkThemeSettingsDto {
  public static final String JSON_PROPERTY_THEME = "theme";
  @javax.annotation.Nullable  private DarkThemeSettingsType theme;

  public static final String JSON_PROPERTY_PLUGIN_THEME = "pluginTheme";
  @javax.annotation.Nullable  private JsonNullable<String> pluginTheme = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_LAST_MODIFIED = "lastModified";
  @javax.annotation.Nullable  private OffsetDateTime lastModified;

  public DarkThemeSettingsDto() {
  }


  public DarkThemeSettingsDto theme(@javax.annotation.Nullable DarkThemeSettingsType theme) {
    
    this.theme = theme;
    return this;
  }

  /**
   * The theme type.
   * @return theme
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_THEME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public DarkThemeSettingsType getTheme() {
    return theme;
  }


  @JsonProperty(value = JSON_PROPERTY_THEME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTheme(@javax.annotation.Nullable DarkThemeSettingsType theme) {
    this.theme = theme;
  }

  public DarkThemeSettingsDto pluginTheme(@javax.annotation.Nullable String pluginTheme) {
    this.pluginTheme = JsonNullable.<String>of(pluginTheme);
    
    return this;
  }

  /**
   * The plugin theme drawn over `theme`, as the web client writes it: the plugin name and the key of one of its  themes joined by a colon. Null when the account uses `theme` alone.
   * @return pluginTheme
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getPluginTheme() {
        return pluginTheme.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PLUGIN_THEME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getPluginTheme_JsonNullable() {
    return pluginTheme;
  }
  
  @JsonProperty(JSON_PROPERTY_PLUGIN_THEME)
  public void setPluginTheme_JsonNullable(JsonNullable<String> pluginTheme) {
    this.pluginTheme = pluginTheme;
  }

  public void setPluginTheme(@javax.annotation.Nullable String pluginTheme) {
    this.pluginTheme = JsonNullable.<String>of(pluginTheme);
  }

  public DarkThemeSettingsDto lastModified(@javax.annotation.Nullable OffsetDateTime lastModified) {
    
    this.lastModified = lastModified;
    return this;
  }

  /**
   * The last modified date.
   * @return lastModified
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LAST_MODIFIED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public OffsetDateTime getLastModified() {
    return lastModified;
  }


  @JsonProperty(value = JSON_PROPERTY_LAST_MODIFIED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLastModified(@javax.annotation.Nullable OffsetDateTime lastModified) {
    this.lastModified = lastModified;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DarkThemeSettingsDto darkThemeSettingsDto = (DarkThemeSettingsDto) o;
    return Objects.equals(this.theme, darkThemeSettingsDto.theme) &&
        equalsNullable(this.pluginTheme, darkThemeSettingsDto.pluginTheme) &&
        Objects.equals(this.lastModified, darkThemeSettingsDto.lastModified);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(theme, hashCodeNullable(pluginTheme), lastModified);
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
    sb.append("class DarkThemeSettingsDto {\n");
    sb.append("    theme: ").append(toIndentedString(theme)).append("\n");
    sb.append("    pluginTheme: ").append(toIndentedString(pluginTheme)).append("\n");
    sb.append("    lastModified: ").append(toIndentedString(lastModified)).append("\n");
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

    // add `theme` to the URL query string
    if (getTheme() != null) {
      try {
        joiner.add(String.format("%stheme%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTheme()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `pluginTheme` to the URL query string
    if (getPluginTheme() != null) {
      try {
        joiner.add(String.format("%spluginTheme%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPluginTheme()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `lastModified` to the URL query string
    if (getLastModified() != null) {
      try {
        joiner.add(String.format("%slastModified%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLastModified()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

