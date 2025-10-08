package com.jiangnan.aicodemother.controller;


import com.jiangnan.aicodemother.common.BaseResponse;
import com.jiangnan.aicodemother.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HealthController {

	@GetMapping("/check")
	public BaseResponse<String> health() {
		return ResultUtils.success("666");
	}
}
