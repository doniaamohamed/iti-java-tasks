package lab3;
import java.util.function.Function;
public class TemperatureConvert implements Function<Float,Float>{
public Float apply(Float t){
    return (float) ((t*1.8)+32);
}
    
}