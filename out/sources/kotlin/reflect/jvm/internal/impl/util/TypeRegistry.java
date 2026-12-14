package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TypeRegistry<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f52479a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f52480b = new AtomicInteger(0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final int f(TypeRegistry this$0, String it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        return this$0.f52480b.getAndIncrement();
    }

    public abstract int b(ConcurrentHashMap concurrentHashMap, String str, Function1 function1);

    public final NullableArrayMapAccessor c(KClass kClass) {
        Intrinsics.j(kClass, "kClass");
        return new NullableArrayMapAccessor(e(kClass));
    }

    public final int d(String keyQualifiedName) {
        Intrinsics.j(keyQualifiedName, "keyQualifiedName");
        return b(this.f52479a, keyQualifiedName, new i(this));
    }

    public final int e(KClass kClass) {
        Intrinsics.j(kClass, "kClass");
        String strS = kClass.s();
        Intrinsics.g(strS);
        return d(strS);
    }

    protected final Collection g() {
        Collection<V> collectionValues = this.f52479a.values();
        Intrinsics.i(collectionValues, "<get-values>(...)");
        return collectionValues;
    }
}
