package api.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;

import api.endpoints.BookingEndPoints;
import api.payload.Booking;
import api.payload.BookingDates;
import api.payload.CreateBookingResponse;
import io.restassured.response.Response;

public class BookingTests {
	Faker faker;
	Booking booking;
	
	@BeforeClass
	public void setupData() {
		booking = new Booking();
		faker = new Faker();
		booking.setFirstname(faker.name().firstName());
		booking.setLastname(faker.name().lastName());
		booking.setTotalprice(faker.number().numberBetween(499, 1699));
		booking.setDepositpaid(false);
		booking.setAdditionalneeds(faker.food().dish());
		
		BookingDates bookingDates = new BookingDates();
		
		bookingDates.setCheckin("2025-12-05");
		bookingDates.setCheckout("2025-12-05");
		booking.setBookingdates(bookingDates);
	}
	  
	@Test
	public void CreateBooking() {
		Response response = BookingEndPoints.createBooking(booking);
		response.then().log().all();
		CreateBookingResponse bookingResponse = response.as(CreateBookingResponse.class);
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertEquals(bookingResponse.getBooking().getFirstname(), booking.getFirstname());
		Assert.assertEquals(bookingResponse.getBooking().getTotalprice(), booking.getTotalprice());
		Assert.assertEquals(bookingResponse.getBooking().getLastname(), booking.getLastname());
		Assert.assertEquals(bookingResponse.getBooking().getAdditionalneeds(), booking.getAdditionalneeds());
		Assert.assertEquals(bookingResponse.getBooking().isDepositpaid(), booking.isDepositpaid());
		Assert.assertEquals(bookingResponse.getBooking().getBookingdates().getCheckin(), booking.getBookingdates().getCheckin());
		Assert.assertEquals(bookingResponse.getBooking().getBookingdates().getCheckout(), booking.getBookingdates().getCheckout());
	}
}