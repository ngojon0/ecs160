package hwvisitor;
import java.util.Set;

import org.eclipse.jdt.core.dom.ASTNode;

import hwvisitor.visitors.MethodCollector;


public final class StatePatternChecker {
    private StatePatternChecker() {}

    public static boolean checkContextHasMatchingMethodNames(
        ASTNode context,
        ASTNode abstractState
    ) {
        MethodCollector abstractStateCollector = new MethodCollector();
        abstractState.accept(abstractStateCollector);
        Set<String> abstractStateMethods = abstractStateCollector.getMethodNames();

        MethodCollector contextCollector = new MethodCollector();
        context.accept(contextCollector);
        Set<String> contextMethods = contextCollector.getMethodNames();

        abstractStateMethods.removeAll(contextMethods);
        return abstractStateMethods.isEmpty();
    }
}
