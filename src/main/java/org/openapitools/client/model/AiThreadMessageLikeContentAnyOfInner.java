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
import org.openapitools.client.model.AiThreadMessageLikeContentAnyOfInnerAudio;
import org.openapitools.client.model.AiThreadMessageLikeContentAnyOfInnerInterrupt;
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
 * AiThreadMessageLikeContentAnyOfInner
 */
@JsonPropertyOrder({
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_TYPE,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_TEXT,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_PARENT_ID,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_SOURCE_TYPE,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_ID,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_URL,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_TITLE,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_IMAGE,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_MIME_TYPE,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_DATA,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_FILENAME,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_NAME,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_AUDIO,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_TOOL_CALL_ID,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_TOOL_NAME,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_ARGS,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_ARGS_TEXT,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_RESULT,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_IS_ERROR,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_ARTIFACT,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_INTERRUPT,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_MESSAGES,
  AiThreadMessageLikeContentAnyOfInner.JSON_PROPERTY_METADATA
})
@JsonTypeName("AiThreadMessageLike_content_anyOf_inner")

public class AiThreadMessageLikeContentAnyOfInner {
  public static final String JSON_PROPERTY_TYPE = "type";
  @javax.annotation.Nonnull  private String type;

  public static final String JSON_PROPERTY_TEXT = "text";
  @javax.annotation.Nullable  private String text;

  public static final String JSON_PROPERTY_PARENT_ID = "parentId";
  @javax.annotation.Nullable  private String parentId;

  public static final String JSON_PROPERTY_SOURCE_TYPE = "sourceType";
  @javax.annotation.Nullable  private String sourceType;

  public static final String JSON_PROPERTY_ID = "id";
  @javax.annotation.Nullable  private String id;

  public static final String JSON_PROPERTY_URL = "url";
  @javax.annotation.Nullable  private String url;

  public static final String JSON_PROPERTY_TITLE = "title";
  @javax.annotation.Nullable  private String title;

  public static final String JSON_PROPERTY_IMAGE = "image";
  @javax.annotation.Nullable  private String image;

  public static final String JSON_PROPERTY_MIME_TYPE = "mimeType";
  @javax.annotation.Nullable  private String mimeType;

  public static final String JSON_PROPERTY_DATA = "data";
  @javax.annotation.Nullable  private String data;

  public static final String JSON_PROPERTY_FILENAME = "filename";
  @javax.annotation.Nullable  private String filename;

  public static final String JSON_PROPERTY_NAME = "name";
  @javax.annotation.Nullable  private String name;

  public static final String JSON_PROPERTY_AUDIO = "audio";
  @javax.annotation.Nullable  private AiThreadMessageLikeContentAnyOfInnerAudio audio;

  public static final String JSON_PROPERTY_TOOL_CALL_ID = "toolCallId";
  @javax.annotation.Nullable  private String toolCallId;

  public static final String JSON_PROPERTY_TOOL_NAME = "toolName";
  @javax.annotation.Nullable  private String toolName;

  public static final String JSON_PROPERTY_ARGS = "args";
  @javax.annotation.Nullable  private Object args;

  public static final String JSON_PROPERTY_ARGS_TEXT = "argsText";
  @javax.annotation.Nullable  private String argsText;

  public static final String JSON_PROPERTY_RESULT = "result";
  @javax.annotation.Nullable  private JsonNullable<Object> result = JsonNullable.<Object>of(null);

  public static final String JSON_PROPERTY_IS_ERROR = "isError";
  @javax.annotation.Nullable  private Boolean isError;

  public static final String JSON_PROPERTY_ARTIFACT = "artifact";
  @javax.annotation.Nullable  private JsonNullable<Object> artifact = JsonNullable.<Object>of(null);

  public static final String JSON_PROPERTY_INTERRUPT = "interrupt";
  @javax.annotation.Nullable  private AiThreadMessageLikeContentAnyOfInnerInterrupt interrupt;

