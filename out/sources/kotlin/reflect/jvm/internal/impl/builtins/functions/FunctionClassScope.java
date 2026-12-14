package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.List;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
public final class FunctionClassScope extends GivenFunctionsMemberScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionClassScope(StorageManager storageManager, FunctionClassDescriptor containingClass) {
        super(storageManager, containingClass);
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(containingClass, "containingClass");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
    protected List j() {
        ClassDescriptor classDescriptorM = m();
        Intrinsics.h(classDescriptorM, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        FunctionTypeKind functionTypeKindP0 = ((FunctionClassDescriptor) classDescriptorM).P0();
        if (Intrinsics.e(functionTypeKindP0, FunctionTypeKind.Function.f49629e)) {
            return e.e(FunctionInvokeDescriptor.I0.a((FunctionClassDescriptor) m(), false));
        }
        return Intrinsics.e(functionTypeKindP0, FunctionTypeKind.SuspendFunction.f49632e) ? e.e(FunctionInvokeDescriptor.I0.a((FunctionClassDescriptor) m(), true)) : f.k();
    }
}
