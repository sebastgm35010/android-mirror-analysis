package j$.nio.file;

import java.nio.file.CopyOption;
import java.nio.file.StandardCopyOption;

/* JADX INFO: renamed from: j$.nio.file.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0869c implements CopyOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0870d f48098a;

    private /* synthetic */ C0869c(InterfaceC0870d interfaceC0870d) {
        this.f48098a = interfaceC0870d;
    }

    public static /* synthetic */ CopyOption a(InterfaceC0870d interfaceC0870d) {
        if (interfaceC0870d == null) {
            return null;
        }
        if (interfaceC0870d instanceof C0868b) {
            return ((C0868b) interfaceC0870d).f48097a;
        }
        if (interfaceC0870d instanceof LinkOption) {
            return java.nio.file.LinkOption.NOFOLLOW_LINKS;
        }
        if (!(interfaceC0870d instanceof G)) {
            return new C0869c(interfaceC0870d);
        }
        G g7 = (G) interfaceC0870d;
        if (g7 == G.REPLACE_EXISTING) {
            return StandardCopyOption.REPLACE_EXISTING;
        }
        return g7 == G.COPY_ATTRIBUTES ? StandardCopyOption.COPY_ATTRIBUTES : StandardCopyOption.ATOMIC_MOVE;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC0870d interfaceC0870d = this.f48098a;
        if (obj instanceof C0869c) {
            obj = ((C0869c) obj).f48098a;
        }
        return interfaceC0870d.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48098a.hashCode();
    }
}
