package j$.nio.file;

import java.nio.file.OpenOption;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OpenOption f48129a;

    private /* synthetic */ t(OpenOption openOption) {
        this.f48129a = openOption;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [j$.nio.file.v, java.nio.file.StandardOpenOption] */
    /* JADX WARN: Type inference failed for: r1v4, types: [j$.nio.file.v, java.nio.file.LinkOption] */
    public static /* synthetic */ v a(OpenOption openOption) {
        if (openOption == 0) {
            return null;
        }
        if (openOption instanceof u) {
            return ((u) openOption).f48130a;
        }
        if (!(openOption instanceof LinkOption)) {
            return openOption instanceof H ? AbstractC0878l.a((H) openOption) : new t(openOption);
        }
        return java.nio.file.LinkOption.NOFOLLOW_LINKS;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof t) {
            obj = ((t) obj).f48129a;
        }
        return this.f48129a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48129a.hashCode();
    }
}
