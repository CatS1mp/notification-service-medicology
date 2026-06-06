package com.medicology.notification.dto.request;

import java.time.LocalTime;

public record NotificationPreferenceRequest(
        Boolean emailEnabled,
        Boolean dailyReminderEnabled,
        LocalTime reminderTime) {
}
