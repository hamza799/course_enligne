package net.javaguides.springboot.springsecurity.service;

import java.util.List;

import net.javaguides.springboot.springsecurity.model.actionmessage;
import net.javaguides.springboot.springsecurity.web.dto.ActionMsgModel;



public interface ActionMessageService {

	
	public void saveActionmsg(ActionMsgModel actionmsg);
	
	public List<actionmessage> findallActionMessage();
}
