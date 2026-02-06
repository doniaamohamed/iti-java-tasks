//package lab2;

import java.util.StringTokenizer;

public class IPCutter {
    String cmdLine;
    
    public IPCutter(String cmdLine) {
        this.cmdLine = cmdLine;
    }
    
    public int[] doIPSplit() {
        String[] parts = cmdLine.split("\\.");
        int[] result = new int[parts.length];
        for(int i = 0; i < parts.length; i++) {
            result[i] = Integer.parseInt(parts[i]);
        }
        return result;
    }
    public int [] splitusingTokenizer(){
       StringTokenizer st = new StringTokenizer(cmdLine, ".");
       int[] result = new int[st.countTokens()];
       int i = 0;
       while (st.hasMoreTokens()) {
        result[i] = Integer.parseInt(st.nextToken());
        i++;
    }

    return result;
    }
}