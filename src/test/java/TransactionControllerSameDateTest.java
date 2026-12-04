import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionControllerSameDateTest {

    @Test
    void generatesOneDateWhenEndDateIsToday() {
        LocalDate today = LocalDate.now();

        assertEquals(List.of(today), TransactionController.generateDates(today, today));
    }
}
