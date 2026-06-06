package com.medicology.notification.dto.request;

import jakarta.validation.constraints.Email;
import java.util.UUID;

public record EmailReminderRequest(
        UUID userId,
        @Email String email) {
}
