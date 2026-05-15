package com.company.rewards.service;

import com.company.rewards.dto.CustomerRewardResponse;
import com.company.rewards.dto.MonthlyReward;
import com.company.rewards.entity.Transaction;
import com.company.rewards.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.format.TextStyle;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RewardService {

	
    private final TransactionRepository repository;

    public RewardService(TransactionRepository repository) {
        this.repository = repository;
    }

    public List<CustomerRewardResponse> calculateRewards() {

        List<Transaction> transactions = repository.getAllTransactions();

        Map<Long, List<Transaction>> grouped =
                transactions.stream()
                        .collect(Collectors.groupingBy(Transaction::getCustomerId));

        List<CustomerRewardResponse> response = new ArrayList<>();

        for (Map.Entry<Long, List<Transaction>> entry : grouped.entrySet()) {

            List<Transaction> customerTransactions = entry.getValue();

            Map<String, Long> monthlyRewards = new HashMap<>();
            long total = 0;

            for (Transaction transaction : customerTransactions) {

                long points = calculatePoints(transaction.getAmount());

                String month = transaction.getTransactionDate()
                        .getMonth()
                        .getDisplayName(TextStyle.FULL, Locale.ENGLISH);

                monthlyRewards.put(month,
                        monthlyRewards.getOrDefault(month, 0L) + points);

                total += points;
            }

            List<MonthlyReward> monthlyList = monthlyRewards.entrySet()
                    .stream()
                    .map(m -> new MonthlyReward(m.getKey(), m.getValue()))
                    .toList();

            response.add(new CustomerRewardResponse(
                    customerTransactions.get(0).getCustomerId(),
                    customerTransactions.get(0).getCustomerName(),
                    monthlyList,
                    total
            ));
        }

        return response;
    }

    public long calculatePoints(double amount) {

        if (amount <= 50) {
            return 0;
        }

        if (amount <= 100) {
            return (long) (amount - 50);
        }

        return (long) (((amount - 100) * 2) + 50);
    }
}
