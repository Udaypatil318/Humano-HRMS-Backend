package com.humano.humanoservice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.humano.humanoservice.service.MasterTableService;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/api/mdm")
@Transactional
public class MasterTableController {

	private MasterTableService masterTableService;

	public MasterTableController(MasterTableService masterTableService) {
		this.masterTableService = masterTableService;
	}

}
