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
import org.openapitools.client.model.AiThreadMessageLike;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * One event of a chat stream, told apart by `type`: `message-start`, `message-delta` and `message-end` frame the assistant reply, `message-incomplete` reports a provider error or an unfinished answer, `thread-title` carries a generated title, and `tool-call-pending` pauses the round until the call is approved (`POST api/2.0/ai/ai/approve-tool-call`) or denied (`POST api/2.0/ai/ai/deny-tool-call`).
 */
@JsonPropertyOrder({
  AiChatEvent.JSON_PROPERTY_TYPE,
  AiChatEvent.JSON_PROPERTY_MESSAGE,
  AiChatEvent.JSON_PROPERTY_MESSAGE_ID,
  AiChatEvent.JSON_PROPERTY_CLIENT_MESSAGE_ID,
  AiChatEvent.JSON_PROPERTY_IDX,
  AiChatEvent.JSON_PROPERTY_THREAD_ID,
  AiChatEvent.JSON_PROPERTY_AUTO_ALLOW,
  AiChatEvent.JSON_PROPERTY_SERVER_EXECUTED,
  AiChatEvent.JSON_PROPERTY_HOST_CALL,
  AiChatEvent.JSON_PROPERTY_TITLE,
  AiChatEvent.JSON_PROPERTY_PROFILE_ID
})

public class AiChatEvent {
  /**
   * Emitted once per &#x60;sendWithStream&#x60; call, immediately after the user message has been persisted by storage and before the assistant stream starts. Carries the storage-assigned &#x60;id&#x60; and &#x60;createdAt&#x60;. The UI uses it to render the user bubble — no client-side optimistic placeholder is needed, which keeps the runtime tree free of phantom nodes from index-fallback ids.
   */
  public enum TypeEnum {
    USER_MESSAGE_STORED(String.valueOf("user-message-stored")),
    
    MESSAGE_START(String.valueOf("message-start")),
    
    MESSAGE_DELTA(String.valueOf("message-delta")),
    
    MESSAGE_END(String.valueOf("message-end")),
    
    MESSAGE_INCOMPLETE(String.valueOf("message-incomplete")),
    
    TOOL_CALL_PENDING(String.valueOf("tool-call-pending")),
    
    THREAD_TITLE(String.valueOf("thread-title")),
    
    CONTEXT_COMPACTED(String.valueOf("context-compacted"));

    private String value;

