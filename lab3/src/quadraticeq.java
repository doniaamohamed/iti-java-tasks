package lab3;
import java.util.function.Function;
public class quadraticeq {
    public static Function<double [],String> solveRoots= (params) ->{
        double a= params[0];
         double b= params[1];
          double c= params[2];
        double d=b*b-4.0*a*c;
        if(d>0){
         return "root:"+ (-b / (double) a);
        }
       else if(d==0){
         double x= -b /(2.0*a);
         return "root="+x;
       }
       else{
           return "no root";
       }
    
    };
}
