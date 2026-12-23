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
import org.openapitools.client.model.ApiDateTime;
import org.openapitools.client.model.OpenDepositStatus;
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
 * One wallet top-up that is not finished yet: how much it is for, what the bank charges, and where the payer can see it.
 */
@JsonPropertyOrder({
  OpenDepositItemDto.JSON_PROPERTY_ID,
  OpenDepositItemDto.JSON_PROPERTY_STATUS,
  OpenDepositItemDto.JSON_PROPERTY_AMOUNT,
  OpenDepositItemDto.JSON_PROPERTY_CURRENCY,
  OpenDepositItemDto.JSON_PROPERTY_CHARGED_AMOUNT,
  OpenDepositItemDto.JSON_PROPERTY_CHARGED_CURRENCY,
  OpenDepositItemDto.JSON_PROPERTY_CREATED,
  OpenDepositItemDto.JSON_PROPERTY_URL
})

public class OpenDepositItemDto {
  public static final String JSON_PROPERTY_ID = "id";
  @javax.annotation.Nullable  private JsonNullable<String> id = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_STATUS = "status";
  @javax.annotation.Nullable  private OpenDepositStatus status;

  public static final String JSON_PROPERTY_AMOUNT = "amount";
  @javax.annotation.Nullable  private Double amount;

  public static final String JSON_PROPERTY_CURRENCY = "currency";
  @javax.annotation.Nullable  private JsonNullable<String> currency = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_CHARGED_AMOUNT = "chargedAmount";
  @javax.annotation.Nullable  private Double chargedAmount;

  public static final String JSON_PROPERTY_CHARGED_CURRENCY = "chargedCurrency";
  @javax.annotation.Nullable  private JsonNullable<String> chargedCurrency = JsonNullable.<String>undefined();

  public static final String JSON_PROPERTY_CREATED = "created";
  @javax.annotation.Nullable  private ApiDateTime created;

  public static final String JSON_PROPERTY_URL = "url";
  @javax.annotation.Nullable  private JsonNullable<String> url = JsonNullable.<String>undefined();

  public OpenDepositItemDto() {
  }


  public OpenDepositItemDto id(@javax.annotation.Nullable String id) {
    this.id = JsonNullable.<String>of(id);
    
    return this;
  }

  /**
   * The identifier of the top-up's invoice at the payment provider, for support and for reconciliation with the  bank statement.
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

  public OpenDepositItemDto status(@javax.annotation.Nullable OpenDepositStatus status) {
    
    this.status = status;
    return this;
  }

  /**
   * The state of this one top-up: `Processing` while the bank settles it, `ActionRequired` while it waits for the  payer.
   * @return status
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_STATUS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public OpenDepositStatus getStatus() {
    return status;
  }


  @JsonProperty(value = JSON_PROPERTY_STATUS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStatus(@javax.annotation.Nullable OpenDepositStatus status) {
    this.status = status;
  }

  public OpenDepositItemDto amount(@javax.annotation.Nullable Double amount) {
    
    this.amount = amount;
    return this;
  }

  /**
   * The amount the top-up adds to the wallet, before tax, in `currency`. Show this amount to the payer rather than  `chargedAmount`.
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

  public OpenDepositItemDto currency(@javax.annotation.Nullable String currency) {
    this.currency = JsonNullable.<String>of(currency);
    
    return this;
  }

  /**
   * The currency of `amount`, as an upper-case three-letter ISO 4217 code.
   * @return currency
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getCurrency() {
        return currency.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_CURRENCY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getCurrency_JsonNullable() {
    return currency;
  }
  
  @JsonProperty(JSON_PROPERTY_CURRENCY)
  public void setCurrency_JsonNullable(JsonNullable<String> currency) {
    this.currency = currency;
  }

  public void setCurrency(@javax.annotation.Nullable String currency) {
    this.currency = JsonNullable.<String>of(currency);
  }

  public OpenDepositItemDto chargedAmount(@javax.annotation.Nullable Double chargedAmount) {
    
    this.chargedAmount = chargedAmount;
    return this;
  }

  /**
   * What the bank actually charges for the top-up, with tax, in `chargedCurrency`. It differs from `amount` for a  taxed or a SEPA payment, and is meant for reconciliation rather than for display.
   * @return chargedAmount
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CHARGED_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public Double getChargedAmount() {
    return chargedAmount;
  }


  @JsonProperty(value = JSON_PROPERTY_CHARGED_AMOUNT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setChargedAmount(@javax.annotation.Nullable Double chargedAmount) {
    this.chargedAmount = chargedAmount;
  }

  public OpenDepositItemDto chargedCurrency(@javax.annotation.Nullable String chargedCurrency) {
    this.chargedCurrency = JsonNullable.<String>of(chargedCurrency);
    
    return this;
  }

  /**
   * The currency of `chargedAmount`, as an upper-case three-letter ISO 4217 code. A SEPA transfer is charged in  `EUR` whatever `currency` is.
   * @return chargedCurrency
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getChargedCurrency() {
        return chargedCurrency.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_CHARGED_CURRENCY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getChargedCurrency_JsonNullable() {
    return chargedCurrency;
  }
  
  @JsonProperty(JSON_PROPERTY_CHARGED_CURRENCY)
  public void setChargedCurrency_JsonNullable(JsonNullable<String> chargedCurrency) {
    this.chargedCurrency = chargedCurrency;
  }

  public void setChargedCurrency(@javax.annotation.Nullable String chargedCurrency) {
    this.chargedCurrency = JsonNullable.<String>of(chargedCurrency);
  }

  public OpenDepositItemDto created(@javax.annotation.Nullable ApiDateTime created) {
    
    this.created = created;
    return this;
  }

  /**
   * When the top-up's invoice was created, as an ISO 8601 timestamp that carries its own offset: that of the  portal's time zone, written as `Z` for a portal in UTC.
   * @return created
   */
  @javax.annotation.Nullable  @JsonProperty(value = JSON_PROPERTY_CREATED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)

