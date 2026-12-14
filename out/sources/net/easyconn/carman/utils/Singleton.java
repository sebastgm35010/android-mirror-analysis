package net.easyconn.carman.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Singleton<T> {

    @Nullable
    protected T mInstance;

    @NonNull
    protected abstract T create();

    @NonNull
    public final T get() {
        if (this.mInstance == null) {
            synchronized (this) {
                try {
                    if (this.mInstance == null) {
                        this.mInstance = create();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.mInstance;
    }

    public final void release() {
        synchronized (this) {
            try {
                if (this.mInstance != null) {
                    this.mInstance = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
