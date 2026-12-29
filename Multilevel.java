
package java;

class D {
    int num = 10;

    void a() {
        System.out.println("class ");
    }
}

class E extends D {

    void a() {
        System.out.println("class A");
        super.a();
    }

    void b() {
        System.out.println("class C");
    }
}

public class Multilevel {

    public static void main(String[] args) {

        E obj = new E();

        System.out.println(obj.num);

        obj.a();

        obj.b();
    }
}
