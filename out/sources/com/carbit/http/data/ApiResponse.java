package com.carbit.http.data;

/* JADX INFO: loaded from: classes3.dex */
public class ApiResponse<T> {
    public static final int CODE_DEVICE_TOKEN_INVALID = 1028;
    public static final int CODE_ERROR = 1;
    public static final int CODE_SUCCESS = 0;
    public static final int CODE_USER_TOKEN_INVALID = 1015;
    public int code;
    public T context;
    public String message;

    public ApiResponse(int i7, String str) {
        this.code = i7;
        this.message = str;
        this.context = null;
    }

    public boolean isDeviceTokenInvalid() {
        return this.code == 1028;
    }

    public boolean isSuccess() {
        return this.code == 0;
    }

    public boolean isUserTokenInvalid() {
        return this.code == 1015;
    }

    public ApiResponse(int i7, String str, T t6) {
        this.code = i7;
        this.message = str;
        this.context = t6;
    }
}
