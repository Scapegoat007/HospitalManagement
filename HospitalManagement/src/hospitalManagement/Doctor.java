package hospitalManagement;


public class Doctor {
	private int id;
	private String name;
	private String department;
	private PatientQueue patientQueue;
	
	  public Doctor(int id, String name, String department) {
	        this.id = id;
	        this.name = name;
	        this.department = department;
	        this.patientQueue = new PatientQueue();
	    }
	  
	  public int getId() {
	        return id;
	    }

	    public String getName() {
	        return name;
	    }
	    
	    public PatientQueue getPatientQueue() {
	        return patientQueue;
	    }
	    
	    public String getDepartment() {
	        return department;
	    }
	    
	    public void setId(int id) {
	    	this.id = id;
	    }
	    
	    public void setName (String name) {
	    	this.name = name;
	    }
	    
	    public void setDepartment (String department) {
	    	this.department = department;
	    }
	    
	    public void setPatientQueue(PatientQueue que) {
	    	this.patientQueue = que;
	    }
	    
	    @Override
	   public String toString () {
	    	
	    	return "Doctor ID: " + id + " | " + "Dr. " + name + " Department: " + department; 
	    			
	    }
	    
	    


}
