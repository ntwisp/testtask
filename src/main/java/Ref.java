public class Ref {
}

//public class Cache {
//    private final Map<String, String> cache = new ConcurrentHashMap<>();
//
//    public void add(String key, String value) {
//        cache.put(key, value);
//    }
//
//    public String get(String key) {
//        return cache.get(key);
//    }
//}


//public class Cache {
//    private final Map<String, String> cache = new ConcurrentHashMap<>();
//
//    public void putIfAbsent(String key, String value) {
//        cache.putIfAbsent(key, value);
//    }
//
//    public String get(String key) {
//        return cache.get(key);
//    }
//}

//public class Account {
//    private int balance;
//
//    public Account(int balance) {
//        this.balance = balance;
//    }
//
//    public void transfer(Account target, int amount) {
//        Account first = this;
//        Account second = target;
//
//        if (System.identityHashCode(first) > System.identityHashCode(second)) {
//            first = target;
//            second = this;
//        }
//
//        synchronized (first) {
//            synchronized (second) {
//                if (this.balance >= amount) {
//                    this.balance -= amount;
//                    target.balance += amount;
//                }
//            }
//        }
//    }
//}