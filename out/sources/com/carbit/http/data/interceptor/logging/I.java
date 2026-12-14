package com.carbit.http.data.interceptor.logging;

import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes3.dex */
class I {
    private static String temp = "-\n";

    protected I() {
        throw new UnsupportedOperationException();
    }

    static void log(int i7, String str, String str2) {
        log(i7, str, str2, Boolean.FALSE);
    }

    static void print(int i7, String str) {
        if (i7 != 4) {
            L.w(str, temp);
        } else {
            L.i(str, temp);
        }
    }

    static void log(int i7, String str, String str2, Boolean bool) {
        if (temp.length() + str2.length() > 3000) {
            print(i7, str);
            temp = "-\n";
        }
        temp += str2 + "\n";
        if (bool.booleanValue()) {
            print(i7, str);
            temp = "-\n";
        }
    }
}
