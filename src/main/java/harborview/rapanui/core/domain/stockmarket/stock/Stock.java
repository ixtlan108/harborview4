package harborview.rapanui.core.domain.stockmarket.stock;

public class Stock {

    private final Ticker ticker;
    private Price price;


    public Stock(Ticker ticker) {
        this.ticker = ticker;
    }

    public Ticker getTicker() {
        return ticker;
    }

    public Price getPrice() {
        return price;
    }

    public void setPrice(Price price) {
        this.price = price;
    }
}
