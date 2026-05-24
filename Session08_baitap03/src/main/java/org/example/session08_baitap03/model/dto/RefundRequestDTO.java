package org.example.session08_baitap03.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RefundRequestDTO {
    @NotBlank(message = "Mã giao dịch không được để trống")
    @Pattern(regexp = "^[A-Z0-9]{6,12}$", message = "Mã giao dịch không hợp lệ! Chỉ chấp nhận ký tự chữ hoa và số từ 6-12 ký tự.")
    private String transactionCode;

    @NotNull(message = "Số tiền hoàn không được để trống")
    @Min(value = 1, message = "Số tiền hoàn phải lớn hơn 0")
    private Double amount;
}