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
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.openapitools.client.model.AiActionArgs;
import org.openapitools.client.model.AiThreadMessageLike;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * AiApproveToolCallRequest
 */
@JsonPropertyOrder({
  AiApproveToolCallRequest.JSON_PROPERTY_RESULT,
  AiApproveToolCallRequest.JSON_PROPERTY_ALLOW_ALWAYS,
  AiApproveToolCallRequest.JSON_PROPERTY_THREAD_ID,
  AiApproveToolCallRequest.JSON_PROPERTY_MESSAGE_ID,
  AiApproveToolCallRequest.JSON_PROPERTY_IDX,
  AiApproveToolCallRequest.JSON_PROPERTY_MESSAGE,
  AiApproveToolCallRequest.JSON_PROPERTY_ACTION_ARGS,
  AiApproveToolCallRequest.JSON_PROPERTY_ENTITY_ID,
  AiApproveToolCallRequest.JSON_PROPERTY_CONTEXT_ENTITY_ID,
  AiApproveToolCallRequest.JSON_PROPERTY_PROFILE_ID,
  AiApproveToolCallRequest.JSON_PROPERTY_QUEUED_MESSAGES,
  AiApproveToolCallRequest.JSON_PROPERTY_QUEUE_ID
})

public class AiApproveToolCallRequest {
  public static final String JSON_PROPERTY_RESULT = "result";
  @javax.annotation.Nullable  private Object result = null;

  public static final String JSON_PROPERTY_ALLOW_ALWAYS = "allowAlways";
  @javax.annotation.Nullable  private Boolean allowAlways;

  public static final String JSON_PROPERTY_THREAD_ID = "threadId";
  @javax.annotation.Nonnull  private String threadId;

  public static final String JSON_PROPERTY_MESSAGE_ID = "messageId";
  @javax.annotation.Nonnull  private String messageId;

  public static final String JSON_PROPERTY_IDX = "idx";
  @javax.annotation.Nonnull  private BigDecimal idx;

  public static final String JSON_PROPERTY_MESSAGE = "message";
  @javax.annotation.Nullable  private AiThreadMessageLike message;

  public static final String JSON_PROPERTY_ACTION_ARGS = "actionArgs";
  @javax.annotation.Nullable  private AiActionArgs actionArgs;

  public static final String JSON_PROPERTY_ENTITY_ID = "entityId";
  @javax.annotation.Nullable  private String entityId;

  public static final String JSON_PROPERTY_CONTEXT_ENTITY_ID = "contextEntityId";
  @javax.annotation.Nullable  private String contextEntityId;

  public static final String JSON_PROPERTY_PROFILE_ID = "profileId";
  @javax.annotation.Nullable  private String profileId;

  public static final String JSON_PROPERTY_QUEUED_MESSAGES = "queuedMessages";
  @javax.annotation.Nullable  private List<AiThreadMessageLike> queuedMessages = new ArrayList<>();

  public static final String JSON_PROPERTY_QUEUE_ID = "queueId";
  @javax.annotation.Nullable  private String queueId;

  public AiApproveToolCallRequest() {
  }


  public AiApproveToolCallRequest result(@javax.annotation.Nullable Object result) {
    
    this.result = result;
    return this;
  }

