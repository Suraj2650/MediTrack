package com.airtribe.meditrack.entity;
/** Immutable, thread-safe value object for displaying a bill. */
public final class BillSummary {
    private final int billId; private final double fee; private final double tax; private final double total;
    public BillSummary(int billId,double fee,double tax,double total){this.billId=billId;this.fee=fee;this.tax=tax;this.total=total;}
    public int getBillId(){return billId;} public double getFee(){return fee;} public double getTax(){return tax;} public double getTotal(){return total;}
    @Override public String toString(){return String.format("BillSummary{id=%d, fee=%.2f, tax=%.2f, total=%.2f}",billId,fee,tax,total);}
}
