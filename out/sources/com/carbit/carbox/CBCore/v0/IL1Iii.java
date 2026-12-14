package com.carbit.carbox.CBCore.v0;

import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.carbit.carbox.CBCore.a0.ILil;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii extends com.carbit.carbox.CBCore.a0.IL1Iii<IL1Iii> {

    /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
    public static IL1Iii f810OO8;
    public static ILil.C0433il<InputMethodManager> Oo;

    /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
    public static ILil.C0433il<InputMethodManager> f811O80Oo0O;

    /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
    public static ILil.L11I<SparseArray<InputMethodManager>> f812o0o8;

    /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
    public static final ILil f813oo0OOO8;

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public ILil.C0029ILil<Object> f814O8oO888;
    public ILil.I1I<Boolean> Oo0;

    /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
    public ILil.C0029ILil<Object> f81500oOOo;

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public ILil.I1I<Boolean> f816O;

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public ILil.C0029ILil<View> f817O8;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public ILil.C0029ILil<View> f818Ooo;

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public ILil.C0029ILil<Integer> f819o0o0;

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public ILil.I1I<View> f820oO;

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public ILil.I1I<Void> f821o0O0O;

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public ILil.I1I<InputMethodManager> f822;

    static {
        ILil iLilM100oO = ILil.m100oO("android.view.inputmethod.InputMethodManager");
        f813oo0OOO8 = iLilM100oO;
        f811O80Oo0O = iLilM100oO.m107O8("forContextInternal", Integer.TYPE, Looper.class);
        Oo = iLilM100oO.m107O8("getInstance", new Class[0]);
        f812o0o8 = iLilM100oO.m105O("sInstanceMap");
    }

    public IL1Iii() {
        ILil iLil = f813oo0OOO8;
        this.f814O8oO888 = iLil.m103O8oO888("mCurRootView");
        this.f818Ooo = iLil.m103O8oO888("mServedView");
        this.f817O8 = iLil.m103O8oO888("mNextServedView");
        this.f819o0o0 = iLil.m103O8oO888("mDisplayId");
        this.f820oO = iLil.m102O8oO888("getServedViewLocked", new Class[0]);
        this.Oo0 = iLil.m102O8oO888("hasServedByInputMethodLocked", View.class);
        this.f816O = iLil.m102O8oO888("showSoftInput", View.class, Integer.TYPE);
        this.f821o0O0O = iLil.m102O8oO888("viewClicked", View.class);
        this.f822 = iLil.m102O8oO888("getFallbackInputMethodManagerIfNecessary", View.class);
        this.f81500oOOo = iLil.m103O8oO888("mClient");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IL1Iii m649O8oO888() {
        if (f810OO8 == null) {
            IL1Iii iL1Iii = new IL1Iii();
            f810OO8 = iL1Iii;
            iL1Iii.initSuper(f813oo0OOO8, iL1Iii);
        }
        return f810OO8;
    }
}
