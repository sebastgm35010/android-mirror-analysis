package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
class o implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeConstructor f52389b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final List f52390f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final TypeAttributes f52391g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final boolean f52392h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final MemberScope f52393i0;

    public o(TypeConstructor typeConstructor, List list, TypeAttributes typeAttributes, boolean z6, MemberScope memberScope) {
        this.f52389b = typeConstructor;
        this.f52390f0 = list;
        this.f52391g0 = typeAttributes;
        this.f52392h0 = z6;
        this.f52393i0 = memberScope;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return KotlinTypeFactory.o(this.f52389b, this.f52390f0, this.f52391g0, this.f52392h0, this.f52393i0, (KotlinTypeRefiner) obj);
    }
}
