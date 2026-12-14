package j$.time.chrono;

import j$.time.C0884c;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements n, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f48217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final z[] f48218e;
    private static final long serialVersionUID = 1466499369062886794L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f48219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient j$.time.i f48220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient String f48221c;

    static {
        z zVar = new z(-1, j$.time.i.e0(1868, 1, 1), "Meiji");
        f48217d = zVar;
        f48218e = new z[]{zVar, new z(0, j$.time.i.e0(1912, 7, 30), "Taisho"), new z(1, j$.time.i.e0(1926, 12, 25), "Showa"), new z(2, j$.time.i.e0(1989, 1, 8), "Heisei"), new z(3, j$.time.i.e0(2019, 5, 1), "Reiwa")};
    }

    private z(int i7, j$.time.i iVar, String str) {
        this.f48219a = i7;
        this.f48220b = iVar;
        this.f48221c = str;
    }

    static z o(j$.time.i iVar) {
        if (iVar.b0(y.f48213d)) {
            throw new C0884c("JapaneseDate before Meiji 6 are not supported");
        }
        z[] zVarArr = f48218e;
        for (int length = zVarArr.length - 1; length >= 0; length--) {
            z zVar = zVarArr[length];
            if (iVar.compareTo(zVar.f48220b) >= 0) {
                return zVar;
            }
        }
        return null;
    }

    static z q() {
        z[] zVarArr = f48218e;
        return zVarArr[zVarArr.length - 1];
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static z t(int i7) {
        int i8 = i7 + 1;
        if (i8 >= 0) {
            z[] zVarArr = f48218e;
            if (i8 < zVarArr.length) {
                return zVarArr[i8];
            }
        }
        throw new C0884c("Invalid era: " + i7);
    }

    static long v() {
        long jF = j$.time.temporal.a.DAY_OF_YEAR.v().f();
        for (z zVar : f48218e) {
            jF = Math.min(jF, ((zVar.f48220b.c0() ? 366 : 365) - zVar.f48220b.Y()) + 1);
            if (zVar.s() != null) {
                jF = Math.min(jF, zVar.s().f48220b.Y() - 1);
            }
        }
        return jF;
    }

    private Object writeReplace() {
        return new F((byte) 5, this);
    }

    static long x() {
        int iA0 = 1000000000 - q().f48220b.a0();
        z[] zVarArr = f48218e;
        int iA1 = zVarArr[0].f48220b.a0();
        for (int i7 = 1; i7 < zVarArr.length; i7++) {
            z zVar = zVarArr[i7];
            iA0 = Math.min(iA0, (zVar.f48220b.a0() - iA1) + 1);
            iA1 = zVar.f48220b.a0();
        }
        return iA0;
    }

    @Override // j$.time.chrono.n, j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        return pVar == aVar ? w.f48211d.x(aVar) : super.e(pVar);
    }

    @Override // j$.time.chrono.n
    public final int n() {
        return this.f48219a;
    }

    final j$.time.i r() {
        return this.f48220b;
    }

    final z s() {
        if (this == q()) {
            return null;
        }
        return t(this.f48219a + 1);
    }

    public final String toString() {
        return this.f48221c;
    }

    final void z(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(this.f48219a);
    }
}
