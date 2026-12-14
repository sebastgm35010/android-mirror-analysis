package com.carbit.carbox.CBCore.a0;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii<T> {
    public static final String TAG = "FBaseReflector";
    private ILil mREF = null;
    private T mSCSelf = null;
    protected Object mObj = null;

    public T getInstance() {
        ILil iLil;
        T t6;
        if (this.mObj == null || (iLil = this.mREF) == null || !iLil.m104O8oO888().isInstance(this.mObj) || (t6 = this.mSCSelf) == null) {
            return null;
        }
        return t6;
    }

    public T getInstance_test(Object obj) throws CloneNotSupportedException {
        ILil iLil;
        if (obj == null || (iLil = this.mREF) == null || !iLil.m104O8oO888().isInstance(obj) || this.mSCSelf == null) {
            return null;
        }
        Object obj2 = this.mObj;
        if (obj2 == null || obj2 != obj) {
            this.mObj = obj;
            this.mREF.m108O8(obj);
        }
        return this.mSCSelf;
    }

    public Object getObj() {
        return this.mObj;
    }

    public void initSuper(ILil iLil, T t6) {
        if (this.mSCSelf == null) {
            this.mREF = iLil;
            this.mSCSelf = t6;
        }
    }

    public boolean setInstance(Object obj) {
        ILil iLil;
        if (obj == null || (iLil = this.mREF) == null || !iLil.m104O8oO888().isInstance(obj) || this.mSCSelf == null) {
            return false;
        }
        this.mObj = obj;
        this.mREF.m112Ooo(obj);
        return true;
    }

    public boolean setInstance_test(Object obj) throws CloneNotSupportedException {
        if (obj == null) {
            return false;
        }
        this.mObj = obj;
        this.mREF.m108O8(obj);
        return true;
    }

    public T getInstance(Object obj) {
        ILil iLil;
        if (obj == null || (iLil = this.mREF) == null || this.mSCSelf == null) {
            return null;
        }
        Object obj2 = this.mObj;
        if (obj2 == null || obj2 != obj) {
            this.mObj = obj;
            iLil.m112Ooo(obj);
        }
        return this.mSCSelf;
    }
}
