package com.google.android.libraries.navigation.internal.ya;

import java.util.Objects;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'a' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f39522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f39523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f39524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f39525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f39526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ g[] f39527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s f39528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f39529h;

    static {
        final m mVar = new m('-');
        g gVar = new g(mVar) { // from class: com.google.android.libraries.navigation.internal.ya.d
        };
        f39522a = gVar;
        final m mVar2 = new m('_');
        g gVar2 = new g(mVar2) { // from class: com.google.android.libraries.navigation.internal.ya.e
        };
        f39523b = gVar2;
        g gVar3 = new g("LOWER_CAMEL", 2, new l('A', 'Z'), "");
        f39524c = gVar3;
        g gVar4 = new g("UPPER_CAMEL", 3, new l('A', 'Z'), "");
        f39525d = gVar4;
        final m mVar3 = new m('_');
        g gVar5 = new g(mVar3) { // from class: com.google.android.libraries.navigation.internal.ya.f
            @Override // com.google.android.libraries.navigation.internal.ya.g
            public final String a(g gVar6, String str) {
                if (gVar6 == g.f39522a) {
                    return c.a(str.replace('_', '-'));
                }
                return gVar6 == g.f39523b ? c.a(str) : super.a(gVar6, str);
            }
        };
        f39526e = gVar5;
        f39527f = new g[]{gVar, gVar2, gVar3, gVar4, gVar5};
    }

    public g(String str, int i7, s sVar, String str2) {
        super(str, i7);
        this.f39528g = sVar;
        this.f39529h = str2;
    }

    private static String c(String str) {
        if (str.isEmpty()) {
            return str;
        }
        char cCharAt = str.charAt(0);
        boolean zD = c.d(cCharAt);
        int i7 = cCharAt;
        if (zD) {
            i7 = cCharAt ^ ' ';
        }
        return ((char) i7) + c.a(str.substring(1));
    }

    public static g[] values() {
        return (g[]) f39527f.clone();
    }

    public String a(g gVar, String str) {
        StringBuilder sb = null;
        int iD = -1;
        int length = 0;
        while (true) {
            iD = this.f39528g.d(str, iD + 1);
            if (iD == -1) {
                break;
            }
            if (length == 0) {
                sb = new StringBuilder(str.length() + (gVar.f39529h.length() * 4));
                sb.append(gVar.b(str.substring(0, iD)));
            } else {
                Objects.requireNonNull(sb);
                sb.append(gVar.b(str.substring(length, iD)));
            }
            sb.append(gVar.f39529h);
            length = this.f39529h.length() + iD;
        }
        if (length == 0) {
            return gVar.b(str);
        }
        Objects.requireNonNull(sb);
        sb.append(gVar.b(str.substring(length)));
        return sb.toString();
    }

    final String b(String str) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return c.a(str);
        }
        if (iOrdinal == 1) {
            return c.a(str);
        }
        if (iOrdinal == 2) {
            return c(str);
        }
        if (iOrdinal == 3) {
            return c(str);
        }
        if (iOrdinal == 4) {
            return c.b(str);
        }
        throw null;
    }
}
