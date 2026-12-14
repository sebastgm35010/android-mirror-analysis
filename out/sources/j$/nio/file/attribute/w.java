package j$.nio.file.attribute;

import java.nio.file.attribute.GroupPrincipal;
import javax.security.auth.Subject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GroupPrincipal f48093a;

    private /* synthetic */ w(GroupPrincipal groupPrincipal) {
        this.f48093a = groupPrincipal;
    }

    public static /* synthetic */ w a(GroupPrincipal groupPrincipal) {
        if (groupPrincipal == null) {
            return null;
        }
        return new w(groupPrincipal);
    }

    @Override // java.security.Principal
    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof w) {
            obj = ((w) obj).f48093a;
        }
        return this.f48093a.equals(obj);
    }

    @Override // java.security.Principal
    public final /* synthetic */ String getName() {
        return this.f48093a.getName();
    }

    @Override // java.security.Principal
    public final /* synthetic */ int hashCode() {
        return this.f48093a.hashCode();
    }

    @Override // java.security.Principal
    public final /* synthetic */ boolean implies(Subject subject) {
        return this.f48093a.implies(subject);
    }

    @Override // java.security.Principal
    public final /* synthetic */ String toString() {
        return this.f48093a.toString();
    }
}
