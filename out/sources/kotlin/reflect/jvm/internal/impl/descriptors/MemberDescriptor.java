package kotlin.reflect.jvm.internal.impl.descriptors;

/* JADX INFO: loaded from: classes7.dex */
public interface MemberDescriptor extends DeclarationDescriptorNonRoot, DeclarationDescriptorWithVisibility {
    Modality f();

    boolean f0();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    DescriptorVisibility getVisibility();

    boolean isExternal();

    boolean o0();
}
