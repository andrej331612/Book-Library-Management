package mk.ukim.finki.wp.lab.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Author {

    private Long id;
    private String name;
    private String surname;
    private String country;
    private String biography;

}
