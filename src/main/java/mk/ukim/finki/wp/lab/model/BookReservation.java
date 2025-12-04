package mk.ukim.finki.wp.lab.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookReservation {

    private String bookTitle;
    private String readerName;
    private String readerAddress;
    private Long numberOfCopies;

}