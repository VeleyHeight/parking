package org.example.parking.models.Enum;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum CarType {
    CAR("Легковой"), TRUCK("Грузовой"), MOTORCYCLE("Мотоцикл"), BUS("Автобус");
    private final String displayName;
}
