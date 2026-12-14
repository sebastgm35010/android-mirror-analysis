package com.android.internal.policy;

import com.carbit.carbox.CBCore.a0.IL1Iii;
import com.carbit.carbox.CBCore.a0.ILil;

/* JADX INFO: loaded from: classes.dex */
public class FRDecorView extends IL1Iii<FRDecorView> {
    public static final ILil REF = ILil.m100oO("com.android.internal.policy.DecorView");
    public static FRDecorView mSelf;
    public ILil.C0029ILil<Object> mWindow = REF.m103O8oO888("mWindow");

    public static FRDecorView get() {
        if (mSelf == null) {
            FRDecorView fRDecorView = new FRDecorView();
            mSelf = fRDecorView;
            fRDecorView.initSuper(REF, fRDecorView);
        }
        return mSelf;
    }
}
