package j$.nio.file;

import java.nio.file.WatchEvent;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K implements WatchEvent.Kind {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f48061a;

    private /* synthetic */ K(L l6) {
        this.f48061a = l6;
    }

    public static /* synthetic */ WatchEvent.Kind a(L l6) {
        if (l6 == null) {
            return null;
        }
        return l6 instanceof J ? ((J) l6).f48060a : new K(l6);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        L l6 = this.f48061a;
        if (obj instanceof K) {
            obj = ((K) obj).f48061a;
        }
        return l6.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48061a.hashCode();
    }

    @Override // java.nio.file.WatchEvent.Kind
    public final /* synthetic */ String name() {
        return this.f48061a.name();
    }

    @Override // java.nio.file.WatchEvent.Kind
    public final /* synthetic */ Class type() {
        return this.f48061a.type();
    }
}
