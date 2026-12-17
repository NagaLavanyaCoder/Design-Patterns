package chainofresponsibility;

public class CustomerExecutive implements CustomerHandler{

	private CustomerHandler cush;
	
	
	public CustomerExecutive(CustomerHandler handler) {
		this.cush = handler;
	}
//	public CustomerExecutive() {
//		cush = new TechTeam();
//	}
//	
	@Override
	public void handleRequest(Issue issue) {
		// TODO Auto-generated method stub
		if("LEVEL2".equals(issue.getPriority())) {
			System.out.println("Executive resolved the issue");
			issue.setStatus("SUCCESS");
		} else {
			System.out.println("Not resolved in by executive, moving to the next handler");
			cush.handleRequest(issue);
			issue.setStatus("PENDING");
		}
	}

}
