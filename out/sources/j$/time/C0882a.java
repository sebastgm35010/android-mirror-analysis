package j$.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: renamed from: j$.time.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0882a extends AbstractC0883b implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final C0882a f48158b;
    private static final long serialVersionUID = 6740630888130243051L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f48159a;

    static {
        System.currentTimeMillis();
        f48158b = new C0882a(B.f48140e);
    }

    C0882a(B b7) {
        this.f48159a = b7;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
    }

    @Override // j$.time.AbstractC0883b
    public final long a() {
        return System.currentTimeMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0882a)) {
            return false;
        }
        return this.f48159a.equals(((C0882a) obj).f48159a);
    }

    public final int hashCode() {
        return this.f48159a.hashCode() + 1;
    }

    public final String toString() {
        return "SystemClock[" + this.f48159a + "]";
    }
}
