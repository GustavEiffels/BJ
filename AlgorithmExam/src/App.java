
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class App {

    public static class Point{
        public Integer start;
        public Integer end;
        public Point(String start, String end){
            this.start = Integer.parseInt(start)-1;
            this.end = Integer.parseInt(end)-1;
        }

        public Integer getStart(){
            return this.start;
        }
        public Integer getEnd(){
            return this.end;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // First Line - 1. 숫자 N 개,  2. 구간 수 
        StringTokenizer firstLine = new StringTokenizer(br.readLine()," ");
        // Second Line - 1. 숫자 
        StringTokenizer secondLine = new StringTokenizer(br.readLine()," ");

        Integer N = Integer.parseInt(firstLine.nextToken());

        Integer COUNT = Integer.parseInt(firstLine.nextToken());

        Integer[] targetArr = new Integer[N];
        Point[] pointArr = new Point[COUNT];
        int index = 0; 
        while(secondLine.hasMoreTokens()){
           targetArr[index++] = Integer.parseInt(secondLine.nextToken());
        }        

        // N LINE - Depend ON COUNT
        for(int i = 0; i<COUNT; i++){
            StringTokenizer nLineToken = new StringTokenizer(br.readLine()," ");
            pointArr[i] = new Point(nLineToken.nextToken(), nLineToken.nextToken());
        }
     
    }
}
