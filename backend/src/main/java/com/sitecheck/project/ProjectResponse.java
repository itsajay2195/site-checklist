package com.sitecheck.project;

import java.util.UUID;

public record ProjectResponse(UUID id, String name, String address, Double latitude, Double longitude,
        int floorCount) {

    static ProjectResponse from(Project p) {
        return new ProjectResponse(p.getId(), p.getName(), p.getAddress(), p.getLatitude(), p.getLongitude(),
                p.getFloorCount());
    }
}
