package a2;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f1352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f1353d;

    a(String str, String str2, List list, g gVar) {
        this.f1350a = str;
        this.f1351b = str2;
        this.f1353d = gVar;
        this.f1352c = list;
    }

    public b2.d a(int i7) {
        for (b2.d dVar : this.f1352c) {
            if (dVar.a() == i7) {
                return dVar;
            }
        }
        return null;
    }

    b2.d b(int i7, List list) {
        for (b2.d dVar : this.f1352c) {
            if (dVar.a() == i7) {
                dVar.f(list);
                return dVar;
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f1350a, ((a) obj).f1350a);
    }

    public int hashCode() {
        return Objects.hash(this.f1350a);
    }

    public String toString() {
        return "CarDevice{did='" + this.f1350a + "', name='" + this.f1351b + "'}";
    }
}
