package com.xpansiv.virogenerator.service;

import com.xpansiv.virogenerator.dto.GeneratorDTO;
import com.xpansiv.virogenerator.dto.XpansivApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class XpansivApiService {

    private final WebClient webClient;

    @Value("${xpansiv.api.generators-endpoint:/v1/generators/search}")
    private String generatorsEndpoint;

    @Autowired
    public XpansivApiService(WebClient xpansivWebClient) {
        this.webClient = xpansivWebClient;
    }

    /**
     * Fetch generators from the Xpansiv API
     */
    public List<GeneratorDTO> fetchGeneratorsFromApi() {
        log.info("Fetching generators from Xpansiv API: {}", generatorsEndpoint);

        try {
            XpansivApiResponse response = webClient
                    .get()
                    .uri(generatorsEndpoint)
                    .retrieve()
                    .bodyToMono(XpansivApiResponse.class)
                    .block();

            if (response != null) {
                // Try different possible field names for the generators list
                if (response.getGenerators() != null) {
                    log.info("Successfully fetched {} generators", response.getGenerators().size());
                    return response.getGenerators();
                } else if (response.getData() != null) {
                    log.info("Successfully fetched {} generators", response.getData().size());
                    return response.getData();
                } else if (response.getResults() != null) {
                    log.info("Successfully fetched {} generators", response.getResults().size());
                    return response.getResults();
                }
            }

            log.warn("No generators found in API response");
            return new ArrayList<>();

        } catch (Exception e) {
            log.error("Error fetching generators from Xpansiv API: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to fetch generators from Xpansiv API", e);
        }
    }

    /**
     * Fetch generators with pagination support
     */
    public List<GeneratorDTO> fetchGeneratorsFromApi(int page, int pageSize) {
        log.info("Fetching generators from Xpansiv API (page: {}, size: {})", page, pageSize);

        try {
            XpansivApiResponse response = webClient
                    .get()
                    .uri(uriBuilder -> uriBuilder
                            .path(generatorsEndpoint)
                            .queryParam("page", page)
                            .queryParam("pageSize", pageSize)
                            .build())
                    .retrieve()
                    .bodyToMono(XpansivApiResponse.class)
                    .block();

            if (response != null && response.getGenerators() != null) {
                log.info("Successfully fetched {} generators", response.getGenerators().size());
                return response.getGenerators();
            }

            return new ArrayList<>();

        } catch (Exception e) {
            log.error("Error fetching generators from Xpansiv API: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to fetch generators from Xpansiv API", e);
        }
    }
}
