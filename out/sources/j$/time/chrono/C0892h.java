package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: renamed from: j$.time.chrono.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0892h implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f48179e = 0;
    private static final long serialVersionUID = 57387258289L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f48180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f48181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f48182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f48183d;

    static {
        j$.desugar.sun.nio.fs.g.b(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    C0892h(m mVar, int i7, int i8, int i9) {
        this.f48180a = mVar;
        this.f48181b = i7;
        this.f48182c = i8;
        this.f48183d = i9;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void a(DataOutput dataOutput) throws IOException {
        dataOutput.writeUTF(this.f48180a.L());
        dataOutput.writeInt(this.f48181b);
        dataOutput.writeInt(this.f48182c);
        dataOutput.writeInt(this.f48183d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0892h)) {
            return false;
        }
        C0892h c0892h = (C0892h) obj;
        if (this.f48181b == c0892h.f48181b && this.f48182c == c0892h.f48182c && this.f48183d == c0892h.f48183d) {
            if (((AbstractC0885a) this.f48180a).equals(c0892h.f48180a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((AbstractC0885a) this.f48180a).hashCode() ^ (Integer.rotateLeft(this.f48183d, 16) + (Integer.rotateLeft(this.f48182c, 8) + this.f48181b));
    }

    public final String toString() {
        m mVar = this.f48180a;
        int i7 = this.f48183d;
        int i8 = this.f48182c;
        int i9 = this.f48181b;
        if (i9 == 0 && i8 == 0 && i7 == 0) {
            return ((AbstractC0885a) mVar).L() + " P0D";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((AbstractC0885a) mVar).L());
        sb.append(" P");
        if (i9 != 0) {
            sb.append(i9);
            sb.append('Y');
        }
        if (i8 != 0) {
            sb.append(i8);
            sb.append('M');
        }
        if (i7 != 0) {
            sb.append(i7);
            sb.append('D');
        }
        return sb.toString();
    }

    protected Object writeReplace() {
        return new F((byte) 9, this);
    }
}
