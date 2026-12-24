package harborview.rapanui.adapter.outputports.euronext;

import harborview.rapanui.core.domain.stockmarket.stock.Ticker;
import harborview.rapanui.core.outputports.euronext.EuroNextPort;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.test.ApplicationModuleTest;

import static org.springframework.modulith.test.ApplicationModuleTest.BootstrapMode.ALL_DEPENDENCIES;

//@SpringBootTest

@ApplicationModuleTest(mode = ALL_DEPENDENCIES)
public class EuroNextAdapterIntegrationTest {

    @Autowired
    private EuroNextPort port;


    @Test
    void test_find_all_options() {

        var ticker = Ticker.create("NHY");

        var options = port.findAllOptions(ticker.getRight());

        Assertions.assertTrue(options.isRight());

        var result = options.get();

        Assertions.assertNotNull(result.prices());



    }
}
