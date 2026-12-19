package com.airtribe.meditrack.util;
import java.util.*; import java.util.concurrent.ConcurrentHashMap;
/** Generic in-memory repository with thread-safe map operations. */
public class DataStore<T> {
    private final Map<Integer,T> records=new ConcurrentHashMap<>();
    public void add(int id,T value){if(records.putIfAbsent(id,Objects.requireNonNull(value))!=null)throw new IllegalArgumentException("Record ID already exists: "+id);}
    public Optional<T> findById(int id){return Optional.ofNullable(records.get(id));}
    public List<T> findAll(){return new ArrayList<>(records.values());}
    public boolean remove(int id){return records.remove(id)!=null;}
    public int size(){return records.size();}
}
