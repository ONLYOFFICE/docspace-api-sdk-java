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
import org.openapitools.client.model.AiToolAnnotations;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * Descriptor for a tool exposed by an MCP server.
 */
@JsonPropertyOrder({
  AiMCPItem.JSON_PROPERTY_NAME,
  AiMCPItem.JSON_PROPERTY_DESCRIPTION,
  AiMCPItem.JSON_PROPERTY_INPUT_SCHEMA,
  AiMCPItem.JSON_PROPERTY_ENABLED,
  AiMCPItem.JSON_PROPERTY_SERVER_TYPE,
  AiMCPItem.JSON_PROPERTY_REQUIRE_APPROVAL,
  AiMCPItem.JSON_PROPERTY_ANNOTATIONS,
  AiMCPItem.JSON_PROPERTY_STRICT,
  AiMCPItem.JSON_PROPERTY_INPUT_EXAMPLES,
  AiMCPItem.JSON_PROPERTY_DEFER_LOADING,
  AiMCPItem.JSON_PROPERTY_ALLOWED_CALLERS
})

public class AiMCPItem {
  public static final String JSON_PROPERTY_NAME = "name";
  @javax.annotation.Nonnull  private String name;

  public static final String JSON_PROPERTY_DESCRIPTION = "description";
  @javax.annotation.Nonnull  private String description;

  public static final String JSON_PROPERTY_INPUT_SCHEMA = "inputSchema";
  @javax.annotation.Nonnull  private Object inputSchema;

  public static final String JSON_PROPERTY_ENABLED = "enabled";
  @javax.annotation.Nullable  private Boolean enabled;

  public static final String JSON_PROPERTY_SERVER_TYPE = "serverType";
  @javax.annotation.Nullable  private String serverType;

  public static final String JSON_PROPERTY_REQUIRE_APPROVAL = "requireApproval";
  @javax.annotation.Nullable  private Boolean requireApproval;

  public static final String JSON_PROPERTY_ANNOTATIONS = "annotations";
  @javax.annotation.Nullable  private AiToolAnnotations annotations;

  public static final String JSON_PROPERTY_STRICT = "strict";
  @javax.annotation.Nullable  private Boolean strict;

  public static final String JSON_PROPERTY_INPUT_EXAMPLES = "inputExamples";
  @javax.annotation.Nullable  private List<Object> inputExamples = new ArrayList<>();

  public static final String JSON_PROPERTY_DEFER_LOADING = "deferLoading";
  @javax.annotation.Nullable  private Boolean deferLoading;

  /**
   * Gets or Sets allowedCallers
   */
  public enum AllowedCallersEnum {
    DIRECT(String.valueOf("direct")),
    
    PROGRAMMATIC(String.valueOf("programmatic"));

    private String value;

    AllowedCallersEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static AllowedCallersEnum fromValue(String value) {
      for (AllowedCallersEnum b : AllowedCallersEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }
  public static final String JSON_PROPERTY_ALLOWED_CALLERS = "allowedCallers";
  @javax.annotation.Nullable  private List<AllowedCallersEnum> allowedCallers = new ArrayList<>();

  public AiMCPItem() {
  }


  public AiMCPItem name(@javax.annotation.Nonnull String name) {
    
    this.name = name;
    return this;
  }

  /**
   * Tool name as registered on the MCP server (e.g. `web_search`, `insert_text`).
   * @return name
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getName() {
    return name;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setName(@javax.annotation.Nonnull String name) {
    this.name = name;
  }

  public AiMCPItem description(@javax.annotation.Nonnull String description) {
    
    this.description = description;
    return this;
  }

  /**
   * Human-readable description shown to the AI model and in the tools list UI.
   * @return description
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_DESCRIPTION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getDescription() {
    return description;
  }


  @JsonProperty(value = JSON_PROPERTY_DESCRIPTION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDescription(@javax.annotation.Nonnull String description) {
    this.description = description;
  }

  public AiMCPItem inputSchema(@javax.annotation.Nonnull Object inputSchema) {
    
    this.inputSchema = inputSchema;
    return this;
  }

  /**
   * JSON Schema describing the tool's input parameters.
   * @return inputSchema
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_INPUT_SCHEMA, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Object getInputSchema() {
    return inputSchema;
  }


  @JsonProperty(value = JSON_PROPERTY_INPUT_SCHEMA, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setInputSchema(@javax.annotation.Nonnull Object inputSchema) {
    this.inputSchema = inputSchema;
  }

  public AiMCPItem enabled(@javax.annotation.Nullable Boolean enabled) {
    
    this.enabled = enabled;
    return this;
  }

  /**
   * Whether this tool is currently enabled. Disabled tools are hidden from the AI model.
   * @return enabled
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ENABLED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getEnabled() {
    return enabled;
  }


  @JsonProperty(value = JSON_PROPERTY_ENABLED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEnabled(@javax.annotation.Nullable Boolean enabled) {
    this.enabled = enabled;
  }

  public AiMCPItem serverType(@javax.annotation.Nullable String serverType) {
    
    this.serverType = serverType;
    return this;
  }

  /**
   * The server or tool group the tool belongs to (an MCP server name or a host tool group ID): the key a disabled tool is stored under, so a tool sent in `actionArgs.tools` is still matched to its group.
   * @return serverType
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SERVER_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getServerType() {
    return serverType;
  }


  @JsonProperty(value = JSON_PROPERTY_SERVER_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setServerType(@javax.annotation.Nullable String serverType) {
    this.serverType = serverType;
  }

  public AiMCPItem requireApproval(@javax.annotation.Nullable Boolean requireApproval) {
    
    this.requireApproval = requireApproval;
    return this;
  }

  /**
   * Whether the tool asks for approval before it runs, under the `auto` tool permission mode: `false` runs it without asking; `true` or absent leaves it to the always-allow list and the tool's MCP annotations (see `annotations`). Under `ask` every call asks and under `allow` none does, whatever this says. Host tools default to `false`; MCP and custom-server tools leave it unset.
   * @return requireApproval
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_REQUIRE_APPROVAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getRequireApproval() {
    return requireApproval;
  }


  @JsonProperty(value = JSON_PROPERTY_REQUIRE_APPROVAL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRequireApproval(@javax.annotation.Nullable Boolean requireApproval) {
    this.requireApproval = requireApproval;
  }

  public AiMCPItem annotations(@javax.annotation.Nullable AiToolAnnotations annotations) {
    
    this.annotations = annotations;
    return this;
  }

  /**
   * The MCP tool annotations as the server declared them in `tools/list`; never sent to the model. Under the `auto` tool permission mode a tool that cannot destroy anything runs without approval - one annotated `readOnlyHint: true`, or one with an explicit `destructiveHint: false`; a destructive tool, and one with no annotations (the protocol's default is destructive), keeps asking.
   * @return annotations
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ANNOTATIONS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public AiToolAnnotations getAnnotations() {
    return annotations;
  }


  @JsonProperty(value = JSON_PROPERTY_ANNOTATIONS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAnnotations(@javax.annotation.Nullable AiToolAnnotations annotations) {
    this.annotations = annotations;
  }

  public AiMCPItem strict(@javax.annotation.Nullable Boolean strict) {
    
    this.strict = strict;
    return this;
  }

  /**
   * Hold the model's arguments to `inputSchema` (`strict` of OpenAI and Anthropic tools). Set by the chat action for a closed schema on a profile whose provider takes it.
   * @return strict
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_STRICT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getStrict() {
    return strict;
  }


  @JsonProperty(value = JSON_PROPERTY_STRICT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStrict(@javax.annotation.Nullable Boolean strict) {
    this.strict = strict;
  }

  public AiMCPItem inputExamples(@javax.annotation.Nullable List<Object> inputExamples) {
    
    this.inputExamples = inputExamples;
    return this;
  }

  public AiMCPItem addInputExamplesItem(Object inputExamplesItem) {
    if (this.inputExamples == null) {
      this.inputExamples = new ArrayList<>();
    }
    this.inputExamples.add(inputExamplesItem);
    return this;
  }

  /**
   * Sample arguments of a correct call, each one valid against `inputSchema`. Sent as `input_examples` to a provider that takes them (Anthropic refuses the request when an example does not fit the schema); ignored elsewhere.
   * @return inputExamples
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_INPUT_EXAMPLES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public List<Object> getInputExamples() {
    return inputExamples;
  }


  @JsonProperty(value = JSON_PROPERTY_INPUT_EXAMPLES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setInputExamples(@javax.annotation.Nullable List<Object> inputExamples) {
    this.inputExamples = inputExamples;
  }

  public AiMCPItem deferLoading(@javax.annotation.Nullable Boolean deferLoading) {
    
    this.deferLoading = deferLoading;
    return this;
  }

  /**
   * Hold the tool back from the model until the provider's own tool search finds it. A source may set it either way to overrule the engine's own choice (every tool of an MCP server); the engine clears it on a profile whose provider cannot load a tool on demand.
   * @return deferLoading
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_DEFER_LOADING, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getDeferLoading() {
    return deferLoading;
  }


  @JsonProperty(value = JSON_PROPERTY_DEFER_LOADING, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDeferLoading(@javax.annotation.Nullable Boolean deferLoading) {
    this.deferLoading = deferLoading;
  }

  public AiMCPItem allowedCallers(@javax.annotation.Nullable List<AllowedCallersEnum> allowedCallers) {
    
    this.allowedCallers = allowedCallers;
    return this;
  }

  public AiMCPItem addAllowedCallersItem(AllowedCallersEnum allowedCallersItem) {
    if (this.allowedCallers == null) {
      this.allowedCallers = new ArrayList<>();
    }
    this.allowedCallers.add(allowedCallersItem);
    return this;
  }

  /**
   * Who may call the tool: the model itself (`direct`), code it wrote and the provider runs (`programmatic`), or both. Set by the engine when the host switched programmatic tool calling on, for the tools that run without an approval dialog; cleared on a profile whose provider runs no programs. Absent means direct calls only.
   * @return allowedCallers
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ALLOWED_CALLERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public List<AllowedCallersEnum> getAllowedCallers() {
    return allowedCallers;
  }


  @JsonProperty(value = JSON_PROPERTY_ALLOWED_CALLERS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAllowedCallers(@javax.annotation.Nullable List<AllowedCallersEnum> allowedCallers) {
    this.allowedCallers = allowedCallers;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiMCPItem aiMCPItem = (AiMCPItem) o;
    return Objects.equals(this.name, aiMCPItem.name) &&
        Objects.equals(this.description, aiMCPItem.description) &&
        Objects.equals(this.inputSchema, aiMCPItem.inputSchema) &&
        Objects.equals(this.enabled, aiMCPItem.enabled) &&
        Objects.equals(this.serverType, aiMCPItem.serverType) &&
        Objects.equals(this.requireApproval, aiMCPItem.requireApproval) &&
        Objects.equals(this.annotations, aiMCPItem.annotations) &&
        Objects.equals(this.strict, aiMCPItem.strict) &&
        Objects.equals(this.inputExamples, aiMCPItem.inputExamples) &&
        Objects.equals(this.deferLoading, aiMCPItem.deferLoading) &&
        Objects.equals(this.allowedCallers, aiMCPItem.allowedCallers);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, description, inputSchema, enabled, serverType, requireApproval, annotations, strict, inputExamples, deferLoading, allowedCallers);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiMCPItem {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    inputSchema: ").append(toIndentedString(inputSchema)).append("\n");
    sb.append("    enabled: ").append(toIndentedString(enabled)).append("\n");
    sb.append("    serverType: ").append(toIndentedString(serverType)).append("\n");
    sb.append("    requireApproval: ").append(toIndentedString(requireApproval)).append("\n");
    sb.append("    annotations: ").append(toIndentedString(annotations)).append("\n");
    sb.append("    strict: ").append(toIndentedString(strict)).append("\n");
    sb.append("    inputExamples: ").append(toIndentedString(inputExamples)).append("\n");
    sb.append("    deferLoading: ").append(toIndentedString(deferLoading)).append("\n");
    sb.append("    allowedCallers: ").append(toIndentedString(allowedCallers)).append("\n");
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

    // add `description` to the URL query string
    if (getDescription() != null) {
      try {
        joiner.add(String.format("%sdescription%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getDescription()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `inputSchema` to the URL query string
    if (getInputSchema() != null) {
      try {
        joiner.add(String.format("%sinputSchema%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getInputSchema()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `serverType` to the URL query string
    if (getServerType() != null) {
      try {
        joiner.add(String.format("%sserverType%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getServerType()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `requireApproval` to the URL query string
    if (getRequireApproval() != null) {
      try {
        joiner.add(String.format("%srequireApproval%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getRequireApproval()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `annotations` to the URL query string
    if (getAnnotations() != null) {
      joiner.add(getAnnotations().toUrlQueryString(prefix + "annotations" + suffix));
    }

    // add `strict` to the URL query string
    if (getStrict() != null) {
      try {
        joiner.add(String.format("%sstrict%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getStrict()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `inputExamples` to the URL query string
    if (getInputExamples() != null) {
      for (int i = 0; i < getInputExamples().size(); i++) {
        try {
          joiner.add(String.format("%sinputExamples%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
              URLEncoder.encode(String.valueOf(getInputExamples().get(i)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `deferLoading` to the URL query string
    if (getDeferLoading() != null) {
      try {
        joiner.add(String.format("%sdeferLoading%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getDeferLoading()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `allowedCallers` to the URL query string
    if (getAllowedCallers() != null) {
      for (int i = 0; i < getAllowedCallers().size(); i++) {
        try {
          joiner.add(String.format("%sallowedCallers%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
              URLEncoder.encode(String.valueOf(getAllowedCallers().get(i)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    return joiner.toString();
  }

}

