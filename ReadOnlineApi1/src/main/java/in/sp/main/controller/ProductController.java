package in.sp.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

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
  public String getproductslist(Model model)
  {
		try
		{
		   List<products> prdlist=prservice.getproductservice();
		   model.addAttribute("model_products",prdlist);
			
		} catch (Exception e)
        {
			e.printStackTrace();
		}	
	  return "view-all-products";
  }
}
