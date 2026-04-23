package org.example.logprocessor;
import java.io.*;
public class LogProcessor implements Runnable{
private  File file;
private ActivityAggregator aggregator;
public LogProcessor(File file,ActivityAggregator aggregator){
    this.file = file;
    this.aggregator = aggregator;
}
@Override
public void run(){
  try(BufferedReader reader =new BufferedReader(new FileReader(file))){
       String line;
        while((line=reader.readLine())!=null){
            String[]parts=line.split("\\s+ ");
            if(parts.length==3) {
                LogEntry entry = new LogEntry(parts[0], parts[1], parts[2]);
                aggregator.addAction(entry.getUserId());
            }
        }
    }catch (IOException e){
        System.out.println("Error reading file"+file.getName());
    }
}


}
