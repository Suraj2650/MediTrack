package com.airtribe.meditrack.entity;
import com.airtribe.meditrack.interfaces.Payable;
public class Bill implements Payable {
    private final int id; private final double consultationFee; private final double tax; private final double total;
    public Bill(int id,double fee,double taxRate){if(id<=0||fee<0||taxRate<0)throw new IllegalArgumentException("Invalid billing values");this.id=id;this.consultationFee=fee;this.tax=fee*taxRate;this.total=fee+tax;}
    public int getId(){return id;} public double getConsultationFee(){return consultationFee;} public double getTax(){return tax;} public double getTotal(){return total;}
    @Override public double calculateAmount(){return total;}
    public BillSummary toSummary(){return new BillSummary(id,consultationFee,tax,total);}
    @Override public String toString(){return String.format("Bill #%d | Fee: %.2f | Tax: %.2f | Total: %.2f",id,consultationFee,tax,total);}
}
