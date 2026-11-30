package harborview.rapanui.core.api.stockmarket;

import harborview.rapanui.kernel.dto.OptionPurchaseDTO;
import harborview.rapanui.kernel.error.Error;
import harborview.shared.functional.Either;

import java.util.List;

public interface StockMarketPort {
    Either<Error, List<OptionPurchaseDTO>> fetchPurchases(int purchaseType);
}
