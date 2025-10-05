package com.example.demo.controller;

import com.example.demo.dtos.BookingMovieRequestDto;
import com.example.demo.dtos.BookingMovieResponseDto;
import com.example.demo.models.ResponseStatus;
import com.example.demo.models.Ticket;
import org.springframework.stereotype.Controller;

import com.example.demo.services.BookingService;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

@Controller
public class BookingController {

    //takes Booking Request dto
    // returns Booking Response dto
    private BookingService bookingService;

    //constructor injection
    public BookingController(BookingService bookingService)
    {

        this.bookingService = bookingService;
    }

    public BookingMovieResponseDto bookMovie(BookingMovieRequestDto bookingMovieRequestDto)
    {
        BookingMovieResponseDto bookingMovieResponseDto = new BookingMovieResponseDto();

        try {
            Ticket ticket = bookingService.bookMovie(bookingMovieRequestDto.getUserId(),
                    bookingMovieRequestDto.getShowId(),
                    bookingMovieRequestDto.getShowSeatsId());

            bookingMovieResponseDto.setResponseStatus(ResponseStatus.SUCCESS);
            bookingMovieResponseDto.setTicket(ticket);
            return bookingMovieResponseDto;
        }
        catch(Exception e)
        {
            bookingMovieResponseDto.setResponseStatus(ResponseStatus.FAILURE);
            return bookingMovieResponseDto;
        }
    }

    //Testing bookingServicce multi threading

//    public void testMultithreadingBookingService(int threadcnt,Long userId,Long showId,List<Long> seatIds) throws InterruptedException
//    {
//        CountDownLatch countDownLatch = new CountDownLatch(threadcnt);
//        List<Thread> threads = new ArrayList<>();
//
//        for(int i = 0;i<threadcnt;i++)
//        {
//            Thread t = new Thread(() -> {
//                try {
//                    countDownLatch.await();
//                    bookingService.bookMovie(userId, showId, seatIds);
//                } catch (Exception e) {
//                    System.out.println("Exception in thread: " + e.getMessage());
//                }
//            },"BookingThread-" + i);
//            threads.add(t);
//            t.start();
//        }
//        countDownLatch.countDown(); // Start all threads
//
//        for (Thread t : threads) {
//            t.join();
//        }
//        System.out.println("All booking threads finished.");
//    }
}
