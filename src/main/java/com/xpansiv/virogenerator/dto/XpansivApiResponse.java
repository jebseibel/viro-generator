package com.xpansiv.virogenerator.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class XpansivApiResponse {

    private List<GeneratorDTO> generators;

    private Integer total;

    private Integer page;

    private Integer pageSize;

    // Alternative field names that might be used
    private List<GeneratorDTO> data;

    private List<GeneratorDTO> results;
}
