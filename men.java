class roll {
   int id ;
   String name ;
   int age ;
   // contruction
   roll (){
    id = 5444;
    name = "vinosh";
    age = 19;
   }
// parameter
roll ( int i, String n, int a ){
    id = i;
    name = n;
    age = a;
}
    void display(){
        System.err.println("id:" + id);
        System.out.println("name:" + name);
        System.out.println("age:" + age);
    }
    class men{}
public static void main(String[] args) {
    roll d2 = new roll(); 
    roll d3 = new roll(5444,"vinosh",19);
    roll d4 = new roll(666, "aravi",20);
    d2.display();
    d3.display();
    d4.display();    
}

}

    

