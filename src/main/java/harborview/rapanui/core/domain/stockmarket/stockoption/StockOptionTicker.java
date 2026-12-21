package harborview.rapanui.core.domain.stockmarket.stockoption;

import harborview.rapanui.core.domain.stockmarket.stock.Ticker;
import harborview.shared.dto.Month;
import harborview.shared.dto.OptionType;
import harborview.shared.functional.Either;
import harborview.rapanui.kernel.error.Error;
import harborview.shared.util.stockmarket.StockMarketUtil;

import java.time.LocalDate;

public class StockOptionTicker {

    private final OptionType optionType;
    private final Ticker stockTicker;
    private final int year;
    private final Month month;
    private String stockMarketTicker;
    private LocalDate thirdFriday;

    private StockOptionTicker(Ticker stockTicker,
                              OptionType optionType,
                              int year,
                              Month month) {
        this.stockTicker = stockTicker;
        this.optionType = optionType;
        this.year = year;
        this.month = month;
    }


    public static Either<Error, StockOptionTicker> create(Ticker stockTicker, OptionType ot, int year, Month month) {
        return Either.right(new StockOptionTicker(stockTicker,ot,year,month));
    }

    public LocalDate getThirdFriday() {
        if (thirdFriday == null) {
            thirdFriday = StockMarketUtil.thirdFriday(year,month.getIndex());
        }
        return thirdFriday;
    }

    public OptionType getOptionType() {
        return optionType;
    }

    public String getStockMarketTicker() {
        if (stockMarketTicker == null) {
            stockMarketTicker = "NA";
        }
        return stockMarketTicker;
    }

    public Ticker getStockTicker() {
        return stockTicker;
    }

    public int getYear() {
        return year;
    }

    public Month getMonth() {
        return month;
    }
}
