class student {
    String name;
    int rollno;
    String cource;
    
// contrcution
    student (String c){
        cource=c;
  System.out.println("succuss admistion");
}
//parameter
student  (String name, int rollno ){
    this.name = name;
    this.rollno = rollno;
}
   void display(){
        System.err.println("name:"+ name + ",rollno:" + rollno+",cource:" +cource);
}
 class yoo {}
    public static void main(String[] args){
        student d1= new student( "bsc");
        student d2= new student("aravi", 201);
    d1.display();
    d2.display();
 }}