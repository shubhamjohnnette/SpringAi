package com.resuming;

public interface Crud {
    public void create(Object object);
    public void update(Object object);
    public void read(Object id );
    public void delete(Object object);
}
