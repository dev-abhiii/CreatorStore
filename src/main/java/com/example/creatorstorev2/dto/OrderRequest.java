package com.example.creatorstorev2.dto;

import jakarta.persistence.Column;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {

    @Column(name= "customer_name")
    @NotBlank(message = "Customer name is required")
    private String customerName;

    @Column(name="customer_email")
    @Email(message = "Enter a valid email")
    @NotBlank(message = "Customer email is required")
    private String customerEmail;

    @NotEmpty(message = "Enter atleast 1 item")
    private List<@Valid OrderItemRequest> items;
}
