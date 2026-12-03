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
import org.openapitools.client.model.GoodwillLotDto;
import org.openapitools.client.model.SubAccountDto;
import org.openapitools.client.model.TransactionInfoDto;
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
 * The bonus balance of the portal - the bonus money credited to it, which the accounting service holds on a goodwill  account of its own rather than on the wallet - with the bonus credits not spent in full. The amount of a  sub-account may still include a credit that has ended, until the accounting service writes it off.
 */
@JsonPropertyOrder({
  GoodwillBalanceDto.JSON_PROPERTY_ACCOUNT_NUMBER,
  GoodwillBalanceDto.JSON_PROPERTY_SUB_ACCOUNT_NUMBER,
  GoodwillBalanceDto.JSON_PROPERTY_ACCOUNT_NAME,
  GoodwillBalanceDto.JSON_PROPERTY_ACCOUNT_CURRENCY,
  GoodwillBalanceDto.JSON_PROPERTY_SUB_ACCOUNTS,
  GoodwillBalanceDto.JSON_PROPERTY_LAST_CREDIT,
  GoodwillBalanceDto.JSON_PROPERTY_LOTS
})

public class GoodwillBalanceDto {
  public static final String JSON_PROPERTY_ACCOUNT_NUMBER = "accountNumber";
  @javax.annotation.Nullable  private Integer accountNumber;

  public static final String JSON_PROPERTY_SUB_ACCOUNT_NUMBER = "subAccountNumber";
  @javax.annotation.Nullable  private Integer subAccountNumber;

  public static final String JSON_PROPERTY_ACCOUNT_NAME = "accountName";
  @javax.annotation.Nullable  private String accountName;

  public static final String JSON_PROPERTY_ACCOUNT_CURRENCY = "accountCurrency";
  @javax.annotation.Nullable  private String accountCurrency;

  public static final String JSON_PROPERTY_SUB_ACCOUNTS = "subAccounts";
  @javax.annotation.Nullable  private List<SubAccountDto> subAccounts = new ArrayList<>();

  public static final String JSON_PROPERTY_LAST_CREDIT = "lastCredit";
  @javax.annotation.Nullable  private TransactionInfoDto lastCredit;

  public static final String JSON_PROPERTY_LOTS = "lots";
  @javax.annotation.Nullable  private JsonNullable<List<GoodwillLotDto>> lots = JsonNullable.<List<GoodwillLotDto>>undefined();

  public GoodwillBalanceDto() {
  }


  public GoodwillBalanceDto accountNumber(@javax.annotation.Nullable Integer accountNumber) {
    
    this.accountNumber = accountNumber;
    return this;
  }

  /**
   * The account number.
   * @return accountNumber
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ACCOUNT_NUMBER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getAccountNumber() {
    return accountNumber;
  }


  @JsonProperty(value = JSON_PROPERTY_ACCOUNT_NUMBER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAccountNumber(@javax.annotation.Nullable Integer accountNumber) {
    this.accountNumber = accountNumber;
  }

  public GoodwillBalanceDto subAccountNumber(@javax.annotation.Nullable Integer subAccountNumber) {
    
    this.subAccountNumber = subAccountNumber;
    return this;
  }

  /**
   * The sub-account number.
   * @return subAccountNumber
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SUB_ACCOUNT_NUMBER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Integer getSubAccountNumber() {
    return subAccountNumber;
  }


  @JsonProperty(value = JSON_PROPERTY_SUB_ACCOUNT_NUMBER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSubAccountNumber(@javax.annotation.Nullable Integer subAccountNumber) {
    this.subAccountNumber = subAccountNumber;
  }

  public GoodwillBalanceDto accountName(@javax.annotation.Nullable String accountName) {
    
    this.accountName = accountName;
    return this;
  }

  /**
   * The account name.
   * @return accountName
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ACCOUNT_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getAccountName() {
    return accountName;
  }


  @JsonProperty(value = JSON_PROPERTY_ACCOUNT_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAccountName(@javax.annotation.Nullable String accountName) {
    this.accountName = accountName;
  }

  public GoodwillBalanceDto accountCurrency(@javax.annotation.Nullable String accountCurrency) {
    
    this.accountCurrency = accountCurrency;
    return this;
  }

  /**
   * The account currency.
   * @return accountCurrency
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_ACCOUNT_CURRENCY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public String getAccountCurrency() {
    return accountCurrency;
  }


  @JsonProperty(value = JSON_PROPERTY_ACCOUNT_CURRENCY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setAccountCurrency(@javax.annotation.Nullable String accountCurrency) {
    this.accountCurrency = accountCurrency;
  }

  public GoodwillBalanceDto subAccounts(@javax.annotation.Nullable List<SubAccountDto> subAccounts) {
    
    this.subAccounts = subAccounts;
    return this;
  }

  public GoodwillBalanceDto addSubAccountsItem(SubAccountDto subAccountsItem) {
    if (this.subAccounts == null) {
      this.subAccounts = new ArrayList<>();
    }
    this.subAccounts.add(subAccountsItem);
    return this;
  }

  /**
   * A list of sub-accounts.
   * @return subAccounts
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_SUB_ACCOUNTS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public List<SubAccountDto> getSubAccounts() {
    return subAccounts;
  }


  @JsonProperty(value = JSON_PROPERTY_SUB_ACCOUNTS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSubAccounts(@javax.annotation.Nullable List<SubAccountDto> subAccounts) {
    this.subAccounts = subAccounts;
  }

  public GoodwillBalanceDto lastCredit(@javax.annotation.Nullable TransactionInfoDto lastCredit) {
    
    this.lastCredit = lastCredit;
    return this;
  }

  /**
   * The most recent credit transaction applied to the account.
   * @return lastCredit
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_LAST_CREDIT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public TransactionInfoDto getLastCredit() {
    return lastCredit;
  }


  @JsonProperty(value = JSON_PROPERTY_LAST_CREDIT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLastCredit(@javax.annotation.Nullable TransactionInfoDto lastCredit) {
    this.lastCredit = lastCredit;
  }

  public GoodwillBalanceDto lots(@javax.annotation.Nullable List<GoodwillLotDto> lots) {
    this.lots = JsonNullable.<List<GoodwillLotDto>>of(lots);
    
    return this;
  }

  public GoodwillBalanceDto addLotsItem(GoodwillLotDto lotsItem) {
    if (this.lots == null || !this.lots.isPresent()) {
      this.lots = JsonNullable.<List<GoodwillLotDto>>of(new ArrayList<>());
    }
    try {
      this.lots.get().add(lotsItem);
    } catch (java.util.NoSuchElementException e) {
      // this can never happen, as we make sure above that the value is present
    }
    return this;
  }

  /**
   * The bonus credits not spent in full, in the order they are spent. A credit may stay here after its `expiresAt`  until the accounting service writes it off, and is no longer spent then. An empty list means no bonus is left;  null means the accounting service sent no list of credits, and only the sub-account amounts are known.
   * @return lots
   */
  @javax.annotation.Nullable  @JsonIgnore

