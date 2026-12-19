package com.airtribe.meditrack.util;
import java.util.Timer; import java.util.TimerTask; import java.util.concurrent.atomic.AtomicInteger;
/** Small optional demonstration of a background reminder task. */
public final class ConcurrencyDemo {
    private ConcurrencyDemo() {}
    public static Timer startHeartbeat(){AtomicInteger ticks=new AtomicInteger();Timer timer=new Timer("meditrack-reminder",true);timer.scheduleAtFixedRate(new TimerTask(){@Override public void run(){ticks.incrementAndGet();}},1000,60_000);return timer;}
}
