package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class OneElementArrayMap<T> extends ArrayMap<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f52439b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final int f52440f0;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.util.OneElementArrayMap$iterator$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f52441b = true;

        AnonymousClass1() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f52441b;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f52441b) {
                throw new NoSuchElementException();
            }
            this.f52441b = false;
            return OneElementArrayMap.this.o();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneElementArrayMap(Object value, int i7) {
        super(null);
        Intrinsics.j(value, "value");
        this.f52439b = value;
        this.f52440f0 = i7;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public int e() {
        return 1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public void g(int i7, Object value) {
        Intrinsics.j(value, "value");
        throw new IllegalStateException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public Object get(int i7) {
        if (i7 == this.f52440f0) {
            return this.f52439b;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap, java.lang.Iterable
    public Iterator iterator() {
        return new AnonymousClass1();
    }

    public final int n() {
        return this.f52440f0;
    }

    public final Object o() {
        return this.f52439b;
    }
}
