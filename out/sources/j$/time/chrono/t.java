package j$.time.chrono;

import androidx.exifinterface.media.ExifInterface;
import j$.time.C0884c;
import j$.time.Instant;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends AbstractC0885a implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f48208d = new t();
    private static final long serialVersionUID = -1440403870442975015L;

    private t() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static boolean x(long j7) {
        return (3 & j7) == 0 && (j7 % 100 != 0 || j7 % 400 == 0);
    }

    @Override // j$.time.chrono.m
    public final String F() {
        return "iso8601";
    }

    @Override // j$.time.chrono.m
    public final String L() {
        return ExifInterface.TAG_RW2_ISO;
    }

    @Override // j$.time.chrono.m
    public final n T(int i7) {
        if (i7 == 0) {
            return u.BCE;
        }
        if (i7 == 1) {
            return u.CE;
        }
        throw new C0884c("Invalid era: " + i7);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC0886b o(j$.time.temporal.m mVar) {
        return j$.time.i.H(mVar);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC0889e s(j$.time.k kVar) {
        return j$.time.k.x(kVar);
    }

    @Override // j$.time.chrono.m
    public final InterfaceC0894j t(Instant instant, j$.time.A a7) {
        return j$.time.E.x(instant, a7);
    }

    Object writeReplace() {
        return new F((byte) 1, this);
    }
}
