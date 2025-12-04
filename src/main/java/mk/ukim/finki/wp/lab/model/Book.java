package mk.ukim.finki.wp.lab.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {

    private Long id;
    private String title;
    private String genre;
    private double averageRating;
    private Author author;

}


