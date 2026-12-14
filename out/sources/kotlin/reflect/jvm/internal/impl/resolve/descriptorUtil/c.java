package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

/* JADX INFO: loaded from: classes7.dex */
class c implements DFS.Neighbors {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f51766a;

    public c(boolean z6) {
        this.f51766a = z6;
    }

    @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
    public Iterable a(Object obj) {
        return DescriptorUtilsKt.j(this.f51766a, (CallableMemberDescriptor) obj);
    }
}
