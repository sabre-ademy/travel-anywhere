package com.sabre.academy.booking.api;

import com.sabre.academy.booking.model.Booking;
import com.sabre.academy.booking.model.CreateBookingRequest;
import com.sabre.academy.booking.model.CreateBookingResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;

/**
 * A delegate to be called by the {@link BookingApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-10T01:19:09.280570+01:00[Europe/Warsaw]")
public interface BookingApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /booking
     *
     * @param createBookingRequest Create a new booking (required)
     * @return Ok. The successful response contains ID of the newly created booking (status code 200)
     * @see BookingApi#createBooking
     */
    default ResponseEntity<CreateBookingResponse> createBooking(CreateBookingRequest createBookingRequest) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"id\" : \"id\" }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * GET /booking
     *
     * @param name booking name filter (optional)
     * @param priority booking priority filter (optional)
     * @return Ok. The successful response contains the list of &#39;FileGroupDTO&#39;s (status code 200)
     * @see BookingApi#getBookings
     */
    default ResponseEntity<List<Booking>> getBookings(String name,
        Integer priority) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "[ { \"firstName\" : \"Denis\", \"lastName\" : \"Kurek\", \"endDate\" : \"2025-09-26T00:00:00.000+00:00\", \"numberOfGuests\" : 2, \"id\" : \"id\", \"hotelId\" : \"100126882\", \"hotelName\" : \"Studio Krakow Lea by Renters\", \"birthDate\" : \"2025-06-10T00:00:00.000+00:00\", \"email\" : \"denis.kurek@sabre.com\", \"startDate\" : \"2025-09-16T00:00:00.000+00:00\" }, { \"firstName\" : \"Denis\", \"lastName\" : \"Kurek\", \"endDate\" : \"2025-09-26T00:00:00.000+00:00\", \"numberOfGuests\" : 2, \"id\" : \"id\", \"hotelId\" : \"100126882\", \"hotelName\" : \"Studio Krakow Lea by Renters\", \"birthDate\" : \"2025-06-10T00:00:00.000+00:00\", \"email\" : \"denis.kurek@sabre.com\", \"startDate\" : \"2025-09-16T00:00:00.000+00:00\" } ]";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
