package harborview.rapanui.core.domain.repository;

import harborview.rapanui.core.domain.stockmarket.stockoption.StockOptionPurchase;
import harborview.rapanui.core.domain.stockmarket.stockoption.StockOptionTicker;
import harborview.rapanui.core.domain.value.stockmarket.PurchaseType;
import harborview.rapanui.kernel.dto.OptionPurchaseDTO;
import harborview.rapanui.kernel.dto.euronext.OptionPriceDTO;
import harborview.rapanui.kernel.error.Error;
import harborview.shared.functional.Either;

import java.util.List;

public interface StockMarketRepository {
    Either<Error, OptionPriceDTO> findOption(StockOptionTicker ticker);
    Either<Error, List<StockOptionPurchase>> readAllCrittersByPurchaseType(PurchaseType purchaseType);
    Either<Error,List<OptionPurchaseDTO>> findAllCrittersByPurchaseType(PurchaseType purchaseType);
}
