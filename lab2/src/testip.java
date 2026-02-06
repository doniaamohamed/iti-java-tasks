//package lab2;

public class testip {
    public static void main(String[] args) {
        IPCutter cut = new IPCutter("163.121.12.30");
        int[] out = cut.doIPSplit();
        
        for(int i = 0; i < out.length; i++) {
            System.out.println(out[i]);
        }
        

    }
}
