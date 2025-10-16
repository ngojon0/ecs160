package hwvisitor.visitors;

import org.eclipse.jdt.core.dom.ASTNode;
import org.eclipse.jdt.core.dom.ASTVisitor;
import org.eclipse.jdt.core.dom.ClassInstanceCreation;
import org.eclipse.jdt.core.dom.IfStatement;

public class ConstructorCallChecker extends ASTVisitor {
    private final String className;
    private int constructorCallCount = 0;

    public ConstructorCallChecker(String className) {
        this.className = className;
    }

    @Override
    public boolean visit(ClassInstanceCreation node) {

        if (!node.getType().toString().equals(className)) {
            return false; // skip mismatched constructor types
        }

        ASTNode parent = node.getParent();
        while (parent != null) {
            if (parent instanceof IfStatement ifStmt) {
                // check if the constructor is inside the "then" or "else" block
                if (ifStmt.getThenStatement() != null 
                    && ifStmt.getThenStatement().equals(node.getParent()) 
                    || ifStmt.getElseStatement() != null 
                    && ifStmt.getElseStatement().equals(node.getParent())) {
                    constructorCallCount++;
                    break;
                } 
            } 
            parent = parent.getParent(); // traverse up tree
        }

        return true; // continue visiting other nodes
    }

    public boolean isConstructorCalledOnce() {
        // Valid if the constructor is called exactly once in a valid IfStatement block
        return constructorCallCount == 1;
    }
}