    TypeEnum(String value) {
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
    public static TypeEnum fromValue(String value) {
      for (TypeEnum b : TypeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }
  public static final String JSON_PROPERTY_TYPE = "type";
  @javax.annotation.Nonnull  private TypeEnum type;

  public static final String JSON_PROPERTY_MESSAGE = "message";
  @javax.annotation.Nullable  private AiThreadMessageLike message;

  public static final String JSON_PROPERTY_MESSAGE_ID = "messageId";
  @javax.annotation.Nullable  private String messageId;

  public static final String JSON_PROPERTY_CLIENT_MESSAGE_ID = "clientMessageId";
  @javax.annotation.Nullable  private String clientMessageId;

  public static final String JSON_PROPERTY_IDX = "idx";
  @javax.annotation.Nullable  private BigDecimal idx;

  public static final String JSON_PROPERTY_THREAD_ID = "threadId";
  @javax.annotation.Nullable  private String threadId;

  public static final String JSON_PROPERTY_AUTO_ALLOW = "autoAllow";
  @javax.annotation.Nullable  private Boolean autoAllow;

  public static final String JSON_PROPERTY_SERVER_EXECUTED = "serverExecuted";
  @javax.annotation.Nullable  private Boolean serverExecuted;

  public static final String JSON_PROPERTY_HOST_CALL = "hostCall";
  @javax.annotation.Nullable  private Boolean hostCall;

  public static final String JSON_PROPERTY_TITLE = "title";
  @javax.annotation.Nullable  private String title;

  public static final String JSON_PROPERTY_PROFILE_ID = "profileId";
  @javax.annotation.Nullable  private String profileId;

  public AiChatEvent() {
  }


  public AiChatEvent type(@javax.annotation.Nonnull TypeEnum type) {
    
    this.type = type;
    return this;
  }

  /**
   * Emitted once per `sendWithStream` call, immediately after the user message has been persisted by storage and before the assistant stream starts. Carries the storage-assigned `id` and `createdAt`. The UI uses it to render the user bubble — no client-side optimistic placeholder is needed, which keeps the runtime tree free of phantom nodes from index-fallback ids.
   * @return type
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public TypeEnum getType() {
    return type;
  }


  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setType(@javax.annotation.Nonnull TypeEnum type) {
    this.type = type;
  }

  public AiChatEvent message(@javax.annotation.Nullable AiThreadMessageLike message) {
    
    this.message = message;
    return this;
  }

  /**
   * The message the event is about, in the state it has reached.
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

  public AiChatEvent messageId(@javax.annotation.Nullable String messageId) {
    
    this.messageId = messageId;
    return this;
  }

  /**
   * The storage identifier of that message.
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

  public AiChatEvent clientMessageId(@javax.annotation.Nullable String clientMessageId) {
    
    this.clientMessageId = clientMessageId;
    return this;
  }

  /**
   * Client `id` of a queued message (see `QueuedMessages`) that was stored: the consumer takes it out of its queue and shows it in the thread. Absent for the round's own `userMessage`.
   * @return clientMessageId
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CLIENT_MESSAGE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getClientMessageId() {
    return clientMessageId;
  }


  @JsonProperty(value = JSON_PROPERTY_CLIENT_MESSAGE_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setClientMessageId(@javax.annotation.Nullable String clientMessageId) {
    this.clientMessageId = clientMessageId;
  }

  public AiChatEvent idx(@javax.annotation.Nullable BigDecimal idx) {
    
    this.idx = idx;
    return this;
  }

  /**
   * The zero-based position of the pending tool call within the message.
   * @return idx
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_IDX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public BigDecimal getIdx() {
    return idx;
  }


  @JsonProperty(value = JSON_PROPERTY_IDX, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIdx(@javax.annotation.Nullable BigDecimal idx) {
    this.idx = idx;
  }

  public AiChatEvent threadId(@javax.annotation.Nullable String threadId) {
    
    this.threadId = threadId;
    return this;
  }

  /**
   * The thread the event belongs to.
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

  public AiChatEvent autoAllow(@javax.annotation.Nullable Boolean autoAllow) {
    
    this.autoAllow = autoAllow;
    return this;
  }

  /**
   * The tool runs without asking the user, as the user's tool permission mode decides: under `ask` never - the always-allow list, `requireApproval` and the annotations are all ignored; under `auto` a tool on the always-allow list, one with `requireApproval: false`, or one annotated `readOnlyHint: true` or `destructiveHint: false`; under `allow` every tool.
   * @return autoAllow
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_AUTO_ALLOW, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getAutoAllow() {
    return autoAllow;
  }


  @JsonProperty(value = JSON_PROPERTY_AUTO_ALLOW, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAutoAllow(@javax.annotation.Nullable Boolean autoAllow) {
    this.autoAllow = autoAllow;
  }

  public AiChatEvent serverExecuted(@javax.annotation.Nullable Boolean serverExecuted) {
    
    this.serverExecuted = serverExecuted;
    return this;
  }

  /**
   * The tool is run by the service itself: the client must not run it, only ask for approval (unless `autoAllow`) and approve or deny the call - an approval needs no `result`.
   * @return serverExecuted
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SERVER_EXECUTED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getServerExecuted() {
    return serverExecuted;
  }


  @JsonProperty(value = JSON_PROPERTY_SERVER_EXECUTED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setServerExecuted(@javax.annotation.Nullable Boolean serverExecuted) {
    this.serverExecuted = serverExecuted;
  }

  public AiChatEvent hostCall(@javax.annotation.Nullable Boolean hostCall) {
    
    this.hostCall = hostCall;
    return this;
  }

  /**
   * Set for the call a round was opened with through `SendStreamInput.seedCall`: no tool list names it, so the consumer runs the host's own function for it, without an approval dialog or tool middleware.
   * @return hostCall
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_HOST_CALL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getHostCall() {
    return hostCall;
  }


  @JsonProperty(value = JSON_PROPERTY_HOST_CALL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHostCall(@javax.annotation.Nullable Boolean hostCall) {
    this.hostCall = hostCall;
  }

  public AiChatEvent title(@javax.annotation.Nullable String title) {
    
    this.title = title;
    return this;
  }

  /**
   * The generated thread title.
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

  public AiChatEvent profileId(@javax.annotation.Nullable String profileId) {
    
    this.profileId = profileId;
    return this;
  }

  /**
   * The profile that generated the title, when one was used.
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
    AiChatEvent aiChatEvent = (AiChatEvent) o;
    return Objects.equals(this.type, aiChatEvent.type) &&
        Objects.equals(this.message, aiChatEvent.message) &&
        Objects.equals(this.messageId, aiChatEvent.messageId) &&
        Objects.equals(this.clientMessageId, aiChatEvent.clientMessageId) &&
        Objects.equals(this.idx, aiChatEvent.idx) &&
        Objects.equals(this.threadId, aiChatEvent.threadId) &&
        Objects.equals(this.autoAllow, aiChatEvent.autoAllow) &&
        Objects.equals(this.serverExecuted, aiChatEvent.serverExecuted) &&
        Objects.equals(this.hostCall, aiChatEvent.hostCall) &&
        Objects.equals(this.title, aiChatEvent.title) &&
        Objects.equals(this.profileId, aiChatEvent.profileId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, message, messageId, clientMessageId, idx, threadId, autoAllow, serverExecuted, hostCall, title, profileId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiChatEvent {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    messageId: ").append(toIndentedString(messageId)).append("\n");
    sb.append("    clientMessageId: ").append(toIndentedString(clientMessageId)).append("\n");
    sb.append("    idx: ").append(toIndentedString(idx)).append("\n");
    sb.append("    threadId: ").append(toIndentedString(threadId)).append("\n");
    sb.append("    autoAllow: ").append(toIndentedString(autoAllow)).append("\n");
    sb.append("    serverExecuted: ").append(toIndentedString(serverExecuted)).append("\n");
    sb.append("    hostCall: ").append(toIndentedString(hostCall)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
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

    // add `type` to the URL query string
    if (getType() != null) {
      try {
        joiner.add(String.format("%stype%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getType()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `message` to the URL query string
    if (getMessage() != null) {
      joiner.add(getMessage().toUrlQueryString(prefix + "message" + suffix));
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

    // add `clientMessageId` to the URL query string
    if (getClientMessageId() != null) {
      try {
        joiner.add(String.format("%sclientMessageId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getClientMessageId()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `threadId` to the URL query string
    if (getThreadId() != null) {
      try {
        joiner.add(String.format("%sthreadId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getThreadId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `autoAllow` to the URL query string
    if (getAutoAllow() != null) {
      try {
        joiner.add(String.format("%sautoAllow%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAutoAllow()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `serverExecuted` to the URL query string
    if (getServerExecuted() != null) {
      try {
        joiner.add(String.format("%sserverExecuted%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getServerExecuted()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `hostCall` to the URL query string
    if (getHostCall() != null) {
      try {
        joiner.add(String.format("%shostCall%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getHostCall()), "UTF-8").replaceAll("\\+", "%20")));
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

