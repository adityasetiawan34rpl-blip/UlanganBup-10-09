public class UlanganBup {
    String subject;
    String name;
    double salary;
    int age;

    //constructor default
    public UlanganBup(){
        subject = "Produktif";
        name = "Bu Pasha";
        salary = 5000000;
        age = 30;
    }

    //constructor parameter
    public UlanganBup(String subject, String name, double salary, int age){
        this.subject = subject;
        this.name = name;
        this.salary = salary;
        this.age = age;
    }

    //getter
    public String getSubject(){
        return subject;
    }
    public String getName(){
        return name;
    }
    public double getSalary(){
        return salary;  
    }
    public int getAge(){
        return age;
    }

    //setter
    public void setSubject(String subject){
        this.subject = subject;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setSalary(double salary){
        this.salary = salary;
    }
    public void setAge(int age){
        this.age = age;
    }

    //method
    public void print(){
        System.out.println("Subject : " + subject);
        System.out.println("Name : " + name);
        System.out.println("Salary : " + salary);
        System.out.println("Age : " + age);
    }

    public int compare(){
        if (salary > 3000000){
            return 1;
        }
        return 0;
    }
}
