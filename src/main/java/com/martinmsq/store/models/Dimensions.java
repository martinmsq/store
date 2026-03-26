package com.martinmsq.store.models;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dimensions {
    private Double width;
    private Double height;
    private Double depth;

    @Enumerated(EnumType.STRING)
    private Unit unit;
}
