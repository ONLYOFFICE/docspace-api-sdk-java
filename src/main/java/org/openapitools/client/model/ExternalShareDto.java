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
import java.util.UUID;
import org.openapitools.client.model.ExternalShareStatus;
import org.openapitools.client.model.FileEntryType;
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
 * The outcome of validating an external share link and the entry it points at.
 */
@JsonPropertyOrder({
  ExternalShareDto.JSON_PROPERTY_STATUS,
  ExternalShareDto.JSON_PROPERTY_ID,
  ExternalShareDto.JSON_PROPERTY_TITLE,
  ExternalShareDto.JSON_PROPERTY_TYPE,
  ExternalShareDto.JSON_PROPERTY_TENANT_ID,
  ExternalShareDto.JSON_PROPERTY_ENTITY_ID,
  ExternalShareDto.JSON_PROPERTY_ENTITY_TITLE,
  ExternalShareDto.JSON_PROPERTY_ENTITY_TYPE,
  ExternalShareDto.JSON_PROPERTY_IS_ROOM,
  ExternalShareDto.JSON_PROPERTY_SHARED,
  ExternalShareDto.JSON_PROPERTY_LINK_ID,
  ExternalShareDto.JSON_PROPERTY_IS_AUTHENTICATED,
  ExternalShareDto.JSON_PROPERTY_IS_ROOM_MEMBER,
  ExternalShareDto.JSON_PROPERTY_IS_PRIVATE,
  ExternalShareDto.JSON_PROPERTY_PASSWORD_REQUIRED,
  ExternalShareDto.JSON_PROPERTY_LINK_PRIVATE_KEY_ENC
})

public class ExternalShareDto {
  public static final String JSON_PROPERTY_STATUS = "status";
  @javax.annotation.Nonnull  private ExternalShareStatus status;

  public static final String JSON_PROPERTY_ID = "id";
  @javax.annotation.Nullable  private JsonNullable<String> id = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_TITLE = "title";
  @javax.annotation.Nullable  private JsonNullable<String> title = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_TYPE = "type";
  @javax.annotation.Nullable  private FileEntryType type;

  public static final String JSON_PROPERTY_TENANT_ID = "tenantId";
  @javax.annotation.Nonnull  private Integer tenantId;

  public static final String JSON_PROPERTY_ENTITY_ID = "entityId";
  @javax.annotation.Nullable  private JsonNullable<String> entityId = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_ENTITY_TITLE = "entityTitle";
  @javax.annotation.Nullable  private JsonNullable<String> entityTitle = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_ENTITY_TYPE = "entityType";
  @javax.annotation.Nullable  private FileEntryType entityType;

  public static final String JSON_PROPERTY_IS_ROOM = "isRoom";
  @javax.annotation.Nullable  private JsonNullable<Boolean> isRoom = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_SHARED = "shared";
  @javax.annotation.Nonnull  private Boolean shared;

  public static final String JSON_PROPERTY_LINK_ID = "linkId";
  @javax.annotation.Nonnull  private UUID linkId;

  public static final String JSON_PROPERTY_IS_AUTHENTICATED = "isAuthenticated";
  @javax.annotation.Nonnull  private Boolean isAuthenticated;

  public static final String JSON_PROPERTY_IS_ROOM_MEMBER = "isRoomMember";
  @javax.annotation.Nullable  private Boolean isRoomMember;

  public static final String JSON_PROPERTY_IS_PRIVATE = "isPrivate";
  @javax.annotation.Nullable  private JsonNullable<Boolean> isPrivate = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_PASSWORD_REQUIRED = "passwordRequired";
  @javax.annotation.Nullable  private JsonNullable<Boolean> passwordRequired = JsonNullable.<Boolean>undefined();

  public static final String JSON_PROPERTY_LINK_PRIVATE_KEY_ENC = "linkPrivateKeyEnc";
  @javax.annotation.Nullable  private JsonNullable<String> linkPrivateKeyEnc = JsonNullable.<String>undefined();

  public ExternalShareDto() {
  }


  public ExternalShareDto status(@javax.annotation.Nonnull ExternalShareStatus status) {
    
    this.status = status;
    return this;
  }

