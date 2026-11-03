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
import org.openapitools.client.model.AiActionArgs;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * AiRegenerateStreamRequest
 */
@JsonPropertyOrder({
  AiRegenerateStreamRequest.JSON_PROPERTY_THREAD_ID,
  AiRegenerateStreamRequest.JSON_PROPERTY_MESSAGE_ID,
  AiRegenerateStreamRequest.JSON_PROPERTY_KEEP_COUNT,
  AiRegenerateStreamRequest.JSON_PROPERTY_EXPECTED_LENGTH,
  AiRegenerateStreamRequest.JSON_PROPERTY_ACTION_ARGS,
  AiRegenerateStreamRequest.JSON_PROPERTY_ENTITY_ID,
  AiRegenerateStreamRequest.JSON_PROPERTY_CONTEXT_ENTITY_ID,
  AiRegenerateStreamRequest.JSON_PROPERTY_PROFILE_ID
})

public class AiRegenerateStreamRequest {
  public static final String JSON_PROPERTY_THREAD_ID = "threadId";
  @javax.annotation.Nonnull  private String threadId;

  public static final String JSON_PROPERTY_MESSAGE_ID = "messageId";
  @javax.annotation.Nullable  private String messageId;

  public static final String JSON_PROPERTY_KEEP_COUNT = "keepCount";
  @javax.annotation.Nullable  private Integer keepCount;

  public static final String JSON_PROPERTY_EXPECTED_LENGTH = "expectedLength";
  @javax.annotation.Nullable  private Integer expectedLength;

  public static final String JSON_PROPERTY_ACTION_ARGS = "actionArgs";
  @javax.annotation.Nullable  private AiActionArgs actionArgs;

  public static final String JSON_PROPERTY_ENTITY_ID = "entityId";
  @javax.annotation.Nullable  private String entityId;

  public static final String JSON_PROPERTY_CONTEXT_ENTITY_ID = "contextEntityId";
  @javax.annotation.Nullable  private String contextEntityId;

  public static final String JSON_PROPERTY_PROFILE_ID = "profileId";
  @javax.annotation.Nullable  private String profileId;

  public AiRegenerateStreamRequest() {
  }


  public AiRegenerateStreamRequest threadId(@javax.annotation.Nonnull String threadId) {
    
    this.threadId = threadId;
    return this;
  }

