package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Seat extends BaseModel{
    private String number;  //eg 12B -> 12 - row, B - column

    @Enumerated(EnumType.ORDINAL)
    private SeatType seatType;

}
