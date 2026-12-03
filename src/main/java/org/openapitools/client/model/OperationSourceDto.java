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

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.StringJoiner;

/**
 * The part of an amount - of one wallet movement, or of a service's usage total - that fell on one sub-account of the  portal: the money paid into the wallet, or the bonuses.
 */
@JsonPropertyOrder({
  OperationSourceDto.JSON_PROPERTY_SUB_ACCOUNT,
  OperationSourceDto.JSON_PROPERTY_IS_BONUS,
  OperationSourceDto.JSON_PROPERTY_AMOUNT
})

public class OperationSourceDto {
  public static final String JSON_PROPERTY_SUB_ACCOUNT = "subAccount";
  @javax.annotation.Nullable  private Integer subAccount;

  public static final String JSON_PROPERTY_IS_BONUS = "isBonus";
  @javax.annotation.Nullable  private Boolean isBonus;

  public static final String JSON_PROPERTY_AMOUNT = "amount";
  @javax.annotation.Nullable  private Double amount;

  public OperationSourceDto() {
  }


  public OperationSourceDto subAccount(@javax.annotation.Nullable Integer subAccount) {
    
    this.subAccount = subAccount;
    return this;
  }

  /**
   * The sub-account the part fell on, by its number in the accounting service. To tell bonuses from the money paid  into the wallet, read `isBonus` rather than comparing this number.
   * @return subAccount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SUB_ACCOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getSubAccount() {
    return subAccount;
  }


  @JsonProperty(value = JSON_PROPERTY_SUB_ACCOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSubAccount(@javax.annotation.Nullable Integer subAccount) {
    this.subAccount = subAccount;
  }

  public OperationSourceDto isBonus(@javax.annotation.Nullable Boolean isBonus) {
    
    this.isBonus = isBonus;
    return this;
  }

  /**
   * Whether the part fell on the bonuses credited to the portal; `false` means it fell on the money paid into the  wallet.
   * @return isBonus
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_IS_BONUS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Boolean getIsBonus() {
    return isBonus;
  }


  @JsonProperty(value = JSON_PROPERTY_IS_BONUS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setIsBonus(@javax.annotation.Nullable Boolean isBonus) {
    this.isBonus = isBonus;
  }

  public OperationSourceDto amount(@javax.annotation.Nullable Double amount) {
    
    this.amount = amount;
    return this;
  }

  /**
   * The part of the amount on that sub-account, in the `currency` of the movement or of the usage total it belongs  to. Always zero or more. On a movement, its `credit` and `debit` tell whether the money came in or went out. A  usage total is always money spent.
   * @return amount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Double getAmount() {
    return amount;
  }


  @JsonProperty(value = JSON_PROPERTY_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAmount(@javax.annotation.Nullable Double amount) {
    this.amount = amount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OperationSourceDto operationSourceDto = (OperationSourceDto) o;
    return Objects.equals(this.subAccount, operationSourceDto.subAccount) &&
        Objects.equals(this.isBonus, operationSourceDto.isBonus) &&
        Objects.equals(this.amount, operationSourceDto.amount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(subAccount, isBonus, amount);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OperationSourceDto {\n");
    sb.append("    subAccount: ").append(toIndentedString(subAccount)).append("\n");
    sb.append("    isBonus: ").append(toIndentedString(isBonus)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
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

    // add `subAccount` to the URL query string
    if (getSubAccount() != null) {
      try {
        joiner.add(String.format("%ssubAccount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getSubAccount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `isBonus` to the URL query string
    if (getIsBonus() != null) {
      try {
        joiner.add(String.format("%sisBonus%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getIsBonus()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `amount` to the URL query string
    if (getAmount() != null) {
      try {
        joiner.add(String.format("%samount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAmount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

