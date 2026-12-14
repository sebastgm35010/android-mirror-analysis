package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
public final class CloneableClassScope extends GivenFunctionsMemberScope {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f49639e = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Name f49640f;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Name a() {
            return CloneableClassScope.f49640f;
        }

        private Companion() {
        }
    }

    static {
        Name nameM = Name.m("clone");
        Intrinsics.i(nameM, "identifier(...)");
        f49640f = nameM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloneableClassScope(StorageManager storageManager, ClassDescriptor containingClass) {
        super(storageManager, containingClass);
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(containingClass, "containingClass");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
    protected List j() {
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplG1 = SimpleFunctionDescriptorImpl.g1(m(), Annotations.f49796c0.b(), f49640f, CallableMemberDescriptor.Kind.DECLARATION, SourceElement.f49767a);
        simpleFunctionDescriptorImplG1.M0(null, m().R(), kotlin.collections.f.k(), kotlin.collections.f.k(), kotlin.collections.f.k(), DescriptorUtilsKt.m(m()).i(), Modality.OPEN, DescriptorVisibilities.f49725c);
        return kotlin.collections.e.e(simpleFunctionDescriptorImplG1);
    }
}
