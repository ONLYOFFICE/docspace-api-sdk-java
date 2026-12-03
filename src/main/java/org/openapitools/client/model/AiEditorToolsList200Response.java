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
import org.openapitools.client.model.AiEditorToolsList200ResponseToolsInner;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * AiEditorToolsList200Response
 */
@JsonPropertyOrder({
  AiEditorToolsList200Response.JSON_PROPERTY_TOOLS,
  AiEditorToolsList200Response.JSON_PROPERTY_PROMPT
})
@JsonTypeName("aiEditorToolsList_200_response")

public class AiEditorToolsList200Response {
  public static final String JSON_PROPERTY_TOOLS = "tools";
  @javax.annotation.Nonnull  private List<AiEditorToolsList200ResponseToolsInner> tools = new ArrayList<>();

  public static final String JSON_PROPERTY_PROMPT = "prompt";
  @javax.annotation.Nonnull  private String prompt;

  public AiEditorToolsList200Response() {
  }


  public AiEditorToolsList200Response tools(@javax.annotation.Nonnull List<AiEditorToolsList200ResponseToolsInner> tools) {
    
    this.tools = tools;
    return this;
  }

  public AiEditorToolsList200Response addToolsItem(AiEditorToolsList200ResponseToolsInner toolsItem) {
    if (this.tools == null) {
      this.tools = new ArrayList<>();
    }
    this.tools.add(toolsItem);
    return this;
  }

  /**
   * The tools the editor may offer, flattened across every server.
   * @return tools
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_TOOLS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiEditorToolsList200ResponseToolsInner> getTools() {
    return tools;
  }


  @JsonProperty(value = JSON_PROPERTY_TOOLS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTools(@javax.annotation.Nonnull List<AiEditorToolsList200ResponseToolsInner> tools) {
    this.tools = tools;
  }

  public AiEditorToolsList200Response prompt(@javax.annotation.Nonnull String prompt) {
    
    this.prompt = prompt;
    return this;
  }

  /**
   * The system-prompt fragment the DocSpace tools ship for this catalog - the one the DocSpace chat appends to its own system prompt, such as the knowledge search's instructions. Empty when the tools have none or it could not be read.
   * @return prompt
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_PROMPT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getPrompt() {
    return prompt;
  }


  @JsonProperty(value = JSON_PROPERTY_PROMPT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPrompt(@javax.annotation.Nonnull String prompt) {
    this.prompt = prompt;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiEditorToolsList200Response aiEditorToolsList200Response = (AiEditorToolsList200Response) o;
    return Objects.equals(this.tools, aiEditorToolsList200Response.tools) &&
        Objects.equals(this.prompt, aiEditorToolsList200Response.prompt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(tools, prompt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiEditorToolsList200Response {\n");
    sb.append("    tools: ").append(toIndentedString(tools)).append("\n");
    sb.append("    prompt: ").append(toIndentedString(prompt)).append("\n");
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

    // add `tools` to the URL query string
    if (getTools() != null) {
      for (int i = 0; i < getTools().size(); i++) {
        if (getTools().get(i) != null) {
          joiner.add(getTools().get(i).toUrlQueryString(String.format("%stools%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `prompt` to the URL query string
    if (getPrompt() != null) {
      try {
        joiner.add(String.format("%sprompt%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPrompt()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

