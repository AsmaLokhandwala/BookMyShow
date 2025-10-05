package com.example.demo.services;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;

class BookingServiceTest {

    @Test
    public void bookMovie() throws InterruptedException {

//        // Mock repositories and dependencies
//        UserRepository userRepository = Mockito.mock(UserRepository.class);
//        ShowRepository showRepository = Mockito.mock(ShowRepository.class);
//        ShowSeatRepository showSeatRepository = Mockito.mock(ShowSeatRepository.class);
//        PriceCalculation priceCalculation = Mockito.mock(PriceCalculation.class);
//
//
//        // Setup mock data (add your own stubs for findById, findAllById, etc.)
//
//        BookingService bookingService = new BookingService(
//                userRepository, showRepository, showSeatRepository, priceCalculation);
//
//        int threadCount = 10;
//        CountDownLatch latch = new CountDownLatch(1);
//        List<Thread> threads = new ArrayList<>();
//        List<Exception> exceptions = Collections.synchronizedList(new ArrayList<>());
//
//        for (int i = 0; i < threadCount; i++) {
//            Thread t = new Thread(() -> {
//                try {
//                    latch.await(); // Wait for all threads to be ready
//                    bookingService.bookMovie(1L, 1L, Arrays.asList(1L, 2L));
//                } catch (Exception e) {
//                    exceptions.add(e);
//                }
//            });
//            threads.add(t);
//            t.start();
//        }
//
//        latch.countDown(); // Start all threads
//
//        for (Thread t : threads) {
//            t.join();
//        }
//
//
//        // Assert results, check for race conditions, etc.
//        System.out.println("Exceptions: " + exceptions.size());

    }
}