package hwdp;
// the other states should extend this class
// TODO HWDP P2

public interface LBState {
    void shelf(LibraryBook book) throws BadOperationException;
    void issue(LibraryBook book) throws BadOperationException;
    void extend(LibraryBook book) throws BadOperationException;
    void returnIt(LibraryBook book) throws BadOperationException;
}
