// Singleton Design Pattern
package com.design;

// ---------- Eager loading ----------
// The object is created when the class is loaded, even if it is never used.
class EagerSingleton {

    // 2. One static object, created here. "final" means it can never be replaced.
    private static final EagerSingleton INSTANCE = new EagerSingleton();

    // 1. Private constructor: nobody outside this class can write "new EagerSingleton()".
    private EagerSingleton() {
    }

    // 3. Public method that returns the one and only object.
    public static EagerSingleton getObject() {
        return INSTANCE;
    }
}

// ---------- Lazy loading ----------
// The object is created only when getObject() is called for the first time.
// Note: this version is NOT thread-safe. Two threads can both see null
// at the same moment and create two objects.
class LazySingleton {

    private static LazySingleton instance;

    private LazySingleton() {
    }

    public static LazySingleton getObject() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }
}

// ---------- Lazy loading, thread-safe ----------
// Double-checked locking: only one thread can create the object.
class ThreadSafeSingleton {

    // volatile makes sure every thread sees the fully created object
    private static volatile ThreadSafeSingleton instance;

    private ThreadSafeSingleton() {
    }

    public static ThreadSafeSingleton getObject() {
        if (instance == null) {                          // 1st check (no lock, fast)
            synchronized (ThreadSafeSingleton.class) {
                if (instance == null) {                  // 2nd check (inside the lock)
                    instance = new ThreadSafeSingleton();
                }
            }
        }
        return instance;
    }
}

public class Day12 {
    public static void main(String[] args) {

        // The private constructor stops this from compiling:
        // EagerSingleton wrong = new EagerSingleton();   // compile error

        // No matter how many times getObject() is called,
        // the same object is returned every time.
        EagerSingleton e1 = EagerSingleton.getObject();
        EagerSingleton e2 = EagerSingleton.getObject();
        System.out.println("Eager      : " + e1);
        System.out.println("Eager      : " + e2);
        System.out.println("Same object? " + (e1 == e2));
        System.out.println();

        LazySingleton l1 = LazySingleton.getObject();
        LazySingleton l2 = LazySingleton.getObject();
        System.out.println("Lazy       : " + l1);
        System.out.println("Lazy       : " + l2);
        System.out.println("Same object? " + (l1 == l2));
        System.out.println();

        ThreadSafeSingleton t1 = ThreadSafeSingleton.getObject();
        ThreadSafeSingleton t2 = ThreadSafeSingleton.getObject();
        System.out.println("ThreadSafe : " + t1);
        System.out.println("ThreadSafe : " + t2);
        System.out.println("Same object? " + (t1 == t2));
    }
}