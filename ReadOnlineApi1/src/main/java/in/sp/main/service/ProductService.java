package in.sp.main.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.sp.main.model.products;

@Service
public class ProductService 
{
    public List<products> getproductservice() 
    {
        String url = "https://fakestoreapi.com/products";
        RestTemplate resttemp = new RestTemplate();

        try {
            String jsonstring = resttemp.getForObject(url, String.class);

            ObjectMapper mapper = new ObjectMapper();
            List<products> productslist = mapper.readValue(
                jsonstring,
                mapper.getTypeFactory().constructCollectionType(List.class, products.class)
            );

            return productslist;

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>(); // return empty list if API fails
        }
    }
}
