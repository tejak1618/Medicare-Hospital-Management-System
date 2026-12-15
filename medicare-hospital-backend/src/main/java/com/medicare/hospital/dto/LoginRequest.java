
package com.medicare.hospital.dto;

import com.medicare.hospital.entity.RoleName;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LoginRequest(

        @NotBlank
        String username,

        @NotBlank
        String password,

        @NotNull
        RoleName role

) {}
