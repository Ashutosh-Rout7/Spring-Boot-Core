package in.sp.main.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.sp.main.model.products;

@Service
public class ProductService 
{
    public Page<products> getproductservice(Pageable pgble)  throws Exception //provide pageble
    {
        String url = "https://fakestoreapi.com/products";
        RestTemplate resttemp = new RestTemplate();

            String jsonstring = resttemp.getForObject(url, String.class);

            ObjectMapper mapper = new ObjectMapper();
            List<products> productslist = mapper.readValue(
                jsonstring,
                mapper.getTypeFactory().constructCollectionType(List.class, products.class)
            );

            //get pageble index and perform operations:
            int startindex=(int) pgble.getOffset(); //0
            int endindex=Math.min(startindex + pgble.getPageSize(),productslist.size());
             
             List<products> peginatedlist= productslist.subList(startindex, endindex);
            
            
            return new PageImpl<>(peginatedlist,pgble,productslist.size());

        }  
    }

