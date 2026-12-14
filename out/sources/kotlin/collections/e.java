package kotlin.collections;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class e {
    public static List a(List builder) {
        Intrinsics.j(builder, "builder");
        return ((ListBuilder) builder).D();
    }

    public static final Object[] b(Object[] objArr, boolean z6) {
        Intrinsics.j(objArr, "<this>");
        if (z6 && Intrinsics.e(objArr.getClass(), Object[].class)) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        Intrinsics.i(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    public static List c() {
        return new ListBuilder(0, 1, null);
    }

    public static List d(int i7) {
        return new ListBuilder(i7);
    }

    public static List e(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        Intrinsics.i(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static Object[] f(int i7, Object[] array) {
        Intrinsics.j(array, "array");
        if (i7 < array.length) {
            array[i7] = null;
        }
        return array;
    }
}
