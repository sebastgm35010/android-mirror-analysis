package j$.nio.file;

import java.nio.file.PathMatcher;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E implements PathMatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F f48053a;

    private /* synthetic */ E(F f7) {
        this.f48053a = f7;
    }

    public static /* synthetic */ PathMatcher a(F f7) {
        if (f7 == null) {
            return null;
        }
        return f7 instanceof D ? ((D) f7).f48052a : new E(f7);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        F f7 = this.f48053a;
        if (obj instanceof E) {
            obj = ((E) obj).f48053a;
        }
        return f7.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48053a.hashCode();
    }

    @Override // java.nio.file.PathMatcher
    public final /* synthetic */ boolean matches(java.nio.file.Path path) {
        return this.f48053a.a(x.n(path));
    }
}
