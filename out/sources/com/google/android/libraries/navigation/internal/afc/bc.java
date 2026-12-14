package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class bc implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bi f19638b;

    public bc(bi biVar) {
        this.f19638b = biVar;
    }

    public final float a() {
        return this.f19638b.f19655b[this.f19637a];
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.equals(this.f19638b.f19654a[this.f19637a], entry.getKey()) && Float.floatToIntBits(this.f19638b.f19655b[this.f19637a]) == Float.floatToIntBits(((Float) entry.getValue()).floatValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f19638b.f19654a[this.f19637a];
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getValue() {
        return Float.valueOf(this.f19638b.f19655b[this.f19637a]);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f19638b.f19654a[this.f19637a];
        return (obj == null ? 0 : obj.hashCode()) ^ Float.floatToRawIntBits(this.f19638b.f19655b[this.f19637a]);
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object setValue(Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        float[] fArr = this.f19638b.f19655b;
        int i7 = this.f19637a;
        float f7 = fArr[i7];
        fArr[i7] = fFloatValue;
        return Float.valueOf(f7);
    }

    public final String toString() {
        bi biVar = this.f19638b;
        Object[] objArr = biVar.f19654a;
        int i7 = this.f19637a;
        return String.valueOf(objArr[i7]) + "=>" + biVar.f19655b[i7];
    }

    public bc(bi biVar, int i7) {
        this.f19638b = biVar;
        this.f19637a = i7;
    }
}
