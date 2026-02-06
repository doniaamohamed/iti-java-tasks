//package lab2;

public class task2 {
    static void count_word(String sentence,String word){
        String[] add =sentence.split(" ");
         int n=0;
        for(int i=0;i<add.length;i++){
            if(add[i].equals(word)){
                n++;
            }
       }
       System.out.println("num is:"+n);
    }
}
