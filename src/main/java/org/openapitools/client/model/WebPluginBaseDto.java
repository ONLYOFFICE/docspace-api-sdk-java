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
import java.util.HashMap;
import java.util.Map;
import org.openapitools.client.model.EmployeeDto;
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
 * The fields every web plugin answer shares: the manifest, where to load the plugin from, and its state.
 */
@JsonPropertyOrder({
  WebPluginBaseDto.JSON_PROPERTY_NAME,
  WebPluginBaseDto.JSON_PROPERTY_VERSION,
  WebPluginBaseDto.JSON_PROPERTY_MIN_DOC_SPACE_VERSION,
  WebPluginBaseDto.JSON_PROPERTY_DESCRIPTION,
  WebPluginBaseDto.JSON_PROPERTY_LICENSE,
  WebPluginBaseDto.JSON_PROPERTY_AUTHOR,
  WebPluginBaseDto.JSON_PROPERTY_HOME_PAGE,
  WebPluginBaseDto.JSON_PROPERTY_PLUGIN_NAME,
  WebPluginBaseDto.JSON_PROPERTY_SCOPES,
  WebPluginBaseDto.JSON_PROPERTY_IMAGE,
  WebPluginBaseDto.JSON_PROPERTY_CREATE_BY,
  WebPluginBaseDto.JSON_PROPERTY_CREATE_ON,
  WebPluginBaseDto.JSON_PROPERTY_ENABLED,
  WebPluginBaseDto.JSON_PROPERTY_SYSTEM,
  WebPluginBaseDto.JSON_PROPERTY_PERSONAL,
  WebPluginBaseDto.JSON_PROPERTY_URL,
  WebPluginBaseDto.JSON_PROPERTY_CSS_URL,
  WebPluginBaseDto.JSON_PROPERTY_CSP_DOMAINS,
  WebPluginBaseDto.JSON_PROPERTY_NAME_LOCALE,
  WebPluginBaseDto.JSON_PROPERTY_DESCRIPTION_LOCALE,
  WebPluginBaseDto.JSON_PROPERTY_RUNTIME
})

public class WebPluginBaseDto {
  public static final String JSON_PROPERTY_NAME = "name";
  @javax.annotation.Nullable  private String name;

  public static final String JSON_PROPERTY_VERSION = "version";
  @javax.annotation.Nullable  private String version;

  public static final String JSON_PROPERTY_MIN_DOC_SPACE_VERSION = "minDocSpaceVersion";
  @javax.annotation.Nullable  private JsonNullable<String> minDocSpaceVersion = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  @javax.annotation.Nullable  private String description;

  public static final String JSON_PROPERTY_LICENSE = "license";
  @javax.annotation.Nullable  private String license;

  public static final String JSON_PROPERTY_AUTHOR = "author";
  @javax.annotation.Nullable  private String author;

  public static final String JSON_PROPERTY_HOME_PAGE = "homePage";
  @javax.annotation.Nullable  private String homePage;

  public static final String JSON_PROPERTY_PLUGIN_NAME = "pluginName";
  @javax.annotation.Nullable  private String pluginName;

  public static final String JSON_PROPERTY_SCOPES = "scopes";
  @javax.annotation.Nullable  private String scopes;

  public static final String JSON_PROPERTY_IMAGE = "image";
  @javax.annotation.Nullable  private String image;

  public static final String JSON_PROPERTY_CREATE_BY = "createBy";
  @javax.annotation.Nonnull  private EmployeeDto createBy;

  public static final String JSON_PROPERTY_CREATE_ON = "createOn";
  @javax.annotation.Nonnull  private OffsetDateTime createOn;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  @javax.annotation.Nonnull  private Boolean enabled;

  public static final String JSON_PROPERTY_SYSTEM = "system";
  @javax.annotation.Nonnull  private Boolean system;

  public static final String JSON_PROPERTY_PERSONAL = "personal";
  @javax.annotation.Nonnull  private Boolean personal;

  public static final String JSON_PROPERTY_URL = "url";
  @javax.annotation.Nullable  private String url;

  public static final String JSON_PROPERTY_CSS_URL = "cssUrl";
  @javax.annotation.Nullable  private String cssUrl;

