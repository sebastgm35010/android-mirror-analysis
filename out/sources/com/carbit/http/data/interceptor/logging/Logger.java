package com.carbit.http.data.interceptor.logging;

import okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes3.dex */
public interface Logger {
    public static final Logger DEFAULT = new Logger() { // from class: com.carbit.http.data.interceptor.logging.Logger.1
        @Override // com.carbit.http.data.interceptor.logging.Logger
        public void log(int i7, String str, String str2) {
            Platform.get().log(str2, i7, null);
        }
    };

    void log(int i7, String str, String str2);
}
