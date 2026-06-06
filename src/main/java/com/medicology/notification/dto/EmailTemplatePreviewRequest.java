package com.medicology.notification.dto;

public record EmailTemplatePreviewRequest(
        String recipientName,
        String headline,
        String message,
        String actionText,
        String actionUrl,
        String secondaryMessage,
        String supportEmail
) {
}
