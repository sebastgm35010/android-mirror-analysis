package com.google.android.libraries.navigation.internal.aad;

import com.mapbox.search.result.SearchAddress;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ai f6081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ai f6082c;

    private aj(String str) {
        ai aiVar = new ai();
        this.f6081b = aiVar;
        this.f6082c = aiVar;
        s.j(str);
        this.f6080a = str;
    }

    public static aj f(Object obj) {
        return new aj(obj.getClass().getSimpleName());
    }

    public final aj a(String str, double d7) {
        g(str, String.valueOf(d7));
        return this;
    }

    public final aj b(String str, float f7) {
        g(str, String.valueOf(f7));
        return this;
    }

    public final aj c(String str, int i7) {
        g(str, String.valueOf(i7));
        return this;
    }

    public final aj d(String str, long j7) {
        g(str, String.valueOf(j7));
        return this;
    }

    public final aj e(String str, boolean z6) {
        g(str, String.valueOf(z6));
        return this;
    }

    public final void g(String str, Object obj) {
        ai aiVar = new ai();
        this.f6082c.f6079c = aiVar;
        this.f6082c = aiVar;
        aiVar.f6078b = obj;
        s.j(str);
        aiVar.f6077a = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.f6080a);
        sb.append('{');
        ai aiVar = this.f6081b.f6079c;
        String str = "";
        while (aiVar != null) {
            Object obj = aiVar.f6078b;
            sb.append(str);
            String str2 = aiVar.f6077a;
            if (str2 != null) {
                sb.append(str2);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            aiVar = aiVar.f6079c;
            str = SearchAddress.SEPARATOR;
        }
        sb.append('}');
        return sb.toString();
    }
}
