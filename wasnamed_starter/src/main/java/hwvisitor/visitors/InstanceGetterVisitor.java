package hwvisitor.visitors;

import org.eclipse.jdt.core.dom.ASTVisitor;
import org.eclipse.jdt.core.dom.MethodDeclaration;
import org.eclipse.jdt.core.dom.Modifier;
import org.eclipse.jdt.core.dom.TypeDeclaration;

public class InstanceGetterVisitor extends ASTVisitor {
    private String className;
    private boolean hasInstanceGetter = false;

    @Override
    public boolean visit(TypeDeclaration node) {
        className = node.getName().getIdentifier();
        return true;
    }

    @Override
    public boolean visit(MethodDeclaration node) {
        if (Modifier.isPublic(node.getModifiers()) && Modifier.isStatic(node.getModifiers())) {
            String returnType = node.getReturnType2().toString();
            if (returnType.equals(className)) {
                hasInstanceGetter = true;
            }
        }
        return true;
    }

    public boolean hasValidInstanceGetter() {
        return hasInstanceGetter;
    }
}
