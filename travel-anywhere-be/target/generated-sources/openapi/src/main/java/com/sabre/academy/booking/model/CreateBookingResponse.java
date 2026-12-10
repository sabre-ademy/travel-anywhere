package com.sabre.academy.booking.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * CreateBookingResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-10T01:19:09.280570+01:00[Europe/Warsaw]")
public class CreateBookingResponse {

  private String id;

  /**
   * Default constructor
   * @deprecated Use {@link CreateBookingResponse#CreateBookingResponse(String)}
   */
  @Deprecated
  public CreateBookingResponse() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public CreateBookingResponse(String id) {
    this.id = id;
  }

  public CreateBookingResponse id(String id) {
    this.id = id;
    return this;
  }

  /**
   * Get id
   * @return id
  */
  @NotNull 
  @Schema(name = "id", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateBookingResponse createBookingResponse = (CreateBookingResponse) o;
    return Objects.equals(this.id, createBookingResponse.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateBookingResponse {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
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
}

