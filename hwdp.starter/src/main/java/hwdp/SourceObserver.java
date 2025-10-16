package hwdp;
import java.util.HashMap;


// TODO HWDP P3

public class SourceObserver implements Observer {
	private String name;
	private HashMap<Subject, String> subjectToPastStateName;
	
	public SourceObserver(String n) {
		// TODO?
		this.name = n;
        this.subjectToPastStateName = new HashMap<>();
	}

	@Override
	public void update(Subject observableBook) {
		// TODO?
		LibraryBook book = (LibraryBook) observableBook;
        String previousState = subjectToPastStateName.getOrDefault(observableBook, "UNOBSERVED");
        
        LibraryLogger.getInstance().writeLine(name + " OBSERVED " + book.getName() + " LEAVING STATE: " + previousState);

        // update stored state
        subjectToPastStateName.put(observableBook, book.getStateName());
	}

	@Override
	public String toString() {
		return name;
	}
}
