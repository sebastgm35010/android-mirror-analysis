package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;

/* JADX INFO: loaded from: classes7.dex */
class d implements KotlinTypeChecker.TypeConstructorEquality {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f51756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CallableDescriptor f51757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CallableDescriptor f51758c;

    public d(boolean z6, CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        this.f51756a = z6;
        this.f51757b = callableDescriptor;
        this.f51758c = callableDescriptor2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker.TypeConstructorEquality
    public boolean a(TypeConstructor typeConstructor, TypeConstructor typeConstructor2) {
        return DescriptorEquivalenceForOverrides.h(this.f51756a, this.f51757b, this.f51758c, typeConstructor, typeConstructor2);
    }
}
