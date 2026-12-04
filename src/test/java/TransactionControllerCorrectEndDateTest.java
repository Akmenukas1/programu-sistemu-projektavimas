import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionControllerCorrectEndDateTest {

    @Test
    void generatesDatesThroughValidFutureEndDate() {
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusMonths(2);

        assertEquals(List.of(today, today.plusMonths(1), endDate),
                TransactionController.generateDates(today, endDate));
    }

    @Test
    void generatesFebruaryDateWhenStartDayIsThirtyOne() {
        assertEquals(List.of(
                        LocalDate.of(2026, 1, 31),
                        LocalDate.of(2026, 2, 28)),
                TransactionController.generateDates(
                        LocalDate.of(2026, 1, 31),
                        LocalDate.of(2026, 2, 28)));
    }

    @Test
    void preservesMonthEndAcrossLeapYearDates() {
        assertEquals(List.of(
                        LocalDate.of(2024, 1, 31),
                        LocalDate.of(2024, 2, 29),
                        LocalDate.of(2024, 3, 31),
                        LocalDate.of(2024, 4, 30)),
                TransactionController.generateDates(
                        LocalDate.of(2024, 1, 31),
                        LocalDate.of(2024, 4, 30)));
    }
}
