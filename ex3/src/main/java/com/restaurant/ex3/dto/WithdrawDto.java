package com.restaurant.ex3.dto;

import com.restaurant.ex3.validation.MultipleOfTenThousand;
import jakarta.validation.constraints.NotNull;

public class WithdrawDto {

    @NotNull(message = "Số tiền không được để trống")
    @MultipleOfTenThousand
    private Integer withdrawAmount;

    public Integer getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Integer withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}