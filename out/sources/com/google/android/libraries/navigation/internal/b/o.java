package com.google.android.libraries.navigation.internal.b;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f20412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Map f20413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final List f20414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20415e;

    public o(int i7, byte[] bArr, @Nullable Map map, @Nullable List list, boolean z6) {
        this.f20411a = i7;
        this.f20412b = bArr;
        this.f20413c = map;
        this.f20414d = list == null ? null : Collections.unmodifiableList(list);
        this.f20415e = z6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o(int i7, byte[] bArr, boolean z6, long j7, @Nullable List list) {
        Map treeMap;
        if (list == null) {
            treeMap = null;
        } else if (list.isEmpty()) {
            treeMap = Collections.emptyMap();
        } else {
            treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                treeMap.put(kVar.f20404a, kVar.f20405b);
            }
        }
        this(i7, bArr, treeMap, list, z6);
    }
}
