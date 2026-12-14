package com.carbit.carbox.CBCore.h;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Binder;
import android.os.IBinder;
import androidx.annotation.NonNull;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class ILil extends Binder {

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public int f412OO8;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public iILLL1 f411O8oO888 = null;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public IBinder f416Ooo = null;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public IBinder f415O8 = null;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public ActivityInfo f417o0o0 = null;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public ComponentName f418oO = null;
    public Intent Oo0 = null;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public int f414O = 0;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public boolean f419o0O0O = false;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public com.carbit.carbox.CBCore.f.I1I f420 = null;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public String f41300oOOo = null;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static ILil m293O8oO888(Intent intent, ActivityInfo activityInfo, IBinder iBinder, int i7, int i8) {
        ILil iLil = new ILil();
        iLil.Oo0 = intent;
        iLil.f417o0o0 = activityInfo;
        iLil.f418oO = new ComponentName(activityInfo.packageName, activityInfo.name);
        iLil.f415O8 = iBinder;
        iLil.f414O = i8;
        iLil.f412OO8 = i7;
        iLil.f41300oOOo = UUID.randomUUID().toString();
        return iLil;
    }

    @NonNull
    public String toString() {
        return "ActivityRecord{token=" + this.f416Ooo + ", resultTo=" + this.f415O8 + ", info=" + this.f417o0o0 + ", component=" + this.f418oO + ", intent=" + this.Oo0 + ", userId=" + this.f414O + ", finished=" + this.f419o0O0O + ", processRecord=" + this.f420 + "task=" + this.f411O8oO888 + '}';
    }
}
