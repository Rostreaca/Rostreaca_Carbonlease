package com.kh.notice.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kh.common.ResponseData;
import com.kh.notice.model.service.NoticeService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@Validated
@RequestMapping("/notices")
@RequiredArgsConstructor
public class NoticeController {

	private final NoticeService noticeService;
	
	
	@GetMapping
	public ResponseEntity<ResponseData<Map<String, Object>>> findAll(@RequestParam(name="pageNo", defaultValue = "1")int pageNo){
		
		Map<String, Object> map = noticeService.findAll(pageNo);
		
		return ResponseData.ok(map);
	}
	
	@GetMapping("detail/{noticeNo}")
	public ResponseEntity<ResponseData<Map<String, Object>>> findByNo(@PathVariable(name="noticeNo")Long noticeNo){
		
		Map<String, Object> map = noticeService.findByNo(noticeNo);
		
		return ResponseData.ok(map);
	}
	
	@GetMapping("fix")
	public ResponseEntity<ResponseData<Map<String, Object>>> findByFix(){
		
		Map<String, Object> map = noticeService.findByFix();
		
		return ResponseData.ok(map);
	}

}
