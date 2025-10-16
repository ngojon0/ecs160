package hwvisitor.visitors;

import org.eclipse.jdt.core.dom.ASTVisitor;
import org.eclipse.jdt.core.dom.FieldDeclaration;
import org.eclipse.jdt.core.dom.Modifier;
import org.eclipse.jdt.core.dom.TypeDeclaration;

public class VarForInstanceVisitor extends ASTVisitor {
    private String className;
    private boolean hasPrivateStaticInstanceVar = false;

    @Override
    public boolean visit(TypeDeclaration node) {
        className = node.getName().getIdentifier();
        return true;
    }

    @Override
    public boolean visit(FieldDeclaration node) {
        if (Modifier.isPrivate(node.getModifiers()) && Modifier.isStatic(node.getModifiers())) {
            if (node.getType().toString().equals(className)) {
                hasPrivateStaticInstanceVar = true;
            }
        }
        return true;
    }

    public boolean hasPrivateStaticInstanceVar() {
        return hasPrivateStaticInstanceVar;
    }
}
