package hwdp;

// TODO HWDP P2
public class GotBack implements LBState {
    private static GotBack instance = null;
    private LibraryLogger logger = LibraryLogger.getInstance();

    private GotBack() {}

    public static GotBack getInstance() {
        if (instance == null) {
            instance = new GotBack();
        }
        return instance;
    }

    @Override
    public void shelf(LibraryBook book) {
        //logger.writeLine("Leaving State GotBack for State OnShelf");
        book.setState(OnShelf.getInstance());
    }

    @Override
    public void issue(LibraryBook book) throws BadOperationException {
        throw new BadOperationException("issue");
    }

    @Override
    public void extend(LibraryBook book) throws BadOperationException {
        throw new BadOperationException("extend");
    }

    @Override
    public void returnIt(LibraryBook book) throws BadOperationException {
        throw new BadOperationException("returnIt");
    }

    @Override
    public String toString() {
        return "GotBack";
    }
}
