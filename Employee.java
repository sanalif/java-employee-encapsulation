class Employee { 
    private String name; 
    private int age; 
    private double salary; 
 
    public Employee(String n, int a, double s) {  
        name = n;  
        age = a;  
        salary = s;  
    } 
 
    public void display() { 
        System.out.println("Name: " + name + ", Age: " + age); 
    } 
 
    public void showSalary() { 
        System.out.println("Salary: " + salary);  
    } 
} 