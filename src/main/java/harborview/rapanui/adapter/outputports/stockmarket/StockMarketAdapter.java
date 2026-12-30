package harborview.rapanui.adapter.outputports.stockmarket;

import harborview.rapanui.adapter.outputports.mybatis.mapper.CritterMapper;
import harborview.rapanui.core.application.common.Handler;
import harborview.rapanui.core.domain.repository.StockMarketRepository;
import harborview.rapanui.core.domain.stockmarket.stockoption.StockOptionPurchase;
import harborview.rapanui.core.domain.stockmarket.stockoption.StockOptionTicker;
import harborview.rapanui.core.domain.value.stockmarket.PurchaseType;
import harborview.rapanui.core.outputports.euronext.EuroNextPort;
import harborview.rapanui.kernel.dto.OptionPurchaseDTO;
import harborview.rapanui.kernel.dto.euronext.OptionPriceDTO;
import harborview.rapanui.kernel.error.Error;
import harborview.shared.functional.Either;
import org.apache.ibatis.session.SqlSession;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


@Component
@Profile({"dev","integration"})
public class StockMarketAdapter implements StockMarketRepository {
    protected final SqlSession session;
    private final EuroNextPort euroNextPort;

    public StockMarketAdapter (SqlSession session, EuroNextPort euroNextPort) {
        this.session = session;
        this.euroNextPort = euroNextPort;
    }

    @Override
    public Either<Error, OptionPriceDTO> findOption(StockOptionTicker ticker) {
        return null;
    }

    @Override
    public Either<Error, List<StockOptionPurchase>> readAllCrittersByPurchaseType(PurchaseType purchaseType) {
        var mapper = session.getMapper(CritterMapper.class);
        return Handler.handleQuery(() -> mapper.activePurchasesWithCrittersDev(purchaseType.value()));
    }

    @Override
    public Either<Error, List<OptionPurchaseDTO>> findAllCrittersByPurchaseType(PurchaseType purchaseType) {
        var mapper = session.getMapper(CritterMapper.class);

        var purchases = Handler.handleQuery(() -> mapper.activePurchasesWithCrittersDev(purchaseType.value()));

        if (purchases.isLeft()) {
            return Either.left(purchases.getLeft());
        }

        var result = new ArrayList<OptionPurchaseDTO>();

        for (var p : purchases.getRight()) {
            result.add(new OptionPurchaseDTO(p));
        }

        return Either.right(result);
    }
}
