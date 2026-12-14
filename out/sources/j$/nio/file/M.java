package j$.nio.file;

import java.nio.file.WatchEvent;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WatchEvent.Modifier f48063a;

    private /* synthetic */ M(WatchEvent.Modifier modifier) {
        this.f48063a = modifier;
    }

    public static /* synthetic */ M a(WatchEvent.Modifier modifier) {
        if (modifier == null) {
            return null;
        }
        return new M(modifier);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof M) {
            obj = ((M) obj).f48063a;
        }
        return this.f48063a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48063a.hashCode();
    }
}
