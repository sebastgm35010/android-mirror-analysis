package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.m;

/* JADX INFO: loaded from: classes7.dex */
public class JvmDescriptorTypeWriter<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JvmTypeFactory f50686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f50687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f50688c;

    public void a() {
    }

    public void b() {
        if (this.f50688c == null) {
            this.f50687b++;
        }
    }

    public void c(Object objectType) {
        Intrinsics.j(objectType, "objectType");
        d(objectType);
    }

    protected final void d(Object type) {
        Intrinsics.j(type, "type");
        if (this.f50688c == null) {
            if (this.f50687b > 0) {
                type = this.f50686a.a(m.A("[", this.f50687b) + this.f50686a.e(type));
            }
            this.f50688c = type;
        }
    }

    public void e(Name name, Object type) {
        Intrinsics.j(name, "name");
        Intrinsics.j(type, "type");
        d(type);
    }
}
