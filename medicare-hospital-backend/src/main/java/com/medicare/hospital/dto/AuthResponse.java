
package com.medicare.hospital.dto;

import com.medicare.hospital.entity.RoleName;

public record AuthResponse(
        String token,
        String tokenType,
        String username,
        RoleName role,
        String message
) {}
