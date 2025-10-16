package hwdp;

// TODO HWDP P2

public class Borrowed implements LBState {
    private static Borrowed instance = null;
    private LibraryLogger logger = LibraryLogger.getInstance();

    private Borrowed() {}

    public static Borrowed getInstance() {
        if (instance == null) {
            instance = new Borrowed();
        }
        return instance;
    }

    @Override
    public void shelf(LibraryBook book) throws BadOperationException {
        throw new BadOperationException("shelf");
    }

    @Override
    public void issue(LibraryBook book) throws BadOperationException {
        throw new BadOperationException("issue");
    }

    @Override
    public void extend(LibraryBook book) {
        book.setState(Borrowed.getInstance());
        //logger.writeLine("Leaving State Borrowed for State Borrowed");
        // stay in the same state
    }

    @Override
    public void returnIt(LibraryBook book) {
        //logger.writeLine("Leaving State Borrowed for State GotBack");
        book.setState(GotBack.getInstance());
    }

    @Override
    public String toString() {
        return "Borrowed";
    }
}
