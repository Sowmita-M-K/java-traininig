class proen {
    private int salary = 3000;
    int age =20;
    protected String dept = "it";
    public String name ="xyz";
    public void displayDetails(){
        System.out.println(salary);
        System.out.println(dept);
        System.out.println(name);
    }
    public static void main(String args[]){
        proen e = new proen();
        e.displayDetails();
        System.out.println("name "+e.name);
        System.out.println("Age "+ e.age);
        System.out.println("department "+e.dept);
    }
    
}

