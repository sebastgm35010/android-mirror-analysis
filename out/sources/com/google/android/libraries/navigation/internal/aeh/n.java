package com.google.android.libraries.navigation.internal.aeh;

import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    HashMap f18173a = new HashMap();

    public n(String str) {
        for (String str2 : str.split(";")) {
            String[] strArrSplit = str2.split(":");
            if (strArrSplit.length == 2) {
                this.f18173a.put(strArrSplit[0], strArrSplit[1]);
            }
        }
    }

    public final String a(String str) {
        return (String) this.f18173a.get(str);
    }
}
