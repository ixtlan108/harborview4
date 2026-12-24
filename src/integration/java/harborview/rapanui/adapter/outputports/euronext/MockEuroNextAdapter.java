package harborview.rapanui.adapter.outputports.euronext;

import harborview.rapanui.core.domain.stockmarket.stock.Ticker;
import harborview.rapanui.core.outputports.euronext.EuroNextPort;
import harborview.rapanui.kernel.dto.euronext.OptionPricesDTO;
import harborview.rapanui.kernel.error.Error;
import harborview.shared.functional.Either;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


@Profile("integration")
@Component
public class MockEuroNextAdapter implements EuroNextPort {

    private final EuroNextAdapter adapter = new EuroNextAdapter(0);

    @Override
    public Either<Error, OptionPricesDTO> findAllOptions(Ticker ticker) {
        try {
            var path = Path.of("src/integration/resources/euronext/NHY.json");
            var json = Files.readString(path);
            return adapter.parseJson(json);

        } catch (IOException e) {
            return Either.left(new Error.BusinessError(e.getMessage()));
        }
    }
}
