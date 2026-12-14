package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public final class ew extends RuntimeException {
    public ew(String str) {
        super(str);
    }

    public ew(String str, String str2, int i7, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("\nGL info log: \n");
        sb.append(str2);
        sb.append("\nShader ");
        sb.append(i7 == 35633 ? "vert" : "frag");
        sb.append(" source: \n");
        sb.append(str3);
        super(sb.toString());
    }

    public ew(String str, String str2, String str3, String str4) {
        super(str + "\nGL info log: \n" + str2 + "\nShader vert source: \n" + str3 + "\nShader frag source: \n" + str4 + "\n");
    }

    public ew(String str, Throwable th) {
        super(str, th);
    }
}
