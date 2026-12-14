package kotlinx.coroutines.internal;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j {
    public static final void a(int i7) {
        if (i7 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i7).toString());
    }
}
