package j$.nio.file.attribute;

import java.nio.file.attribute.FileOwnerAttributeView;
import java.nio.file.attribute.UserPrincipal;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements FileOwnerAttributeView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f48087a;

    private /* synthetic */ s(t tVar) {
        this.f48087a = tVar;
    }

    public static /* synthetic */ FileOwnerAttributeView a(t tVar) {
        if (tVar == null) {
            return null;
        }
        if (tVar instanceof r) {
            return ((r) tVar).f48086a;
        }
        if (tVar instanceof C0862a) {
            return ((C0862a) tVar).f48073a;
        }
        return tVar instanceof x ? ((x) tVar).f48094a : new s(tVar);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        t tVar = this.f48087a;
        if (obj instanceof s) {
            obj = ((s) obj).f48087a;
        }
        return tVar.equals(obj);
    }

    @Override // java.nio.file.attribute.FileOwnerAttributeView
    public final /* synthetic */ UserPrincipal getOwner() {
        return C.a(this.f48087a.getOwner());
    }

    public final /* synthetic */ int hashCode() {
        return this.f48087a.hashCode();
    }

    @Override // java.nio.file.attribute.FileOwnerAttributeView, java.nio.file.attribute.AttributeView
    public final /* synthetic */ String name() {
        return this.f48087a.name();
    }

    @Override // java.nio.file.attribute.FileOwnerAttributeView
    public final /* synthetic */ void setOwner(UserPrincipal userPrincipal) {
        this.f48087a.a(B.a(userPrincipal));
    }
}
