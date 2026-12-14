package j$.time;

import j$.time.temporal.ChronoUnit;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f48349d = new u(0, 0, 0);
    private static final long serialVersionUID = -3587258372562876L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f48350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48352c;

    static {
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
        j$.desugar.sun.nio.fs.g.b(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    private u(int i7, int i8, int i9) {
        this.f48350a = i7;
        this.f48351b = i8;
        this.f48352c = i9;
    }

    static u a(DataInput dataInput) throws IOException {
        int i7 = dataInput.readInt();
        int i8 = dataInput.readInt();
        int i9 = dataInput.readInt();
        return ((i7 | i8) | i9) == 0 ? f48349d : new u(i7, i8, i9);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new v((byte) 14, this);
    }

    final void b(DataOutput dataOutput) {
        dataOutput.writeInt(this.f48350a);
        dataOutput.writeInt(this.f48351b);
        dataOutput.writeInt(this.f48352c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f48350a == uVar.f48350a && this.f48351b == uVar.f48351b && this.f48352c == uVar.f48352c;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f48352c, 16) + Integer.rotateLeft(this.f48351b, 8) + this.f48350a;
    }

    public final String toString() {
        if (this == f48349d) {
            return "P0D";
        }
        StringBuilder sb = new StringBuilder("P");
        int i7 = this.f48350a;
        if (i7 != 0) {
            sb.append(i7);
            sb.append('Y');
        }
        int i8 = this.f48351b;
        if (i8 != 0) {
            sb.append(i8);
            sb.append('M');
        }
        int i9 = this.f48352c;
        if (i9 != 0) {
            sb.append(i9);
            sb.append('D');
        }
        return sb.toString();
    }
}
