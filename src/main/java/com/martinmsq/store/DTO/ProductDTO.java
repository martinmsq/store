package com.martinmsq.store.DTO;

import com.martinmsq.store.models.Dimensions;
import jakarta.persistence.Embedded;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {
    @Id
    private UUID id;

    @NotBlank
    private String title;

    private String description;

    @NotNull
    private BigDecimal price;

    @Embedded
    private Dimensions dimensions;

    private Integer stock;
    private String thumbnailUrl;
    private String fileUrl;
    private Long fileSize;
    private String format;
    private LocalDateTime createdAt;

    @NotNull
    private Boolean enabled;

    private List<CategoryDTO> categories;
}
