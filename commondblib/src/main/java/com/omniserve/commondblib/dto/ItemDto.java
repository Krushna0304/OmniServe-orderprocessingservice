package com.omniserve.commondblib.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemDto {

    @NotBlank(message = "Item ID is required.")
    private String itemId;

    @NotBlank(message = "Item name is required.")
    @Size(max = 100, message = "Item name must not exceed 100 characters.")
    private String itemName;

    @NotBlank(message = "Item description is required.")
    @Size(max = 500, message = "Item description must not exceed 500 characters.")
    private String itemDescription;

    @NotNull(message = "Item price is required.")
    @Positive(message = "Item price must be greater than zero.")
    private Double itemPrice;

    @NotBlank(message = "Item image URL is required.")
    @Pattern(
            regexp = "^(https?|ftp)://[^\\s/$.?#].[^\\s]*$",
            message = "Item image URL must be a valid URL."
    )
    private String itemImgUrl;
}

