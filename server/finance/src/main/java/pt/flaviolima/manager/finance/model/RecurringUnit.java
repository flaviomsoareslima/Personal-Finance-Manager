package pt.flaviolima.manager.finance.model;

import java.time.Instant;
import java.time.ZoneOffset;

public enum RecurringUnit {
    DAILY,
    WEEKLY,
    MONTHLY;

    public Instant nextOccurrence(Instant occurrence) {
        return switch (this) {
            case DAILY -> occurrence.atZone(ZoneOffset.UTC).plusDays(1).toInstant();
            case WEEKLY -> occurrence.atZone(ZoneOffset.UTC).plusWeeks(1).toInstant();
            case MONTHLY -> occurrence.atZone(ZoneOffset.UTC).plusMonths(1).toInstant();
        };
    }
}