  /**
   * Target thread (must already exist).
   * @return threadId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_THREAD_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getThreadId() {
    return threadId;
  }


  @JsonProperty(value = JSON_PROPERTY_THREAD_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setThreadId(@javax.annotation.Nonnull String threadId) {
    this.threadId = threadId;
  }

  public AiRegenerateStreamRequest messageId(@javax.annotation.Nullable String messageId) {
    
    this.messageId = messageId;
    return this;
  }

  /**
   * The user message to re-roll from: everything stored after it is deleted. When omitted, or no longer in the thread, the last user message is used.
   * @return messageId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_MESSAGE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getMessageId() {
    return messageId;
  }


  @JsonProperty(value = JSON_PROPERTY_MESSAGE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMessageId(@javax.annotation.Nullable String messageId) {
    this.messageId = messageId;
  }

  public AiRegenerateStreamRequest keepCount(@javax.annotation.Nullable Integer keepCount) {
    
    this.keepCount = keepCount;
    return this;
  }

  /**
   * How many messages from the start of the thread to keep, used when `messageId` does not resolve. The message at `keepCount - 1` has to be a user message; otherwise the value is ignored.
   * @return keepCount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_KEEP_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getKeepCount() {
    return keepCount;
  }


  @JsonProperty(value = JSON_PROPERTY_KEEP_COUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setKeepCount(@javax.annotation.Nullable Integer keepCount) {
    this.keepCount = keepCount;
  }

  public AiRegenerateStreamRequest expectedLength(@javax.annotation.Nullable Integer expectedLength) {
    
    this.expectedLength = expectedLength;
    return this;
  }

  /**
   * The thread length the caller saw when it computed `keepCount`. When it differs from the stored length, `keepCount` is discarded and the last user message is used instead.
   * @return expectedLength
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_EXPECTED_LENGTH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getExpectedLength() {
    return expectedLength;
  }


  @JsonProperty(value = JSON_PROPERTY_EXPECTED_LENGTH, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setExpectedLength(@javax.annotation.Nullable Integer expectedLength) {
    this.expectedLength = expectedLength;
  }

  public AiRegenerateStreamRequest actionArgs(@javax.annotation.Nullable AiActionArgs actionArgs) {
    
    this.actionArgs = actionArgs;
    return this;
  }

  /**
   * Per-request options of the round: extra tools, reasoning, a prompt override and the connected context.
   * @return actionArgs
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ACTION_ARGS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public AiActionArgs getActionArgs() {
    return actionArgs;
  }


  @JsonProperty(value = JSON_PROPERTY_ACTION_ARGS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setActionArgs(@javax.annotation.Nullable AiActionArgs actionArgs) {
    this.actionArgs = actionArgs;
  }

  public AiRegenerateStreamRequest entityId(@javax.annotation.Nullable String entityId) {
    
    this.entityId = entityId;
    return this;
  }

  /**
   * Optional entity (room) scope for profile resolution.
   * @return entityId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ENTITY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getEntityId() {
    return entityId;
  }


  @JsonProperty(value = JSON_PROPERTY_ENTITY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEntityId(@javax.annotation.Nullable String entityId) {
    this.entityId = entityId;
  }

  public AiRegenerateStreamRequest contextEntityId(@javax.annotation.Nullable String contextEntityId) {
    
    this.contextEntityId = contextEntityId;
    return this;
  }

  /**
   * The folder or room the user is in. Tools run against it and the model is told it is the user's location; falls back to `entityId` when omitted.
   * @return contextEntityId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CONTEXT_ENTITY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getContextEntityId() {
    return contextEntityId;
  }


  @JsonProperty(value = JSON_PROPERTY_CONTEXT_ENTITY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setContextEntityId(@javax.annotation.Nullable String contextEntityId) {
    this.contextEntityId = contextEntityId;
  }

  public AiRegenerateStreamRequest profileId(@javax.annotation.Nullable String profileId) {
    
    this.profileId = profileId;
    return this;
  }

  /**
   * Session-level profile override for this request only.
   * @return profileId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_PROFILE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getProfileId() {
    return profileId;
  }


  @JsonProperty(value = JSON_PROPERTY_PROFILE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setProfileId(@javax.annotation.Nullable String profileId) {
    this.profileId = profileId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiRegenerateStreamRequest aiRegenerateStreamRequest = (AiRegenerateStreamRequest) o;
    return Objects.equals(this.threadId, aiRegenerateStreamRequest.threadId) &&
        Objects.equals(this.messageId, aiRegenerateStreamRequest.messageId) &&
        Objects.equals(this.keepCount, aiRegenerateStreamRequest.keepCount) &&
        Objects.equals(this.expectedLength, aiRegenerateStreamRequest.expectedLength) &&
        Objects.equals(this.actionArgs, aiRegenerateStreamRequest.actionArgs) &&
        Objects.equals(this.entityId, aiRegenerateStreamRequest.entityId) &&
        Objects.equals(this.contextEntityId, aiRegenerateStreamRequest.contextEntityId) &&
        Objects.equals(this.profileId, aiRegenerateStreamRequest.profileId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(threadId, messageId, keepCount, expectedLength, actionArgs, entityId, contextEntityId, profileId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiRegenerateStreamRequest {\n");
    sb.append("    threadId: ").append(toIndentedString(threadId)).append("\n");
    sb.append("    messageId: ").append(toIndentedString(messageId)).append("\n");
    sb.append("    keepCount: ").append(toIndentedString(keepCount)).append("\n");
    sb.append("    expectedLength: ").append(toIndentedString(expectedLength)).append("\n");
    sb.append("    actionArgs: ").append(toIndentedString(actionArgs)).append("\n");
    sb.append("    entityId: ").append(toIndentedString(entityId)).append("\n");
    sb.append("    contextEntityId: ").append(toIndentedString(contextEntityId)).append("\n");
    sb.append("    profileId: ").append(toIndentedString(profileId)).append("\n");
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

    // add `threadId` to the URL query string
    if (getThreadId() != null) {
      try {
        joiner.add(String.format("%sthreadId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getThreadId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `messageId` to the URL query string
    if (getMessageId() != null) {
      try {
        joiner.add(String.format("%smessageId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getMessageId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `keepCount` to the URL query string
    if (getKeepCount() != null) {
      try {
        joiner.add(String.format("%skeepCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getKeepCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `expectedLength` to the URL query string
    if (getExpectedLength() != null) {
      try {
        joiner.add(String.format("%sexpectedLength%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getExpectedLength()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `actionArgs` to the URL query string
    if (getActionArgs() != null) {
      joiner.add(getActionArgs().toUrlQueryString(prefix + "actionArgs" + suffix));
    }

    // add `entityId` to the URL query string
    if (getEntityId() != null) {
      try {
        joiner.add(String.format("%sentityId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getEntityId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `contextEntityId` to the URL query string
    if (getContextEntityId() != null) {
      try {
        joiner.add(String.format("%scontextEntityId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getContextEntityId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `profileId` to the URL query string
    if (getProfileId() != null) {
      try {
        joiner.add(String.format("%sprofileId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getProfileId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

