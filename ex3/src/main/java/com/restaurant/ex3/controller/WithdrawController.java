package com.restaurant.ex3.controller;

import com.restaurant.ex3.dto.WithdrawDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/withdraw")
public class WithdrawController {

    @GetMapping("/test")
    public String test() {
        return "API OK";
    }

    @PostMapping
    public ResponseEntity<?> withdraw(
            @Valid @RequestBody WithdrawDto dto,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getAllErrors());
        }

        return ResponseEntity.ok("Rút tiền thành công");
    }
}