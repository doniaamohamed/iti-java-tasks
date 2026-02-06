public class task22 {
    static void count_word(String sentence,String word){
         int n =0;
          int l=0;
        while(l != -1){
         l= sentence.indexOf(word,l);
          if(l != -1){
            n++;
            l = l + word.length(); //3lshan ebd2 mn b3d elindex of word
        }
        }
        System.out.println("num is:"+n);
    }
}
