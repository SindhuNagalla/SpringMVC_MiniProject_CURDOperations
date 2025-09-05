
package com.nt.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.VO.ActorVO;
import com.nt.entity.ActorEntity;
import com.nt.repository.ActorRepository;

@Service
public class ActorEntityServiceImpl implements ActorEntityService {
	
	@Autowired
	private ActorRepository actorRepo;
	
	@Override
	public List<ActorVO> showAllActors() {
		List<ActorEntity> listEntities=actorRepo.findAll();
		
		List<ActorVO> listVO=new ArrayList();
		
		listEntities.forEach(entity->
		{
			ActorVO vo=new ActorVO();
			BeanUtils.copyProperties(entity, vo);
			listVO.add(vo);
		});
		return listVO;
	}

	@Override
	public String registerActor(ActorVO vo) {
		System.out.println(vo.toString()+"hello");
		//convert vo class object to entity class object
		ActorEntity entity=new ActorEntity();
		BeanUtils.copyProperties(vo, entity);
		entity.setCreatedBy(System.getProperty("os.name"));
		//use repo
		System.out.println(entity);
		int idVal=actorRepo.save(entity).getId();
		return "Actor obj is saved with the id value::"+idVal;
	}

	@Override
	public ActorVO showActorById(int id) {
		ActorEntity entity=actorRepo.findById(id).orElseThrow(()->new ActorNotFoundException("invalid id"));
		//convert entity class obj to vo class object
		ActorVO vo=new ActorVO();
		BeanUtils.copyProperties(entity, vo);
		return vo;
	}

	@Override
	public String UpdateActor(ActorVO vo) {
		ActorEntity entity=actorRepo.findById(vo.getId()).orElseThrow(()->new ActorNotFoundException("invalid id"));
		//convert VO object to entity object
		BeanUtils.copyProperties(vo, entity);
		//update the object
		actorRepo.save(entity);
		return vo.getId()+"Actor details are updated";
	}

	@Override
	public String deleteActor(int id) {
		ActorEntity entity=actorRepo.findById(id).orElseThrow(()->new ActorNotFoundException("invalid Id"));
		//delete the object
		actorRepo.delete(entity);
		return id+"Actor is deleted";
	}
	
	
}
