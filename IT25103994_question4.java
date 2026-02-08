class IT25103994_question4{
    public static void main(String args[]){

    fromWhileLoop();
    System.out.println();
    fromForLoop();



    }

    public static void fromWhileLoop() {
  
        int i=1;

        while (i<=5){

            int j=1;
            while (j<=5){
               System.out.print("*");
               j++;
              
            }

            System.out.println();
            i++;
            
        }        
    }

    public static void fromForLoop() {
        
        for(int i=1;i<=5;i++){
            for (int j=5-i;j>=1;j--){
                System.out.print(" ");
            }
                for(int z=1;z<=i;z++){
                    System.out.print("* ");
                }
            
            System.out.println();
        }
        
    }



}