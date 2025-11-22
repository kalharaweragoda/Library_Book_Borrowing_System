package edu.icet.ecom.model.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Borrow {

    private String borrowId;
    private String borrowDate;
    private String dueDate;
    private String returnDate;
    private String status;
}
