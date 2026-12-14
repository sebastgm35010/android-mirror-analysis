package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultSimpleLock implements SimpleLock {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f52147b;

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultSimpleLock() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    protected final Lock a() {
        return this.f52147b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.SimpleLock
    public void lock() {
        this.f52147b.lock();
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.SimpleLock
    public void unlock() {
        this.f52147b.unlock();
    }

    public DefaultSimpleLock(Lock lock) {
        Intrinsics.j(lock, "lock");
        this.f52147b = lock;
    }

    public /* synthetic */ DefaultSimpleLock(Lock lock, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new ReentrantLock() : lock);
    }
}