  public ApiDateTime getCreated() {
    return created;
  }


  @JsonProperty(value = JSON_PROPERTY_CREATED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setCreated(@javax.annotation.Nullable ApiDateTime created) {
    this.created = created;
  }

  public OpenDepositItemDto url(@javax.annotation.Nullable String url) {
    this.url = JsonNullable.<String>of(url);
    
    return this;
  }

  /**
   * The provider's page of the invoice, where the payer can see the payment and, when `status` is `ActionRequired`,  finish it.
   * @return url
   */
  @javax.annotation.Nullable  @JsonIgnore

  public String getUrl() {
        return url.orElse(null);
  }

  @JsonProperty(value = JSON_PROPERTY_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public JsonNullable<String> getUrl_JsonNullable() {
    return url;
  }
  
  @JsonProperty(JSON_PROPERTY_URL)
  public void setUrl_JsonNullable(JsonNullable<String> url) {
    this.url = url;
  }

  public void setUrl(@javax.annotation.Nullable String url) {
    this.url = JsonNullable.<String>of(url);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OpenDepositItemDto openDepositItemDto = (OpenDepositItemDto) o;
    return equalsNullable(this.id, openDepositItemDto.id) &&
        Objects.equals(this.status, openDepositItemDto.status) &&
        Objects.equals(this.amount, openDepositItemDto.amount) &&
        equalsNullable(this.currency, openDepositItemDto.currency) &&
        Objects.equals(this.chargedAmount, openDepositItemDto.chargedAmount) &&
        equalsNullable(this.chargedCurrency, openDepositItemDto.chargedCurrency) &&
        Objects.equals(this.created, openDepositItemDto.created) &&
        equalsNullable(this.url, openDepositItemDto.url);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(hashCodeNullable(id), status, amount, hashCodeNullable(currency), chargedAmount, hashCodeNullable(chargedCurrency), created, hashCodeNullable(url));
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
    sb.append("class OpenDepositItemDto {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
    sb.append("    chargedAmount: ").append(toIndentedString(chargedAmount)).append("\n");
    sb.append("    chargedCurrency: ").append(toIndentedString(chargedCurrency)).append("\n");
    sb.append("    created: ").append(toIndentedString(created)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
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

    // add `id` to the URL query string
    if (getId() != null) {
      try {
        joiner.add(String.format("%sid%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getId()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `status` to the URL query string
    if (getStatus() != null) {
      try {
        joiner.add(String.format("%sstatus%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getStatus()), "UTF-8").replaceAll("\\+", "%20")));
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

    // add `currency` to the URL query string
    if (getCurrency() != null) {
      try {
        joiner.add(String.format("%scurrency%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getCurrency()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `chargedAmount` to the URL query string
    if (getChargedAmount() != null) {
      try {
        joiner.add(String.format("%schargedAmount%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getChargedAmount()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `chargedCurrency` to the URL query string
    if (getChargedCurrency() != null) {
      try {
        joiner.add(String.format("%schargedCurrency%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getChargedCurrency()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    // add `created` to the URL query string
    if (getCreated() != null) {
      joiner.add(getCreated().toUrlQueryString(prefix + "created" + suffix));
    }

    // add `url` to the URL query string
    if (getUrl() != null) {
      try {
        joiner.add(String.format("%surl%s=%s", prefix, suffix, URLEncoder.encode(String.valueOf(getUrl()), "UTF-8").replaceAll("\\+", "%20")));
      } catch (UnsupportedEncodingException e) {
        // Should never happen, UTF-8 is always supported
        throw new RuntimeException(e);
      }
    }

    return joiner.toString();
  }

}

