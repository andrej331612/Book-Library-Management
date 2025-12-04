package mk.ukim.finki.wp.lab.controller;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.wp.lab.model.BookReservation;
import mk.ukim.finki.wp.lab.repository.BookReservationRepository;
import mk.ukim.finki.wp.lab.service.BookReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/bookReservation")
public class BookReservationController {

    private final BookReservationService reservationService;
    private final BookReservationRepository reservationRepository;

    public BookReservationController(BookReservationService reservationService, BookReservationRepository reservationRepository) {
        this.reservationService = reservationService;
        this.reservationRepository = reservationRepository;
    }

    @PostMapping
    public String placeReservation(@RequestParam String bookTitle,
                                   @RequestParam String readerName,
                                   @RequestParam String readerAddress,
                                   @RequestParam int numCopies,
                                   HttpServletRequest request,
                                   Model model) {

        String clientIp = request.getRemoteAddr();
        BookReservation reservation = reservationService.placeReservation(bookTitle, readerName, readerAddress, numCopies);

        model.addAttribute("reservation", reservation);
        model.addAttribute("clientIp", clientIp);

        return "reservationConfirmation";
    }
}