package hospitalManagement;

public class Node {
	private Patient pat;
	private Node link;
	
	public Node() {
		link = null;
		pat = null;
	}
	
	public Node(Patient pat) {
		this.pat = pat;
	}
	
	public Node (Patient pat,Node link) {
		this.pat = pat;
		this.link = link;
	}
	
	public void setPatient( Patient newPat) {
		pat = newPat;
	}
	
	public void setLink( Node Link) {
		link = Link;
	}
	
	public Patient getPatient() {
		return pat;
	}
	
	public Node getLink() {
		return link;
	}
	
	
}
