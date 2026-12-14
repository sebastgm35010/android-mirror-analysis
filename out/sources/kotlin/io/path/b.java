package kotlin.io.path;

import j$.nio.file.Path;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f49076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f49077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f49078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Iterator f49079d;

    public b(Path path, Object obj, b bVar) {
        Intrinsics.j(path, "path");
        this.f49076a = path;
        this.f49077b = obj;
        this.f49078c = bVar;
    }

    public final Iterator a() {
        return this.f49079d;
    }

    public final Object b() {
        return this.f49077b;
    }

    public final b c() {
        return this.f49078c;
    }

    public final Path d() {
        return this.f49076a;
    }

    public final void e(Iterator it) {
        this.f49079d = it;
    }
}
