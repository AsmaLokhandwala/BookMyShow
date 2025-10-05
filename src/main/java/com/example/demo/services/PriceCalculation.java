package com.example.demo.services;

import com.example.demo.models.SeatType;
import com.example.demo.models.Show;
import com.example.demo.models.ShowSeat;
import com.example.demo.models.ShowSeatType;
import com.example.demo.repository.ShowSeatRepository;
import com.example.demo.repository.ShowSeatTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PriceCalculation {
    private ShowSeatTypeRepository showSeatTypeRepository;

    public PriceCalculation(ShowSeatTypeRepository showSeatTypeRepository) {
        this.showSeatTypeRepository = showSeatTypeRepository;
    }
    public Long calculatePrice(List<ShowSeat> showSeat, Show show)
    {
         /*
        show_seatType table

        Show_id       SeatType_id         price
        1             1              150
        1             2              200
        1             3              300
        2             1              160
        2........
        ...
        ...

         */
        List<ShowSeatType> showSeatTypes = showSeatTypeRepository.findAllByShow(show);
        long price = 0;
        //know each seat type array and add it in price

        for(ShowSeat showSeats : showSeat)
        {
            //know the type of the seat
            SeatType seatType = showSeats.getSeat().getSeatType();
            //1,showId = 1
            for(ShowSeatType showSeatType : showSeatTypes)
            {
                price = price + showSeatType.getPrice();
                break;
            }

        }
        return price;
    }
}
