package j$.time.zone;

import j$.time.B;
import j$.time.Duration;
import j$.time.k;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Comparable, Serializable {
    private static final long serialVersionUID = -6946044323557704546L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f48365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f48366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f48367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final B f48368d;

    b(long j7, B b7, B b8) {
        this.f48365a = j7;
        this.f48366b = k.f0(j7, 0, b7);
        this.f48367c = b7;
        this.f48368d = b8;
    }

    b(k kVar, B b7, B b8) {
        this.f48365a = kVar.X(b7);
        this.f48366b = kVar;
        this.f48367c = b7;
        this.f48368d = b8;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 2, this);
    }

    public final B H() {
        return this.f48368d;
    }

    public final B J() {
        return this.f48367c;
    }

    final List K() {
        return R() ? Collections.emptyList() : j$.desugar.sun.nio.fs.g.b(new Object[]{this.f48367c, this.f48368d});
    }

    public final boolean R() {
        return this.f48368d.Y() > this.f48367c.Y();
    }

    public final long V() {
        return this.f48365a;
    }

    final void Y(DataOutput dataOutput) {
        a.c(this.f48365a, dataOutput);
        a.d(this.f48367c, dataOutput);
        a.d(this.f48368d, dataOutput);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f48365a, ((b) obj).f48365a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f48365a == bVar.f48365a && this.f48367c.equals(bVar.f48367c) && this.f48368d.equals(bVar.f48368d);
    }

    public final int hashCode() {
        return (this.f48366b.hashCode() ^ this.f48367c.hashCode()) ^ Integer.rotateLeft(this.f48368d.hashCode(), 16);
    }

    public final k n() {
        return this.f48366b.h0(this.f48368d.Y() - this.f48367c.Y());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Transition[");
        sb.append(R() ? "Gap" : "Overlap");
        sb.append(" at ");
        sb.append(this.f48366b);
        sb.append(this.f48367c);
        sb.append(" to ");
        sb.append(this.f48368d);
        sb.append(']');
        return sb.toString();
    }

    public final k v() {
        return this.f48366b;
    }

    public final Duration x() {
        return Duration.ofSeconds(this.f48368d.Y() - this.f48367c.Y());
    }
}
