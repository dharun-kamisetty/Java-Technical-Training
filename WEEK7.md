# Multithreading in Java (Key Methods)

- **start()**  
  - Creates a new thread and calls the `run()` method internally.  
  - Executes in **a separate thread**.  

- **run()**  
  - Contains the code that defines the thread's task.  
  - Called automatically by `start()`, but if called directly, it runs like a normal method (not in a new thread).  

- **sleep(ms)**  
  - Pauses the current thread for the given time (in milliseconds).  
  - The thread remains alive but does not consume CPU during sleep.  

- **join()**  
  - Makes one thread wait until another thread finishes execution.  
  - Useful for ensuring sequential execution of multiple threads.  