  public List<GoodwillLotDto> getLots() {
        return lots.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_LOTS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<List<GoodwillLotDto>> getLots_JsonNullable() {
    return lots;
  }
  
  @JsonProperty(JSON_PROPERTY_LOTS)
  public void setLots_JsonNullable(JsonNullable<List<GoodwillLotDto>> lots) {
    this.lots = lots;
  }

  public void setLots(@javax.annotation.Nullable List<GoodwillLotDto> lots) {
    this.lots = JsonNullable.<List<GoodwillLotDto>>of(lots);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GoodwillBalanceDto goodwillBalanceDto = (GoodwillBalanceDto) o;
    return Objects.equals(this.accountNumber, goodwillBalanceDto.accountNumber) &&
        Objects.equals(this.subAccountNumber, goodwillBalanceDto.subAccountNumber) &&
        Objects.equals(this.accountName, goodwillBalanceDto.accountName) &&
        Objects.equals(this.accountCurrency, goodwillBalanceDto.accountCurrency) &&
        Objects.equals(this.subAccounts, goodwillBalanceDto.subAccounts) &&
        Objects.equals(this.lastCredit, goodwillBalanceDto.lastCredit) &&
        equalsNullable(this.lots, goodwillBalanceDto.lots);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(accountNumber, subAccountNumber, accountName, accountCurrency, subAccounts, lastCredit, hashCodeNullable(lots));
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
    sb.append("class GoodwillBalanceDto {\n");
    sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
    sb.append("    subAccountNumber: ").append(toIndentedString(subAccountNumber)).append("\n");
    sb.append("    accountName: ").append(toIndentedString(accountName)).append("\n");
    sb.append("    accountCurrency: ").append(toIndentedString(accountCurrency)).append("\n");
    sb.append("    subAccounts: ").append(toIndentedString(subAccounts)).append("\n");
    sb.append("    lastCredit: ").append(toIndentedString(lastCredit)).append("\n");
    sb.append("    lots: ").append(toIndentedString(lots)).append("\n");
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

    // add `accountNumber` to the URL query string
    if (getAccountNumber() != null) {
      try {
        joiner.add(String.format("%saccountNumber%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAccountNumber()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `subAccountNumber` to the URL query string
    if (getSubAccountNumber() != null) {
      try {
        joiner.add(String.format("%ssubAccountNumber%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getSubAccountNumber()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `accountName` to the URL query string
    if (getAccountName() != null) {
      try {
        joiner.add(String.format("%saccountName%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAccountName()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `accountCurrency` to the URL query string
    if (getAccountCurrency() != null) {
      try {
        joiner.add(String.format("%saccountCurrency%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getAccountCurrency()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `subAccounts` to the URL query string
    if (getSubAccounts() != null) {
      for (int i = 0; i < getSubAccounts().size(); i++) {
        if (getSubAccounts().get(i) != null) {
          joiner.add(getSubAccounts().get(i).toUrlQueryString(String.format("%ssubAccounts%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    // add `lastCredit` to the URL query string
    if (getLastCredit() != null) {
      joiner.add(getLastCredit().toUrlQueryString(prefix + "lastCredit" + suffix));
    }

    // add `lots` to the URL query string
    if (getLots() != null) {
      for (int i = 0; i < getLots().size(); i++) {
        if (getLots().get(i) != null) {
          joiner.add(getLots().get(i).toUrlQueryString(String.format("%slots%s%s", prefix, suffix,
              "".equals(suffix) ? "" : String.format("%s%d%s", containerPrefix, i, containerSuffix))));
        }
      }
    }

    return joiner.toString();
  }

}

