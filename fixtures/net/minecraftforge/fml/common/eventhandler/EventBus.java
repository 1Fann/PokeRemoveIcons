package net.minecraftforge.fml.common.eventhandler;
public class EventBus {
    private final java.util.concurrent.ConcurrentHashMap<Object, java.util.ArrayList<Object>> listeners = new java.util.concurrent.ConcurrentHashMap<>();
    public void register(Object value){listeners.put(value, new java.util.ArrayList<>());}
    public void unregister(Object value){listeners.remove(value);}
    public boolean contains(Object value){return listeners.containsKey(value);}
}
