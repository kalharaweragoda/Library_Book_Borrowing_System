package edu.icet.ecom.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class BorrowEntity {

    @Id
    private String borrowId;
    private String borrowDate;
    private String dueDate;
    private String returnDate;
    private String status;

    @ManyToOne(cascade = CascadeType.ALL)
    private BookEntity bookEntity;

    @ManyToOne(cascade = CascadeType.MERGE)
    private UserEntity userEntity;

}
