class calculator{
    public static void main(String args[]){
        System.out.println("Answer for equation 01: "+square(add(multiply(3, 4), multiply(5, 7))));
        System.out.println("Answer for equation 02: "+add(square(add(4, 7)),square(add(8, 3))));

    }

    public static int add(int x,int y) {
        return x+y;
    }

    public static int multiply(int x,int y){
        return x*y;

    }

    public static int square(int x){
        return x*x;

    }


}