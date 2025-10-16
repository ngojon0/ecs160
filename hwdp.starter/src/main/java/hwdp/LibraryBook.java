package hwdp;
import java.util.ArrayList;
import java.util.List;

public class LibraryBook implements Subject {
    private String name;
    private LBState state;  
    private LibraryLogger logger;
    private List<Observer> observers;  

    public LibraryBook(String name) {
        this.name = name;
        this.state = OnShelf.getInstance();  // initial state
        this.logger = LibraryLogger.getInstance();
        this.observers = new ArrayList<>(); 
    }
    
    public LBState getState() {
        return state;
    }
    
    public void returnIt() {
        try {
            state.returnIt(this);
        } catch (BadOperationException e) {
            logger.writeLine("BadOperationException - Can't use returnIt in " + state + " state");
        }
    }
    
    public String getName() {  
        return name;
    }

    public void shelf() {
        try {
            state.shelf(this);
        } catch (BadOperationException e) {
            logger.writeLine("BadOperationException - Can't use shelf in " + state + " state");
        }
    }
    
    public void extend() {
        try {
            state.extend(this);
        } catch (BadOperationException e) {
            logger.writeLine("BadOperationException - Can't use extend in " + state + " state");
        }
    }
    
    public void issue() {
        try {
            state.issue(this);
        } catch (BadOperationException e) {
            logger.writeLine("BadOperationException - Can't use issue in " + state + " state");
        }
    }

    //restricted set state
    void setState(LBState newState) {
        String prevState = this.state.toString();
        this.state = newState;
        LibraryLogger.getInstance().writeLine("Leaving State " + prevState + " for State " + newState);
        notifyObservers();  
    }

    @Override
    public String toString() {
        return "LibraryBook{" + "name='" + name + '\'' + ", state=" + state + '}';
    }

    @Override
    public void attach(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            logger.writeLine(observer + " is now watching " + this.name);
        } else {
            logger.writeLine(observer + " is already attached to " + this.name);
        }
    }

    @Override
    public void detach(Observer observer) {
        if (observers.contains(observer)) {
            observers.remove(observer);
            logger.writeLine(observer + " is no longer watching " + this.name);
        }
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }

    @Override
    public String getStateName() {  // implementing getStateName from Subject
        return state.toString();
    }
}
 