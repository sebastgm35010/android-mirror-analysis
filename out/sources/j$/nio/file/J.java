package j$.nio.file;

import java.nio.file.WatchEvent;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WatchEvent.Kind f48060a;

    private /* synthetic */ J(WatchEvent.Kind kind) {
        this.f48060a = kind;
    }

    public static /* synthetic */ L a(WatchEvent.Kind kind) {
        if (kind == null) {
            return null;
        }
        return kind instanceof K ? ((K) kind).f48061a : new J(kind);
    }

    public final /* synthetic */ boolean equals(Object obj) {
        if (obj instanceof J) {
            obj = ((J) obj).f48060a;
        }
        return this.f48060a.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f48060a.hashCode();
    }

    @Override // j$.nio.file.L
    public final /* synthetic */ String name() {
        return this.f48060a.name();
    }

    @Override // j$.nio.file.L
    public final /* synthetic */ Class type() {
        return this.f48060a.type();
    }
}
