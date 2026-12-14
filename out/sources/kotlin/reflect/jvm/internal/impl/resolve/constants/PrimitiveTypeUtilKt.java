package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Collection;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

/* JADX INFO: loaded from: classes7.dex */
public final class PrimitiveTypeUtilKt {
    public static final Collection a(ModuleDescriptor moduleDescriptor) {
        Intrinsics.j(moduleDescriptor, "<this>");
        return f.n(moduleDescriptor.m().D(), moduleDescriptor.m().F(), moduleDescriptor.m().t(), moduleDescriptor.m().T());
    }
}
