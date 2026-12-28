package com.green.board.users.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.green.board.users.dto.UserDto;
import com.green.board.users.mapper.UserMapper;

@Controller
@RequestMapping("/Users")
public class UserController {
	@Autowired
	private UserMapper userMapper;
	
	@RequestMapping("/WriteForm")
	public ModelAndView writeForm() {
		ModelAndView mv = new ModelAndView();
		mv.setViewName("/users/write");
		return mv;
		
	}
	
	@RequestMapping("/Write")
	public ModelAndView write(UserDto userDto) {
		System.out.println("userDto:"+userDto);
		// db에 저장:insert
		userMapper.insertUser(userDto);
		//조회페이지
		ModelAndView mv = new ModelAndView();
		mv.setViewName("redirect:/Users/List");
		return mv;
	}
	
	@RequestMapping("/List")
	public ModelAndView list() {
		List<UserDto> userList= userMapper.getUserList();
		
		ModelAndView mv = new ModelAndView();
		mv.addObject("userList",userList);
		mv.setViewName("/users/list");
		return mv;
		
	}
	
	@RequestMapping("/Delete")
	public ModelAndView delete(UserDto userDto) {
		//db에서 넘어온 userid로 삭제
		System.out.println(userDto);
		userMapper.deleteUser(userDto);
		ModelAndView mv = new ModelAndView();
		
		mv.setViewName("redirect:/Users/List");
		return mv;
	}
	
	@RequestMapping("/UpdateForm")
	public ModelAndView updateForm(UserDto userDto) {
		//넘어온 아이디로 수정할 자료를 검색
		System.out.println("수정 넘어온 값:"+userDto);
		UserDto user = userMapper.getUser(userDto);
		//검색한 자료를 model에 담는다.
		//담은 데이터를 가지고 update.jsp로 이동
		ModelAndView mv = new ModelAndView();
		System.out.println("수정 넘어온 값:"+user);
		mv.addObject("user",user);
		mv.setViewName("/users/update");
		return mv;
	}
	
	@RequestMapping("/Update")
	public ModelAndView update(UserDto userDto) {
		
		//넘어온 정보로 db를 수정
		userMapper.updateUser(userDto);
		System.out.println(userDto);
		//목록 조회
		ModelAndView mv = new ModelAndView();
		mv.setViewName("redirect:/Users/List");
		return mv;
	}
}
