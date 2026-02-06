public class example3 {
    public static void main(String[] args) {
        if(args.length==2){
           int n=Integer.parseInt(args[0]);
            for(int i=0;i<n;i++){
               System.out.println(args[1]);
            }
        }
        else {                        
            System.out.println("invalid num of inputs");
        }
}
}
//javac example3.java
//java example3 5 java

