package j$.nio.file;

import java.nio.file.PathMatcher;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PathMatcher f48052a;

    private /* synthetic */ D(PathMatcher pathMatcher) {
        this.f48052a = pathMatcher;
    }

    public static /* synthetic */ F b(PathMatcher pathMatcher) {
        if (pathMatcher == null) {
            return null;
        }
        return pathMatcher instanceof E ? ((E) pathMatcher).f48053a : new D(pathMatcher);
    }

    @Override // j$.nio.file.F
    public final /* synthetic */ boolean a(Path path) {
        return this.f48052a.matches(Path.Wrapper.convert(path));
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof D) {
            obj = ((D) obj).f48052a;
        }
        return this.f48052a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48052a.hashCode();
    }
}
