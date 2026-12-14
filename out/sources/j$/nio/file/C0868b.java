package j$.nio.file;

import java.nio.file.CopyOption;
import java.nio.file.StandardCopyOption;

/* JADX INFO: renamed from: j$.nio.file.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0868b implements InterfaceC0870d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CopyOption f48097a;

    private /* synthetic */ C0868b(CopyOption copyOption) {
        this.f48097a = copyOption;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [j$.nio.file.d, java.nio.file.StandardCopyOption] */
    /* JADX WARN: Type inference failed for: r1v3, types: [j$.nio.file.d, java.nio.file.StandardCopyOption] */
    /* JADX WARN: Type inference failed for: r1v4, types: [j$.nio.file.d, java.nio.file.StandardCopyOption] */
    /* JADX WARN: Type inference failed for: r1v6, types: [j$.nio.file.d, java.nio.file.LinkOption] */
    public static /* synthetic */ InterfaceC0870d a(CopyOption copyOption) {
        if (copyOption == 0) {
            return null;
        }
        if (copyOption instanceof C0869c) {
            return ((C0869c) copyOption).f48098a;
        }
        if (copyOption instanceof LinkOption) {
            return java.nio.file.LinkOption.NOFOLLOW_LINKS;
        }
        if (!(copyOption instanceof G)) {
            return new C0868b(copyOption);
        }
        G g7 = (G) copyOption;
        if (g7 == G.REPLACE_EXISTING) {
            return StandardCopyOption.REPLACE_EXISTING;
        }
        return g7 == G.COPY_ATTRIBUTES ? StandardCopyOption.COPY_ATTRIBUTES : StandardCopyOption.ATOMIC_MOVE;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof C0868b) {
            obj = ((C0868b) obj).f48097a;
        }
        return this.f48097a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48097a.hashCode();
    }
}
