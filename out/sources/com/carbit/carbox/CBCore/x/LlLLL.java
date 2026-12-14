package com.carbit.carbox.CBCore.x;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.x.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class LlLLL {
    private LlLLL() {
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m693O8oO888(String str, String str2) {
        m691O8oO888(3, str, str2);
    }

    public static void Oo0(String str, String str2) {
        m691O8oO888(5, str, str2);
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static void m695O8(String str, String str2) {
        m691O8oO888(4, str, str2);
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static void m697Ooo(String str, String str2) {
        m691O8oO888(6, str, str2);
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static void m699o0o0(String str, String str2) {
        Oo0(str, str2);
        StackTraceElement[] stackTrace = new Error().getStackTrace();
        StringBuilder sb = new StringBuilder();
        for (int i7 = 1; i7 < stackTrace.length; i7++) {
            sb.append(stackTrace[i7].toString());
            sb.append("\n");
        }
        Oo0(str, sb.toString());
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public static void m700oO(String str, String str2) {
        m691O8oO888(2, str, str2);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m694O8oO888(String str, String str2, Throwable th) {
        m691O8oO888(3, str, str2 + '\n' + Log.getStackTraceString(th));
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static void m696O8(String str, String str2, Throwable th) {
        m691O8oO888(5, str, str2 + '\n' + Log.getStackTraceString(th));
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static void m698Ooo(String str, String str2, Throwable th) {
        m691O8oO888(6, str, str2 + '\n' + Log.getStackTraceString(th));
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m692O8oO888(String str, @Nullable Intent intent) {
        String string;
        if (intent == null) {
            m697Ooo(str, "intent null");
            return;
        }
        Oo0(str, "intent: " + intent);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            Set<String> setKeySet = extras.keySet();
            if (setKeySet == null || setKeySet.size() <= 0) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            Object obj = null;
            for (String str2 : setKeySet) {
                try {
                    obj = extras.get(str2);
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
                sb.append("\t");
                sb.append(str2);
                sb.append(":");
                sb.append(obj);
                sb.append("\n");
            }
            string = sb.toString();
        } else {
            string = "intent extras null";
        }
        m693O8oO888(str, string);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m691O8oO888(int i7, String str, String str2) {
        Log.println(i7, str, str2);
    }
}
