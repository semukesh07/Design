package org.example.CREATIONALPATTERNS;


class EagerLoadingLogger{

    private static final EagerLoadingLogger logger = new EagerLoadingLogger();
    private EagerLoadingLogger(){

    }

    public static EagerLoadingLogger getInstance(){
            return logger;
    }

    public void log(String msg){
        System.out.println("Logging a message : " + msg);
    }


}

class LazyLoadingLogger{

    private static final LazyLoadingLogger logger = null;
    private LazyLoadingLogger(){

    }

    public static LazyLoadingLogger getInstance(){
        if(logger == null){
            return new LazyLoadingLogger();
        }
        return logger;
    }

    public void log(String msg){
        System.out.println("Logging a message : " + msg);
    }

}

class SynchronisedSingletonLogger{

    private static final SynchronisedSingletonLogger logger = null;

    private SynchronisedSingletonLogger(){}

    public static synchronized  SynchronisedSingletonLogger getInstance(){
        if(logger == null){
            return new SynchronisedSingletonLogger();
        }
        return logger;
    }

    public void log(String msg){
        System.out.println("Logging a message : " + msg);
    }

}

public class singletonPattern {
    static void main() {
        EagerLoadingLogger.getInstance().log("message1");

        LazyLoadingLogger.getInstance().log("laszy loading message 2");

        SynchronisedSingletonLogger.getInstance().log("thread safe sinleton class");
    }
}
