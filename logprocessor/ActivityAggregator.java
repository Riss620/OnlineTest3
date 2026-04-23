package org.example.logprocessor;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class ActivityAggregator {
    private final ConcurrentHashMap<String,Integer>userActivity=new ConcurrentHashMap<>();
    public void addAction(String userId){

        userActivity.merge(userId, 1, Integer::sum);
    }
        public Map<String,Integer> getData(){
            return userActivity;

    }

}
