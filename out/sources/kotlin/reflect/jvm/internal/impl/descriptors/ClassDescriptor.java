package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;

/* JADX INFO: loaded from: classes7.dex */
public interface ClassDescriptor extends ClassOrPackageFragmentDescriptor, ClassifierDescriptorWithTypeParameters {
    MemberScope D();

    boolean D0();

    MemberScope E();

    ReceiverParameterDescriptor R();

    Collection S();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    ClassDescriptor a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    DeclarationDescriptor b();

    ValueClassRepresentation d0();

    Modality f();

    List g0();

    ClassKind getKind();

    DescriptorVisibility getVisibility();

    boolean i0();

    boolean isInline();

    boolean k0();

    Collection l();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    SimpleType p();

    MemberScope p0();

    List q();

    ClassDescriptor q0();

    boolean r();

    MemberScope t0(TypeSubstitution typeSubstitution);

    ClassConstructorDescriptor w();
}
