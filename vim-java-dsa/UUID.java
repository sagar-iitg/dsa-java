import java.util.*;

class P1{
    
    public static void main(String[] args){
        
        UUID key=UUID.randomUUID();
        System.out.println(key.variant() +"--"+ key.version()+"---- "+key.toString());
    }


}


