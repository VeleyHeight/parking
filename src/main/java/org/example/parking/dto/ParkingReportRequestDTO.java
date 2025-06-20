package org.example.parking.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ParkingReportRequestDTO(@NotNull(message = "Время заезда машин не должно быть пустым") LocalDate start_date,
                                      @NotNull(message = "Время выезда машин не должно быть пустым") LocalDate end_date) {
}
