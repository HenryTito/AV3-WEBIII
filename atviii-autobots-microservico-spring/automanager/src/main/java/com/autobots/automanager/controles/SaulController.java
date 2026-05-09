package com.autobots.automanager.controles;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaulController {

	@GetMapping("/saul")
	public String saul() {
		return "Better Call Saul";
	}
}
