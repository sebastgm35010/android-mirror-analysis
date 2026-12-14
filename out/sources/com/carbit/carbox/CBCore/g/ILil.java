package com.carbit.carbox.CBCore.g;

import android.accounts.Account;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ILil {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int f361O8oO888;
    public final String Oo0;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final long f362O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Account f363Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final String f364o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final String f365oO;

    public ILil(int i7, Account account, String str, String str2, String str3, long j7) {
        this.f361O8oO888 = i7;
        this.f363Ooo = account;
        this.f362O8 = j7;
        this.f364o0o0 = str3;
        this.f365oO = str2;
        this.Oo0 = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ILil)) {
            return false;
        }
        ILil iLil = (ILil) obj;
        return this.f361O8oO888 == iLil.f361O8oO888 && this.f362O8 == iLil.f362O8 && Objects.equals(this.f363Ooo, iLil.f363Ooo) && Objects.equals(this.f364o0o0, iLil.f364o0o0) && Objects.equals(this.f365oO, iLil.f365oO) && Objects.equals(this.Oo0, iLil.Oo0);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f361O8oO888), this.f363Ooo, Long.valueOf(this.f362O8), this.f364o0o0, this.f365oO, this.Oo0);
    }
}
