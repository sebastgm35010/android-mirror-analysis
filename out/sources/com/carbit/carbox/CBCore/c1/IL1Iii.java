package com.carbit.carbox.CBCore.c1;

import android.graphics.Rect;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.carbit.carbox.CBCore.a0.ILil;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii extends com.carbit.carbox.CBCore.a0.IL1Iii<IL1Iii> {

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static final ILil f203o0o0 = ILil.m100oO("android.window.ClientWindowFrames");

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static final IL1Iii f204oO = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public ILil.C0029ILil<Rect> f205O8oO888;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public ILil.C0029ILil<Object> f206O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public ILil.C0029ILil<Object> f207Ooo;

    public IL1Iii() {
        ILil iLil = f203o0o0;
        this.f205O8oO888 = iLil.m103O8oO888(TypedValues.AttributesType.S_FRAME);
        this.f207Ooo = iLil.m103O8oO888("backdropFrame");
        this.f206O8 = iLil.m103O8oO888("displayFrame");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IL1Iii m158O8oO888() {
        IL1Iii iL1Iii = f204oO;
        iL1Iii.initSuper(f203o0o0, iL1Iii);
        return iL1Iii;
    }
}
