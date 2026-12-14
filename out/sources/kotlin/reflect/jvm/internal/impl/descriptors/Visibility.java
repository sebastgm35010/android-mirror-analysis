package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Visibility {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f49782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f49783b;

    protected Visibility(String name, boolean z6) {
        Intrinsics.j(name, "name");
        this.f49782a = name;
        this.f49783b = z6;
    }

    public Integer a(Visibility visibility) {
        Intrinsics.j(visibility, "visibility");
        return Visibilities.f49770a.a(this, visibility);
    }

    public String b() {
        return this.f49782a;
    }

    public final boolean c() {
        return this.f49783b;
    }

    public Visibility d() {
        return this;
    }

    public final String toString() {
        return b();
    }
}
