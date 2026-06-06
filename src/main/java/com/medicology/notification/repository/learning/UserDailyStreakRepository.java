package com.medicology.notification.repository.learning;

import com.medicology.notification.entity.UserDailyStreak;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDailyStreakRepository extends JpaRepository<UserDailyStreak, UUID> {
}
