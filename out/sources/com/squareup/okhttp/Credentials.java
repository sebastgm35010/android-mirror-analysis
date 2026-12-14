package com.squareup.okhttp;

import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import okio.i;

/* JADX INFO: loaded from: classes7.dex */
public final class Credentials {
    private Credentials() {
    }

    public static String basic(String str, String str2) {
        try {
            return "Basic " + i.I((str + ":" + str2).getBytes(C.ISO88591_NAME)).f();
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }
}
