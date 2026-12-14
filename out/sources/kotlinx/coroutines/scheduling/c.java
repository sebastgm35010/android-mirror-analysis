package kotlinx.coroutines.scheduling;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends f {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final c f53183k0 = new c();

    private c() {
        super(l.f53195b, l.f53196c, l.f53197d, "DefaultDispatcher");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.j0
    public String toString() {
        return "Dispatchers.Default";
    }
}
