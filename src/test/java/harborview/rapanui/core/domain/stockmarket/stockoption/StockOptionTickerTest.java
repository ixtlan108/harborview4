package harborview.rapanui.core.domain.stockmarket.stockoption;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StockOptionTickerTest {

    @Test
    void test_create_ticker_valid () {
        var tickStr = "EQNR 18DEC26 440C";

        var ticker = StockOptionTicker.create(tickStr);

        assertNotNull(ticker);
        assertTrue(ticker.isRight());

    }
}
