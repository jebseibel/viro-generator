package com.xpansiv.virogenerator.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GeneratorDTO {

    private Long id;

    @JsonProperty("external_id")
    private String externalId;

    private String name;

    private String type;

    private String technology;

    private Double capacity;

    @JsonProperty("capacity_unit")
    private String capacityUnit;

    private String country;

    private String state;

    private String city;

    private String address;

    private Double latitude;

    private Double longitude;

    private String status;

    @JsonProperty("registry_id")
    private String registryId;

    @JsonProperty("certification_status")
    private String certificationStatus;

    private String description;

    @JsonProperty("commission_date")
    private LocalDateTime commissionDate;

    @JsonProperty("created_at")
    private LocalDateTime createdAt;

    @JsonProperty("updated_at")
    private LocalDateTime updatedAt;
}
