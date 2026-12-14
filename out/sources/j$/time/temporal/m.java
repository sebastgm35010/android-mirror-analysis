package j$.time.temporal;

import j$.time.AbstractC0896d;
import j$.time.C0884c;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface m {
    default Object b(s sVar) {
        if (sVar == r.f48338a || sVar == r.f48339b || sVar == r.f48340c) {
            return null;
        }
        return sVar.a(this);
    }

    boolean d(p pVar);

    default u e(p pVar) {
        if (!(pVar instanceof a)) {
            Objects.requireNonNull(pVar, "field");
            return pVar.R(this);
        }
        if (d(pVar)) {
            return pVar.v();
        }
        throw new t(AbstractC0896d.a("Unsupported field: ", pVar));
    }

    long f(p pVar);

    default int h(p pVar) {
        u uVarE = e(pVar);
        if (!uVarE.h()) {
            throw new t("Invalid field " + pVar + " for get() method, use getLong() instead");
        }
        long jF = f(pVar);
        if (uVarE.i(jF)) {
            return (int) jF;
        }
        throw new C0884c("Invalid value for " + pVar + " (valid values " + uVarE + "): " + jF);
    }
}
