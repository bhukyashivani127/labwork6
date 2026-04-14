// Common base class
abstract class ProjectBase {
    void debug() {
        System.out.println("Debugging started for this class...");
    }
}

// Class 1
class ModuleA extends ProjectBase {

    void show() {
        System.out.println("This is Module A");
    }
}
class ModuleB extends ProjectBase {

    void show() {
        System.out.println("This is Module B");
    }
}
public class p5 {
    public static void main(String[] args) {

        ModuleA a = new ModuleA();
        ModuleB b = new ModuleB();
        a.show();
        a.debug(); 
        System.out.println();
        b.show();
        b.debug();   
    }
}