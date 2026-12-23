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
import org.openapitools.client.model.KnowledgeBaseSkippedFilesDto;
import org.openapitools.client.model.KnowledgeBaseSourceFileDto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * What a knowledge base made from a room would take from it and what it would leave out.
 */
@JsonPropertyOrder({
  KnowledgeBaseSourceSummaryDto.JSON_PROPERTY_ELIGIBLE_COUNT,
  KnowledgeBaseSourceSummaryDto.JSON_PROPERTY_ELIGIBLE_SIZE,
  KnowledgeBaseSourceSummaryDto.JSON_PROPERTY_SKIPPED,
  KnowledgeBaseSourceSummaryDto.JSON_PROPERTY_PROTECTED,
  KnowledgeBaseSourceSummaryDto.JSON_PROPERTY_FILES,
  KnowledgeBaseSourceSummaryDto.JSON_PROPERTY_COMPLETE
})

public class KnowledgeBaseSourceSummaryDto {
  public static final String JSON_PROPERTY_ELIGIBLE_COUNT = "eligibleCount";
  @javax.annotation.Nonnull  private Integer eligibleCount;

  public static final String JSON_PROPERTY_ELIGIBLE_SIZE = "eligibleSize";
  @javax.annotation.Nonnull  private Long eligibleSize;

  public static final String JSON_PROPERTY_SKIPPED = "skipped";
  @javax.annotation.Nonnull  private KnowledgeBaseSkippedFilesDto skipped;

  public static final String JSON_PROPERTY_PROTECTED = "protected";
  @javax.annotation.Nonnull  private Boolean _protected;

  public static final String JSON_PROPERTY_FILES = "files";
  @javax.annotation.Nullable  private List<KnowledgeBaseSourceFileDto> files;

  public static final String JSON_PROPERTY_COMPLETE = "complete";
  @javax.annotation.Nonnull  private Boolean complete;

  public KnowledgeBaseSourceSummaryDto() {
  }


  public KnowledgeBaseSourceSummaryDto eligibleCount(@javax.annotation.Nonnull Integer eligibleCount) {
    
    this.eligibleCount = eligibleCount;
    return this;
  }

