class Twogen<T,V> {
    T obj;
    V obj2;
    Twogen (T o, V o2) {
        obj = o;
        obj2 = o2;
    }
    T getObj() {
        return obj;
    
}
    V getObj2() {
        return obj2;
    }
    void showType() {
        System.out.println("Type of T is " + obj.getClass().getName());
        System.out.println("Type of V is " + obj2.getClass().getName());
    }


class T3{
    
    public static void main(String[] args) {
        Twogen<Integer,String> tgobj=new Twogen<Integer,String>(88,"Generics");
        tgobj.showType();
        int v=tgobj.getObj();
        System.out.println("Value of v: " + v);
        String str=tgobj.getObj2();
        System.out.println("Value of str: " + str);
}}
