package org.example.logprocessor;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        File folder =new File("logs");
        File[] files = folder.listFiles((dir, name) ->  name.endsWith(".txt"));
        if(files==null||files.length==0){

            System.out.println("No logs there.");
            return;

        }
        ActivityAggregator aggregator=new ActivityAggregator();
        List<Thread>threads=new ArrayList<>();
        for(File file:files){
            Thread t= new Thread(new LogProcessor(file,aggregator));

                threads.add(t);
            t.start();
        }
        for(Thread t:threads){
            try{t.join();}catch(InterruptedException e){
                e.printStackTrace();
            }
        }
        ReportGenerator.generate(aggregator.getData(),"report.txt");
        
    }
}