  public static final String JSON_PROPERTY_MESSAGES = "messages";
  @javax.annotation.Nullable  private List<Object> messages = new ArrayList<>();

  public static final String JSON_PROPERTY_METADATA = "metadata";
  @javax.annotation.Nullable  private Object metadata;

  public AiThreadMessageLikeContentAnyOfInner() {
  }


  public AiThreadMessageLikeContentAnyOfInner type(@javax.annotation.Nonnull String type) {
    
    this.type = type;
    return this;
  }

  /**
   * Part kind: `text`, `reasoning`, `source`, `image`, `file`, `audio`, `data` or `tool-call`.
   * @return type
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getType() {
    return type;
  }


  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setType(@javax.annotation.Nonnull String type) {
    this.type = type;
  }

  public AiThreadMessageLikeContentAnyOfInner text(@javax.annotation.Nullable String text) {
    
    this.text = text;
    return this;
  }

  /**
   * The text of a `text` or `reasoning` part.
   * @return text
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TEXT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getText() {
    return text;
  }


  @JsonProperty(value = JSON_PROPERTY_TEXT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setText(@javax.annotation.Nullable String text) {
    this.text = text;
  }

  public AiThreadMessageLikeContentAnyOfInner parentId(@javax.annotation.Nullable String parentId) {
    
    this.parentId = parentId;
    return this;
  }

  /**
   * Id of the part this one belongs to, on `text`, `reasoning`, `source` and `tool-call` parts. On a `reasoning` part the chat library keeps the provider's thinking signature here.
   * @return parentId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PARENT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getParentId() {
    return parentId;
  }


  @JsonProperty(value = JSON_PROPERTY_PARENT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setParentId(@javax.annotation.Nullable String parentId) {
    this.parentId = parentId;
  }

  public AiThreadMessageLikeContentAnyOfInner sourceType(@javax.annotation.Nullable String sourceType) {
    
    this.sourceType = sourceType;
    return this;
  }

  /**
   * A `source` part's source kind; always `url`.
   * @return sourceType
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SOURCE_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getSourceType() {
    return sourceType;
  }


  @JsonProperty(value = JSON_PROPERTY_SOURCE_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSourceType(@javax.annotation.Nullable String sourceType) {
    this.sourceType = sourceType;
  }

  public AiThreadMessageLikeContentAnyOfInner id(@javax.annotation.Nullable String id) {
    
    this.id = id;
    return this;
  }

  /**
   * A `source` part's id.
   * @return id
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getId() {
    return id;
  }


  @JsonProperty(value = JSON_PROPERTY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setId(@javax.annotation.Nullable String id) {
    this.id = id;
  }

  public AiThreadMessageLikeContentAnyOfInner url(@javax.annotation.Nullable String url) {
    
    this.url = url;
    return this;
  }

  /**
   * A `source` part's URL.
   * @return url
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getUrl() {
    return url;
  }


  @JsonProperty(value = JSON_PROPERTY_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setUrl(@javax.annotation.Nullable String url) {
    this.url = url;
  }

  public AiThreadMessageLikeContentAnyOfInner title(@javax.annotation.Nullable String title) {
    
    this.title = title;
    return this;
  }

  /**
   * A `source` part's title.
   * @return title
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TITLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getTitle() {
    return title;
  }


  @JsonProperty(value = JSON_PROPERTY_TITLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTitle(@javax.annotation.Nullable String title) {
    this.title = title;
  }

  public AiThreadMessageLikeContentAnyOfInner image(@javax.annotation.Nullable String image) {
    
    this.image = image;
    return this;
  }

  /**
   * An `image` part's picture, as a URL (usually a `data:` URL). For an image the user attached, a JSON string `{ ref, title, kind: image }` naming the stored attachment instead.
   * @return image
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_IMAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getImage() {
    return image;
  }


  @JsonProperty(value = JSON_PROPERTY_IMAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setImage(@javax.annotation.Nullable String image) {
    this.image = image;
  }

  public AiThreadMessageLikeContentAnyOfInner mimeType(@javax.annotation.Nullable String mimeType) {
    
    this.mimeType = mimeType;
    return this;
  }

  /**
   * A `file` part's media type. For a file the user attached, a JSON string `{ ref, title, kind: file, path, type }` naming the stored attachment instead - the chat library carries the reference here.
   * @return mimeType
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_MIME_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getMimeType() {
    return mimeType;
  }


  @JsonProperty(value = JSON_PROPERTY_MIME_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMimeType(@javax.annotation.Nullable String mimeType) {
    this.mimeType = mimeType;
  }

  public AiThreadMessageLikeContentAnyOfInner data(@javax.annotation.Nullable String data) {
    
    this.data = data;
    return this;
  }

  /**
   * A `file` part's content; empty when the part references an attachment. (A `data` part would carry its payload here too, as any JSON value; neither the chat library nor this service writes one.)
   * @return data
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_DATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getData() {
    return data;
  }


  @JsonProperty(value = JSON_PROPERTY_DATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setData(@javax.annotation.Nullable String data) {
    this.data = data;
  }

  public AiThreadMessageLikeContentAnyOfInner filename(@javax.annotation.Nullable String filename) {
    
    this.filename = filename;
    return this;
  }

  /**
   * The file name of a `file` or `image` part.
   * @return filename
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_FILENAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getFilename() {
    return filename;
  }


  @JsonProperty(value = JSON_PROPERTY_FILENAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setFilename(@javax.annotation.Nullable String filename) {
    this.filename = filename;
  }

  public AiThreadMessageLikeContentAnyOfInner name(@javax.annotation.Nullable String name) {
    
    this.name = name;
    return this;
  }

  /**
   * An `image` part's display name, or a `data` part's name.
   * @return name
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getName() {
    return name;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setName(@javax.annotation.Nullable String name) {
    this.name = name;
  }

  public AiThreadMessageLikeContentAnyOfInner audio(@javax.annotation.Nullable AiThreadMessageLikeContentAnyOfInnerAudio audio) {
    
    this.audio = audio;
    return this;
  }

  /**
   * Get audio
   * @return audio
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_AUDIO, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public AiThreadMessageLikeContentAnyOfInnerAudio getAudio() {
    return audio;
  }


  @JsonProperty(value = JSON_PROPERTY_AUDIO, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAudio(@javax.annotation.Nullable AiThreadMessageLikeContentAnyOfInnerAudio audio) {
    this.audio = audio;
  }

  public AiThreadMessageLikeContentAnyOfInner toolCallId(@javax.annotation.Nullable String toolCallId) {
    
    this.toolCallId = toolCallId;
    return this;
  }

  /**
   * A `tool-call` part's call id.
   * @return toolCallId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TOOL_CALL_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getToolCallId() {
    return toolCallId;
  }


  @JsonProperty(value = JSON_PROPERTY_TOOL_CALL_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setToolCallId(@javax.annotation.Nullable String toolCallId) {
    this.toolCallId = toolCallId;
  }

  public AiThreadMessageLikeContentAnyOfInner toolName(@javax.annotation.Nullable String toolName) {
    
    this.toolName = toolName;
    return this;
  }

  /**
   * A `tool-call` part's tool name.
   * @return toolName
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TOOL_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getToolName() {
    return toolName;
  }


  @JsonProperty(value = JSON_PROPERTY_TOOL_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setToolName(@javax.annotation.Nullable String toolName) {
    this.toolName = toolName;
  }

  public AiThreadMessageLikeContentAnyOfInner args(@javax.annotation.Nullable Object args) {
    
    this.args = args;
    return this;
  }

  /**
   * A `tool-call` part's arguments.
   * @return args
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ARGS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Object getArgs() {
    return args;
  }


  @JsonProperty(value = JSON_PROPERTY_ARGS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setArgs(@javax.annotation.Nullable Object args) {
    this.args = args;
  }

  public AiThreadMessageLikeContentAnyOfInner argsText(@javax.annotation.Nullable String argsText) {
    
    this.argsText = argsText;
    return this;
  }

  /**
   * A `tool-call` part's arguments as the model streamed them, JSON text.
   * @return argsText
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ARGS_TEXT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getArgsText() {
    return argsText;
  }


  @JsonProperty(value = JSON_PROPERTY_ARGS_TEXT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setArgsText(@javax.annotation.Nullable String argsText) {
    this.argsText = argsText;
  }

  public AiThreadMessageLikeContentAnyOfInner result(@javax.annotation.Nullable Object result) {
    this.result = JsonNullable.<Object>of(result);
    
    return this;
  }

  /**
   * Get result
   * @return result
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Object getResult() {
        return result.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_RESULT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Object> getResult_JsonNullable() {
    return result;
  }
  
  @JsonProperty(JSON_PROPERTY_RESULT)
  public void setResult_JsonNullable(JsonNullable<Object> result) {
    this.result = result;
  }

  public void setResult(@javax.annotation.Nullable Object result) {
    this.result = JsonNullable.<Object>of(result);
  }

  public AiThreadMessageLikeContentAnyOfInner isError(@javax.annotation.Nullable Boolean isError) {
    
    this.isError = isError;
    return this;
  }

  /**
   * Whether a `tool-call` part's result is an error.
   * @return isError
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_IS_ERROR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getIsError() {
    return isError;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_ERROR, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIsError(@javax.annotation.Nullable Boolean isError) {
    this.isError = isError;
  }

  public AiThreadMessageLikeContentAnyOfInner artifact(@javax.annotation.Nullable Object artifact) {
    this.artifact = JsonNullable.<Object>of(artifact);
    
    return this;
  }

  /**
   * Get artifact
   * @return artifact
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Object getArtifact() {
        return artifact.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_ARTIFACT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Object> getArtifact_JsonNullable() {
    return artifact;
  }
  
  @JsonProperty(JSON_PROPERTY_ARTIFACT)
  public void setArtifact_JsonNullable(JsonNullable<Object> artifact) {
    this.artifact = artifact;
  }

  public void setArtifact(@javax.annotation.Nullable Object artifact) {
    this.artifact = JsonNullable.<Object>of(artifact);
  }

  public AiThreadMessageLikeContentAnyOfInner interrupt(@javax.annotation.Nullable AiThreadMessageLikeContentAnyOfInnerInterrupt interrupt) {
    
    this.interrupt = interrupt;
    return this;
  }

  /**
   * Get interrupt
   * @return interrupt
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_INTERRUPT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public AiThreadMessageLikeContentAnyOfInnerInterrupt getInterrupt() {
    return interrupt;
  }


  @JsonProperty(value = JSON_PROPERTY_INTERRUPT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setInterrupt(@javax.annotation.Nullable AiThreadMessageLikeContentAnyOfInnerInterrupt interrupt) {
    this.interrupt = interrupt;
  }

  public AiThreadMessageLikeContentAnyOfInner messages(@javax.annotation.Nullable List<Object> messages) {
    
    this.messages = messages;
    return this;
  }

  public AiThreadMessageLikeContentAnyOfInner addMessagesItem(Object messagesItem) {
    if (this.messages == null) {
      this.messages = new ArrayList<>();
    }
    this.messages.add(messagesItem);
    return this;
  }

  /**
   * Messages of a sub-agent run inside a `tool-call` part.
   * @return messages
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_MESSAGES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public List<Object> getMessages() {
    return messages;
  }


  @JsonProperty(value = JSON_PROPERTY_MESSAGES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMessages(@javax.annotation.Nullable List<Object> messages) {
    this.messages = messages;
  }

  public AiThreadMessageLikeContentAnyOfInner metadata(@javax.annotation.Nullable Object metadata) {
    
    this.metadata = metadata;
    return this;
  }

  /**
   * Provider-specific data of a `tool-call` part - for a Gemini call, `{ thoughtSignature }`, which has to be sent back with the call.
   * @return metadata
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_METADATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Object getMetadata() {
    return metadata;
  }


  @JsonProperty(value = JSON_PROPERTY_METADATA, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMetadata(@javax.annotation.Nullable Object metadata) {
    this.metadata = metadata;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiThreadMessageLikeContentAnyOfInner aiThreadMessageLikeContentAnyOfInner = (AiThreadMessageLikeContentAnyOfInner) o;
    return Objects.equals(this.type, aiThreadMessageLikeContentAnyOfInner.type) &&
        Objects.equals(this.text, aiThreadMessageLikeContentAnyOfInner.text) &&
        Objects.equals(this.parentId, aiThreadMessageLikeContentAnyOfInner.parentId) &&
        Objects.equals(this.sourceType, aiThreadMessageLikeContentAnyOfInner.sourceType) &&
        Objects.equals(this.id, aiThreadMessageLikeContentAnyOfInner.id) &&
        Objects.equals(this.url, aiThreadMessageLikeContentAnyOfInner.url) &&
        Objects.equals(this.title, aiThreadMessageLikeContentAnyOfInner.title) &&
        Objects.equals(this.image, aiThreadMessageLikeContentAnyOfInner.image) &&
        Objects.equals(this.mimeType, aiThreadMessageLikeContentAnyOfInner.mimeType) &&
        Objects.equals(this.data, aiThreadMessageLikeContentAnyOfInner.data) &&
        Objects.equals(this.filename, aiThreadMessageLikeContentAnyOfInner.filename) &&
        Objects.equals(this.name, aiThreadMessageLikeContentAnyOfInner.name) &&
        Objects.equals(this.audio, aiThreadMessageLikeContentAnyOfInner.audio) &&
        Objects.equals(this.toolCallId, aiThreadMessageLikeContentAnyOfInner.toolCallId) &&
        Objects.equals(this.toolName, aiThreadMessageLikeContentAnyOfInner.toolName) &&
        Objects.equals(this.args, aiThreadMessageLikeContentAnyOfInner.args) &&
        Objects.equals(this.argsText, aiThreadMessageLikeContentAnyOfInner.argsText) &&
        equalsNullable(this.result, aiThreadMessageLikeContentAnyOfInner.result) &&
        Objects.equals(this.isError, aiThreadMessageLikeContentAnyOfInner.isError) &&
        equalsNullable(this.artifact, aiThreadMessageLikeContentAnyOfInner.artifact) &&
        Objects.equals(this.interrupt, aiThreadMessageLikeContentAnyOfInner.interrupt) &&
        Objects.equals(this.messages, aiThreadMessageLikeContentAnyOfInner.messages) &&
        Objects.equals(this.metadata, aiThreadMessageLikeContentAnyOfInner.metadata);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, text, parentId, sourceType, id, url, title, image, mimeType, data, filename, name, audio, toolCallId, toolName, args, argsText, hashCodeNullable(result), isError, hashCodeNullable(artifact), interrupt, messages, metadata);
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
    sb.append("class AiThreadMessageLikeContentAnyOfInner {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    text: ").append(toIndentedString(text)).append("\n");
    sb.append("    parentId: ").append(toIndentedString(parentId)).append("\n");
    sb.append("    sourceType: ").append(toIndentedString(sourceType)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    image: ").append(toIndentedString(image)).append("\n");
    sb.append("    mimeType: ").append(toIndentedString(mimeType)).append("\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    filename: ").append(toIndentedString(filename)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    audio: ").append(toIndentedString(audio)).append("\n");
    sb.append("    toolCallId: ").append(toIndentedString(toolCallId)).append("\n");
    sb.append("    toolName: ").append(toIndentedString(toolName)).append("\n");
    sb.append("    args: ").append(toIndentedString(args)).append("\n");
    sb.append("    argsText: ").append(toIndentedString(argsText)).append("\n");
    sb.append("    result: ").append(toIndentedString(result)).append("\n");
    sb.append("    isError: ").append(toIndentedString(isError)).append("\n");
    sb.append("    artifact: ").append(toIndentedString(artifact)).append("\n");
    sb.append("    interrupt: ").append(toIndentedString(interrupt)).append("\n");
    sb.append("    messages: ").append(toIndentedString(messages)).append("\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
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

    // add `type` to the URL query string
    if (getType() != null) {
      try {
        joiner.add(String.format("%stype%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getType()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `text` to the URL query string
    if (getText() != null) {
      try {
        joiner.add(String.format("%stext%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getText()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `parentId` to the URL query string
    if (getParentId() != null) {
      try {
        joiner.add(String.format("%sparentId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getParentId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `sourceType` to the URL query string
    if (getSourceType() != null) {
      try {
        joiner.add(String.format("%ssourceType%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getSourceType()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `id` to the URL query string
    if (getId() != null) {
      try {
        joiner.add(String.format("%sid%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getId()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `title` to the URL query string
    if (getTitle() != null) {
      try {
        joiner.add(String.format("%stitle%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTitle()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `mimeType` to the URL query string
    if (getMimeType() != null) {
      try {
        joiner.add(String.format("%smimeType%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getMimeType()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `data` to the URL query string
    if (getData() != null) {
      try {
        joiner.add(String.format("%sdata%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getData()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `filename` to the URL query string
    if (getFilename() != null) {
      try {
        joiner.add(String.format("%sfilename%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getFilename()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `name` to the URL query string
    if (getName() != null) {
      try {
        joiner.add(String.format("%sname%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getName()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `audio` to the URL query string
    if (getAudio() != null) {
      joiner.add(getAudio().toUrlQueryString(prefix + "audio" + suffix));
    }

    // add `toolCallId` to the URL query string
    if (getToolCallId() != null) {
      try {
        joiner.add(String.format("%stoolCallId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getToolCallId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `toolName` to the URL query string
    if (getToolName() != null) {
      try {
        joiner.add(String.format("%stoolName%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getToolName()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `args` to the URL query string
    if (getArgs() != null) {
      try {
        joiner.add(String.format("%sargs%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getArgs()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `argsText` to the URL query string
    if (getArgsText() != null) {
      try {
        joiner.add(String.format("%sargsText%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getArgsText()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `result` to the URL query string
    if (getResult() != null) {
      try {
        joiner.add(String.format("%sresult%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getResult()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `isError` to the URL query string
    if (getIsError() != null) {
      try {
        joiner.add(String.format("%sisError%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIsError()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `artifact` to the URL query string
    if (getArtifact() != null) {
      try {
        joiner.add(String.format("%sartifact%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getArtifact()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `interrupt` to the URL query string
    if (getInterrupt() != null) {
      joiner.add(getInterrupt().toUrlQueryString(prefix + "interrupt" + suffix));
    }

    // add `messages` to the URL query string
    if (getMessages() != null) {
      for (int i = 0; i < getMessages().size(); i++) {
        try {
          joiner.add(String.format("%smessages%s%s=%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix),
              URLEncoder.encode(String.valueOf(getMessages().get(i)), "UTF-8").replaceAll("\\+", "%20")));
        } catch (UnsupportedEncodingException e) {
          // Should never happen, UTF-8 is always supported
          throw new RuntimeException(e);
        }
      }
    }

    // add `metadata` to the URL query string
    if (getMetadata() != null) {
      try {
        joiner.add(String.format("%smetadata%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getMetadata()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

