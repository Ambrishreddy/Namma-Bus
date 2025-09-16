package com.nammabus.paymentservice.controller;

import com.nammabus.paymentservice.dto.PaymentRequest;
import com.nammabus.paymentservice.dto.PaymentResponse;
import com.nammabus.paymentservice.entity.Payment;
import com.nammabus.paymentservice.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public PaymentResponse makePayment(@RequestBody PaymentRequest request) {
        Payment payment = paymentService.processPayment(request);
        return new PaymentResponse(
                payment.getPaymentId(),
                payment.getBookingId(),
                payment.getUserId(),
                payment.getAmount(),
                payment.getStatus()
        );
    }

    @GetMapping("/{bookingId}")
    public PaymentResponse getPaymentStatus(@PathVariable Long bookingId) {
        Payment payment = paymentService.getPaymentByBookingId(bookingId);
        if (payment == null) return null;
        return new PaymentResponse(
                payment.getPaymentId(),
                payment.getBookingId(),
                payment.getUserId(),
                payment.getAmount(),
                payment.getStatus()
        );
    }
}
