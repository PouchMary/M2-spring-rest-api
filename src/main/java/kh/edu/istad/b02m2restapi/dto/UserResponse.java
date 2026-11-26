
package kh.edu.istad.b02m2restapi.dto;

import java.util.UUID;

public record UserResponse(
        String name,
        UUID id,
        Boolean isActive
) {
}
