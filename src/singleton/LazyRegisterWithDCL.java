package singleton;

public class LazyRegisterWithDCL {
    private LazyRegisterWithDCL(){

    }
    private static LazyRegisterWithDCL instance;
    public static LazyRegisterWithDCL getInstacne(){
        if (instance==null){
            synchronized(LazyRegisterWithDCL.class){
                if (instance==null){
                    instance=new LazyRegisterWithDCL();
                }

            }
        }
        return instance;
    }

}
