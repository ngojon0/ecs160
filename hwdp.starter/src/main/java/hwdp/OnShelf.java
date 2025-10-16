package hwdp;
// TODO HWDP P2
public class OnShelf implements LBState {
    private static OnShelf instance = null;
    private LibraryLogger logger = LibraryLogger.getInstance();

    private OnShelf() {}

    public static OnShelf getInstance() {
        if (instance == null) {
            instance = new OnShelf();
        }
        return instance;
    }

    @Override
    public void shelf(LibraryBook book) throws BadOperationException {
        throw new BadOperationException("shelf");
    }

    @Override
    public void issue(LibraryBook book) {
        //logger.writeLine("Leaving State OnShelf for State Borrowed");
        book.setState(Borrowed.getInstance());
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
        return "OnShelf";
    }
}
