package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractArrayMapOwner<K, V> implements Iterable<V>, KMappedMarker {

    public static abstract class AbstractArrayMapAccessor<K, V, T extends V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f52415a;

        public AbstractArrayMapAccessor(int i7) {
            this.f52415a = i7;
        }

        protected final Object a(AbstractArrayMapOwner thisRef) {
            Intrinsics.j(thisRef, "thisRef");
            return thisRef.e().get(this.f52415a);
        }
    }

    protected abstract ArrayMap e();

    protected abstract TypeRegistry g();

    protected abstract void h(String str, Object obj);

    public final boolean isEmpty() {
        return e().e() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return e().iterator();
    }

    protected final void k(KClass tClass, Object value) {
        Intrinsics.j(tClass, "tClass");
        Intrinsics.j(value, "value");
        String strS = tClass.s();
        Intrinsics.g(strS);
        h(strS, value);
    }
}
