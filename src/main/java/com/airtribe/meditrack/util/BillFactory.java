package com.airtribe.meditrack.util;
import com.airtribe.meditrack.entity.Bill;
/** Factory pattern centralizes bill construction. */
public final class BillFactory {
    private BillFactory() {}
    public static Bill createStandardBill(int id,double fee){return new Bill(id,fee,new StandardBillingStrategy().taxRate());}
    public static Bill createDiscountBill(int id,double fee){return new Bill(id,fee,new DiscountBillingStrategy().taxRate());}
}
