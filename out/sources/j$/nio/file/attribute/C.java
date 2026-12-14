package j$.nio.file.attribute;

import java.nio.file.attribute.UserPrincipal;
import javax.security.auth.Subject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C implements UserPrincipal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f48070a;

    private /* synthetic */ C(D d7) {
        this.f48070a = d7;
    }

    public static /* synthetic */ UserPrincipal a(D d7) {
        if (d7 == null) {
            return null;
        }
        if (d7 instanceof B) {
            return ((B) d7).f48069a;
        }
        return d7 instanceof w ? ((w) d7).f48093a : new C(d7);
    }

    @Override // java.security.Principal
    public final /* synthetic */ boolean equals(Object obj) {
        D d7 = this.f48070a;
        if (obj instanceof C) {
            obj = ((C) obj).f48070a;
        }
        return d7.equals(obj);
    }

    @Override // java.security.Principal
    public final /* synthetic */ String getName() {
        return this.f48070a.getName();
    }

    @Override // java.security.Principal
    public final /* synthetic */ int hashCode() {
        return this.f48070a.hashCode();
    }

    @Override // java.security.Principal
    public final /* synthetic */ boolean implies(Subject subject) {
        return this.f48070a.implies(subject);
    }

    @Override // java.security.Principal
    public final /* synthetic */ String toString() {
        return this.f48070a.toString();
    }
}
