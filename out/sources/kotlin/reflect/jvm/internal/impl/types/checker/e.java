package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KotlinType f52341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f52342b;

    public e(KotlinType type, e eVar) {
        Intrinsics.j(type, "type");
        this.f52341a = type;
        this.f52342b = eVar;
    }

    public final e a() {
        return this.f52342b;
    }

    public final KotlinType b() {
        return this.f52341a;
    }
}
