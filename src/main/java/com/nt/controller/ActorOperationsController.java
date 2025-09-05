package com.nt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nt.VO.ActorVO;
import com.nt.service.ActorEntityService;

@Controller
public class ActorOperationsController {
	
	@Autowired
	private ActorEntityService actorService;
	
	@GetMapping("/")
	public String showHomePage()
	{
		return "welcome";
	}
	
	@GetMapping("/report")
	public String showReport(Map<String,Object> map)
	{
		List<ActorVO> list=actorService.showAllActors();
		map.put("listVO", list);
		return "show_report";
	}
	
	@GetMapping("/register")
	public String showAddActorFormPage(@ModelAttribute("actor11") ActorVO vo)
	{
		System.out.println("ActorOperationsController.showAddActorFormPage()"+vo);
		
		return "register_actor_form";
	}
	
	@PostMapping("/register")
	public String registerActor(RedirectAttributes attrs,@ModelAttribute("actor11") ActorVO vo)
	{
		//use service
		System.out.println(vo+"Actor service class register method");
		String msg=actorService.registerActor(vo);
		//List<ActorVO> listVO=actorService.showAllActors();
		//keep the results in model attributes
		attrs.addFlashAttribute("resultMsg", msg);
		
		//return LVN
		return "redirect:report";
	}
	
	@GetMapping("/edit")
	public String showEditActorFormPage(@RequestParam("no")int id,@ModelAttribute("actor11") ActorVO vo)
	{
		ActorVO vo1=actorService.showActorById(id);
		BeanUtils.copyProperties(vo1, vo); 
		//return LVN
		return "edit_actor_form";
	}
	
	@PostMapping("/edit")
	public String editActor(@ModelAttribute("actor")ActorVO vo,RedirectAttributes attrs)
	{
		//use the service
		String msg=actorService.UpdateActor(vo);
		//keep the results in model attrbutes
		attrs.addFlashAttribute("resultMsg",msg);
		return "redirect:report";
	}
	
	@GetMapping("/remove")
	public String removeActorById(@RequestParam("no") int id,RedirectAttributes attrs)
	{
		try {
		//use service
		String msg=actorService.deleteActor(id);
		//keep result in model attribute
		attrs.addFlashAttribute("resultMsg", msg);
		//redirect the request
		return "redirect:report";
		}
		catch(Exception e)
		{
			//add error message as the flash attribute
			attrs.addFlashAttribute("resultMsg",e.getMessage());
			return "redirect:report";
		}
	}
}
