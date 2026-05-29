package com.example.demo.model.dto.request;


import com.example.demo.model.entity.status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class requestDto {

    @NotBlank(message = "fullName không được để trống")
    private String fullName;
    @NotBlank(message = "disease không được để trống")
    private String disease;
    @NotNull(message = "treatmentFee không được null")
    @PositiveOrZero(message = "treatmentFee phải >= 0")
    private Double treatmentFee;
    @NotNull(message = "status không được null")
    private status status;
}
