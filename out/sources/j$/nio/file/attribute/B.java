package j$.nio.file.attribute;

import java.nio.file.attribute.GroupPrincipal;
import java.nio.file.attribute.UserPrincipal;
import javax.security.auth.Subject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UserPrincipal f48069a;

    private /* synthetic */ B(UserPrincipal userPrincipal) {
        this.f48069a = userPrincipal;
    }

    public static /* synthetic */ D a(UserPrincipal userPrincipal) {
        if (userPrincipal == null) {
            return null;
        }
        if (userPrincipal instanceof C) {
            return ((C) userPrincipal).f48070a;
        }
        return userPrincipal instanceof GroupPrincipal ? w.a((GroupPrincipal) userPrincipal) : new B(userPrincipal);
    }

    @Override // java.security.Principal
    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof B) {
            obj = ((B) obj).f48069a;
        }
        return this.f48069a.equals(obj);
    }

    @Override // java.security.Principal
    public final /* synthetic */ String getName() {
        return this.f48069a.getName();
    }

    @Override // java.security.Principal
    public final /* synthetic */ int hashCode() {
        return this.f48069a.hashCode();
    }

    @Override // java.security.Principal
    public final /* synthetic */ boolean implies(Subject subject) {
        return this.f48069a.implies(subject);
    }

    @Override // java.security.Principal
    public final /* synthetic */ String toString() {
        return this.f48069a.toString();
    }
}
