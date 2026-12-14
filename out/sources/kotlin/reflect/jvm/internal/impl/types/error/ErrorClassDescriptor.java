package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.List;
import kotlin.collections.f;
import kotlin.collections.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes7.dex */
public final class ErrorClassDescriptor extends ClassDescriptorImpl {
    /* JADX WARN: Illegal instructions before constructor call */
    public ErrorClassDescriptor(Name name) {
        Intrinsics.j(name, "name");
        ErrorUtils errorUtils = ErrorUtils.f52366a;
        ModuleDescriptor moduleDescriptorI = errorUtils.i();
        Modality modality = Modality.OPEN;
        ClassKind classKind = ClassKind.CLASS;
        List listK = f.k();
        SourceElement sourceElement = SourceElement.f49767a;
        super(moduleDescriptorI, name, modality, classKind, listK, sourceElement, false, LockBasedStorageManager.f52150e);
        ClassConstructorDescriptorImpl classConstructorDescriptorImplI1 = ClassConstructorDescriptorImpl.i1(this, Annotations.f49796c0.b(), true, sourceElement);
        classConstructorDescriptorImplI1.l1(f.k(), DescriptorVisibilities.f49726d);
        Intrinsics.i(classConstructorDescriptorImplI1, "apply(...)");
        MemberScope memberScopeB = ErrorUtils.b(ErrorScopeKind.SCOPE_FOR_ERROR_CLASS, classConstructorDescriptorImplI1.getName().toString(), "");
        ErrorTypeKind errorTypeKind = ErrorTypeKind.ERROR_CLASS;
        classConstructorDescriptorImplI1.b1(new ErrorType(errorUtils.e(errorTypeKind, new String[0]), memberScopeB, errorTypeKind, null, false, new String[0], 24, null));
        F0(memberScopeB, w.d(classConstructorDescriptorImplI1), classConstructorDescriptorImplI1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor c(TypeSubstitutor substitutor) {
        Intrinsics.j(substitutor, "substitutor");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    public MemberScope m0(TypeSubstitution typeSubstitution, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(typeSubstitution, "typeSubstitution");
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return ErrorUtils.b(ErrorScopeKind.SCOPE_FOR_ERROR_CLASS, getName().toString(), typeSubstitution.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl
    public String toString() {
        String strF = getName().f();
        Intrinsics.i(strF, "asString(...)");
        return strF;
    }
}