  public static final String JSON_PROPERTY_CSP_DOMAINS = "cspDomains";
  @javax.annotation.Nullable  private String cspDomains;

  public static final String JSON_PROPERTY_NAME_LOCALE = "nameLocale";
  @javax.annotation.Nullable  private Map<String, String> nameLocale = new HashMap<>();

  public static final String JSON_PROPERTY_DESCRIPTION_LOCALE = "descriptionLocale";
  @javax.annotation.Nullable  private Map<String, String> descriptionLocale = new HashMap<>();

  public static final String JSON_PROPERTY_RUNTIME = "runtime";
  @javax.annotation.Nullable  private JsonNullable<String> runtime = JsonNullable.<String>undefined();

  public WebPluginBaseDto() {
  }


  public WebPluginBaseDto name(@javax.annotation.Nullable String name) {
    
    this.name = name;
    return this;
  }

  /**
   * The plugin's manifest name, which is what the other operations of this group address it by; the operations  on a member's plugin take the member's `createBy.id` with it. A name is unique among the installation-wide  and portal plugins and among the personal plugins of one member: an installation-wide plugin wins the name  over a portal one, and a portal plugin over a member's personal one.
   * @return name
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getName() {
    return name;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setName(@javax.annotation.Nullable String name) {
    this.name = name;
  }

  public WebPluginBaseDto version(@javax.annotation.Nullable String version) {
    
    this.version = version;
    return this;
  }

  /**
   * The plugin's own version from its manifest. It is part of the `hash` of `url`, and  `PUT api/2.0/settings/webplugins/{name}/refresh` compares it to find a plugin replaced in storage.
   * @return version
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getVersion() {
    return version;
  }


  @JsonProperty(value = JSON_PROPERTY_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setVersion(@javax.annotation.Nullable String version) {
    this.version = version;
  }

  public WebPluginBaseDto minDocSpaceVersion(@javax.annotation.Nullable String minDocSpaceVersion) {
    this.minDocSpaceVersion = JsonNullable.<String>of(minDocSpaceVersion);
    
    return this;
  }

  /**
   * The oldest portal version the plugin declares it works with. It is a claim from the manifest and is not  enforced, so a plugin can be loaded on an older portal and simply misbehave; compare it with the `version`  of `GET api/2.0/settings`.
   * @return minDocSpaceVersion
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getMinDocSpaceVersion() {
        return minDocSpaceVersion.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_MIN_DOC_SPACE_VERSION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getMinDocSpaceVersion_JsonNullable() {
    return minDocSpaceVersion;
  }
  
  @JsonProperty(JSON_PROPERTY_MIN_DOC_SPACE_VERSION)
  public void setMinDocSpaceVersion_JsonNullable(JsonNullable<String> minDocSpaceVersion) {
    this.minDocSpaceVersion = minDocSpaceVersion;
  }

  public void setMinDocSpaceVersion(@javax.annotation.Nullable String minDocSpaceVersion) {
    this.minDocSpaceVersion = JsonNullable.<String>of(minDocSpaceVersion);
  }

  public WebPluginBaseDto description(@javax.annotation.Nullable String description) {
    
    this.description = description;
    return this;
  }

  /**
   * The plugin's description from its manifest, in the language the manifest was written in. The translations  of it are in `descriptionLocale`.
   * @return description
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_DESCRIPTION, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getDescription() {
    return description;
  }


  @JsonProperty(value = JSON_PROPERTY_DESCRIPTION, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDescription(@javax.annotation.Nullable String description) {
    this.description = description;
  }

  public WebPluginBaseDto license(@javax.annotation.Nullable String license) {
    
    this.license = license;
    return this;
  }

  /**
   * The licence the plugin is published under, as its manifest states it. Nothing checks it.
   * @return license
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LICENSE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getLicense() {
    return license;
  }


  @JsonProperty(value = JSON_PROPERTY_LICENSE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setLicense(@javax.annotation.Nullable String license) {
    this.license = license;
  }

  public WebPluginBaseDto author(@javax.annotation.Nullable String author) {
    
    this.author = author;
    return this;
  }

  /**
   * Who wrote the plugin, as its manifest states it - not the portal member who uploaded it, who is  `createBy`.
   * @return author
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_AUTHOR, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getAuthor() {
    return author;
  }


  @JsonProperty(value = JSON_PROPERTY_AUTHOR, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setAuthor(@javax.annotation.Nullable String author) {
    this.author = author;
  }

  public WebPluginBaseDto homePage(@javax.annotation.Nullable String homePage) {
    
    this.homePage = homePage;
    return this;
  }

  /**
   * The plugin's own page, for a person to read more about it. It is an http or https address, left out when the  manifest names none or an address of another kind.
   * @return homePage
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_HOME_PAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getHomePage() {
    return homePage;
  }


  @JsonProperty(value = JSON_PROPERTY_HOME_PAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setHomePage(@javax.annotation.Nullable String homePage) {
    this.homePage = homePage;
  }

  public WebPluginBaseDto pluginName(@javax.annotation.Nullable String pluginName) {
    
    this.pluginName = pluginName;
    return this;
  }

  /**
   * The global the plugin registers itself under in the browser once its script has run, which is how a  client reaches it. It is distinct from `name`, the identifier the portal uses.
   * @return pluginName
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PLUGIN_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getPluginName() {
    return pluginName;
  }


  @JsonProperty(value = JSON_PROPERTY_PLUGIN_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPluginName(@javax.annotation.Nullable String pluginName) {
    this.pluginName = pluginName;
  }

  public WebPluginBaseDto scopes(@javax.annotation.Nullable String scopes) {
    
    this.scopes = scopes;
    return this;
  }

  /**
   * Which parts of the interface the plugin hooks into, as one comma-separated string rather than a list.
   * @return scopes
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SCOPES, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getScopes() {
    return scopes;
  }


  @JsonProperty(value = JSON_PROPERTY_SCOPES, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setScopes(@javax.annotation.Nullable String scopes) {
    this.scopes = scopes;
  }

  public WebPluginBaseDto image(@javax.annotation.Nullable String image) {
    
    this.image = image;
    return this;
  }

  /**
   * The plugin's icon, as a path inside the `assets` folder of the package. Resolve it against `assets/` in the  directory `url` points into. It is left out when the manifest names none or anything but a plain path inside  the package.
   * @return image
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_IMAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getImage() {
    return image;
  }


  @JsonProperty(value = JSON_PROPERTY_IMAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setImage(@javax.annotation.Nullable String image) {
    this.image = image;
  }

  public WebPluginBaseDto createBy(@javax.annotation.Nonnull EmployeeDto createBy) {
    
    this.createBy = createBy;
    return this;
  }

  /**
   * The portal member who uploaded the plugin, and for a personal plugin the member who owns it. For a plugin that  ships with the installation it is an empty profile, since no member put it there.
   * @return createBy
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_CREATE_BY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public EmployeeDto getCreateBy() {
    return createBy;
  }


  @JsonProperty(value = JSON_PROPERTY_CREATE_BY, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCreateBy(@javax.annotation.Nonnull EmployeeDto createBy) {
    this.createBy = createBy;
  }

  public WebPluginBaseDto createOn(@javax.annotation.Nonnull OffsetDateTime createOn) {
    
    this.createOn = createOn;
    return this;
  }

  /**
   * When the plugin was uploaded. It stays at its zero value for a plugin that ships with the installation.
   * @return createOn
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_CREATE_ON, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public OffsetDateTime getCreateOn() {
    return createOn;
  }


  @JsonProperty(value = JSON_PROPERTY_CREATE_ON, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCreateOn(@javax.annotation.Nonnull OffsetDateTime createOn) {
    this.createOn = createOn;
  }

  public WebPluginBaseDto enabled(@javax.annotation.Nonnull Boolean enabled) {
    
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether the plugin is switched on. It is the state this portal stored, so an installation-wide plugin can be on  for one portal and off for another; for a personal plugin it is the state stored for its owner, by the owner or  by an administrator.
   * @return enabled
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_ENABLED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Boolean getEnabled() {
    return enabled;
  }


  @JsonProperty(value = JSON_PROPERTY_ENABLED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setEnabled(@javax.annotation.Nonnull Boolean enabled) {
    this.enabled = enabled;
  }

  public WebPluginBaseDto system(@javax.annotation.Nonnull Boolean system) {
    
    this.system = system;
    return this;
  }

  /**
   * Whether the plugin is installation-wide and serves every portal of the installation, whether it ships with  the installation or a self-hosted installation uploaded it with `system`.
   * @return system
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_SYSTEM, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Boolean getSystem() {
    return system;
  }


  @JsonProperty(value = JSON_PROPERTY_SYSTEM, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSystem(@javax.annotation.Nonnull Boolean system) {
    this.system = system;
  }

  public WebPluginBaseDto personal(@javax.annotation.Nonnull Boolean personal) {
    
    this.personal = personal;
    return this;
  }

  /**
   * Whether the plugin is a member's personal plugin rather than a portal or installation-wide one. Its owner  addresses it with `personal=true`.
   * @return personal
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_PERSONAL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Boolean getPersonal() {
    return personal;
  }


  @JsonProperty(value = JSON_PROPERTY_PERSONAL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPersonal(@javax.annotation.Nonnull Boolean personal) {
    this.personal = personal;
  }

  public WebPluginBaseDto url(@javax.annotation.Nullable String url) {
    
    this.url = url;
    return this;
  }

  /**
   * The address of the plugin's script, which a client loads to run it. It ends in a `hash` query built from the  upload time and `version`, so it changes with every upload and every new version, and a browser never runs a  copy cached from an earlier one; a plugin whose manifest carries no upload time takes it from `version` alone,  and one with neither has no `hash`.  The files of a personal plugin are served to its owner only.
   * @return url
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getUrl() {
    return url;
  }


  @JsonProperty(value = JSON_PROPERTY_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setUrl(@javax.annotation.Nullable String url) {
    this.url = url;
  }

  public WebPluginBaseDto cssUrl(@javax.annotation.Nullable String cssUrl) {
    
    this.cssUrl = cssUrl;
    return this;
  }

  /**
   * The absolute address of the plugin's stylesheet, empty for a plugin that ships none.
   * @return cssUrl
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CSS_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getCssUrl() {
    return cssUrl;
  }


  @JsonProperty(value = JSON_PROPERTY_CSS_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCssUrl(@javax.annotation.Nullable String cssUrl) {
    this.cssUrl = cssUrl;
  }

  public WebPluginBaseDto cspDomains(@javax.annotation.Nullable String cspDomains) {
    
    this.cspDomains = cspDomains;
    return this;
  }

  /**
   * The domains the plugin's manifest declares for the Content Security Policy, comma-separated as the manifest  lists them, and an empty string for a plugin that declares none.
   * @return cspDomains
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CSP_DOMAINS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getCspDomains() {
    return cspDomains;
  }


  @JsonProperty(value = JSON_PROPERTY_CSP_DOMAINS, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCspDomains(@javax.annotation.Nullable String cspDomains) {
    this.cspDomains = cspDomains;
  }

  public WebPluginBaseDto nameLocale(@javax.annotation.Nullable Map<String, String> nameLocale) {
    
    this.nameLocale = nameLocale;
    return this;
  }

  public WebPluginBaseDto putNameLocaleItem(String key, String nameLocaleItem) {
    if (this.nameLocale == null) {
      this.nameLocale = new HashMap<>();
    }
    this.nameLocale.put(key, nameLocaleItem);
    return this;
  }

  /**
   * The plugin's name translated, keyed by culture name. A culture that is missing falls back to `name`, and  the whole map is empty for a plugin that ships no translations.
   * @return nameLocale
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_NAME_LOCALE, required = false)
  @JsonInclude(content = JsonInclude.Include.ALWAYS, value = JsonInclude.Include.USE_DEFAULTS)

  public Map<String, String> getNameLocale() {
    return nameLocale;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME_LOCALE, required = false)
  @JsonInclude(content = JsonInclude.Include.ALWAYS, value = JsonInclude.Include.USE_DEFAULTS)
  public void setNameLocale(@javax.annotation.Nullable Map<String, String> nameLocale) {
    this.nameLocale = nameLocale;
  }

  public WebPluginBaseDto descriptionLocale(@javax.annotation.Nullable Map<String, String> descriptionLocale) {
    
    this.descriptionLocale = descriptionLocale;
    return this;
  }

  public WebPluginBaseDto putDescriptionLocaleItem(String key, String descriptionLocaleItem) {
    if (this.descriptionLocale == null) {
      this.descriptionLocale = new HashMap<>();
    }
    this.descriptionLocale.put(key, descriptionLocaleItem);
    return this;
  }

  /**
   * The plugin's description translated, keyed the same way as `nameLocale` and falling back to  `description`.
   * @return descriptionLocale
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_DESCRIPTION_LOCALE, required = false)
  @JsonInclude(content = JsonInclude.Include.ALWAYS, value = JsonInclude.Include.USE_DEFAULTS)

  public Map<String, String> getDescriptionLocale() {
    return descriptionLocale;
  }


  @JsonProperty(value = JSON_PROPERTY_DESCRIPTION_LOCALE, required = false)
  @JsonInclude(content = JsonInclude.Include.ALWAYS, value = JsonInclude.Include.USE_DEFAULTS)
  public void setDescriptionLocale(@javax.annotation.Nullable Map<String, String> descriptionLocale) {
    this.descriptionLocale = descriptionLocale;
  }

  public WebPluginBaseDto runtime(@javax.annotation.Nullable String runtime) {
    this.runtime = JsonNullable.<String>of(runtime);
    
    return this;
  }

  /**
   * How the script at `url` is to be loaded - as an ES module or as a classic script. It is empty for a  plugin whose manifest does not say, which a client treats as a classic script.
   * @return runtime
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getRuntime() {
        return runtime.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_RUNTIME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getRuntime_JsonNullable() {
    return runtime;
  }
  
  @JsonProperty(JSON_PROPERTY_RUNTIME)
  public void setRuntime_JsonNullable(JsonNullable<String> runtime) {
    this.runtime = runtime;
  }

  public void setRuntime(@javax.annotation.Nullable String runtime) {
    this.runtime = JsonNullable.<String>of(runtime);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    WebPluginBaseDto webPluginBaseDto = (WebPluginBaseDto) o;
    return Objects.equals(this.name, webPluginBaseDto.name) &&
        Objects.equals(this.version, webPluginBaseDto.version) &&
        equalsNullable(this.minDocSpaceVersion, webPluginBaseDto.minDocSpaceVersion) &&
        Objects.equals(this.description, webPluginBaseDto.description) &&
        Objects.equals(this.license, webPluginBaseDto.license) &&
        Objects.equals(this.author, webPluginBaseDto.author) &&
        Objects.equals(this.homePage, webPluginBaseDto.homePage) &&
        Objects.equals(this.pluginName, webPluginBaseDto.pluginName) &&
        Objects.equals(this.scopes, webPluginBaseDto.scopes) &&
        Objects.equals(this.image, webPluginBaseDto.image) &&
        Objects.equals(this.createBy, webPluginBaseDto.createBy) &&
        Objects.equals(this.createOn, webPluginBaseDto.createOn) &&
        Objects.equals(this.enabled, webPluginBaseDto.enabled) &&
        Objects.equals(this.system, webPluginBaseDto.system) &&
        Objects.equals(this.personal, webPluginBaseDto.personal) &&
        Objects.equals(this.url, webPluginBaseDto.url) &&
        Objects.equals(this.cssUrl, webPluginBaseDto.cssUrl) &&
        Objects.equals(this.cspDomains, webPluginBaseDto.cspDomains) &&
        Objects.equals(this.nameLocale, webPluginBaseDto.nameLocale) &&
        Objects.equals(this.descriptionLocale, webPluginBaseDto.descriptionLocale) &&
        equalsNullable(this.runtime, webPluginBaseDto.runtime);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, version, hashCodeNullable(minDocSpaceVersion), description, license, author, homePage, pluginName, scopes, image, createBy, createOn, enabled, system, personal, url, cssUrl, cspDomains, nameLocale, descriptionLocale, hashCodeNullable(runtime));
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
    sb.append("class WebPluginBaseDto {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    minDocSpaceVersion: ").append(toIndentedString(minDocSpaceVersion)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    license: ").append(toIndentedString(license)).append("\n");
    sb.append("    author: ").append(toIndentedString(author)).append("\n");
    sb.append("    homePage: ").append(toIndentedString(homePage)).append("\n");
    sb.append("    pluginName: ").append(toIndentedString(pluginName)).append("\n");
    sb.append("    scopes: ").append(toIndentedString(scopes)).append("\n");
    sb.append("    image: ").append(toIndentedString(image)).append("\n");
    sb.append("    createBy: ").append(toIndentedString(createBy)).append("\n");
    sb.append("    createOn: ").append(toIndentedString(createOn)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    system: ").append(toIndentedString(system)).append("\n");
    sb.append("    personal: ").append(toIndentedString(personal)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
    sb.append("    cssUrl: ").append(toIndentedString(cssUrl)).append("\n");
    sb.append("    cspDomains: ").append(toIndentedString(cspDomains)).append("\n");
    sb.append("    nameLocale: ").append(toIndentedString(nameLocale)).append("\n");
    sb.append("    descriptionLocale: ").append(toIndentedString(descriptionLocale)).append("\n");
    sb.append("    runtime: ").append(toIndentedString(runtime)).append("\n");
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

    // add `name` to the URL query string
    if (getName() != null) {
      try {
        joiner.add(String.format("%sname%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getName()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `version` to the URL query string
    if (getVersion() != null) {
      try {
        joiner.add(String.format("%sversion%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getVersion()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `minDocSpaceVersion` to the URL query string
    if (getMinDocSpaceVersion() != null) {
      try {
        joiner.add(String.format("%sminDocSpaceVersion%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getMinDocSpaceVersion()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `description` to the URL query string
    if (getDescription() != null) {
      try {
        joiner.add(String.format("%sdescription%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getDescription()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `license` to the URL query string
    if (getLicense() != null) {
      try {
        joiner.add(String.format("%slicense%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLicense()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `author` to the URL query string
    if (getAuthor() != null) {
      try {
        joiner.add(String.format("%sauthor%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAuthor()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `homePage` to the URL query string
    if (getHomePage() != null) {
      try {
        joiner.add(String.format("%shomePage%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getHomePage()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `pluginName` to the URL query string
    if (getPluginName() != null) {
      try {
        joiner.add(String.format("%spluginName%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPluginName()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `scopes` to the URL query string
    if (getScopes() != null) {
      try {
        joiner.add(String.format("%sscopes%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getScopes()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `image` to the URL query string
    if (getImage() != null) {
      try {
        joiner.add(String.format("%simage%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getImage()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `createBy` to the URL query string
    if (getCreateBy() != null) {
      joiner.add(getCreateBy().toUrlQueryString(prefix + "createBy" + suffix));
    }

    // add `createOn` to the URL query string
    if (getCreateOn() != null) {
      try {
        joiner.add(String.format("%screateOn%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCreateOn()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `enabled` to the URL query string
    if (getEnabled() != null) {
      try {
        joiner.add(String.format("%senabled%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getEnabled()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `system` to the URL query string
    if (getSystem() != null) {
      try {
        joiner.add(String.format("%ssystem%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getSystem()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `personal` to the URL query string
    if (getPersonal() != null) {
      try {
        joiner.add(String.format("%spersonal%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPersonal()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `url` to the URL query string
    if (getUrl() != null) {
      try {
        joiner.add(String.format("%surl%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getUrl()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `cssUrl` to the URL query string
    if (getCssUrl() != null) {
      try {
        joiner.add(String.format("%scssUrl%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCssUrl()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `cspDomains` to the URL query string
    if (getCspDomains() != null) {
      try {
        joiner.add(String.format("%scspDomains%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCspDomains()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `nameLocale` to the URL query string
    if (getNameLocale() != null) {
      for (String _key : getNameLocale().keySet()) {
        try {
          joiner.add(String.format("%snameLocale%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, _key, containerSuffix),
              getNameLocale().get(_key), URLEncoder.encode(String.valueOf(getNameLocale().get(_key)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `descriptionLocale` to the URL query string
    if (getDescriptionLocale() != null) {
      for (String _key : getDescriptionLocale().keySet()) {
        try {
          joiner.add(String.format("%sdescriptionLocale%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, _key, containerSuffix),
              getDescriptionLocale().get(_key), URLEncoder.encode(String.valueOf(getDescriptionLocale().get(_key)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `runtime` to the URL query string
    if (getRuntime() != null) {
      try {
        joiner.add(String.format("%sruntime%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRuntime()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

