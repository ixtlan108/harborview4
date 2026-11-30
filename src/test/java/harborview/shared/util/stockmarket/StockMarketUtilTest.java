package harborview.shared.util.stockmarket;

import harborview.shared.dto.OptionType;
import harborview.stockmarket.stockoption.StockOptionUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static harborview.shared.dto.OptionType.CALL;
import static harborview.shared.dto.OptionType.PUT;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.stream.Stream;

public class StockMarketUtilTest {

    private static StockMarketUtil.OptionInfo ci(String ticker, int year, int month, int dayOfMonth, int strike,  OptionType ot) {
        return new StockMarketUtil.OptionInfo(ticker, LocalDate.of(year, month, dayOfMonth), strike, ot);
    }

    private static Stream<Arguments> optionSeriesSource() {
        return Stream.of(
                Arguments.of("EQNR 18DEC26 460C", ci("EQNR", 2026, 12, 18, 460, CALL))
        );
    }

    @ParameterizedTest
    @MethodSource("optionSeriesSource")

    void test_parse_option_ticker(String ticker, StockMarketUtil.OptionInfo expected) {

        var sut = StockMarketUtil.optionInfoFor(ticker);
        assertEquals(expected, sut);

    }

}
