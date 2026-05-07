package com.omrbranch.pojo.getcardid;

import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetCardId_Output_Pojo {
	public int status;
    public String message;
    public String currency;
    public ArrayList<Datuumm> data;
    public int cart_count;
    public String payment;
    public String wallet;
    public String total_amount;
    public String coupon_discount;
    public String shipping_fee;
    public String grand_total;
    public String savings;
    public int credit_usage;
    public String credits_used;
    public String payment_key;

}
