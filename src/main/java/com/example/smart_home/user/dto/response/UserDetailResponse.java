package com.example.smart_home.user.dto.response;

import java.util.List;

public record UserDetailResponse (
    String id,
    String email,
    String name,
    String phoneNumber,
    String avatar,
    boolean active,
    List<HouseSummary> houses
) {
    public record HouseSummary (
        String id,
        String address,
        boolean isOwner
    ){}
}