package com.google.android.libraries.navigation.internal.yb;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class bh implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f39647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f39648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ bi f39649c;

    public bh(bi biVar, Object obj, Object obj2) {
        this.f39649c = biVar;
        this.f39647a = obj;
        this.f39648b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (this.f39647a.equals(entry.getKey()) && this.f39648b.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f39647a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f39648b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f39647a.hashCode() ^ this.f39648b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object objPut = this.f39649c.put(this.f39647a, obj);
        this.f39648b = obj;
        return objPut;
    }

    public final String toString() {
        return String.valueOf(this.f39647a) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(this.f39648b);
    }
}
