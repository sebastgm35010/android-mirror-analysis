package com.mapbox.navigation.base.internal.metric;

import androidx.core.app.NotificationCompat;
import com.mapbox.bindgen.Value;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"extractEventsNames", "", "", "Lcom/mapbox/bindgen/Value;", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ValueUtilKt {
    @Nullable
    public static final List<String> extractEventsNames(@NotNull Value value) {
        Value value2;
        Intrinsics.j(value, "<this>");
        Object contents = value.getContents();
        List list = contents instanceof List ? (List) contents : null;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object contents2 = ((Value) it.next()).getContents();
            Map map = contents2 instanceof Map ? (Map) contents2 : null;
            Object contents3 = (map == null || (value2 = (Value) map.get(NotificationCompat.CATEGORY_EVENT)) == null) ? null : value2.getContents();
            String str = contents3 instanceof String ? (String) contents3 : null;
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}
