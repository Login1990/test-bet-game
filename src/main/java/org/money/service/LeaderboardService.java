package org.money.service;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

import org.money.DTO.LeaderboardEntryDTO;
import org.money.enums.Timeframe;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class LeaderboardService {
    @Inject
    EntityManager em;

    public List<LeaderboardEntryDTO> getLeaderboard(Timeframe timeframe, int limit) {
        Instant startDate = getStartInstant(timeframe);
 
        StringBuilder query = new StringBuilder(
                "SELECT new org.money.DTO.LeaderboardEntryDTO(m.user.username, COUNT(m)) " +
                "FROM PlayerGame m WHERE m.betResult = WIN "
        );

        // Add timeframe filter if applicable
        if (startDate != null) {
            query.append("AND m.createdAt >= :startDate ");
        }

        query.append("GROUP BY m.user.username ORDER BY COUNT(m) DESC");

        var q = em.createQuery(query.toString(), LeaderboardEntryDTO.class);

        if (startDate != null) {
            q.setParameter("startDate", startDate);
        }

        q.setMaxResults(limit);

        return q.getResultList();
    }


    private Instant getStartInstant(Timeframe timeframe) {
        ZonedDateTime now = ZonedDateTime.now(ZoneOffset.UTC);
        System.out.println(now.toLocalDate().atStartOfDay(ZoneOffset.UTC));

        return switch (timeframe) {
            case DAILY -> now.toLocalDate().atStartOfDay(ZoneOffset.UTC).toInstant();
            case WEEKLY -> now.with(DayOfWeek.MONDAY).toLocalDate().atStartOfDay(ZoneOffset.UTC).toInstant();
            case MONTHLY -> now.with(TemporalAdjusters.firstDayOfMonth()).toLocalDate().atStartOfDay(ZoneOffset.UTC).toInstant();
            case ALL_TIME -> null;
        };
    }
}
