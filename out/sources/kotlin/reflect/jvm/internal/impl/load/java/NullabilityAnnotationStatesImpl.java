package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;

/* JADX INFO: loaded from: classes7.dex */
public final class NullabilityAnnotationStatesImpl<T> implements NullabilityAnnotationStates<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f50249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LockBasedStorageManager f50250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MemoizedFunctionToNullable f50251d;

    public NullabilityAnnotationStatesImpl(Map states) {
        Intrinsics.j(states, "states");
        this.f50249b = states;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Java nullability annotation states");
        this.f50250c = lockBasedStorageManager;
        MemoizedFunctionToNullable memoizedFunctionToNullableC = lockBasedStorageManager.c(new h(this));
        Intrinsics.i(memoizedFunctionToNullableC, "createMemoizedFunctionWithNullableValues(...)");
        this.f50251d = memoizedFunctionToNullableC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(NullabilityAnnotationStatesImpl this$0, FqName fqName) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.g(fqName);
        return FqNamesUtilKt.a(fqName, this$0.f50249b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.NullabilityAnnotationStates
    public Object a(FqName fqName) {
        Intrinsics.j(fqName, "fqName");
        return this.f50251d.invoke(fqName);
    }
}
