package com.nammabus.paymentservice.service;

import com.nammabus.paymentservice.dto.PaymentRequest;
import com.nammabus.paymentservice.entity.Payment;
import com.nammabus.paymentservice.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class PaymentService {

    private final PaymentRepository repository;
    private final Random random = new Random();

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment processPayment(PaymentRequest request) {
        String status = random.nextInt(10) < 9 ? "SUCCESS" : "FAILED"; // 90% success

        Payment payment = new Payment(
                request.getBookingId(),
                request.getUserId(),
                request.getAmount(),
                status
        );

        return repository.save(payment);
    }

    public Payment getPaymentByBookingId(Long bookingId) {
        return repository.findByBookingId(bookingId);
    }
}
