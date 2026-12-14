package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;

/* JADX INFO: loaded from: classes7.dex */
class i implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f51847b = new i();

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return TypeIntersectionScope.p((PropertyDescriptor) obj);
    }
}
