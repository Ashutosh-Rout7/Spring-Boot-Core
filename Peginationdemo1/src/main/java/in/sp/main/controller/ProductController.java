package in.sp.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.sp.main.model.products;
import in.sp.main.service.ProductService;

@Controller
public class ProductController
{
	@Autowired
	private ProductService prservice;
	
	    @GetMapping("/")
	    public String home() 
	    {
	        return "index";  // index.html in templates (Thymeleaf will render it)
	    }
	
	@GetMapping("/products")
  public String getproductslist(@RequestParam(defaultValue = "1") int pageno,  Model model) throws Exception
  {
		int pagesize=5;
		int pageindex=pageno-1;
		
		//store these details inside pagable object:
		  Pageable pgble=PageRequest.of(pageindex, pagesize);
		
		  Page<products> productspage=prservice.getproductservice(pgble);
		   model.addAttribute("model_productpage",productspage.getContent());
		   model.addAttribute("model_currentpage",pageno);
			model.addAttribute("model_totalpages",productspage.getTotalPages());
			
			
	  return "view-all-products";
  }
}
