package kotlin;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class SafePublicationLazyImpl implements Lazy, Serializable {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final Companion f48742h0 = new Companion(null);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f48743i0 = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "f0");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Function0 f48744b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private volatile Object f48745f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Object f48746g0;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R^\u0010\u0003\u001aR\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00010\u0001 \u0006*(\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lkotlin/SafePublicationLazyImpl$Companion;", "", "()V", "valueUpdater", "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "Lkotlin/SafePublicationLazyImpl;", "kotlin.jvm.PlatformType", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SafePublicationLazyImpl(Function0 initializer) {
        Intrinsics.j(initializer, "initializer");
        this.f48744b = initializer;
        UNINITIALIZED_VALUE uninitialized_value = UNINITIALIZED_VALUE.f48765a;
        this.f48745f0 = uninitialized_value;
        this.f48746g0 = uninitialized_value;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String());
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: getValue */
    public Object getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String() {
        Object obj = this.f48745f0;
        UNINITIALIZED_VALUE uninitialized_value = UNINITIALIZED_VALUE.f48765a;
        if (obj != uninitialized_value) {
            return obj;
        }
        Function0 function0 = this.f48744b;
        if (function0 != null) {
            Object objInvoke = function0.invoke();
            if (androidx.concurrent.futures.a.a(f48743i0, this, uninitialized_value, objInvoke)) {
                this.f48744b = null;
                return objInvoke;
            }
        }
        return this.f48745f0;
    }

    @Override // kotlin.Lazy
    public boolean isInitialized() {
        return this.f48745f0 != UNINITIALIZED_VALUE.f48765a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()) : "Lazy value not initialized yet.";
    }
}
