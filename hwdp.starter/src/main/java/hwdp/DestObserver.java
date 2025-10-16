// TODO HWDP P3
package hwdp;

public class DestObserver implements Observer {
    private String name;

    public DestObserver(String name) {
        this.name = name;
    }

    @Override
    public void update(Subject observableBook) {
        LibraryBook book = (LibraryBook) observableBook;
        
        LibraryLogger.getInstance().writeLine(name + " OBSERVED " + book.getName() + " REACHING STATE: " + book.getStateName());
    }

    @Override
    public String toString() {
        return name;
    }
}
