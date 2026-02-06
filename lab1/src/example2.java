public class example2 {
    public static void main(String[] args) {
        if(args.length>=1){
            for(int i=0;i<args.length;i++){
               System.out.println(args[i]);
            }
        }
        else {                        
            System.out.println("no input");
        }
}
}
//javac example2.java
//java example2 core java