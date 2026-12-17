package harborview.rapanui.core.inputports.critter.usecase;

import harborview.rapanui.core.inputports.critter.query.FetchCrittersQuery;
import harborview.rapanui.kernel.dto.OptionPurchaseDTO;
import harborview.rapanui.kernel.error.Error;
import harborview.shared.functional.Either;

import java.util.List;

public interface FetchCrittersUseCase {
    Either<Error, List<OptionPurchaseDTO>> handle(FetchCrittersQuery query);
}
