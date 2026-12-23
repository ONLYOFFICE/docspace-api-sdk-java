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
import org.openapitools.client.model.AiActionArgs;
import org.openapitools.client.model.AiThreadMessageLike;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * Shared body of the two streaming send endpoints (`sendWithStream` and its OpenAI-framed twin) — the `Chat` action is implied, so there is no `actionType`.
 */
@JsonPropertyOrder({
  AiSendStreamBody.JSON_PROPERTY_THREAD_ID,
  AiSendStreamBody.JSON_PROPERTY_USER_MESSAGE,
  AiSendStreamBody.JSON_PROPERTY_ACTION_ARGS,
  AiSendStreamBody.JSON_PROPERTY_ENTITY_ID,
  AiSendStreamBody.JSON_PROPERTY_CONTEXT_ENTITY_ID,
  AiSendStreamBody.JSON_PROPERTY_PROFILE_ID,
  AiSendStreamBody.JSON_PROPERTY_QUEUED_MESSAGES,
  AiSendStreamBody.JSON_PROPERTY_QUEUE_ID
})

public class AiSendStreamBody {
  public static final String JSON_PROPERTY_THREAD_ID = "threadId";
  @javax.annotation.Nullable  private String threadId;

  public static final String JSON_PROPERTY_USER_MESSAGE = "userMessage";
  @javax.annotation.Nonnull  private AiThreadMessageLike userMessage;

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

  public AiSendStreamBody() {
  }


  public AiSendStreamBody threadId(@javax.annotation.Nullable String threadId) {
    
    this.threadId = threadId;
    return this;
  }

  /**
   * Target thread; a new one is created (with an auto title) when omitted.
   * @return threadId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_THREAD_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getThreadId() {
    return threadId;
  }


  @JsonProperty(value = JSON_PROPERTY_THREAD_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setThreadId(@javax.annotation.Nullable String threadId) {
    this.threadId = threadId;
  }

  public AiSendStreamBody userMessage(@javax.annotation.Nonnull AiThreadMessageLike userMessage) {
    
    this.userMessage = userMessage;
    return this;
  }

  /**
   * The user turn to send.
   * @return userMessage
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_USER_MESSAGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public AiThreadMessageLike getUserMessage() {
    return userMessage;
  }


  @JsonProperty(value = JSON_PROPERTY_USER_MESSAGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setUserMessage(@javax.annotation.Nonnull AiThreadMessageLike userMessage) {
    this.userMessage = userMessage;
  }

  public AiSendStreamBody actionArgs(@javax.annotation.Nullable AiActionArgs actionArgs) {
    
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

  public AiSendStreamBody entityId(@javax.annotation.Nullable String entityId) {
    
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

  public AiSendStreamBody contextEntityId(@javax.annotation.Nullable String contextEntityId) {
    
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

  public AiSendStreamBody profileId(@javax.annotation.Nullable String profileId) {
    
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

  public AiSendStreamBody queuedMessages(@javax.annotation.Nullable List<AiThreadMessageLike> queuedMessages) {
    
    this.queuedMessages = queuedMessages;
    return this;
  }

  public AiSendStreamBody addQueuedMessagesItem(AiThreadMessageLike queuedMessagesItem) {
    if (this.queuedMessages == null) {
      this.queuedMessages = new ArrayList<>();
    }
    this.queuedMessages.add(queuedMessagesItem);
    return this;
  }

  /**
   * The messages the user queued while a reply ran, as they stood when this request left, oldest first. Each is a user message with a client `id` of 1 to 64 letters, digits, `-` or `_`, and text or an attachment within the limit. The round stores them right after its user message.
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

  public AiSendStreamBody queueId(@javax.annotation.Nullable String queueId) {
    
    this.queueId = queueId;
    return this;
  }

  /**
   * Names the round for `POST api/2.0/ai/ai/queue-messages`, which hands it the messages the user queues while it runs. Opens no queue on `send-with-stream-openai`, whose stream reports no stored user message. One that a running round of the caller still holds is refused with 409.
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
    AiSendStreamBody aiSendStreamBody = (AiSendStreamBody) o;
    return Objects.equals(this.threadId, aiSendStreamBody.threadId) &&
        Objects.equals(this.userMessage, aiSendStreamBody.userMessage) &&
        Objects.equals(this.actionArgs, aiSendStreamBody.actionArgs) &&
        Objects.equals(this.entityId, aiSendStreamBody.entityId) &&
        Objects.equals(this.contextEntityId, aiSendStreamBody.contextEntityId) &&
        Objects.equals(this.profileId, aiSendStreamBody.profileId) &&
        Objects.equals(this.queuedMessages, aiSendStreamBody.queuedMessages) &&
        Objects.equals(this.queueId, aiSendStreamBody.queueId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(threadId, userMessage, actionArgs, entityId, contextEntityId, profileId, queuedMessages, queueId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiSendStreamBody {\n");
    sb.append("    threadId: ").append(toIndentedString(threadId)).append("\n");
    sb.append("    userMessage: ").append(toIndentedString(userMessage)).append("\n");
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

    // add `threadId` to the URL query string
    if (getThreadId() != null) {
      try {
        joiner.add(String.format("%sthreadId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getThreadId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `userMessage` to the URL query string
    if (getUserMessage() != null) {
      joiner.add(getUserMessage().toUrlQueryString(prefix + "userMessage" + suffix));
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

