package n0;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentMap f53569a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: n0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0268a {
        void call(Object... objArr);
    }

    private class b implements InterfaceC0268a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f53570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC0268a f53571b;

        public b(String str, InterfaceC0268a interfaceC0268a) {
            this.f53570a = str;
            this.f53571b = interfaceC0268a;
        }

        @Override // n0.a.InterfaceC0268a
        public void call(Object... objArr) {
            a.this.d(this.f53570a, this);
            this.f53571b.call(objArr);
        }
    }

    private static boolean g(InterfaceC0268a interfaceC0268a, InterfaceC0268a interfaceC0268a2) {
        if (interfaceC0268a.equals(interfaceC0268a2)) {
            return true;
        }
        if (interfaceC0268a2 instanceof b) {
            return interfaceC0268a.equals(((b) interfaceC0268a2).f53571b);
        }
        return false;
    }

    public a a(String str, Object... objArr) {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f53569a.get(str);
        if (concurrentLinkedQueue != null) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                ((InterfaceC0268a) it.next()).call(objArr);
            }
        }
        return this;
    }

    public a b() {
        this.f53569a.clear();
        return this;
    }

    public a c(String str) {
        this.f53569a.remove(str);
        return this;
    }

    public a d(String str, InterfaceC0268a interfaceC0268a) {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f53569a.get(str);
        if (concurrentLinkedQueue != null) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                if (g(interfaceC0268a, (InterfaceC0268a) it.next())) {
                    it.remove();
                    break;
                }
            }
        }
        return this;
    }

    public a e(String str, InterfaceC0268a interfaceC0268a) {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f53569a.get(str);
        if (concurrentLinkedQueue == null) {
            concurrentLinkedQueue = new ConcurrentLinkedQueue();
            ConcurrentLinkedQueue concurrentLinkedQueue2 = (ConcurrentLinkedQueue) this.f53569a.putIfAbsent(str, concurrentLinkedQueue);
            if (concurrentLinkedQueue2 != null) {
                concurrentLinkedQueue = concurrentLinkedQueue2;
            }
        }
        concurrentLinkedQueue.add(interfaceC0268a);
        return this;
    }

    public a f(String str, InterfaceC0268a interfaceC0268a) {
        e(str, new b(str, interfaceC0268a));
        return this;
    }
}
