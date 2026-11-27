package ua.edu.nuos.bk9_lab6_server.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CarDto implements Serializable {
    Integer id;

    @NotBlank
    @Size(max = 50)
    String brand;

    @NotBlank
    @Size(max = 50)
    String model;

    @NotNull
    @Min(1886)
    @Max(2100)
    Integer productionYear;

    @NotBlank
    @Size(max = 30)
    String fuelType;

    @Size(max = 30)
    String color;

    @NotNull
    @PositiveOrZero
    Integer mileage;

    @NotNull
    @DecimalMin("0.0")
    BigDecimal price;
}
