package api.endpoints;
import static io.restassured.RestAssured.*;

import api.payload.Booking;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class BookingEndPoints {
	public static Response createBooking(Booking book) {
		Response response = given()
				.contentType("application/json")
				.accept("application/json")
				.body(book)
			.when()
				.post(Routes.post_url);
		
		return response;
	}
}