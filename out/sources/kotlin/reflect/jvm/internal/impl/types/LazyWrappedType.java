package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class LazyWrappedType extends WrappedType {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final StorageManager f52234f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Function0 f52235g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final NotNullLazyValue f52236h0;

    public LazyWrappedType(StorageManager storageManager, Function0 computation) {
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(computation, "computation");
        this.f52234f0 = storageManager;
        this.f52235g0 = computation;
        this.f52236h0 = storageManager.e(computation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KotlinType P0(KotlinTypeRefiner kotlinTypeRefiner, LazyWrappedType this$0) {
        Intrinsics.j(kotlinTypeRefiner, "$kotlinTypeRefiner");
        Intrinsics.j(this$0, "this$0");
        return kotlinTypeRefiner.a((KotlinTypeMarker) this$0.f52235g0.invoke());
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.WrappedType
    protected KotlinType L0() {
        return (KotlinType) this.f52236h0.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.WrappedType
    public boolean M0() {
        return this.f52236h0.h();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.KotlinType
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public LazyWrappedType R0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new LazyWrappedType(this.f52234f0, new p(kotlinTypeRefiner, this));
    }
}
