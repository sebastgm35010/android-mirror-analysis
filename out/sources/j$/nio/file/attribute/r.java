package j$.nio.file.attribute;

import java.io.IOException;
import java.nio.file.attribute.AclFileAttributeView;
import java.nio.file.attribute.FileOwnerAttributeView;
import java.nio.file.attribute.PosixFileAttributeView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FileOwnerAttributeView f48086a;

    private /* synthetic */ r(FileOwnerAttributeView fileOwnerAttributeView) {
        this.f48086a = fileOwnerAttributeView;
    }

    public static /* synthetic */ t c(FileOwnerAttributeView fileOwnerAttributeView) {
        if (fileOwnerAttributeView == null) {
            return null;
        }
        if (fileOwnerAttributeView instanceof s) {
            return ((s) fileOwnerAttributeView).f48087a;
        }
        if (fileOwnerAttributeView instanceof AclFileAttributeView) {
            return C0862a.c((AclFileAttributeView) fileOwnerAttributeView);
        }
        return fileOwnerAttributeView instanceof PosixFileAttributeView ? x.c((PosixFileAttributeView) fileOwnerAttributeView) : new r(fileOwnerAttributeView);
    }

    @Override // j$.nio.file.attribute.t
    public final /* synthetic */ void a(D d7) throws IOException {
        this.f48086a.setOwner(C.a(d7));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof r) {
            obj = ((r) obj).f48086a;
        }
        return this.f48086a.equals(obj);
    }

    @Override // j$.nio.file.attribute.t
    public final /* synthetic */ D getOwner() {
        return B.a(this.f48086a.getOwner());
    }

    public final /* synthetic */ int hashCode() {
        return this.f48086a.hashCode();
    }

    @Override // j$.nio.file.attribute.InterfaceC0863b
    public final /* synthetic */ String name() {
        return this.f48086a.name();
    }
}
