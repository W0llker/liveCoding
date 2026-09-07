package liveCoding.patternc.Observer;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class EventManager {
    Map<String, List<EventListener>> listMap = new HashMap<String, List<EventListener>>();

    public EventManager(String... operations) {
        for (String operation : operations) {
            listMap.put(operation,new ArrayList<>());
        }
    }

    public void subscribeEvent(String operation, EventListener listener){
        List<EventListener> list = listMap.get(operation);
        list.add(listener);
    }

    public void unsubscribeEvent(String operation, EventListener listener){
        List<EventListener> list = listMap.get(operation);
        list.remove(listener);
    }

    public void notifyEvent(String evenType, File file){
        List<EventListener> list = listMap.get(evenType);
        for (EventListener eventListener : list) {
            eventListener.update(evenType,file);
        }
    }
}
