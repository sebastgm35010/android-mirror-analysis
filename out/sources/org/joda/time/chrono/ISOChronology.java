package org.joda.time.chrono;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public final class ISOChronology extends a {
    private static final ISOChronology Q0;
    private static final ConcurrentHashMap R0;
    private static final long serialVersionUID = -6212696554273812441L;

    private static final class Stub implements Serializable {
        private static final long serialVersionUID = -6212696554273812441L;
        private transient DateTimeZone iZone;

        Stub(DateTimeZone dateTimeZone) {
            this.iZone = dateTimeZone;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            this.iZone = (DateTimeZone) objectInputStream.readObject();
        }

        private Object readResolve() {
            return ISOChronology.W(this.iZone);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.iZone);
        }
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        R0 = concurrentHashMap;
        ISOChronology iSOChronology = new ISOChronology(p.L0());
        Q0 = iSOChronology;
        concurrentHashMap.put(DateTimeZone.UTC, iSOChronology);
    }

    private ISOChronology(org.joda.time.a aVar) {
        super(aVar, null);
    }

    public static ISOChronology V() {
        return W(DateTimeZone.getDefault());
    }

    public static ISOChronology W(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        ConcurrentHashMap concurrentHashMap = R0;
        ISOChronology iSOChronology = (ISOChronology) concurrentHashMap.get(dateTimeZone);
        if (iSOChronology != null) {
            return iSOChronology;
        }
        ISOChronology iSOChronology2 = new ISOChronology(r.X(Q0, dateTimeZone));
        ISOChronology iSOChronology3 = (ISOChronology) concurrentHashMap.putIfAbsent(dateTimeZone, iSOChronology2);
        return iSOChronology3 != null ? iSOChronology3 : iSOChronology2;
    }

    public static ISOChronology X() {
        return Q0;
    }

    private Object writeReplace() {
        return new Stub(p());
    }

    @Override // org.joda.time.a
    public org.joda.time.a L() {
        return Q0;
    }

    @Override // org.joda.time.a
    public org.joda.time.a M(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return dateTimeZone == p() ? this : W(dateTimeZone);
    }

    @Override // org.joda.time.chrono.a
    protected void R(a.C0324a c0324a) {
        if (S().p() == DateTimeZone.UTC) {
            g6.f fVar = new g6.f(q.f59571g0, org.joda.time.d.C(), 100);
            c0324a.H = fVar;
            c0324a.f59510k = fVar.g();
            c0324a.G = new g6.n((g6.f) c0324a.H, org.joda.time.d.a0());
            c0324a.C = new g6.n((g6.f) c0324a.H, c0324a.f59507h, org.joda.time.d.Y());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ISOChronology) {
            return p().equals(((ISOChronology) obj).p());
        }
        return false;
    }

    public int hashCode() {
        return 800855 + p().hashCode();
    }

    public String toString() {
        DateTimeZone dateTimeZoneP = p();
        if (dateTimeZoneP == null) {
            return "ISOChronology";
        }
        return "ISOChronology[" + dateTimeZoneP.getID() + ']';
    }
}
