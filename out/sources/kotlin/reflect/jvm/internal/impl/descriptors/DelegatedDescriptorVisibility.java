package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DelegatedDescriptorVisibility extends DescriptorVisibility {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Visibility f49722a;

    public DelegatedDescriptorVisibility(Visibility delegate) {
        Intrinsics.j(delegate, "delegate");
        this.f49722a = delegate;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
    public Visibility b() {
        return this.f49722a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
    public String c() {
        return b().b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
    public DescriptorVisibility f() {
        DescriptorVisibility descriptorVisibilityJ = DescriptorVisibilities.j(b().d());
        Intrinsics.i(descriptorVisibilityJ, "toDescriptorVisibility(...)");
        return descriptorVisibilityJ;
    }
}
