package hwvisitor.visitors;

import java.util.HashSet;
import java.util.Set;

import org.eclipse.jdt.core.dom.ASTVisitor;
import org.eclipse.jdt.core.dom.MethodDeclaration;
import org.eclipse.jdt.core.dom.Modifier;

public class MethodCollector extends ASTVisitor {
    private final Set<String> methodNames = new HashSet<>();

    @Override
    public boolean visit(MethodDeclaration node) {
        // Check if the method is public
        if (Modifier.isPublic(node.getModifiers())) {
            methodNames.add(node.getName().toString());
        }
        return super.visit(node);
    }

    public Set<String> getMethodNames() {
        return methodNames;
    }
}
