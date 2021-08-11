package com.flexipaisa.security.scheduler;

import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.flexipaisa.security.model.InterestCalculator;
import com.flexipaisa.security.model.Order;
import com.flexipaisa.security.model.OrderStatus;
import com.flexipaisa.security.repository.InterestCalculateJpaRepository;
import com.flexipaisa.security.repository.OrderJpaRepository;

@Component
@Transactional
public class InterestCalculatorSchedular {

	@Autowired
	OrderJpaRepository orderJpaRepository;

	@Autowired
	InterestCalculateJpaRepository interestCalculateJpaRepository;

	@Scheduled(cron = "0 1 1 * * ?")
	void interestCalculate() {

		List<Order> orders = orderJpaRepository.findByOrder(OrderStatus.INPROGRESS);
		orders.stream().forEach(data -> {
			if (data.getOrderStatus().equals(OrderStatus.INPROGRESS) && data.getOpenDate().after(new Date())) {
				Double totalInterestAmount = data.getInterestCalculators().stream()
						.mapToDouble(i -> i.getInterestAmount()).sum();
				Double totalPaidEmi = data.getPaidEmis().stream().mapToDouble(p->p.getAmount()).sum();
				Double creditAmount = totalInterestAmount  - totalPaidEmi;
				Double interestedAmount = 0.0;
				if(creditAmount <1)
					interestedAmount = data.getAmount() - creditAmount;
				else
					interestedAmount = Double.valueOf(data.getAmount()) ;
				
				
				InterestCalculator interestCalculator = new InterestCalculator();
				interestCalculator.setDate(new Date());
				interestCalculator.setInterestAmount((interestedAmount * data.getInterestRate()) / 100);
				
				totalInterestAmount = totalInterestAmount+interestCalculator.getInterestAmount();
				
				
				System.out.println("totalInterestAmountis " + totalInterestAmount);
				interestCalculator.setTotalAmount(creditAmount + data.getAmount());
				interestCalculator.setOrders(data);
				interestCalculateJpaRepository.save(interestCalculator);
				System.out.println("executeeeeeeeeeeeeeeeeeeeeeeee");
			}
		});

	}
}
