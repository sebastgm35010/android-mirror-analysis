package com.carbit.carbox.CBCore.h;

import java.util.Objects;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.h.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int f436O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public String f437Ooo;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lLi1LL)) {
            return false;
        }
        lLi1LL lli1ll = (lLi1LL) obj;
        return this.f436O8oO888 == lli1ll.f436O8oO888 && Objects.equals(this.f437Ooo, lli1ll.f437Ooo);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f436O8oO888), this.f437Ooo);
    }
}
