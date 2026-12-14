package com.google.android.libraries.navigation.internal.vz;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static a f38125d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f38126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f38127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f38128c;

    private a() {
        b bVar = new b();
        bVar.b(new int[]{1, 2});
        this.f38126a = bVar.a();
        b bVar2 = new b();
        bVar2.b(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65});
        this.f38127b = bVar2.a();
        b bVar3 = new b();
        bVar3.b(new int[]{1, 2, 3});
        this.f38128c = bVar3.a();
    }

    public static a a() {
        if (f38125d == null) {
            f38125d = new a();
        }
        return f38125d;
    }

    public static int c(ArrayList arrayList, int i7) {
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                Integer num = (Integer) arrayList.get(i8);
                if (num != null && num.intValue() <= i7) {
                    return num.intValue();
                }
            }
        }
        return 0;
    }

    public final ArrayList b(int i7) {
        return this.f38128c.a(i7);
    }
}
