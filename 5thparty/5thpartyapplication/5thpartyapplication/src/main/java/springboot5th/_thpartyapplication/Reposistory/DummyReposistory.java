package springboot5th._thpartyapplication.Reposistory;

import org.springframework.data.jpa.repository.JpaRepository;

import springboot5th._thpartyapplication.Dto.DummyDto;

public interface DummyReposistory extends JpaRepository<DummyDto, Integer> {
	

}
