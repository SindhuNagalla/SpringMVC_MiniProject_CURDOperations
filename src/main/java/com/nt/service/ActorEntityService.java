package com.nt.service;

import java.util.List;
import com.nt.VO.ActorVO;

public interface ActorEntityService {
	
	public List<ActorVO> showAllActors();
	
	public String registerActor(ActorVO vo);
	
	public ActorVO showActorById(int id);
	
	public String UpdateActor(ActorVO vo);
	
	public String deleteActor(int id);
}
