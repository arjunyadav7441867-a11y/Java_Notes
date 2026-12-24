
public class prime_num {
    public static void main(String[] args) {
        // System.out.println("To know Prime numbers");
        // System.out.println("Choose one of them \n 1.Enter a number to check it is prime. \n 2.Enter a number to check number's till entered number");
        // Scanner in= new Scanner(System.in);
        // boolean enter=false;
        // int option;
        // while(!enter){
        //     System.out.println("Enter option 1 or 2 .");
        //     option=in.nextInt();
        //     if(option==1 || option==2){
        //         enter=true;
        //     }
        // }
        
        // // if option 1 then do this.
        // System.out.print("Enter a number:");
        // int num1=in.nextInt();
        // System.out.println(num1+" is prime:"+isprime(num1));

        // if option 2 then do this.
        int num2=100;
        boolean[] isprime2=new boolean[num2+1];
        sieve(num2,isprime2);
        // in.close();
    }

    // private static boolean isprime(int num1){
    //     if(num1<=1){
    //         return false;
    //     }
    //     for(int i=2;i*i<=num1;i++){
    //         if(num1%i==0){
    //             return false;
    //         }
    //     }
    //     return true;
    // }

    static void sieve(int num2,boolean[] isprime2){
        for(int i=2;i*i<=num2;i++){
            if(!isprime2[i]){
                for(int j=i*2;j<=num2;j+=i){
                    isprime2[j]=true;
                }
            }
        }
        for(int i=2;i<=num2;i++){
            if (!isprime2[i]) {
                System.out.print(i +" ");
            }
        }
    }
}
