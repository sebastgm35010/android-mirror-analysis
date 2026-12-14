package j$.nio.file.attribute;

import java.nio.file.attribute.FileAttributeView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements FileAttributeView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f48085a;

    private /* synthetic */ p(q qVar) {
        this.f48085a = qVar;
    }

    public static /* synthetic */ FileAttributeView a(q qVar) {
        if (qVar == null) {
            return null;
        }
        if (qVar instanceof o) {
            return ((o) qVar).f48084a;
        }
        if (qVar instanceof InterfaceC0866e) {
            return C0865d.a((InterfaceC0866e) qVar);
        }
        if (qVar instanceof t) {
            return s.a((t) qVar);
        }
        return qVar instanceof A ? ((A) qVar).f48068a : new p(qVar);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        q qVar = this.f48085a;
        if (obj instanceof p) {
            obj = ((p) obj).f48085a;
        }
        return qVar.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48085a.hashCode();
    }

    @Override // java.nio.file.attribute.AttributeView
    public final /* synthetic */ String name() {
        return this.f48085a.name();
    }
}
