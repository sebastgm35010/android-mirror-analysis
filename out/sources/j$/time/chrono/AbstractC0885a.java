package j$.time.chrono;

import androidx.exifinterface.media.ExifInterface;
import j$.time.C0884c;
import java.util.Locale;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: j$.time.chrono.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0885a implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap f48172a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f48173b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f48174c = 0;

    static {
        new Locale("ja", "JP", "JP");
    }

    protected AbstractC0885a() {
    }

    static m n(String str) {
        Objects.requireNonNull(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap = f48172a;
            m mVar = (m) concurrentHashMap.get(str);
            if (mVar == null) {
                mVar = (m) f48173b.get(str);
            }
            if (mVar != null) {
                return mVar;
            }
            if (concurrentHashMap.get(ExifInterface.TAG_RW2_ISO) != null) {
                for (m mVar2 : ServiceLoader.load(m.class)) {
                    if (str.equals(mVar2.L()) || str.equals(mVar2.F())) {
                        return mVar2;
                    }
                }
                throw new C0884c("Unknown chronology: ".concat(str));
            }
            p pVar = p.f48190o;
            v(pVar, pVar.L());
            w wVar = w.f48211d;
            v(wVar, wVar.L());
            B b7 = B.f48161d;
            v(b7, b7.L());
            H h7 = H.f48168d;
            v(h7, h7.L());
            for (AbstractC0885a abstractC0885a : ServiceLoader.load(AbstractC0885a.class, null)) {
                if (!abstractC0885a.L().equals(ExifInterface.TAG_RW2_ISO)) {
                    v(abstractC0885a, abstractC0885a.L());
                }
            }
            t tVar = t.f48208d;
            v(tVar, tVar.L());
        }
    }

    static m v(AbstractC0885a abstractC0885a, String str) {
        String strF;
        m mVar = (m) f48172a.putIfAbsent(str, abstractC0885a);
        if (mVar == null && (strF = abstractC0885a.F()) != null) {
            f48173b.putIfAbsent(strF, abstractC0885a);
        }
        return mVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return L().compareTo(((m) obj).L());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC0885a) && L().compareTo(((AbstractC0885a) obj).L()) == 0;
    }

    public final int hashCode() {
        return getClass().hashCode() ^ L().hashCode();
    }

    public final String toString() {
        return L();
    }
}
