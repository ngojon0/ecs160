package hwdp;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;



class Student_Test {
    @BeforeEach
    public void resetLog() {
        LibraryLogger.getInstance().clearWriteLog();
    }

    @Test
    void myStudentTest(){
        LibraryBook book1 = new LibraryBook("Design Patterns");
		LibraryBook book2 = new LibraryBook("Deep Learning");
		
		SourceObserver srcObserver = new SourceObserver("SrcObserverFoo");
		DestObserver destObserver = new DestObserver("DestObserverBar");
		
		book1.attach(srcObserver);
        book1.attach(destObserver);
        book2.attach(srcObserver);
        book2.attach(destObserver);

        book1.attach(srcObserver);
        book1.attach(destObserver);
        book2.attach(srcObserver);
        book2.attach(destObserver);

        book1.detach(srcObserver);
        book1.detach(destObserver);
        book2.detach(srcObserver);
        book2.detach(destObserver);
        
        book1.detach(srcObserver);
        book1.detach(destObserver);
        book2.detach(srcObserver);
        book2.detach(destObserver);

        book1.extend();
        book1.returnIt();
        book1.shelf();
        book1.issue();

        book1.issue();
        book1.shelf();
        book1.extend();
        book1.returnIt();

        book1.issue();
        book1.returnIt();
        book1.extend();
        book1.shelf();


		assertArrayEquals(
			new String [] {
                "SrcObserverFoo is now watching Design Patterns",
                "DestObserverBar is now watching Design Patterns",
                "SrcObserverFoo is now watching Deep Learning",
                "DestObserverBar is now watching Deep Learning",
                "SrcObserverFoo is already attached to Design Patterns",
                "DestObserverBar is already attached to Design Patterns",
                "SrcObserverFoo is already attached to Deep Learning",
                "DestObserverBar is already attached to Deep Learning",
                "SrcObserverFoo is no longer watching Design Patterns",
                "DestObserverBar is no longer watching Design Patterns",
                "SrcObserverFoo is no longer watching Deep Learning",
                "DestObserverBar is no longer watching Deep Learning",
                "BadOperationException - Can't use extend in OnShelf state",
                "BadOperationException - Can't use returnIt in OnShelf state",
                "BadOperationException - Can't use shelf in OnShelf state",
                "Leaving State OnShelf for State Borrowed",
                "BadOperationException - Can't use issue in Borrowed state",
                "BadOperationException - Can't use shelf in Borrowed state",
                "Leaving State Borrowed for State Borrowed",
                "Leaving State Borrowed for State GotBack",
                "BadOperationException - Can't use issue in GotBack state",
                "BadOperationException - Can't use returnIt in GotBack state",
                "BadOperationException - Can't use extend in GotBack state",
                "Leaving State GotBack for State OnShelf"
			}, 
			LibraryLogger.getInstance().getWrittenLines()
		);
    }  
}
