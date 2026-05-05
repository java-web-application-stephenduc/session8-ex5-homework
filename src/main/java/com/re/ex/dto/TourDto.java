package com.re.ex.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
@Data
@TourDateConstraint
public class TourDto {

    @Pattern(regexp = "^(VN_|INT_)\\d{5}$", message = "Mã Tour phải bắt đầu bằng VN_ hoặc INT_ và theo sau bởi 5 chữ số")
    private String tourCode;

    @NotNull(message = "Ngày khởi hành không được để trống")
    @FutureOrPresent(message = "Ngày khởi hành phải từ hôm nay trở đi")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @NotNull(message = "Ngày kết thúc không được để trống")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @Min(value = 1, message = "Giá người lớn phải lớn hơn 0")
    private double adultPrice;

    @Min(value = 1, message = "Giá trẻ em phải lớn hơn 0")
    private double childPrice;


}
