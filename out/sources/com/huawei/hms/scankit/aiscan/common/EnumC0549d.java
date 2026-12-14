package com.huawei.hms.scankit.aiscan.common;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.huawei.hms.scankit.aiscan.common.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class EnumC0549d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0549d f43715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC0549d f43716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC0549d f43717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC0549d f43718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC0549d f43719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC0549d f43720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC0549d f43721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final EnumC0549d f43722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final EnumC0549d f43723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ EnumC0549d[] f43724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Class<?> f43725k;

    static {
        EnumC0549d enumC0549d = new EnumC0549d("OTHER", 0, Object.class);
        f43715a = enumC0549d;
        EnumC0549d enumC0549d2 = new EnumC0549d("POSSIBLE_FORMATS", 1, List.class);
        f43716b = enumC0549d2;
        Class cls = Void.TYPE;
        EnumC0549d enumC0549d3 = new EnumC0549d("PHOTO_MODE", 2, cls);
        f43717c = enumC0549d3;
        EnumC0549d enumC0549d4 = new EnumC0549d("PHOTO_MODE_NUM", 3, Integer.TYPE);
        f43718d = enumC0549d4;
        EnumC0549d enumC0549d5 = new EnumC0549d("NEED_JNI", 4, cls);
        f43719e = enumC0549d5;
        EnumC0549d enumC0549d6 = new EnumC0549d("CHARACTER_SET", 5, String.class);
        f43720f = enumC0549d6;
        EnumC0549d enumC0549d7 = new EnumC0549d("RETURN_CODABAR_START_END", 6, Void.class);
        f43721g = enumC0549d7;
        EnumC0549d enumC0549d8 = new EnumC0549d("NEED_RESULT_POINT_CALLBACK", 7, A.class);
        f43722h = enumC0549d8;
        EnumC0549d enumC0549d9 = new EnumC0549d("ALLOWED_EAN_EXTENSIONS", 8, int[].class);
        f43723i = enumC0549d9;
        f43724j = new EnumC0549d[]{enumC0549d, enumC0549d2, enumC0549d3, enumC0549d4, enumC0549d5, enumC0549d6, enumC0549d7, enumC0549d8, enumC0549d9};
    }

    private EnumC0549d(String str, int i7, Class cls) {
        super(str, i7);
        this.f43725k = cls;
    }

    public static EnumC0549d valueOf(String str) {
        return (EnumC0549d) Enum.valueOf(EnumC0549d.class, str);
    }

    public static EnumC0549d[] values() {
        return (EnumC0549d[]) f43724j.clone();
    }
}
