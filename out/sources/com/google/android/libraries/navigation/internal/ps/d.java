package com.google.android.libraries.navigation.internal.ps;

import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d[] f32669a = new d[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f32670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32671c;

    static {
        for (int i7 = 0; i7 < 16; i7++) {
            f32669a[i7] = new d(i7);
        }
        f32670b = f32669a[5];
    }

    private d(int i7) {
        this.f32671c = i7;
    }

    public static d c(com.google.android.libraries.navigation.internal.ace.b bVar) {
        char c7;
        switch (bVar.ordinal()) {
            case 1:
                c7 = 6;
                break;
            case 2:
                c7 = 7;
                break;
            case 3:
                c7 = '\t';
                break;
            case 4:
                c7 = '\n';
                break;
            case 5:
                c7 = 11;
                break;
            case 6:
                c7 = '\r';
                break;
            case 7:
                c7 = 14;
                break;
            case 8:
                c7 = 15;
                break;
            default:
                c7 = 5;
                break;
        }
        return f32669a[c7];
    }

    private final int d() {
        return this.f32671c & 3;
    }

    private final int e() {
        return (this.f32671c >> 2) & 3;
    }

    public final float a() {
        int iD = d();
        if (iD != 2) {
            return iD != 3 ? 0.0f : 1.0f;
        }
        return -1.0f;
    }

    public final float b() {
        int iE = e();
        if (iE != 2) {
            return iE != 3 ? 0.0f : 1.0f;
        }
        return -1.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && d.class == obj.getClass() && this.f32671c == ((d) obj).f32671c;
    }

    public final int hashCode() {
        return this.f32671c + 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(d.class.getSimpleName());
        sb.append("{");
        int iE = e();
        if (iE == 1) {
            sb.append(TtmlNode.CENTER);
        } else if (iE == 2) {
            sb.append("top");
        } else if (iE != 3) {
            sb.append("V-invalid=");
            sb.append(e());
        } else {
            sb.append("bottom");
        }
        int iD = d();
        if (iD != 1) {
            if (iD == 2) {
                sb.append(" left");
            } else if (iD != 3) {
                sb.append(" H-invalid=");
                sb.append(d());
            } else {
                sb.append(" right");
            }
        } else if (e() != 1) {
            sb.append(" center");
        }
        sb.append("}");
        return sb.toString();
    }
}
