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
import org.openapitools.client.model.AiSuggestedQuestion;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * The starter questions of an attached form, and whether they are ready.
 */
@JsonPropertyOrder({
  AiSuggestedQuestionsResult.JSON_PROPERTY_STATUS,
  AiSuggestedQuestionsResult.JSON_PROPERTY_QUESTIONS
})

public class AiSuggestedQuestionsResult {
  /**
   * &#x60;ready&#x60; - the questions are there; &#x60;pending&#x60; - they are being generated and arrive over the socket, ask again later; &#x60;unavailable&#x60; - the attachment is not a form that can have any.
   */
  public enum StatusEnum {
    READY(String.valueOf("ready")),
    
    PENDING(String.valueOf("pending")),
    
    UNAVAILABLE(String.valueOf("unavailable"));

    private String value;

    StatusEnum(String value) {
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
    public static StatusEnum fromValue(String value) {
      for (StatusEnum b : StatusEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }
  public static final String JSON_PROPERTY_STATUS = "status";
  @javax.annotation.Nonnull  private StatusEnum status;

  public static final String JSON_PROPERTY_QUESTIONS = "questions";
  @javax.annotation.Nonnull  private List<AiSuggestedQuestion> questions = new ArrayList<>();

  public AiSuggestedQuestionsResult() {
  }


  public AiSuggestedQuestionsResult status(@javax.annotation.Nonnull StatusEnum status) {
    
    this.status = status;
    return this;
  }

  /**
   * `ready` - the questions are there; `pending` - they are being generated and arrive over the socket, ask again later; `unavailable` - the attachment is not a form that can have any.
   * @return status
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public StatusEnum getStatus() {
    return status;
  }


  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setStatus(@javax.annotation.Nonnull StatusEnum status) {
    this.status = status;
  }

  public AiSuggestedQuestionsResult questions(@javax.annotation.Nonnull List<AiSuggestedQuestion> questions) {
    
    this.questions = questions;
    return this;
  }

  public AiSuggestedQuestionsResult addQuestionsItem(AiSuggestedQuestion questionsItem) {
    if (this.questions == null) {
      this.questions = new ArrayList<>();
    }
    this.questions.add(questionsItem);
    return this;
  }

  /**
   * The questions; empty unless `status` is `ready`.
   * @return questions
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_QUESTIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<AiSuggestedQuestion> getQuestions() {
    return questions;
  }


  @JsonProperty(value = JSON_PROPERTY_QUESTIONS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setQuestions(@javax.annotation.Nonnull List<AiSuggestedQuestion> questions) {
    this.questions = questions;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AiSuggestedQuestionsResult aiSuggestedQuestionsResult = (AiSuggestedQuestionsResult) o;
    return Objects.equals(this.status, aiSuggestedQuestionsResult.status) &&
        Objects.equals(this.questions, aiSuggestedQuestionsResult.questions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(status, questions);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AiSuggestedQuestionsResult {\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    questions: ").append(toIndentedString(questions)).append("\n");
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

    // add `status` to the URL query string
    if (getStatus() != null) {
      try {
        joiner.add(String.format("%sstatus%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getStatus()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `questions` to the URL query string
    if (getQuestions() != null) {
      for (int i = 0; i < getQuestions().size(); i++) {
        if (getQuestions().get(i) != null) {
          joiner.add(getQuestions().get(i).toUrlQueryString(String.format("%squestions%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }

}

