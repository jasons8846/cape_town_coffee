package com.jasons.coffeewiki.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.jasons.coffeewiki.model.ProductDTO;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * SaveProductRequestWrapper
 */

<<<<<<< HEAD
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-17T19:54:06.731944100+02:00[Africa/Johannesburg]", comments = "Generator version: 7.25.0")
=======
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-18T17:58:08.950437500+02:00[Africa/Johannesburg]", comments = "Generator version: 7.25.0")
>>>>>>> dev
public class SaveProductRequestWrapper {

  private @Nullable ProductDTO data;

  public SaveProductRequestWrapper data(@Nullable ProductDTO data) {
    this.data = data;
    return this;
  }

  /**
   * Get data
   * @return data
   */
  @Valid 
  @Schema(name = "data", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("data")
  public @Nullable ProductDTO getData() {
    return data;
  }

  @JsonProperty("data")
  public void setData(@Nullable ProductDTO data) {
    this.data = data;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SaveProductRequestWrapper saveProductRequestWrapper = (SaveProductRequestWrapper) o;
    return Objects.equals(this.data, saveProductRequestWrapper.data);
  }

  @Override
  public int hashCode() {
    return Objects.hash(data);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SaveProductRequestWrapper {\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(@Nullable Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }
}

