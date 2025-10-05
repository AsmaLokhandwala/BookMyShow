package com.example.demo;

import com.example.demo.controller.BookingController;
import com.example.demo.controller.UserController;
import com.example.demo.dtos.SignUpRequestDto;
import com.example.demo.dtos.SignUpResponseDto;
import com.example.demo.models.Ticket;
import com.example.demo.services.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

@SpringBootApplication
@EnableJpaAuditing
public class BookMyshowApplication implements CommandLineRunner{

	@Autowired
	private UserController userController;
	private BookingController bookingController;


	public static void main(String[] args) {
		SpringApplication.run(BookMyshowApplication.class, args);
	}

	//we will use thread function run() as users are threads for us
	@Override
	public void run(String... args) throws Exception {
		//request will be in the form of DTO
		//SignUprequestDTO
//		System.out.println("Testing SignUp request");
//		SignUpRequestDto requestDto = new SignUpRequestDto();
//		requestDto.setEmail("xyz@gmail.com");
//		requestDto.setName("xyz");
//		requestDto.setPassword("xyz@1212");
//
//		SignUpResponseDto responseDto = userController.signUp(requestDto);
//
//		System.out.println(responseDto);

	}

	//		// Example parameters
//		int threadCount = 5;
//		Long userId = 1L;
//		Long showId = 1L;
//		List<Long> seatIds = Arrays.asList(1L, 2L);
//
//		bookingController.testMultithreadingBookingService(threadCount, userId, showId, seatIds);


	@Bean
	public CommandLineRunner demo(BookingService bookingService) {
		return (args) -> {
			// Simulate multiple users trying to book seats
			Long showId = 1L; // Assume we have a show with ID 1
			List<Long> seatIds = Arrays.asList(1L, 2L, 3L, 4L, 5L); // Assume we have 5 seats

			ExecutorService executorService = Executors.newFixedThreadPool(5);

			for (int i = 1; i <= 5; i++) {
				Long userId = (long) i; // Assume we have 5 users with IDs 1 to 5
				executorService.submit(() -> {
					try {
						Ticket booking = bookingService.bookMovie(userId, showId, seatIds);
						System.out.println("Booking successful for user " + userId + ": " + booking);
					} catch (RuntimeException e) {
						System.out.println("Booking failed for user " + userId + ": " + e.getMessage());
					}
				});
			}

			executorService.shutdown();
			try {
				if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
					executorService.shutdownNow();
				}
			} catch (InterruptedException e) {
				executorService.shutdownNow();
			}
		};
	}

}
