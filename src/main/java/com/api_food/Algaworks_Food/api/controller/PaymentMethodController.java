package com.api_food.Algaworks_Food.api.controller;

import com.api_food.Algaworks_Food.api.dto.input.PaymentMethodInput;
import com.api_food.Algaworks_Food.api.dto.output.PaymentMethodOutput;
import com.api_food.Algaworks_Food.domain.service.PaymentMethodService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Tag(name = "Payment methods", description = "Manage payment methods")
@RestController
@RequestMapping("/paymentMethod")
@RequiredArgsConstructor
public class PaymentMethodController {

    private final PaymentMethodService paymentMethodService;

    @Operation(summary = "Create a payment method")
    @PostMapping("/new")
    @ResponseStatus(HttpStatus.CREATED)
    public PaymentMethodOutput createPaymentMethod(@Valid @RequestBody PaymentMethodInput input){
    return paymentMethodService.addPaymentMethod(input);
    }

    @Operation(summary = "List all payment methods")
    @GetMapping("/all")
    public ResponseEntity<List<PaymentMethodOutput>> listAllPaymentMethods(){
        List<PaymentMethodOutput> methods = paymentMethodService.listAllPaymentMethod();

        return ResponseEntity.ok()
                .cacheControl(CacheControl.maxAge(10, TimeUnit.MINUTES).cachePublic())
                .body(methods);
    }

    @Operation(summary = "Find payment method by ID")
    @GetMapping("/{id}")
    public ResponseEntity<PaymentMethodOutput> findPaymentMethod(@PathVariable int id){
        PaymentMethodOutput paymentMethod = paymentMethodService.findPaymentMethodById(id);

        return ResponseEntity.ok()
                .cacheControl(CacheControl.maxAge(10, TimeUnit.MINUTES).cachePublic())
                .body(paymentMethod);
    }

    @Operation(summary = "Update a payment method")
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public PaymentMethodOutput updatePaymentMethod(@PathVariable int id,
                                                   @Valid @RequestBody PaymentMethodInput input){
        return paymentMethodService.updatePaymentMethod(id, input);
    }

    @Operation(summary = "Delete a payment method")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePaymentMethod(@PathVariable int id){
        paymentMethodService.deletePaymentMethod(id);
    }
}
