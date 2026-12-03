import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionControllerDateGenerationTest {

    @Test
    void generatesMonthlyDatesThroughEndDateWithoutMonthEndDrift() {
        List<LocalDate> dates = TransactionController.generateDates(
                LocalDate.of(2024, 1, 31),
                LocalDate.of(2024, 4, 30));

        assertEquals(List.of(
                LocalDate.of(2024, 1, 31),
                LocalDate.of(2024, 2, 29),
                LocalDate.of(2024, 3, 31),
                LocalDate.of(2024, 4, 30)), dates);
    }

    @Test
    void generatesStartDateWhenRangeIsWithinOneMonth() {
        LocalDate start = LocalDate.of(2026, 5, 10);

        assertEquals(List.of(start),
                TransactionController.generateDates(start, LocalDate.of(2026, 5, 20)));
    }

    @Test
    void returnsNoDatesWhenEndDatePrecedesStartDate() {
        assertEquals(List.of(), TransactionController.generateDates(
                LocalDate.of(2026, 5, 10), LocalDate.of(2026, 5, 9)));
    }
}
