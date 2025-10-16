package hwvisitor.visitors;

import org.eclipse.jdt.core.dom.ASTVisitor;
import org.eclipse.jdt.core.dom.MethodDeclaration;
import org.eclipse.jdt.core.dom.Modifier;


public class ConstructorStatsVisitor extends ASTVisitor {
    private int constructorsVisitedCount = 0;
    private int privateConstructorsVisitedCount = 0;

    @Override
	public boolean visit(MethodDeclaration node) {
        // TODO
        if (node.isConstructor()) {
            constructorsVisitedCount++;
            if (Modifier.isPrivate(node.getModifiers())) {
                privateConstructorsVisitedCount++;
            }
        }
        return true;
    }
    
    public int getConstructorsVisitedCount() {
        return constructorsVisitedCount;
    }

    public int getPrivateConstructorsVisited() {
        return privateConstructorsVisitedCount;
    }

    public boolean hasOnlyPrivateConstructor() {
        return constructorsVisitedCount > 0 
        && constructorsVisitedCount == privateConstructorsVisitedCount;
    }
}
