package org.example.logprocessor;
import java.io.*;
import java.util.Map;
public class ReportGenerator {
    public static void generate(Map<String,Integer>data,String outputPath){
        try(PrintWriter writer=new PrintWriter(new FileWriter(outputPath))) {
            writer.println(" User Activity Report");
            for(Map.Entry<String,Integer> entry:data.entrySet()){
                writer.println(entry.getKey()+"\t"+entry.getValue()+"actions");
            }

        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
