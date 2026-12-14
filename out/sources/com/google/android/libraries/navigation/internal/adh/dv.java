package com.google.android.libraries.navigation.internal.adh;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class dv implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f15245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f15246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ dy f15247c;

    public dv(dy dyVar, Comparable comparable, Object obj) {
        this.f15247c = dyVar;
        this.f15245a = comparable;
        this.f15246b = obj;
    }

    private static final boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f15245a.compareTo(((dv) obj).f15245a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return a(this.f15245a, entry.getKey()) && a(this.f15246b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f15245a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f15246b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f15245a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f15246b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f15247c.f();
        Object obj2 = this.f15246b;
        this.f15246b = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.f15245a) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(this.f15246b);
    }
}
