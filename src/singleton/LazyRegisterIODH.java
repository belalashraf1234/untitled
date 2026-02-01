package singleton;

public class LazyRegisterIODH {
    private LazyRegisterIODH(){

    }

    private static class RegisteryHolder {
        static LazyRegisterIODH instance=new LazyRegisterIODH();
    
    }
    public static LazyRegisterIODH getInstance(){
        return RegisteryHolder.instance;
    }

}
