package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class i implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeAliasConstructorDescriptorImpl f50043b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final ClassConstructorDescriptor f50044f0;

    public i(TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl, ClassConstructorDescriptor classConstructorDescriptor) {
        this.f50043b = typeAliasConstructorDescriptorImpl;
        this.f50044f0 = classConstructorDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return TypeAliasConstructorDescriptorImpl.m1(this.f50043b, this.f50044f0);
    }
}
