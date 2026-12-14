package j$.nio.file;

import java.nio.file.OpenOption;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements OpenOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f48130a;

    private /* synthetic */ u(v vVar) {
        this.f48130a = vVar;
    }

    public static /* synthetic */ OpenOption a(v vVar) {
        if (vVar == null) {
            return null;
        }
        if (vVar instanceof t) {
            return ((t) vVar).f48129a;
        }
        if (!(vVar instanceof LinkOption)) {
            return vVar instanceof H ? AbstractC0878l.a((H) vVar) : new u(vVar);
        }
        return java.nio.file.LinkOption.NOFOLLOW_LINKS;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        v vVar = this.f48130a;
        if (obj instanceof u) {
            obj = ((u) obj).f48130a;
        }
        return vVar.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48130a.hashCode();
    }
}
