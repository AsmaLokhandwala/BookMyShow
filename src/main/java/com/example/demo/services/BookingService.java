package com.example.demo.services;

import com.example.demo.exception.SeatsNoLongerAvailableException;
import com.example.demo.exception.ShowNotFoundException;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.models.*;
import com.example.demo.repository.ShowRepository;
import com.example.demo.repository.ShowSeatRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

//Applying synchronisation

@Service
@Transactional(isolation = Isolation.SERIALIZABLE)
public class BookingService {
    //here DTOS are not neded
    //DTOs are for controller

    private ShowRepository showRepository;
    private UserRepository userRepository;
    private ShowSeatRepository showSeatRepository;
    private PriceCalculation priceCalculation;

    public BookingService(UserRepository userRepository,
                          ShowRepository showRepository,
                          ShowSeatRepository showSeatRepository,
                          PriceCalculation priceCalculation) {
        this.showRepository = showRepository;
        this.userRepository = userRepository;
        this.showSeatRepository = showSeatRepository;
        this.priceCalculation = priceCalculation;
    }

    public Ticket bookMovie(Long userId, Long showId,
                            List<Long> showSeatIds)
    {

        //1 : Validate the user

        Optional<User> optionalUser = userRepository.findById(userId);

        if(optionalUser.isEmpty())
        {
            throw new UserNotFoundException("User with id " + userId + " not found");
        }

        User user = optionalUser.get();

        //2. get the show and check if its available or not

        Optional<Show> optionalShow = showRepository.findById(showId);

        if(optionalShow.isEmpty())
        {
            throw new ShowNotFoundException("Show with id " + showId + " not found");
        }

        Show show = optionalShow.get();

        //List of seats selected by the user for that particular show - showseat
        //get from the show seat repository
        List<ShowSeat> showSeats = showSeatRepository.findAllById(showSeatIds);

        //check for some mismatch of seatIds in the db, invalid seatIds
        if(showSeats.size() != showSeatIds.size())
        {
            throw new SeatsNoLongerAvailableException("Seats with id " + showSeatIds.size() + " not available");
        }
        //for seats avaialable, block them
        //apply synchronisation so that other user does not book it while we are booking
        for(ShowSeat showSeat:showSeats)
        {
            if(showSeat.getShowSeatStatus().equals(ShowSeatStatus.AVAILABLE))
            {
                //block the seats
                showSeat.setShowSeatStatus(ShowSeatStatus.BLOCKED);
                //save it in db
                showSeatRepository.save(showSeat);
            }
            else
            {
                throw new RuntimeException("Sorry something went wrong");
            }
        }

        //create a ticket

        Ticket ticket =  new Ticket();
        ticket.setUser(user);
        ticket.setTicketStatus(TicketStatus.PENDING);
        ticket.setShowSeats(showSeats);
        ticket.setAmount(priceCalculation.calculatePrice(showSeats,show));


        //start the payment flow

        //once the payment is done, or it failed
        //call the payment service
        //come back and change the seat status
        //if payment failed => change all seat status to available
        //else change to booked

        return ticket;
    }
}
