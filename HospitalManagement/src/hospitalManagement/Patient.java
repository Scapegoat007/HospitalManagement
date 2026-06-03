package hospitalManagement;

public class Patient {
	private int id;
    private String name;
    private int age;
    private String complaint;
    
    public Patient(int id, String name, int age, String complaint) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.complaint = complaint;
    }
    
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getComplaint() {
        return complaint;
    }
    
    
    
    
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
    	this.name = name;
    }

    public void setAge(int age) {
    	this.age = age;
    }

    public void setComplaint(String complaint) {
    	this.complaint = complaint;
    }
    
    @Override
    public String toString() {
        return "Patient ID: " + id +
                " | Name: " + name +
                " | Age: " + age +
                " | Complaint: " + complaint;
    }
}
