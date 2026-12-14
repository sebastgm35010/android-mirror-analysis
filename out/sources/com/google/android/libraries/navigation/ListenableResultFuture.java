package com.google.android.libraries.navigation;

import androidx.annotation.UiThread;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public interface ListenableResultFuture<T> extends Future<T> {

    public interface OnResultListener<T> {
        @UiThread
        void onResult(T t6);
    }

    void setOnResultListener(OnResultListener<T> onResultListener);
}
