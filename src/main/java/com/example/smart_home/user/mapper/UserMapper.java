package com.example.smart_home.user.mapper;

import org.mapstruct.Context;
import org.mapstruct.Mapper;

import com.example.smart_home.houses.entity.Houses;
import com.example.smart_home.user.dto.response.UserDetailResponse;
import com.example.smart_home.user.entity.Users;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDetailResponse toResponse(Users user, @Context String userId);

    default UserDetailResponse.HouseSummary toHouseSummary(Houses house, @Context String userId) {
        boolean isOwner = house.getCreatedBy().getId().equals(userId);
        return new UserDetailResponse.HouseSummary(house.getId(), house.getAddress(), isOwner);
    }
}
