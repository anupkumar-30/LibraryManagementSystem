public class ConfigurationManager {

    private  static volatile ConfigurationManager instance;
    private ConfigurationManager(){

    }

    public static ConfigurationManager getInstance(){
        if(instance==null){
            synchronized(ConfigurationManager.class){
                if(instance==null){
                    instance = new ConfigurationManager();
                }
            }
        }
        return instance;
    }


}

//1. Why does synchronized work?
//When multiple threads call getInstance() simultaneously:
//        - Thread 1 acquires the class-level lock.
//        - Thread 2 must wait.
//        - Thread 1 checks instance == null and creates the object.
//        - Thread 1 releases the lock.
//- Thread 2 acquires the lock and finds the existing instance.
/*
There is one disadvantage.

Every time someone calls getInstance(), the method requires acquiring the lock, even after the object has already been created.

This introduces unnecessary synchronization overhead.
* */
//3. Next concept: Double-Checked Locking
