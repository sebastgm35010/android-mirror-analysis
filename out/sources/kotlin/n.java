package kotlin;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class n implements Lazy, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Function0 f49164b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private volatile Object f49165f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Object f49166g0;

    public n(Function0 initializer, Object obj) {
        Intrinsics.j(initializer, "initializer");
        this.f49164b = initializer;
        this.f49165f0 = UNINITIALIZED_VALUE.f48765a;
        this.f49166g0 = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String());
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: getValue */
    public Object getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String() {
        Object objInvoke;
        Object obj = this.f49165f0;
        UNINITIALIZED_VALUE uninitialized_value = UNINITIALIZED_VALUE.f48765a;
        if (obj != uninitialized_value) {
            return obj;
        }
        synchronized (this.f49166g0) {
            objInvoke = this.f49165f0;
            if (objInvoke == uninitialized_value) {
                Function0 function0 = this.f49164b;
                Intrinsics.g(function0);
                objInvoke = function0.invoke();
                this.f49165f0 = objInvoke;
                this.f49164b = null;
            }
        }
        return objInvoke;
    }

    @Override // kotlin.Lazy
    public boolean isInitialized() {
        return this.f49165f0 != UNINITIALIZED_VALUE.f48765a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ n(Function0 function0, Object obj, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i7 & 2) != 0 ? null : obj);
    }
}
