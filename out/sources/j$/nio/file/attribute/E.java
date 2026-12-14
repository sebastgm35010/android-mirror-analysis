package j$.nio.file.attribute;

import java.nio.file.attribute.UserPrincipalLookupService;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UserPrincipalLookupService f48071a;

    private E(UserPrincipalLookupService userPrincipalLookupService) {
        this.f48071a = userPrincipalLookupService;
    }

    public static /* synthetic */ E a(UserPrincipalLookupService userPrincipalLookupService) {
        if (userPrincipalLookupService == null) {
            return null;
        }
        return new E(userPrincipalLookupService);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof E) {
            obj = ((E) obj).f48071a;
        }
        return this.f48071a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48071a.hashCode();
    }
}
