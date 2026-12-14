package kotlin.reflect.jvm.internal.impl.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\ncollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 collections.kt\norg/jetbrains/kotlin/utils/CollectionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1216#2,2:114\n1246#2,4:116\n1#3:120\n*S KotlinDebug\n*F\n+ 1 collections.kt\norg/jetbrains/kotlin/utils/CollectionsKt\n*L\n22#1:114,2\n22#1:116,4\n*E\n"})
public final class CollectionsKt {
    public static final void a(Collection collection, Object obj) {
        Intrinsics.j(collection, "<this>");
        if (obj != null) {
            collection.add(obj);
        }
    }

    private static final int b(int i7) {
        if (i7 < 3) {
            return 3;
        }
        return i7 + (i7 / 3) + 1;
    }

    public static final List c(ArrayList arrayList) {
        Intrinsics.j(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return f.k();
        }
        if (size == 1) {
            return kotlin.collections.e.e(CollectionsKt___CollectionsKt.g0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    public static final Map d(Iterable iterable) {
        Intrinsics.j(iterable, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = iterable.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i7));
            i7++;
        }
        return linkedHashMap;
    }

    public static final HashMap e(int i7) {
        return new HashMap(b(i7));
    }

    public static final HashSet f(int i7) {
        return new HashSet(b(i7));
    }

    public static final LinkedHashSet g(int i7) {
        return new LinkedHashSet(b(i7));
    }
}
