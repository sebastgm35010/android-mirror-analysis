package kotlin.reflect.jvm.internal.impl.storage;

/* JADX INFO: loaded from: classes7.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f52173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f52174b = Thread.currentThread();

    a(Object obj) {
        this.f52173a = obj;
    }

    public Object a() {
        if (b()) {
            return this.f52173a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    public boolean b() {
        return this.f52174b == Thread.currentThread();
    }
}
