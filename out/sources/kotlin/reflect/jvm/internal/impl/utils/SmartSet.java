package kotlin.reflect.jvm.internal.impl.utils;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.AbstractMutableSet;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.x;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nSmartSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartSet.kt\norg/jetbrains/kotlin/utils/SmartSet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
public final class SmartSet<T> extends AbstractMutableSet<T> {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final Companion f52514g0 = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f52515b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f52516f0;

    @SourceDebugExtension({"SMAP\nSmartSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmartSet.kt\norg/jetbrains/kotlin/utils/SmartSet$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SmartSet a() {
            return new SmartSet(null);
        }

        public final SmartSet b(Collection set) {
            Intrinsics.j(set, "set");
            SmartSet smartSet = new SmartSet(null);
            smartSet.addAll(set);
            return smartSet;
        }

        private Companion() {
        }
    }

    private static final class a implements Iterator, KMutableIterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator f52517b;

        public a(Object[] array) {
            Intrinsics.j(array, "array");
            this.f52517b = ArrayIteratorKt.a(array);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f52517b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f52517b.next();
        }
    }

    private static final class b implements Iterator, KMutableIterator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f52518b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private boolean f52519f0 = true;

        public b(Object obj) {
            this.f52518b = obj;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f52519f0;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f52519f0) {
                throw new NoSuchElementException();
            }
            this.f52519f0 = false;
            return this.f52518b;
        }
    }

    public /* synthetic */ SmartSet(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final SmartSet n() {
        return f52514g0.a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        Object obj2;
        if (size() == 0) {
            this.f52515b = obj;
        } else if (size() == 1) {
            if (Intrinsics.e(this.f52515b, obj)) {
                return false;
            }
            this.f52515b = new Object[]{this.f52515b, obj};
        } else if (size() < 5) {
            Object obj3 = this.f52515b;
            Intrinsics.h(obj3, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj3;
            if (ArraysKt___ArraysKt.D(objArr, obj)) {
                return false;
            }
            if (size() == 4) {
                LinkedHashSet linkedHashSetF = x.f(Arrays.copyOf(objArr, objArr.length));
                linkedHashSetF.add(obj);
                obj2 = linkedHashSetF;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
                Intrinsics.i(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = obj;
                obj2 = objArrCopyOf;
            }
            this.f52515b = obj2;
        } else {
            Object obj4 = this.f52515b;
            Intrinsics.h(obj4, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!TypeIntrinsics.e(obj4).add(obj)) {
                return false;
            }
        }
        r(size() + 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f52515b = null;
        r(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return Intrinsics.e(this.f52515b, obj);
        }
        if (size() < 5) {
            Object obj2 = this.f52515b;
            Intrinsics.h(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return ArraysKt___ArraysKt.D((Object[]) obj2, obj);
        }
        Object obj3 = this.f52515b;
        Intrinsics.h(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // kotlin.collections.AbstractMutableSet
    public int g() {
        return this.f52516f0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        if (size() == 0) {
            return Collections.emptySet().iterator();
        }
        if (size() == 1) {
            return new b(this.f52515b);
        }
        if (size() < 5) {
            Object obj = this.f52515b;
            Intrinsics.h(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.f52515b;
        Intrinsics.h(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return TypeIntrinsics.e(obj2).iterator();
    }

    public void r(int i7) {
        this.f52516f0 = i7;
    }

    private SmartSet() {
    }
}
