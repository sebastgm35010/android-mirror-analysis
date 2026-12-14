package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
public final class LazyScopeAdapter extends AbstractScopeAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotNullLazyValue f51821b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LazyScopeAdapter(Function0 getScope) {
        this(null, getScope, 1, 0 == true ? 1 : 0);
        Intrinsics.j(getScope, "getScope");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemberScope k(Function0 getScope) {
        Intrinsics.j(getScope, "$getScope");
        MemberScope memberScope = (MemberScope) getScope.invoke();
        return memberScope instanceof AbstractScopeAdapter ? ((AbstractScopeAdapter) memberScope).h() : memberScope;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.AbstractScopeAdapter
    protected MemberScope i() {
        return (MemberScope) this.f51821b.invoke();
    }

    public /* synthetic */ LazyScopeAdapter(StorageManager storageManager, Function0 function0, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? LockBasedStorageManager.f52150e : storageManager, function0);
    }

    public LazyScopeAdapter(StorageManager storageManager, Function0 getScope) {
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(getScope, "getScope");
        this.f51821b = storageManager.e(new b(getScope));
    }
}
