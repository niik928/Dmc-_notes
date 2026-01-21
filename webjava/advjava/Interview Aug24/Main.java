interface B {
    default void f() { }
}
interface C {
    default void f() { }
}
class D implements B, C {
    public void f() {
        B.super.f();
        C.super.f();
    }
}
class Main {
    public static void main(String[] args) throws Exception {
        D obj = new D();
        obj.f();
        Runtime r = Runtime.getRuntime();
        Process p = r.exec("C:/Windows/System32/notepad.exe");
        p.waitFor();
    }
}