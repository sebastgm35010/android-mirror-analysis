package com.huawei.hms.hatool;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<q> f43487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f43488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f43489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f43490d;

    public t(List<q> list, String str, String str2, String str3) {
        this.f43487a = list;
        this.f43488b = str;
        this.f43489c = str2;
        this.f43490d = str3;
    }

    public void a() {
        if (!"_default_config_tag".equals(this.f43489c)) {
            a(this.f43487a, this.f43489c, this.f43488b);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (q qVar : this.f43487a) {
            String strC = qVar.c();
            if (TextUtils.isEmpty(strC) || "oper".equals(strC)) {
                arrayList4.add(qVar);
            } else if ("maint".equals(strC)) {
                arrayList.add(qVar);
            } else if ("preins".equals(strC)) {
                arrayList2.add(qVar);
            } else if ("diffprivacy".equals(strC)) {
                arrayList3.add(qVar);
            }
        }
        a(arrayList4, "oper", "_default_config_tag");
        a(arrayList, "maint", "_default_config_tag");
        a(arrayList2, "preins", "_default_config_tag");
        a(arrayList3, "diffprivacy", "_default_config_tag");
    }

    public final void a(List<q> list, String str, String str2) {
        if (list.isEmpty()) {
            return;
        }
        int size = (list.size() / 500) + 1;
        for (int i7 = 0; i7 < size; i7++) {
            int i8 = i7 * 500;
            List<q> listSubList = list.subList(i8, Math.min(list.size(), i8 + 500));
            String strReplace = UUID.randomUUID().toString().replace("-", "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jB = ((long) c.b(str2, str)) * 86400000;
            ArrayList arrayList = new ArrayList();
            for (q qVar : listSubList) {
                if (!q0.a(qVar.b(), jCurrentTimeMillis, jB)) {
                    arrayList.add(qVar);
                }
            }
            if (arrayList.size() > 0) {
                new u(str2, str, this.f43490d, arrayList, strReplace).a();
            } else {
                y.e("hmsSdk", "No data to report handler");
            }
        }
    }
}
