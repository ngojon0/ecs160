package hwvisitor;
import org.eclipse.jdt.core.dom.ASTNode;
import org.eclipse.jdt.core.dom.TypeDeclaration;

import hwvisitor.visitors.ConstructorCallChecker;
import hwvisitor.visitors.ConstructorStatsVisitor;
import hwvisitor.visitors.InstanceGetterVisitor;
import hwvisitor.visitors.VarForInstanceVisitor;



public final class SingletonChecker {
    private SingletonChecker() {}

    public static boolean checkPrivateConstructor(ASTNode ast) {
        // TODO
        ConstructorStatsVisitor visitor = new ConstructorStatsVisitor();
        ast.accept(visitor);
        return visitor.hasOnlyPrivateConstructor();
    }

    public static boolean checkInstanceGetter(ASTNode ast) {
        // TODO
        InstanceGetterVisitor visitor = new InstanceGetterVisitor();
        ast.accept(visitor);
        return visitor.hasValidInstanceGetter();
    }

    public static boolean checkPrivateStaticVarForInstance(ASTNode ast) {
        VarForInstanceVisitor visitor = new VarForInstanceVisitor();
        ast.accept(visitor);
        return visitor.hasPrivateStaticInstanceVar();
    }
    

    public static boolean checkConstructorCalledCorrectly(ASTNode ast) {

        if (ast instanceof TypeDeclaration) {
            String className = ((TypeDeclaration) ast).getName().getIdentifier();
    
            ConstructorCallChecker checker = new ConstructorCallChecker(className);
            ast.accept(checker);
    
            return checker.isConstructorCalledOnce();
        }
        
        return true; 
    }
    

    public static boolean checkCouldBeSingleton(ASTNode ast) {
        return checkPrivateConstructor(ast)
            && checkInstanceGetter(ast)
            && checkPrivateStaticVarForInstance(ast)
            && checkConstructorCalledCorrectly(ast);
    }
}
