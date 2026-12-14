package com.google.android.libraries.geo.mapcore.api.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f3617a = new Comparator() { // from class: com.google.android.libraries.geo.mapcore.api.model.ab
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int iIntValue;
            int iIntValue2;
            Map.Entry entry = (Map.Entry) obj;
            Map.Entry entry2 = (Map.Entry) obj2;
            Integer num = (Integer) entry.getValue();
            Integer num2 = (Integer) entry2.getValue();
            if (num.equals(num2)) {
                iIntValue = ((Integer) entry.getKey()).intValue();
                iIntValue2 = ((Integer) entry2.getKey()).intValue();
            } else {
                iIntValue = num.intValue();
                iIntValue2 = num2.intValue();
            }
            return iIntValue - iIntValue2;
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator f3618b = new Comparator() { // from class: com.google.android.libraries.geo.mapcore.api.model.ac
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Map.Entry entry = (Map.Entry) obj;
            Map.Entry entry2 = (Map.Entry) obj2;
            Integer num = (Integer) entry.getValue();
            Integer num2 = (Integer) entry2.getValue();
            if (!num.equals(num2)) {
                return num2.intValue() - num.intValue();
            }
            return ((Integer) entry2.getKey()).intValue() - ((Integer) entry.getKey()).intValue();
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f3619c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3620d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List f3621e = new ArrayList();

    public final void a(int i7, int i8, int i9, boolean z6) {
        List list = (List) this.f3621e.get(i7);
        list.add(i8, Integer.valueOf(i9));
        list.add(i8, Integer.valueOf(z6 ? ae.f3623b : -ae.f3623b));
    }
}
