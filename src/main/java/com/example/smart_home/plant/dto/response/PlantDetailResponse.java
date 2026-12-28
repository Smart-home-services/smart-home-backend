package com.example.smart_home.plant.dto.response;

import java.time.OffsetDateTime;
import java.util.List;

public record PlantDetailResponse(
                String id,
                String name,
                HouseSummary house,
                String position,
                List<WateringLogSummary> wateringLogs) {
        public record HouseSummary(
                        String id,
                        String address) {
        }

        public record WateringLogSummary(
                        String id,
                        OffsetDateTime time,
                        String description) {
        }
}
