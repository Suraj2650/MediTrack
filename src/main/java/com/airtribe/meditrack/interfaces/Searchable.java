package com.airtribe.meditrack.interfaces;
import java.util.List;
public interface Searchable<T> { List<T> search(String query); default boolean matches(String value,String query){return value!=null&&value.toLowerCase().contains(query.toLowerCase());} }