  /**
   * The number of files the knowledge base would take, at any depth of the room. Zero with `complete` true means  that the knowledge base cannot be made from this room.
   * @return eligibleCount
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_ELIGIBLE_COUNT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getEligibleCount() {
    return eligibleCount;
  }


  @JsonProperty(value = JSON_PROPERTY_ELIGIBLE_COUNT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setEligibleCount(@javax.annotation.Nonnull Integer eligibleCount) {
    this.eligibleCount = eligibleCount;
  }

  public KnowledgeBaseSourceSummaryDto eligibleSize(@javax.annotation.Nonnull Long eligibleSize) {
    
    this.eligibleSize = eligibleSize;
    return this;
  }

  /**
   * The total size of the files the knowledge base would take, in bytes.
   * @return eligibleSize
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_ELIGIBLE_SIZE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Long getEligibleSize() {
    return eligibleSize;
  }


  @JsonProperty(value = JSON_PROPERTY_ELIGIBLE_SIZE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setEligibleSize(@javax.annotation.Nonnull Long eligibleSize) {
    this.eligibleSize = eligibleSize;
  }

  public KnowledgeBaseSourceSummaryDto skipped(@javax.annotation.Nonnull KnowledgeBaseSkippedFilesDto skipped) {
    
    this.skipped = skipped;
    return this;
  }

  /**
   * The files the knowledge base would leave out, counted by the reason. A file with several reasons is counted  once.
   * @return skipped
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_SKIPPED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public KnowledgeBaseSkippedFilesDto getSkipped() {
    return skipped;
  }


  @JsonProperty(value = JSON_PROPERTY_SKIPPED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSkipped(@javax.annotation.Nonnull KnowledgeBaseSkippedFilesDto skipped) {
    this.skipped = skipped;
  }

  public KnowledgeBaseSourceSummaryDto _protected(@javax.annotation.Nonnull Boolean _protected) {
    
    this._protected = _protected;
    return this;
  }

  /**
   * Whether the room protects its content with a watermark, a download restriction or the Virtual Data Room type.  The knowledge base keeps none of them, so `POST api/2.0/files/rooms/{id}/knowledgebase` asks for  `confirmProtected` when this is true.
   * @return _protected
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_PROTECTED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Boolean getProtected() {
    return _protected;
  }


  @JsonProperty(value = JSON_PROPERTY_PROTECTED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setProtected(@javax.annotation.Nonnull Boolean _protected) {
    this._protected = _protected;
  }

  public KnowledgeBaseSourceSummaryDto files(@javax.annotation.Nullable List<KnowledgeBaseSourceFileDto> files) {
    
    this.files = files;
    return this;
  }

  public KnowledgeBaseSourceSummaryDto addFilesItem(KnowledgeBaseSourceFileDto filesItem) {
    if (this.files == null) {
      this.files = new ArrayList<>();
    }
    this.files.add(filesItem);
    return this;
  }

  /**
   * The counted files, at any depth of the room, each with the decision for it. It holds at most 1000 of them, those  with the lowest IDs.
   * @return files
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_FILES, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public List<KnowledgeBaseSourceFileDto> getFiles() {
    return files;
  }


  @JsonProperty(value = JSON_PROPERTY_FILES, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setFiles(@javax.annotation.Nullable List<KnowledgeBaseSourceFileDto> files) {
    this.files = files;
  }

  public KnowledgeBaseSourceSummaryDto complete(@javax.annotation.Nonnull Boolean complete) {
    
    this.complete = complete;
    return this;
  }

  /**
   * Whether the counts cover every file of the room. False when the call stopped before the last file.
   * @return complete
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_COMPLETE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Boolean getComplete() {
    return complete;
  }


  @JsonProperty(value = JSON_PROPERTY_COMPLETE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setComplete(@javax.annotation.Nonnull Boolean complete) {
    this.complete = complete;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    KnowledgeBaseSourceSummaryDto knowledgeBaseSourceSummaryDto = (KnowledgeBaseSourceSummaryDto) o;
    return Objects.equals(this.eligibleCount, knowledgeBaseSourceSummaryDto.eligibleCount) &&
        Objects.equals(this.eligibleSize, knowledgeBaseSourceSummaryDto.eligibleSize) &&
        Objects.equals(this.skipped, knowledgeBaseSourceSummaryDto.skipped) &&
        Objects.equals(this._protected, knowledgeBaseSourceSummaryDto._protected) &&
        Objects.equals(this.files, knowledgeBaseSourceSummaryDto.files) &&
        Objects.equals(this.complete, knowledgeBaseSourceSummaryDto.complete);
  }

  @Override
  public int hashCode() {
    return Objects.hash(eligibleCount, eligibleSize, skipped, _protected, files, complete);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class KnowledgeBaseSourceSummaryDto {\n");
    sb.append("    eligibleCount: ").append(toIndentedString(eligibleCount)).append("\n");
    sb.append("    eligibleSize: ").append(toIndentedString(eligibleSize)).append("\n");
    sb.append("    skipped: ").append(toIndentedString(skipped)).append("\n");
    sb.append("    _protected: ").append(toIndentedString(_protected)).append("\n");
    sb.append("    files: ").append(toIndentedString(files)).append("\n");
    sb.append("    complete: ").append(toIndentedString(complete)).append("\n");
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

    // add `eligibleCount` to the URL query string
    if (getEligibleCount() != null) {
      try {
        joiner.add(String.format("%seligibleCount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getEligibleCount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `eligibleSize` to the URL query string
    if (getEligibleSize() != null) {
      try {
        joiner.add(String.format("%seligibleSize%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getEligibleSize()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `skipped` to the URL query string
    if (getSkipped() != null) {
      joiner.add(getSkipped().toUrlQueryString(prefix + "skipped" + suffix));
    }

    // add `protected` to the URL query string
    if (getProtected() != null) {
      try {
        joiner.add(String.format("%sprotected%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getProtected()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `files` to the URL query string
    if (getFiles() != null) {
      for (int i = 0; i < getFiles().size(); i++) {
        if (getFiles().get(i) != null) {
          joiner.add(getFiles().get(i).toUrlQueryString(String.format("%sfiles%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `complete` to the URL query string
    if (getComplete() != null) {
      try {
        joiner.add(String.format("%scomplete%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getComplete()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

