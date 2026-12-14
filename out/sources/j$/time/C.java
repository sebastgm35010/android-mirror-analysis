package j$.time;

import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class C extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f48145c = 0;
    private static final long serialVersionUID = 8386373296231747096L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f48146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient j$.time.zone.f f48147b;

    C(String str, j$.time.zone.f fVar) {
        this.f48146a = str;
        this.f48147b = fVar;
    }

    static C R(String str) {
        j$.time.zone.f fVarA;
        Objects.requireNonNull(str, "zoneId");
        int length = str.length();
        if (length < 2) {
            throw new C0884c("Invalid ID for region-based ZoneId, invalid format: ".concat(str));
        }
        for (int i7 = 0; i7 < length; i7++) {
            char cCharAt = str.charAt(i7);
            if ((cCharAt < 'a' || cCharAt > 'z') && ((cCharAt < 'A' || cCharAt > 'Z') && ((cCharAt != '/' || i7 == 0) && ((cCharAt < '0' || cCharAt > '9' || i7 == 0) && ((cCharAt != '~' || i7 == 0) && ((cCharAt != '.' || i7 == 0) && ((cCharAt != '_' || i7 == 0) && ((cCharAt != '+' || i7 == 0) && (cCharAt != '-' || i7 == 0))))))))) {
                throw new C0884c("Invalid ID for region-based ZoneId, invalid format: ".concat(str));
            }
        }
        try {
            fVarA = j$.time.zone.j.a(str, true);
        } catch (j$.time.zone.g unused) {
            fVarA = null;
        }
        return new C(str, fVarA);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new v((byte) 7, this);
    }

    @Override // j$.time.A
    final void K(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(7);
        dataOutput.writeUTF(this.f48146a);
    }

    @Override // j$.time.A
    public final String L() {
        return this.f48146a;
    }

    final void Y(DataOutput dataOutput) {
        dataOutput.writeUTF(this.f48146a);
    }

    @Override // j$.time.A
    public final j$.time.zone.f v() {
        j$.time.zone.f fVar = this.f48147b;
        return fVar != null ? fVar : j$.time.zone.j.a(this.f48146a, false);
    }
}
