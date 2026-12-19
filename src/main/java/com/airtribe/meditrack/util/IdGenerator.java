package com.airtribe.meditrack.util;
import java.util.concurrent.atomic.AtomicInteger;
/** Singleton ID generator; AtomicInteger makes ID allocation thread-safe. */
public final class IdGenerator {
    private static final IdGenerator INSTANCE=new IdGenerator(); private static final AtomicInteger NEXT=new AtomicInteger(1000);
    private IdGenerator() {} public static IdGenerator getInstance(){return INSTANCE;} public static int nextId(){return NEXT.getAndIncrement();} public static void ensureAtLeast(int minimum){NEXT.updateAndGet(current -> Math.max(current, minimum));}
}
