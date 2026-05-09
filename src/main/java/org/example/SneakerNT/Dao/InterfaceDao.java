package org.example.SneakerNT.Dao;

import java.util.ArrayList;

public interface InterfaceDao<T> {
    public int INSERT(T t);

    public int UPDATE(T t);

    public int DELETE(String id);

    public ArrayList<T> selectAll();

    public T selectById(String id);

    public ArrayList<T> selectByCondition(String condition);
}
