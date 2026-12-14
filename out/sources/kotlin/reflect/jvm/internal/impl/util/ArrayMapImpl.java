package kotlin.reflect.jvm.internal.impl.util;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.AbstractIterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nArrayMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayMap.kt\norg/jetbrains/kotlin/util/ArrayMapImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n11282#2,11:146\n13411#2,2:157\n13413#2:160\n11293#2:161\n1#3:159\n*S KotlinDebug\n*F\n+ 1 ArrayMap.kt\norg/jetbrains/kotlin/util/ArrayMapImpl\n*L\n140#1:146,11\n140#1:157,2\n140#1:160\n140#1:161\n140#1:159\n*E\n"})
public final class ArrayMapImpl<T> extends ArrayMap<T> {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final Companion f52416g0 = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f52417b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f52418f0;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private ArrayMapImpl(Object[] objArr, int i7) {
        super(null);
        this.f52417b = objArr;
        this.f52418f0 = i7;
    }

    private final void r(int i7) {
        Object[] objArr = this.f52417b;
        if (objArr.length > i7) {
            return;
        }
        int length = objArr.length;
        do {
            length *= 2;
        } while (length <= i7);
        Object[] objArrCopyOf = Arrays.copyOf(this.f52417b, length);
        Intrinsics.i(objArrCopyOf, "copyOf(...)");
        this.f52417b = objArrCopyOf;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public int e() {
        return this.f52418f0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public void g(int i7, Object value) {
        Intrinsics.j(value, "value");
        r(i7);
        if (this.f52417b[i7] == null) {
            this.f52418f0 = e() + 1;
        }
        this.f52417b[i7] = value;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap
    public Object get(int i7) {
        return ArraysKt___ArraysKt.P(this.f52417b, i7);
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.ArrayMap, java.lang.Iterable
    public Iterator iterator() {
        return new AbstractIterator<T>() { // from class: kotlin.reflect.jvm.internal.impl.util.ArrayMapImpl.iterator.1

            /* JADX INFO: renamed from: g0, reason: collision with root package name */
            private int f52419g0 = -1;

            @Override // kotlin.collections.AbstractIterator
            protected void f() {
                do {
                    int i7 = this.f52419g0 + 1;
                    this.f52419g0 = i7;
                    if (i7 >= ArrayMapImpl.this.f52417b.length) {
                        break;
                    }
                } while (ArrayMapImpl.this.f52417b[this.f52419g0] == null);
                if (this.f52419g0 >= ArrayMapImpl.this.f52417b.length) {
                    g();
                    return;
                }
                Object obj = ArrayMapImpl.this.f52417b[this.f52419g0];
                Intrinsics.h(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
                h(obj);
            }
        };
    }

    public ArrayMapImpl() {
        this(new Object[20], 0);
    }
}
