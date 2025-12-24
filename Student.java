public class Student {
    private int id;
    private String name;
    private String email;
    
    //Constructor for creating student object
    Student(int id , String name , String email){
        this.id = id;
        this.name = name;
        this.email = email;
    }

    //Getters and Setters
    //No Setter for Id

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public void setName(String name){
        this.name= name;
    }

    public void setEmail(String email){
        this.email = email;
    }
    
}
