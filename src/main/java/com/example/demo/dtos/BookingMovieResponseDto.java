package com.example.demo.dtos;

import lombok.Getter;
import lombok.Setter;
import com.example.demo.models.ResponseStatus;
import com.example.demo.models.Ticket;


@Getter
@Setter
public class BookingMovieResponseDto {
    //send the ticket
    private Ticket ticket;
    private ResponseStatus responseStatus;
}
