 class Error {
    public static void main(String[] args) {
        try {
            int a = 400/0; 
            System.out.println(a);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by 0");
        }
    }
}

    

