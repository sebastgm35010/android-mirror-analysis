package j$.nio.file;

import java.nio.file.DirectoryStream;
import java.util.Iterator;

/* JADX INFO: renamed from: j$.nio.file.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C0880n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f48109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f48110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DirectoryStream f48111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Iterator f48112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f48113e;

    C0880n(Path path, Object obj, DirectoryStream directoryStream) {
        this.f48109a = path;
        this.f48110b = obj;
        this.f48111c = directoryStream;
        this.f48112d = directoryStream.iterator();
    }

    final Path a() {
        return this.f48109a;
    }

    final Iterator b() {
        return this.f48112d;
    }

    final Object c() {
        return this.f48110b;
    }

    final void d() {
        this.f48113e = true;
    }

    final boolean e() {
        return this.f48113e;
    }

    final DirectoryStream f() {
        return this.f48111c;
    }
}
