package com.company.rewards.controller;

import com.company.rewards.dto.CustomerRewardResponse;
import com.company.rewards.service.RewardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {
	

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    @GetMapping
    public List<CustomerRewardResponse> getRewards() {
        return rewardService.calculateRewards();
    }
}
