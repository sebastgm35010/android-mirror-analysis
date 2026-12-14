package kotlin.reflect.jvm.internal;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
class o0 implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function2 f52548b;

    public o0(Function2 function2) {
        this.f52548b = function2;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return KDeclarationContainerImpl.z(this.f52548b, obj, obj2);
    }
}
