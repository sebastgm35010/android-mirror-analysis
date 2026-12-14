package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f45916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<al> f45917b = new ArrayList<>();

    public ak(String str) {
        this.f45916a = "";
        this.f45916a = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a();
    }

    private void a() {
        try {
            if (!this.f45916a.contains(",")) {
                String str = this.f45916a;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                String strTrim = str.trim();
                if (this.f45917b != null) {
                    this.f45917b.add(new al(strTrim));
                    return;
                }
                return;
            }
            for (String str2 : this.f45916a.split(",")) {
                if (!TextUtils.isEmpty(str2)) {
                    String strTrim2 = str2.trim();
                    if (this.f45917b != null) {
                        this.f45917b.add(new al(strTrim2));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i7) {
        try {
            ArrayList<al> arrayList = this.f45917b;
            if (arrayList == null) {
                return false;
            }
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                al alVar = this.f45917b.get(i8);
                if (alVar != null && alVar.a(i7)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }
}
