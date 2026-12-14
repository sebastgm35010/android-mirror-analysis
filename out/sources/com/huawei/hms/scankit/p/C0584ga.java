package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ga, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0584ga {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, Integer> f44379a = new HashMap();

    C0584ga() {
    }

    void a(int i7) {
        Integer num = this.f44379a.get(Integer.valueOf(i7));
        if (num == null) {
            num = 0;
        }
        this.f44379a.put(Integer.valueOf(i7), Integer.valueOf(num.intValue() + 1));
    }

    int[] a() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map.Entry<Integer, Integer> entry : this.f44379a.entrySet()) {
            if (entry.getValue().intValue() > iIntValue) {
                iIntValue = entry.getValue().intValue();
                arrayList.clear();
                arrayList.add(entry.getKey());
            } else if (entry.getValue().intValue() == iIntValue) {
                arrayList.add(entry.getKey());
            }
        }
        return C0635ta.a(arrayList);
    }
}
