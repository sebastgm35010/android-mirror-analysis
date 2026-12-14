package j$.nio.file.attribute;

import java.io.IOException;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.PosixFileAttributeView;

/* JADX INFO: renamed from: j$.nio.file.attribute.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0864c implements InterfaceC0866e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasicFileAttributeView f48074a;

    private /* synthetic */ C0864c(BasicFileAttributeView basicFileAttributeView) {
        this.f48074a = basicFileAttributeView;
    }

    public static /* synthetic */ InterfaceC0866e c(BasicFileAttributeView basicFileAttributeView) {
        if (basicFileAttributeView == null) {
            return null;
        }
        if (basicFileAttributeView instanceof C0865d) {
            return ((C0865d) basicFileAttributeView).f48075a;
        }
        if (basicFileAttributeView instanceof DosFileAttributeView) {
            return h.c((DosFileAttributeView) basicFileAttributeView);
        }
        return basicFileAttributeView instanceof PosixFileAttributeView ? x.c((PosixFileAttributeView) basicFileAttributeView) : new C0864c(basicFileAttributeView);
    }

    @Override // j$.nio.file.attribute.InterfaceC0866e
    public final /* synthetic */ void b(v vVar, v vVar2, v vVar3) throws IOException {
        this.f48074a.setTimes(n.d(vVar), n.d(vVar2), n.d(vVar3));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof C0864c) {
            obj = ((C0864c) obj).f48074a;
        }
        return this.f48074a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48074a.hashCode();
    }

    @Override // j$.nio.file.attribute.InterfaceC0863b
    public final /* synthetic */ String name() {
        return this.f48074a.name();
    }

    @Override // j$.nio.file.attribute.InterfaceC0866e
    public final /* synthetic */ BasicFileAttributes readAttributes() {
        return C0867f.a(this.f48074a.readAttributes());
    }
}
