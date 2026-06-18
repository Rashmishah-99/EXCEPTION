class Method {  

    public static void main(String v[]) {  
        MethodDemo.show('h');                 
        MethodDemo.show(15);                 
        MethodDemo.show(34.67f);             
        MethodDemo.show("RK University");     
    }  
}  

class MethodDemo {  

    static void show(char x) {  
        System.out.println("char x := " + x);  
    }  

    static void show(int x) {  
        System.out.println("int x := " + x);  
    }  

    static void show(float x) {  
        System.out.println("float x := " + x);  
    }  

    static void show(String x) {  
        System.out.println("String x := " + x);  
    }  
}