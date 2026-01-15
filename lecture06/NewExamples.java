package lecture06;


public class NewExamples{
    
    public static void main(String args[]){
        
        //calculate 10!
        
        int factoriel = 1;
        
        //factoriel = 1*2*3*4*5*6*7;
        
        for(int i = 2; i <= 5; i++){
            factoriel = factoriel * i;
        }
        
        System.out.println("Value of 5! is: "+factoriel);
        
        
        factoriel = 1;
        
        int i = 2;
        while(i<=10){
            factoriel = factoriel * i;
            i++;
        }
        
        
        System.out.println("Value of 10! is: "+factoriel);
    
    }
    
}
