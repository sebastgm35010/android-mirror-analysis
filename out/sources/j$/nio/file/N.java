package j$.nio.file;

import java.nio.file.WatchKey;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WatchKey f48064a;

    private /* synthetic */ N(WatchKey watchKey) {
        this.f48064a = watchKey;
    }

    public static /* synthetic */ N a(WatchKey watchKey) {
        if (watchKey == null) {
            return null;
        }
        return new N(watchKey);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof N) {
            obj = ((N) obj).f48064a;
        }
        return this.f48064a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48064a.hashCode();
    }
}
