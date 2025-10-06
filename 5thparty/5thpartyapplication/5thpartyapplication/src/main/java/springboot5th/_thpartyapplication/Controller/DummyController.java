package springboot5th._thpartyapplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import springboot5th._thpartyapplication.Dto.DummyDto;
import springboot5th._thpartyapplication.Service.DummyService;
@RestController
public class DummyController {
	
	@Autowired
	DummyService dummyService;
	
	@PostMapping("/a")
	public String abc() {
		
		RestTemplate restTemplate=new RestTemplate();
		DummyDto[] d=restTemplate.getForObject( "https://jsonplaceholder.typicode.com/users", DummyDto[].class);
		
		dummyService.Data(d);
		return "data saved";
		
	}

}
