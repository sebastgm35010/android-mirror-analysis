package com.google.android.libraries.navigation.internal.cq;

import android.text.TextUtils;
import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nAccessibilityText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityText.kt\ncom/google/android/apps/gmm/kits/accessibility/util/AccessibilityText\n+ 2 SpannableString.kt\nandroidx/core/text/SpannableStringKt\n+ 3 AccessibilityText.kt\ncom/google/android/apps/gmm/kits/accessibility/util/AccessibilityTextKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,372:1\n29#2:373\n29#2:375\n29#2:378\n367#3:374\n367#3:376\n367#3:379\n1#4:377\n827#5:380\n855#5,2:381\n827#5:383\n855#5,2:384\n*S KotlinDebug\n*F\n+ 1 AccessibilityText.kt\ncom/google/android/apps/gmm/kits/accessibility/util/AccessibilityText\n*L\n235#1:373\n240#1:375\n250#1:378\n235#1:374\n240#1:376\n250#1:379\n280#1:380\n280#1:381,2\n310#1:383\n310#1:384,2\n*E\n"})
public final class d {
    @JvmStatic
    public static final String a(List items) {
        Intrinsics.j(items, "items");
        ArrayList arrayList = new ArrayList();
        Iterator it = items.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String string = next != null ? next.toString() : null;
            if (string != null && !StringsKt__StringsKt.c0(string)) {
                arrayList.add(next);
            }
        }
        String strJoin = TextUtils.join(SearchAddress.SEPARATOR, arrayList);
        Intrinsics.i(strJoin, "join(...)");
        return strJoin;
    }

    @JvmStatic
    public static final String b(Object... items) {
        Intrinsics.j(items, "items");
        return a(ArraysKt___ArraysKt.z0(items));
    }
}
