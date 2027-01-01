package harborview.rapanui.core.application.handler.stockmarket;

import harborview.rapanui.core.inputports.stockmarket.StockMarketPort;
import harborview.rapanui.core.domain.repository.StockMarketRepository;
import harborview.rapanui.core.domain.stockmarket.stockoption.StockOptionPurchase;
import harborview.rapanui.core.domain.value.stockmarket.PurchaseType;
import harborview.rapanui.kernel.dto.OptionPurchaseDTO;
import harborview.rapanui.kernel.error.Error;
import harborview.shared.annotation.ApplicationService;
import harborview.shared.functional.Either;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationService
@Component
public class StockMarketHandler implements StockMarketPort  {

    private final StockMarketRepository repository;

    public StockMarketHandler(StockMarketRepository repository) {
        this.repository = repository;
    }

    @Override
    public Either<Error, List<OptionPurchaseDTO>> fetchPurchases(int purchaseType) {
        var pt = new PurchaseType(purchaseType);
        var result = repository.readAllCrittersByPurchaseType(pt);

        if (result.isLeft()) {
            return Either.left(result.getLeft());
        }
        else {
            var dto = toDto(result.getRight());
            return Either.right(dto);
        }
    }

    @Override
    public Either<Error, OptionPurchaseDTO> findOption(int oid) {
        return null;
    }

    private static OptionPurchaseDTO toDto(StockOptionPurchase purchase) {
        return new OptionPurchaseDTO(purchase);
    }

    private static List<OptionPurchaseDTO> toDto(List<StockOptionPurchase> purchases) {
        var result = purchases.stream().map(StockMarketHandler::toDto).collect(Collectors.toList());
        return result;
    }

}
