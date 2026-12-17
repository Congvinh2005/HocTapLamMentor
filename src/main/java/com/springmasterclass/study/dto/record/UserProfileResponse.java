package com.springmasterclass.study.dto.record;

import java.util.List;

public record UserProfileResponse(
        String username,
        List<String> authorities,
        List<String> roles
) {
}
