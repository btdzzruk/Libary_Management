package com.example.library.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BorrowRequest {

    @NotBlank(message = "Căn cước công dân không được để trống !")
    @Pattern(regexp = "^[0-9]{12}$", message = "CCCD phải có 12 chữ số !")
    private String cccd;

    @NotBlank(message = "Mã sách không được để trống !")
    private String bookCode;
}
