package j$.nio.file.attribute;

import java.io.IOException;
import java.nio.file.attribute.AclFileAttributeView;

/* JADX INFO: renamed from: j$.nio.file.attribute.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0862a implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AclFileAttributeView f48073a;

    private /* synthetic */ C0862a(AclFileAttributeView aclFileAttributeView) {
        this.f48073a = aclFileAttributeView;
    }

    public static /* synthetic */ C0862a c(AclFileAttributeView aclFileAttributeView) {
        if (aclFileAttributeView == null) {
            return null;
        }
        return new C0862a(aclFileAttributeView);
    }

    @Override // j$.nio.file.attribute.t
    public final /* synthetic */ void a(D d7) throws IOException {
        this.f48073a.setOwner(C.a(d7));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof C0862a) {
            obj = ((C0862a) obj).f48073a;
        }
        return this.f48073a.equals(obj);
    }

    @Override // j$.nio.file.attribute.t
    public final /* synthetic */ D getOwner() {
        return B.a(this.f48073a.getOwner());
    }

    public final /* synthetic */ int hashCode() {
        return this.f48073a.hashCode();
    }

    @Override // j$.nio.file.attribute.InterfaceC0863b
    public final /* synthetic */ String name() {
        return this.f48073a.name();
    }
}
