package net.easyconn.carman.utils;

import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes8.dex */
public abstract class WeakReferenceHandler<T> extends Handler {
    protected WeakReference<T> mWeakReferenceInstance;

    public WeakReferenceHandler(T t6) {
        super(Looper.getMainLooper());
        this.mWeakReferenceInstance = new WeakReference<>(t6);
    }

    public WeakReferenceHandler(T t6, Looper looper) {
        super(looper);
        this.mWeakReferenceInstance = new WeakReference<>(t6);
    }
}
