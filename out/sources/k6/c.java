package k6;

import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f48722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f48723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f48724c;

    public c(Object obj, Object obj2, Object obj3) {
        this.f48722a = obj;
        this.f48723b = obj2;
        this.f48724c = obj3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Objects.equals(this.f48722a, cVar.f48722a) && Objects.equals(this.f48723b, cVar.f48723b) && Objects.equals(this.f48724c, cVar.f48724c);
    }

    public int hashCode() {
        return (Objects.hashCode(this.f48722a) ^ Objects.hashCode(this.f48723b)) ^ Objects.hashCode(this.f48724c);
    }

    public String toString() {
        return "ThreeTuple{A: " + this.f48722a + "; b: " + this.f48723b + "; c: " + this.f48724c + "}";
    }
}
