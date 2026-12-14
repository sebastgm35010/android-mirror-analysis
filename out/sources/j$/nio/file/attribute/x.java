package j$.nio.file.attribute;

import java.io.IOException;
import java.nio.file.attribute.PosixFileAttributeView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements InterfaceC0866e, t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PosixFileAttributeView f48094a;

    private /* synthetic */ x(PosixFileAttributeView posixFileAttributeView) {
        this.f48094a = posixFileAttributeView;
    }

    public static /* synthetic */ x c(PosixFileAttributeView posixFileAttributeView) {
        if (posixFileAttributeView == null) {
            return null;
        }
        return new x(posixFileAttributeView);
    }

    @Override // j$.nio.file.attribute.t
    public final /* synthetic */ void a(D d7) throws IOException {
        this.f48094a.setOwner(C.a(d7));
    }

    @Override // j$.nio.file.attribute.InterfaceC0866e
    public final /* synthetic */ void b(v vVar, v vVar2, v vVar3) throws IOException {
        this.f48094a.setTimes(n.d(vVar), n.d(vVar2), n.d(vVar3));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof x) {
            obj = ((x) obj).f48094a;
        }
        return this.f48094a.equals(obj);
    }

    @Override // j$.nio.file.attribute.t
    public final /* synthetic */ D getOwner() {
        return B.a(this.f48094a.getOwner());
    }

    public final /* synthetic */ int hashCode() {
        return this.f48094a.hashCode();
    }

    @Override // j$.nio.file.attribute.InterfaceC0863b
    public final /* synthetic */ String name() {
        return this.f48094a.name();
    }

    @Override // j$.nio.file.attribute.InterfaceC0866e
    public final /* synthetic */ BasicFileAttributes readAttributes() {
        return C0867f.a(this.f48094a.readAttributes());
    }
}
