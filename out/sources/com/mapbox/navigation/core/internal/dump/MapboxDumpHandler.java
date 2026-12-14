package com.mapbox.navigation.core.internal.dump;

import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J+\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\u0010\fJ3\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/internal/dump/MapboxDumpHandler;", "", "()V", "handle", "", "fd", "Ljava/io/FileDescriptor;", "writer", "Ljava/io/PrintWriter;", "args", "", "", "(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V", "handleArguments", "", "Lcom/mapbox/navigation/core/internal/dump/MapboxDumpInterceptor;", "(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)Ljava/util/List;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxDumpHandler {
    private final List<MapboxDumpInterceptor> handleArguments(FileDescriptor fd, PrintWriter writer, String[] args) {
        ArrayList<Pair> arrayList;
        if (args == null) {
            arrayList = null;
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : args) {
                String strU0 = StringsKt__StringsKt.U0(str, ":", str);
                Object arrayList2 = linkedHashMap.get(strU0);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(strU0, arrayList2);
                }
                ((List) arrayList2).add(str);
            }
            arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                arrayList.add(new Pair(MapboxDumpRegistry.INSTANCE.getInterceptors((String) entry.getKey()), entry.getValue()));
            }
        }
        if (arrayList == null) {
            return f.k();
        }
        for (Pair pair : arrayList) {
            List list = (List) pair.h();
            List<String> list2 = (List) pair.i();
            if (list.isEmpty()) {
                writer.println(Intrinsics.s("Unrecognized commands: ", CollectionsKt___CollectionsKt.p0(list2, null, null, null, 0, null, null, 63, null)));
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((MapboxDumpInterceptor) it.next()).intercept(fd, writer, list2);
                }
                writer.println(Intrinsics.s("Processed: ", CollectionsKt___CollectionsKt.p0(list2, null, null, null, 0, null, null, 63, null)));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            k.A(arrayList3, (List) ((Pair) it2.next()).h());
        }
        return arrayList3;
    }

    public final void handle(@NotNull FileDescriptor fd, @NotNull PrintWriter writer, @Nullable String[] args) {
        MapboxDumpInterceptor defaultInterceptor;
        Intrinsics.j(fd, "fd");
        Intrinsics.j(writer, "writer");
        if (!handleArguments(fd, writer, args).isEmpty() || (defaultInterceptor = MapboxDumpRegistry.INSTANCE.getDefaultInterceptor()) == null) {
            return;
        }
        defaultInterceptor.intercept(fd, writer, f.k());
    }
}
