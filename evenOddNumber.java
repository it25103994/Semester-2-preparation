class evenOddNumber{ //question 03 IT25103994
    public static void main(String args[]){

    }

    public static boolean findEvenOrOdd(int i) {
        if (i%2==0)
            return true; 
        else
            return false;
        
    }

}


class demo {
    public static void main(String[] args) {

        int number = 7;

        evenOddNumber object= new evenOddNumber();
        boolean result = object.findEvenOrOdd(number);

        if (result)
            System.out.print(number+ " is an even number");
        else
            System.out.print(number+ " is an odd number");
        

    }
}