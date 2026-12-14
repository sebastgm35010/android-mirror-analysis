package g6;

import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements Serializable {
    private static final long serialVersionUID = 1971226328211649661L;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f() == aVar.f() && k().equals(aVar.k()) && g.a(i(), aVar.i());
    }

    public int f() {
        return j().b(n());
    }

    public String g(Locale locale) {
        return j().d(n(), locale);
    }

    public String h(Locale locale) {
        return j().f(n(), locale);
    }

    public int hashCode() {
        return (f() * 17) + k().hashCode() + i().hashCode();
    }

    protected abstract org.joda.time.a i();

    public abstract org.joda.time.c j();

    public org.joda.time.d k() {
        return j().n();
    }

    public int l(Locale locale) {
        return j().i(locale);
    }

    public int m() {
        return j().j();
    }

    protected abstract long n();

    public int o() {
        return j().k();
    }

    public String p() {
        return j().l();
    }

    public String toString() {
        return "Property[" + p() + "]";
    }
}