  /**
   * Get result
   * @return result
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_RESULT, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Object getResult() {
    return result;
  }


  @JsonProperty(value = JSON_PROPERTY_RESULT, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setResult(@javax.annotation.Nullable Object result) {
    this.result = result;
  }

  public AiApproveToolCallRequest allowAlways(@javax.annotation.Nullable Boolean allowAlways) {
    
    this.allowAlways = allowAlways;
    return this;
  }

  /**
   * Persist auto-approve for this tool's name.
   * @return allowAlways
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ALLOW_ALWAYS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getAllowAlways() {
    return allowAlways;
  }


  @JsonProperty(value = JSON_PROPERTY_ALLOW_ALWAYS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAllowAlways(@javax.annotation.Nullable Boolean allowAlways) {
    this.allowAlways = allowAlways;
  }

  public AiApproveToolCallRequest threadId(@javax.annotation.Nonnull String threadId) {
    
    this.threadId = threadId;
    return this;
  }

  /**
   * Thread the assistant message belongs to.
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

  public AiApproveToolCallRequest messageId(@javax.annotation.Nonnull String messageId) {
    
    this.messageId = messageId;
    return this;
  }

  /**
   * Storage id of the assistant message holding the tool call.
   * @return messageId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_MESSAGE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getMessageId() {
    return messageId;
  }


  @JsonProperty(value = JSON_PROPERTY_MESSAGE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setMessageId(@javax.annotation.Nonnull String messageId) {
    this.messageId = messageId;
  }

  public AiApproveToolCallRequest idx(@javax.annotation.Nonnull BigDecimal idx) {
    
    this.idx = idx;
    return this;
  }

  /**
   * Index of the tool-call content part inside `message.content`.
   * @return idx
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_IDX, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public BigDecimal getIdx() {
    return idx;
  }


  @JsonProperty(value = JSON_PROPERTY_IDX, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setIdx(@javax.annotation.Nonnull BigDecimal idx) {
    this.idx = idx;
  }

  public AiApproveToolCallRequest message(@javax.annotation.Nullable AiThreadMessageLike message) {
    
    this.message = message;
    return this;
  }

  /**
   * A copy of the assistant message as it was when the tool call surfaced. Optional and ignored: the round resumes from the stored message. Leave it out - a long conversation's copy can push the body past the size limit.
   * @return message
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public AiThreadMessageLike getMessage() {
    return message;
  }


  @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMessage(@javax.annotation.Nullable AiThreadMessageLike message) {
    this.message = message;
  }

  public AiApproveToolCallRequest actionArgs(@javax.annotation.Nullable AiActionArgs actionArgs) {
    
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

  public AiApproveToolCallRequest entityId(@javax.annotation.Nullable String entityId) {
    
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

  public AiApproveToolCallRequest contextEntityId(@javax.annotation.Nullable String contextEntityId) {
    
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

  public AiApproveToolCallRequest profileId(@javax.annotation.Nullable String profileId) {
    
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

  public AiApproveToolCallRequest queuedMessages(@javax.annotation.Nullable List<AiThreadMessageLike> queuedMessages) {
    
    this.queuedMessages = queuedMessages;
    return this;
  }

  public AiApproveToolCallRequest addQueuedMessagesItem(AiThreadMessageLike queuedMessagesItem) {
    if (this.queuedMessages == null) {
      this.queuedMessages = new ArrayList<>();
    }
    this.queuedMessages.add(queuedMessagesItem);
    return this;
  }

  /**
   * The messages the user queued while the reply ran, as they stood when this request left, oldest first. Each is a user message with a client `id` of 1 to 64 letters, digits, `-` or `_`, and text or an attachment within the limit. The round stores them once every tool call of the answer has its result.
   * @return queuedMessages
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_QUEUED_MESSAGES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public List<AiThreadMessageLike> getQueuedMessages() {
    return queuedMessages;
  }


  @JsonProperty(value = JSON_PROPERTY_QUEUED_MESSAGES, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setQueuedMessages(@javax.annotation.Nullable List<AiThreadMessageLike> queuedMessages) {
    this.queuedMessages = queuedMessages;
  }

  public AiApproveToolCallRequest queueId(@javax.annotation.Nullable String queueId) {
    
    this.queueId = queueId;
    return this;
  }

  /**
   * Names the round for `POST api/2.0/ai/ai/queue-messages`, which hands it the messages the user queues while it runs. One that a running round of the caller still holds is refused with 409.
   * @return queueId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_QUEUE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getQueueId() {
    return queueId;
  }


  @JsonProperty(value = JSON_PROPERTY_QUEUE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setQueueId(@javax.annotation.Nullable String queueId) {
    this.queueId = queueId;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiApproveToolCallRequest aiApproveToolCallRequest = (AiApproveToolCallRequest) o;
    return Objects.equals(this.result, aiApproveToolCallRequest.result) &&
        Objects.equals(this.allowAlways, aiApproveToolCallRequest.allowAlways) &&
        Objects.equals(this.threadId, aiApproveToolCallRequest.threadId) &&
        Objects.equals(this.messageId, aiApproveToolCallRequest.messageId) &&
        Objects.equals(this.idx, aiApproveToolCallRequest.idx) &&
        Objects.equals(this.message, aiApproveToolCallRequest.message) &&
        Objects.equals(this.actionArgs, aiApproveToolCallRequest.actionArgs) &&
        Objects.equals(this.entityId, aiApproveToolCallRequest.entityId) &&
        Objects.equals(this.contextEntityId, aiApproveToolCallRequest.contextEntityId) &&
        Objects.equals(this.profileId, aiApproveToolCallRequest.profileId) &&
        Objects.equals(this.queuedMessages, aiApproveToolCallRequest.queuedMessages) &&
        Objects.equals(this.queueId, aiApproveToolCallRequest.queueId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(result, allowAlways, threadId, messageId, idx, message, actionArgs, entityId, contextEntityId, profileId, queuedMessages, queueId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiApproveToolCallRequest {\n");
    sb.append("    result: ").append(toIndentedString(result)).append("\n");
    sb.append("    allowAlways: ").append(toIndentedString(allowAlways)).append("\n");
    sb.append("    threadId: ").append(toIndentedString(threadId)).append("\n");
    sb.append("    messageId: ").append(toIndentedString(messageId)).append("\n");
    sb.append("    idx: ").append(toIndentedString(idx)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    actionArgs: ").append(toIndentedString(actionArgs)).append("\n");
    sb.append("    entityId: ").append(toIndentedString(entityId)).append("\n");
    sb.append("    contextEntityId: ").append(toIndentedString(contextEntityId)).append("\n");
    sb.append("    profileId: ").append(toIndentedString(profileId)).append("\n");
    sb.append("    queuedMessages: ").append(toIndentedString(queuedMessages)).append("\n");
    sb.append("    queueId: ").append(toIndentedString(queueId)).append("\n");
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

    // add `result` to the URL query string
    if (getResult() != null) {
      try {
        joiner.add(String.format("%sresult%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getResult()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `allowAlways` to the URL query string
    if (getAllowAlways() != null) {
      try {
        joiner.add(String.format("%sallowAlways%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAllowAlways()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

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

    // add `idx` to the URL query string
    if (getIdx() != null) {
      try {
        joiner.add(String.format("%sidx%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIdx()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `message` to the URL query string
    if (getMessage() != null) {
      joiner.add(getMessage().toUrlQueryString(prefix + "message" + suffix));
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

    // add `queuedMessages` to the URL query string
    if (getQueuedMessages() != null) {
      for (int i = 0; i < getQueuedMessages().size(); i++) {
        if (getQueuedMessages().get(i) != null) {
          joiner.add(getQueuedMessages().get(i).toUrlQueryString(String.format("%squeuedMessages%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `queueId` to the URL query string
    if (getQueueId() != null) {
      try {
        joiner.add(String.format("%squeueId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getQueueId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

