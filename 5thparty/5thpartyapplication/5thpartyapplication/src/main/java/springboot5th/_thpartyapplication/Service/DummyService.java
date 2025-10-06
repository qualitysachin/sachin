package springboot5th._thpartyapplication.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springboot5th._thpartyapplication.Dto.DummyDto;
import springboot5th._thpartyapplication.Reposistory.DummyReposistory;
@Service
public class DummyService {
	
	@Autowired
	DummyReposistory dummyReposistory;
	
	
	public void Data(DummyDto[]d) {
		
		List <DummyDto>list=new ArrayList<DummyDto>();
		
		for(DummyDto v:d) {
			DummyDto dummyDto=new DummyDto();
			dummyDto.setId(v.getId());
			dummyDto.setName(v.getName());
			dummyDto.setEmail(v.getEmail());
			list.add(dummyDto);
			
			
			
		}
		dummyReposistory.saveAll(list);

		
	}

}
