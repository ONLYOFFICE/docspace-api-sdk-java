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
import org.openapitools.client.model.AiQueueMessagesRequestMessagesInner;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * AiQueueMessagesRequest
 */
@JsonPropertyOrder({
  AiQueueMessagesRequest.JSON_PROPERTY_QUEUE_ID,
  AiQueueMessagesRequest.JSON_PROPERTY_MESSAGES
})

public class AiQueueMessagesRequest {
  public static final String JSON_PROPERTY_QUEUE_ID = "queueId";
  @javax.annotation.Nonnull  private String queueId;

  public static final String JSON_PROPERTY_MESSAGES = "messages";
  @javax.annotation.Nonnull  private List<AiQueueMessagesRequestMessagesInner> messages = new ArrayList<>();

  public AiQueueMessagesRequest() {
  }


  public AiQueueMessagesRequest queueId(@javax.annotation.Nonnull String queueId) {
    
    this.queueId = queueId;
    return this;
  }

  /**
   * The `queueId` of the running round's request: `send-with-stream`, `approve-tool-call` or `deny-tool-call`.
   * @return queueId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_QUEUE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public String getQueueId() {
    return queueId;
  }


  @JsonProperty(value = JSON_PROPERTY_QUEUE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setQueueId(@javax.annotation.Nonnull String queueId) {
    this.queueId = queueId;
  }

  public AiQueueMessagesRequest messages(@javax.annotation.Nonnull List<AiQueueMessagesRequestMessagesInner> messages) {
    
    this.messages = messages;
    return this;
  }

  public AiQueueMessagesRequest addMessagesItem(AiQueueMessagesRequestMessagesInner messagesItem) {
    if (this.messages == null) {
      this.messages = new ArrayList<>();
    }
    this.messages.add(messagesItem);
    return this;
  }

  /**
   * The messages queued since the round's request left, oldest first. Each is a user message with text or an attachment, at most 5 file and 5 image parts.
   * @return messages
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_MESSAGES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiQueueMessagesRequestMessagesInner> getMessages() {
    return messages;
  }


  @JsonProperty(value = JSON_PROPERTY_MESSAGES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setMessages(@javax.annotation.Nonnull List<AiQueueMessagesRequestMessagesInner> messages) {
    this.messages = messages;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiQueueMessagesRequest aiQueueMessagesRequest = (AiQueueMessagesRequest) o;
    return Objects.equals(this.queueId, aiQueueMessagesRequest.queueId) &&
        Objects.equals(this.messages, aiQueueMessagesRequest.messages);
  }

  @Override
  public int hashCode() {
    return Objects.hash(queueId, messages);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiQueueMessagesRequest {\n");
    sb.append("    queueId: ").append(toIndentedString(queueId)).append("\n");
    sb.append("    messages: ").append(toIndentedString(messages)).append("\n");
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

    // add `queueId` to the URL query string
    if (getQueueId() != null) {
      try {
        joiner.add(String.format("%squeueId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getQueueId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `messages` to the URL query string
    if (getMessages() != null) {
      for (int i = 0; i < getMessages().size(); i++) {
        if (getMessages().get(i) != null) {
          joiner.add(getMessages().get(i).toUrlQueryString(String.format("%smessages%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }

}

