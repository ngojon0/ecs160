package hwvisitor;

import org.eclipse.jdt.core.dom.ASTNode;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class StudentTest {
    @Test
    public void shouldPassWithProperLazySingleton() {
        ASTNode ast = ParserUtil.parseJavaText(
            """
            class Test {
                private static Test instance;
    
                public static Test getInstance() {
                    if (instance == null) {
                        instance = new Test();
                    }
                    return instance;
                }
            }
            """
        );
        assertTrue(SingletonChecker.checkConstructorCalledCorrectly(ast));
    }
    

    


    @Test
    public void shouldPassWithConstructorInElseOnly() {
        ASTNode ast = ParserUtil.parseJavaText(
            """
            class Test {
                private static Test instance = new Test();

                public static Test getInstance() {
                    if (instance != null) {
                        // Do nothing
                    } else {
                        instance = new Test();
                    }
                    return instance;
                }
            }
            """
        );
        assertTrue(SingletonChecker.checkConstructorCalledCorrectly(ast));
    }

}
