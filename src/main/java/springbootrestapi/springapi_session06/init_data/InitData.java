package springbootrestapi.springapi_session06.init_data;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import springbootrestapi.springapi_session06.model.entity.Product;
import springbootrestapi.springapi_session06.repository.ProductRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
@Component
@RequiredArgsConstructor
public class InitData implements CommandLineRunner {
    private final ProductRepository productRepository;
    @Override
    public void run(String... args) throws Exception {
        if(productRepository.count()==0){
            List<Product> products = List.of(
                    new Product(null,"Dell Pro","Dell",2021, LocalDate.of(2021,9,21),500000d),
                    new Product(null,"Dell Pro X","Dell",2022, LocalDate.of(2022,10,25),1000000d),
                    new Product(null,"Dell Pro XS","Dell",2023, LocalDate.of(2023,11,22),15000000d),
                    new Product(null,"Dell Pro XS Max","Dell",2024, LocalDate.of(2024,12,17),20000000d)
            );
            productRepository.saveAll(products);
        }
    }
}
