package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class jf extends aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f40068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f40069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ jg f40070c;

    public jf(jg jgVar, Object obj, Object obj2) {
        this.f40070c = jgVar;
        this.f40068a = obj;
        this.f40069b = obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (this.f40068a.equals(entry.getKey()) && this.f40069b.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getKey() {
        return this.f40068a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getValue() {
        return this.f40069b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final int hashCode() {
        return this.f40068a.hashCode() ^ this.f40069b.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object objPut = this.f40070c.put(this.f40068a, obj);
        this.f40069b = obj;
        return objPut;
    }
}