  /**
   * How validating the link went. It is the first field to read: a refused link is reported here with the answer  still arriving as a success. A link that resolved describes both the entry and the link, one that is waiting  for its password describes only the entry (for a link of an item in a private room, only to a member of the  room), and one that failed outright leaves the rest of the object empty.
   * @return status
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public ExternalShareStatus getStatus() {
    return status;
  }


  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setStatus(@javax.annotation.Nonnull ExternalShareStatus status) {
    this.status = status;
  }

  public ExternalShareDto id(@javax.annotation.Nullable String id) {
    this.id = JsonNullable.<String>of(id);
    
    return this;
  }

  /**
   * The identifier of the room, folder or file the link points at, always rendered as a string even where the  portal stores it as a number. It is null when the link could not be resolved, and while a link of an item in  a private room waits for its proof, unless the caller is a member of the room.
   * @return id
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getId() {
        return id.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getId_JsonNullable() {
    return id;
  }
  
  @JsonProperty(JSON_PROPERTY_ID)
  public void setId_JsonNullable(JsonNullable<String> id) {
    this.id = id;
  }

  public void setId(@javax.annotation.Nullable String id) {
    this.id = JsonNullable.<String>of(id);
  }

  public ExternalShareDto title(@javax.annotation.Nullable String title) {
    this.title = JsonNullable.<String>of(title);
    
    return this;
  }

  /**
   * The title of the entry the link points at, which the visitor gets before they are let in. It is null when the  link could not be resolved, and while a link of an item in a private room waits for its proof, unless the  caller is a member of the room.
   * @return title
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getTitle() {
        return title.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_TITLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getTitle_JsonNullable() {
    return title;
  }
  
  @JsonProperty(JSON_PROPERTY_TITLE)
  public void setTitle_JsonNullable(JsonNullable<String> title) {
    this.title = title;
  }

  public void setTitle(@javax.annotation.Nullable String title) {
    this.title = JsonNullable.<String>of(title);
  }

  public ExternalShareDto type(@javax.annotation.Nullable FileEntryType type) {
    
    this.type = type;
    return this;
  }

  /**
   * Whether the link points at a folder - a room counts as one - or at a single file. It is null when the link  could not be resolved, and while a link of an item in a private room waits for its proof, unless the caller  is a member of the room.
   * @return type
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public FileEntryType getType() {
    return type;
  }


  @JsonProperty(value = JSON_PROPERTY_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setType(@javax.annotation.Nullable FileEntryType type) {
    this.type = type;
  }

  public ExternalShareDto tenantId(@javax.annotation.Nonnull Integer tenantId) {
    
    this.tenantId = tenantId;
    return this;
  }

  /**
   * The portal the link belongs to, which matters for a client that works with more than one. It stays 0 for a  link that did not resolve.
   * @return tenantId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_TENANT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Integer getTenantId() {
    return tenantId;
  }


  @JsonProperty(value = JSON_PROPERTY_TENANT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTenantId(@javax.annotation.Nonnull Integer tenantId) {
    this.tenantId = tenantId;
  }

  public ExternalShareDto entityId(@javax.annotation.Nullable String entityId) {
    this.entityId = JsonNullable.<String>of(entityId);
    
    return this;
  }

  /**
   * The identifier of the entry that was asked about through the request's file or folder parameter, echoed back  once it was found under the link's target. It is null when nothing was asked about, when the entry lies  outside what the link opens, and while a link of an item in a private room waits for its proof, unless the  caller is a member of the room.
   * @return entityId
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getEntityId() {
        return entityId.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_ENTITY_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getEntityId_JsonNullable() {
    return entityId;
  }
  
  @JsonProperty(JSON_PROPERTY_ENTITY_ID)
  public void setEntityId_JsonNullable(JsonNullable<String> entityId) {
    this.entityId = entityId;
  }

  public void setEntityId(@javax.annotation.Nullable String entityId) {
    this.entityId = JsonNullable.<String>of(entityId);
  }

  public ExternalShareDto entityTitle(@javax.annotation.Nullable String entityTitle) {
    this.entityTitle = JsonNullable.<String>of(entityTitle);
    
    return this;
  }

  /**
   * The title of that entry, null under the same conditions as its identifier.
   * @return entityTitle
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getEntityTitle() {
        return entityTitle.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_ENTITY_TITLE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getEntityTitle_JsonNullable() {
    return entityTitle;
  }
  
  @JsonProperty(JSON_PROPERTY_ENTITY_TITLE)
  public void setEntityTitle_JsonNullable(JsonNullable<String> entityTitle) {
    this.entityTitle = entityTitle;
  }

  public void setEntityTitle(@javax.annotation.Nullable String entityTitle) {
    this.entityTitle = JsonNullable.<String>of(entityTitle);
  }

  public ExternalShareDto entityType(@javax.annotation.Nullable FileEntryType entityType) {
    
    this.entityType = entityType;
    return this;
  }

  /**
   * Whether that entry is a folder or a file, null under the same conditions as its identifier.
   * @return entityType
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ENTITY_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public FileEntryType getEntityType() {
    return entityType;
  }


  @JsonProperty(value = JSON_PROPERTY_ENTITY_TYPE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEntityType(@javax.annotation.Nullable FileEntryType entityType) {
    this.entityType = entityType;
  }

  public ExternalShareDto isRoom(@javax.annotation.Nullable Boolean isRoom) {
    this.isRoom = JsonNullable.<Boolean>of(isRoom);
    
    return this;
  }

  /**
   * True when the link opens a whole room rather than one entry inside it. It is null for a link to a file, for a  link that did not resolve, and while a link of an item in a private room waits for its proof, unless the  caller is a member of the room.
   * @return isRoom
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Boolean getIsRoom() {
        return isRoom.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_IS_ROOM, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Boolean> getIsRoom_JsonNullable() {
    return isRoom;
  }
  
  @JsonProperty(JSON_PROPERTY_IS_ROOM)
  public void setIsRoom_JsonNullable(JsonNullable<Boolean> isRoom) {
    this.isRoom = isRoom;
  }

  public void setIsRoom(@javax.annotation.Nullable Boolean isRoom) {
    this.isRoom = JsonNullable.<Boolean>of(isRoom);
  }

  public ExternalShareDto shared(@javax.annotation.Nonnull Boolean shared) {
    
    this.shared = shared;
    return this;
  }

  /**
   * True when the entry now sits in the calling account's own lists - it was already shared with that account, or  resolving the link has just put it there. It stays false for a visitor browsing without an account, who  reaches the entry through the link alone.
   * @return shared
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_SHARED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Boolean getShared() {
    return shared;
  }


  @JsonProperty(value = JSON_PROPERTY_SHARED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setShared(@javax.annotation.Nonnull Boolean shared) {
    this.shared = shared;
  }

  public ExternalShareDto linkId(@javax.annotation.Nonnull UUID linkId) {
    
    this.linkId = linkId;
    return this;
  }

  /**
   * The link the token belongs to, which is also the subject under which the link appears among the sharing rights  of the entry. It is an empty identifier when the link did not resolve.
   * @return linkId
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_LINK_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public UUID getLinkId() {
    return linkId;
  }


  @JsonProperty(value = JSON_PROPERTY_LINK_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setLinkId(@javax.annotation.Nonnull UUID linkId) {
    this.linkId = linkId;
  }

  public ExternalShareDto isAuthenticated(@javax.annotation.Nonnull Boolean isAuthenticated) {
    
    this.isAuthenticated = isAuthenticated;
    return this;
  }

  /**
   * Whether the request carried a signed-in account. It says nothing about that account's rights on the entry, so  it must not be read as permission - it is false for every anonymous visitor and true for any member, even one  who is a stranger to the room.
   * @return isAuthenticated
   */
  @javax.annotation.Nonnull  @JsonProperty(value = JSON_PROPERTY_IS_AUTHENTICATED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)

