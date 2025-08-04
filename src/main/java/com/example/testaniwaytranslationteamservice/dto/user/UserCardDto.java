package com.example.testaniwaytranslationteamservice.dto.user;

import com.example.testaniwaytranslationteamservice.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserCardDto {
    private Long id;
    private String userName;

    public static UserCardDto toDto(User user) {
        return UserCardDto
                .builder()
                .id(user.getId())
                .userName(user.getUsername())
                .build();
    }
}
