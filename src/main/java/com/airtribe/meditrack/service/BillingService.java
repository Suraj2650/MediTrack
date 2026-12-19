package com.airtribe.meditrack.service;
import com.airtribe.meditrack.entity.Bill; import com.airtribe.meditrack.util.*;
public class BillingService {
    public Bill generateBill(double fee,String type){int id=IdGenerator.nextId();return "DISCOUNT".equalsIgnoreCase(type)?BillFactory.createDiscountBill(id,fee):BillFactory.createStandardBill(id,fee);}
}