  public Boolean getIsAuthenticated() {
    return isAuthenticated;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_AUTHENTICATED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setIsAuthenticated(@javax.annotation.Nonnull Boolean isAuthenticated) {
    this.isAuthenticated = isAuthenticated;
  }

  public ExternalShareDto isRoomMember(@javax.annotation.Nullable Boolean isRoomMember) {
    
    this.isRoomMember = isRoomMember;
    return this;
  }

  /**
   * Whether the signed-in caller already has rights of their own on the room that holds the entry, as opposed to  reaching it through this link. It is false for an anonymous visitor and for a member who has never been  invited.
   * @return isRoomMember
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_IS_ROOM_MEMBER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getIsRoomMember() {
    return isRoomMember;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_ROOM_MEMBER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIsRoomMember(@javax.annotation.Nullable Boolean isRoomMember) {
    this.isRoomMember = isRoomMember;
  }

  public ExternalShareDto isPrivate(@javax.annotation.Nullable Boolean isPrivate) {
    this.isPrivate = JsonNullable.<Boolean>of(isPrivate);
    
    return this;
  }

  /**
   * True when the link belongs to an item of a private room. Such a link opens only against a proof sent to  `POST api/2.0/files/share/{key}/password`, never against an ordinary password. The field is absent for other  links.
   * @return isPrivate
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Boolean getIsPrivate() {
        return isPrivate.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_IS_PRIVATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Boolean> getIsPrivate_JsonNullable() {
    return isPrivate;
  }
  
  @JsonProperty(JSON_PROPERTY_IS_PRIVATE)
  public void setIsPrivate_JsonNullable(JsonNullable<Boolean> isPrivate) {
    this.isPrivate = isPrivate;
  }

  public void setIsPrivate(@javax.annotation.Nullable Boolean isPrivate) {
    this.isPrivate = JsonNullable.<Boolean>of(isPrivate);
  }

  public ExternalShareDto passwordRequired(@javax.annotation.Nullable Boolean passwordRequired) {
    this.passwordRequired = JsonNullable.<Boolean>of(passwordRequired);
    
    return this;
  }

  /**
   * For a link of an item of a private room: true when the visitor has to type a password to derive the proof,  false when the address alone gives it. The field is absent for other links.
   * @return passwordRequired
   */
  @javax.annotation.Nullable  @JsonIgnore

  public Boolean getPasswordRequired() {
        return passwordRequired.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_PASSWORD_REQUIRED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<Boolean> getPasswordRequired_JsonNullable() {
    return passwordRequired;
  }
  
  @JsonProperty(JSON_PROPERTY_PASSWORD_REQUIRED)
  public void setPasswordRequired_JsonNullable(JsonNullable<Boolean> passwordRequired) {
    this.passwordRequired = passwordRequired;
  }

  public void setPasswordRequired(@javax.annotation.Nullable Boolean passwordRequired) {
    this.passwordRequired = JsonNullable.<Boolean>of(passwordRequired);
  }

  public ExternalShareDto linkPrivateKeyEnc(@javax.annotation.Nullable String linkPrivateKeyEnc) {
    this.linkPrivateKeyEnc = JsonNullable.<String>of(linkPrivateKeyEnc);
    
    return this;
  }

  /**
   * The private key of the link, sealed under the link's secret, as the creator's browser stored it. It is present  only in the answer to the request whose proof opened the link; the server cannot open it.
   * @return linkPrivateKeyEnc
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getLinkPrivateKeyEnc() {
        return linkPrivateKeyEnc.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_LINK_PRIVATE_KEY_ENC, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getLinkPrivateKeyEnc_JsonNullable() {
    return linkPrivateKeyEnc;
  }
  
  @JsonProperty(JSON_PROPERTY_LINK_PRIVATE_KEY_ENC)
  public void setLinkPrivateKeyEnc_JsonNullable(JsonNullable<String> linkPrivateKeyEnc) {
    this.linkPrivateKeyEnc = linkPrivateKeyEnc;
  }

  public void setLinkPrivateKeyEnc(@javax.annotation.Nullable String linkPrivateKeyEnc) {
    this.linkPrivateKeyEnc = JsonNullable.<String>of(linkPrivateKeyEnc);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExternalShareDto externalShareDto = (ExternalShareDto) o;
    return Objects.equals(this.status, externalShareDto.status) &&
        equalsNullable(this.id, externalShareDto.id) &&
        equalsNullable(this.title, externalShareDto.title) &&
        Objects.equals(this.type, externalShareDto.type) &&
        Objects.equals(this.tenantId, externalShareDto.tenantId) &&
        equalsNullable(this.entityId, externalShareDto.entityId) &&
        equalsNullable(this.entityTitle, externalShareDto.entityTitle) &&
        Objects.equals(this.entityType, externalShareDto.entityType) &&
        equalsNullable(this.isRoom, externalShareDto.isRoom) &&
        Objects.equals(this.shared, externalShareDto.shared) &&
        Objects.equals(this.linkId, externalShareDto.linkId) &&
        Objects.equals(this.isAuthenticated, externalShareDto.isAuthenticated) &&
        Objects.equals(this.isRoomMember, externalShareDto.isRoomMember) &&
        equalsNullable(this.isPrivate, externalShareDto.isPrivate) &&
        equalsNullable(this.passwordRequired, externalShareDto.passwordRequired) &&
        equalsNullable(this.linkPrivateKeyEnc, externalShareDto.linkPrivateKeyEnc);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(status, hashCodeNullable(id), hashCodeNullable(title), type, tenantId, hashCodeNullable(entityId), hashCodeNullable(entityTitle), entityType, hashCodeNullable(isRoom), shared, linkId, isAuthenticated, isRoomMember, hashCodeNullable(isPrivate), hashCodeNullable(passwordRequired), hashCodeNullable(linkPrivateKeyEnc));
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
    sb.append("class ExternalShareDto {\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    tenantId: ").append(toIndentedString(tenantId)).append("\n");
    sb.append("    entityId: ").append(toIndentedString(entityId)).append("\n");
    sb.append("    entityTitle: ").append(toIndentedString(entityTitle)).append("\n");
    sb.append("    entityType: ").append(toIndentedString(entityType)).append("\n");
    sb.append("    isRoom: ").append(toIndentedString(isRoom)).append("\n");
    sb.append("    shared: ").append(toIndentedString(shared)).append("\n");
    sb.append("    linkId: ").append(toIndentedString(linkId)).append("\n");
    sb.append("    isAuthenticated: ").append(toIndentedString(isAuthenticated)).append("\n");
    sb.append("    isRoomMember: ").append(toIndentedString(isRoomMember)).append("\n");
    sb.append("    isPrivate: ").append(toIndentedString(isPrivate)).append("\n");
    sb.append("    passwordRequired: ").append(toIndentedString(passwordRequired)).append("\n");
    sb.append("    linkPrivateKeyEnc: ").append(toIndentedString(linkPrivateKeyEnc)).append("\n");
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

    // add `id` to the URL query string
    if (getId() != null) {
      try {
        joiner.add(String.format("%sid%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getId()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `type` to the URL query string
    if (getType() != null) {
      try {
        joiner.add(String.format("%stype%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getType()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `tenantId` to the URL query string
    if (getTenantId() != null) {
      try {
        joiner.add(String.format("%stenantId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getTenantId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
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

    // add `entityTitle` to the URL query string
    if (getEntityTitle() != null) {
      try {
        joiner.add(String.format("%sentityTitle%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getEntityTitle()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `entityType` to the URL query string
    if (getEntityType() != null) {
      try {
        joiner.add(String.format("%sentityType%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getEntityType()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `isRoom` to the URL query string
    if (getIsRoom() != null) {
      try {
        joiner.add(String.format("%sisRoom%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIsRoom()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `shared` to the URL query string
    if (getShared() != null) {
      try {
        joiner.add(String.format("%sshared%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getShared()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `linkId` to the URL query string
    if (getLinkId() != null) {
      try {
        joiner.add(String.format("%slinkId%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLinkId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `isAuthenticated` to the URL query string
    if (getIsAuthenticated() != null) {
      try {
        joiner.add(String.format("%sisAuthenticated%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIsAuthenticated()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `isRoomMember` to the URL query string
    if (getIsRoomMember() != null) {
      try {
        joiner.add(String.format("%sisRoomMember%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIsRoomMember()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `isPrivate` to the URL query string
    if (getIsPrivate() != null) {
      try {
        joiner.add(String.format("%sisPrivate%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIsPrivate()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `passwordRequired` to the URL query string
    if (getPasswordRequired() != null) {
      try {
        joiner.add(String.format("%spasswordRequired%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getPasswordRequired()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `linkPrivateKeyEnc` to the URL query string
    if (getLinkPrivateKeyEnc() != null) {
      try {
        joiner.add(String.format("%slinkPrivateKeyEnc%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getLinkPrivateKeyEnc()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

