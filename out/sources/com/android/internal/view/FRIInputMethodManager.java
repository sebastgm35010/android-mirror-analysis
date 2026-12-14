package com.android.internal.view;

import android.os.IBinder;
import android.os.IInterface;
import com.carbit.carbox.CBCore.a0.IL1Iii;
import com.carbit.carbox.CBCore.a0.ILil;

/* JADX INFO: loaded from: classes.dex */
public class FRIInputMethodManager extends IL1Iii<FRIInputMethodManager> {

    public static class Stub extends IL1Iii<Stub> {
        protected static final ILil REF;
        public static ILil.C0433il<IInterface> asInterface;
        protected static Stub mSelf;

        static {
            ILil iLilM100oO = ILil.m100oO("com.android.internal.view.IInputMethodManager$Stub");
            REF = iLilM100oO;
            mSelf = new Stub();
            asInterface = iLilM100oO.m107O8("asInterface", IBinder.class);
        }

        public static Stub get() {
            if (mSelf == null) {
                Stub stub = new Stub();
                mSelf = stub;
                stub.initSuper(REF, stub);
            }
            return mSelf;
        }
    }
}
