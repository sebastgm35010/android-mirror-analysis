package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AttributeArrayOwner<K, T> extends AbstractArrayMapOwner<K, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayMap f52421b;

    protected AttributeArrayOwner(ArrayMap arrayMap) {
        Intrinsics.j(arrayMap, "arrayMap");
        this.f52421b = arrayMap;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    protected final ArrayMap e() {
        return this.f52421b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    protected final void h(String keyQualifiedName, Object value) {
        Intrinsics.j(keyQualifiedName, "keyQualifiedName");
        Intrinsics.j(value, "value");
        int iD = g().d(keyQualifiedName);
        int iE = this.f52421b.e();
        if (iE == 0) {
            this.f52421b = new OneElementArrayMap(value, iD);
            return;
        }
        if (iE == 1) {
            ArrayMap arrayMap = this.f52421b;
            Intrinsics.h(arrayMap, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
            OneElementArrayMap oneElementArrayMap = (OneElementArrayMap) arrayMap;
            if (oneElementArrayMap.n() == iD) {
                this.f52421b = new OneElementArrayMap(value, iD);
                return;
            } else {
                ArrayMapImpl arrayMapImpl = new ArrayMapImpl();
                this.f52421b = arrayMapImpl;
                arrayMapImpl.g(oneElementArrayMap.n(), oneElementArrayMap.o());
            }
        }
        this.f52421b.g(iD, value);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AttributeArrayOwner() {
        EmptyArrayMap emptyArrayMap = EmptyArrayMap.f52434b;
        Intrinsics.h(emptyArrayMap, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(emptyArrayMap);
    }
}
