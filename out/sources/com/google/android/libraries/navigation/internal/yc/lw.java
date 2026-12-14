package com.google.android.libraries.navigation.internal.yc;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class lw extends ez {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ez f40155b = new lw(null, new Object[0], 0);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f40156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f40157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient Object f40158e;

    private lw(Object obj, Object[] objArr, int i7) {
        this.f40158e = obj;
        this.f40156c = objArr;
        this.f40157d = i7;
    }

    public static lw a(int i7, Object[] objArr) {
        return q(i7, objArr, null);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [short[], byte[]], vars: [r6v3 ??, r6v5 ??, r6v4 ??, r6v6 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.trySplitConstInsns(FixTypesVisitor.java:580)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        */
    static com.google.android.libraries.navigation.internal.yc.lw q(int r16, java.lang.Object[] r17, com.google.android.libraries.navigation.internal.yc.ev r18) {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.yc.lw.q(int, java.lang.Object[], com.google.android.libraries.navigation.internal.yc.ev):com.google.android.libraries.navigation.internal.yc.lw");
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    public final boolean c() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    public final eg d() {
        return new lv(this.f40156c, 1, this.f40157d);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    public final fu e() {
        return new lt(this, this.f40156c, 0, this.f40157d);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    public final fu f() {
        return new lu(this, new lv(this.f40156c, 0, this.f40157d));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // com.google.android.libraries.navigation.internal.yc.ez, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i7 = this.f40157d;
            Object[] objArr = this.f40156c;
            if (i7 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.f40158e;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iA = ed.a(obj.hashCode());
                    while (true) {
                        int i8 = iA & length;
                        int i9 = bArr[i8] & 255;
                        if (i9 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i9])) {
                            obj2 = objArr[i9 ^ 1];
                        } else {
                            iA = i8 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iA2 = ed.a(obj.hashCode());
                    while (true) {
                        int i10 = iA2 & length2;
                        char c7 = (char) sArr[i10];
                        if (c7 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[c7])) {
                            obj2 = objArr[c7 ^ 1];
                        } else {
                            iA2 = i10 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iA3 = ed.a(obj.hashCode());
                    while (true) {
                        int i11 = iA3 & length3;
                        int i12 = iArr[i11];
                        if (i12 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i12])) {
                            obj2 = objArr[i12 ^ 1];
                        } else {
                            iA3 = i11 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f40157d;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    public Object writeReplace() {
        return super.writeReplace();
    }
}
