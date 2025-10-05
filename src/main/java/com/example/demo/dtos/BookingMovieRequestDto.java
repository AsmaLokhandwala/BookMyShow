package com.example.demo.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BookingMovieRequestDto {

    private Long userId;
    private List<Long> showSeatsId;
    private Long showId;

}
