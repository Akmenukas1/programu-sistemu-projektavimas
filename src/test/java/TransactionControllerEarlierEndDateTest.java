import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionControllerEarlierEndDateTest {

    @Test
    void generatesNoDatesWhenEndDateIsEarlierThanToday() {
        LocalDate today = LocalDate.now();

        assertEquals(List.of(),
                TransactionController.generateDates(today, today.minusDays(1)));
    }
}
