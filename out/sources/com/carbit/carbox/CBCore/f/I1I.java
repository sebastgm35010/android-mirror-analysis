package com.carbit.carbox.CBCore.f;

import android.content.pm.ApplicationInfo;
import android.os.Binder;
import android.os.ConditionVariable;
import android.os.IInterface;
import androidx.annotation.NonNull;
import com.carbit.carboxcore.core.IBActivityThread;
import com.carbit.carboxcore.entity.AppConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class I1I extends Binder {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final ApplicationInfo f298O8oO888;

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public int f299OO8;
    public int Oo0;

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public final ConditionVariable f300O80Oo0O = new ConditionVariable();

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public boolean f301oo0OOO8 = true;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public int f30200oOOo;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public int f303O;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public IBActivityThread f304O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final String f305Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public IInterface f306o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public int f307oO;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public int f308o0O0O;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public int f309;

    public I1I(ApplicationInfo applicationInfo, String str) {
        this.f298O8oO888 = applicationInfo;
        this.f305Ooo = str;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public AppConfig m207O8oO888() {
        AppConfig appConfig = new AppConfig();
        appConfig.f1162O8oO888 = this.f298O8oO888.packageName;
        appConfig.f1165Ooo = this.f305Ooo;
        appConfig.f1164O8 = this.f308o0O0O;
        appConfig.f1166o0o0 = this.f303O;
        appConfig.f1167oO = this.f307oO;
        appConfig.f1163O = this.f309;
        appConfig.Oo0 = this.f299OO8;
        appConfig.f1168o0O0O = this;
        return appConfig;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f305Ooo, Integer.valueOf(this.Oo0), Integer.valueOf(this.f303O), Integer.valueOf(this.f308o0O0O), Integer.valueOf(this.f307oO), Integer.valueOf(this.Oo0), Integer.valueOf(this.f299OO8), Integer.valueOf(this.f30200oOOo), Boolean.valueOf(this.f301oo0OOO8)});
    }

    @NonNull
    public String toString() {
        return "ProcessRecord{bActivityThread='" + this.f304O8 + "', packageName='" + this.f298O8oO888.packageName + "', processName='" + this.f305Ooo + "', userId=" + this.f299OO8 + ", uid=" + this.f307oO + ", pid=" + this.Oo0 + ", bUID=" + this.f303O + ", bPID=" + this.f308o0O0O + ", callingBPid=" + this.f30200oOOo + ", mIsAlive=" + this.f301oo0OOO8 + '}';
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public String m208O8() {
        return com.carbit.carbox.CBCore.v.IL1Iii.m647o0o0(this.f308o0O0O);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public String m209Ooo() {
        return this.f298O8oO888.packageName;
    }
}
