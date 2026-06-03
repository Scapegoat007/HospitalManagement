package hospitalManagement;

public class PatientQueue {
	
	private Node front;
	private Node rear;
	
	public PatientQueue() {
		front = null;
		rear = null;
	}
	
	public boolean isEmpty() {
		return (front == null);
	}
	
	public void initializeQueue() {
		front = null;
		rear = null;
	}
	
	public Patient getFront() {
		assert(front != null);
		return front.getPatient();
	}
	
	public Patient getRear() {
		assert(rear != null);
		return rear.getPatient();
	}
	
	public void addPatient(Patient newPatient) {
		Node a = new Node(newPatient);
		
		if(front == null) 
			front = rear = a;
		else {
			rear.setLink(a);
			rear = rear.getLink();
			//rear = a;
		}
	}
	
	 public Patient deletePatient() {
	        if (isEmpty()) {
	            System.out.println("No Patients Waiting!");
	            return null;
	        }

	        Patient deletedPatient = front.getPatient();

	        front = front.getLink();

	        if (front == null) {
	            rear = null;
	        }

	        return deletedPatient;
	    }
	
	 public void listPatients() {
	        if (isEmpty()) {
	            System.out.println("    No patients waiting.");
	            return;
	        }

	        Node c = front;
	        int order = 1;

	        while (c != null) {
	            System.out.println("  " + order + ". " + c.getPatient());
	            c = c.getLink();
	            order++;
	        }
	    }
	}
	
	
	
	
	
	

