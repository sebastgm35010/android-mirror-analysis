package com.google.android.libraries.navigation.internal.yg;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.libraries.navigation.internal.yl.c implements com.google.android.libraries.navigation.internal.yk.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object[] f40305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f40306b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f40307e;

    protected a(ak akVar, Object[] objArr, StringBuilder sb) {
        super(akVar);
        this.f40307e = 0;
        com.google.android.libraries.navigation.internal.ym.b.c(objArr, "arguments");
        this.f40305a = objArr;
        this.f40306b = sb;
    }

    public static void c(StringBuilder sb, Object obj, String str) {
        sb.append("[INVALID: format=");
        sb.append(str);
        sb.append(", type=");
        sb.append(obj.getClass().getCanonicalName());
        sb.append(", value=");
        sb.append(l.b(obj));
        sb.append("]");
    }

    public static void e(f fVar, StringBuilder sb) {
        if (fVar.j() == null) {
            sb.append(l.b(fVar.k()));
            return;
        }
        com.google.android.libraries.navigation.internal.yl.c aVar = new a(fVar.j(), fVar.D(), sb);
        aVar.f().b(aVar);
        int i7 = aVar.f40486c;
        if (((i7 + 1) & i7) != 0 || (aVar.f40487d > 31 && i7 != -1)) {
            throw new com.google.android.libraries.navigation.internal.yl.e(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i7))));
        }
        Object objA = aVar.a();
        if (fVar.D().length > aVar.f40487d + 1) {
            ((StringBuilder) objA).append(" [ERROR: UNUSED LOG ARGUMENTS]");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yl.c
    public final /* bridge */ /* synthetic */ Object a() {
        f().c(this.f40306b, g(), this.f40307e, g().length());
        return this.f40306b;
    }

    @Override // com.google.android.libraries.navigation.internal.yl.c
    public final void b(int i7, int i8, com.google.android.libraries.navigation.internal.yk.c cVar) {
        f().c(this.f40306b, g(), this.f40307e, i7);
        Object[] objArr = this.f40305a;
        int i9 = cVar.f40480a;
        if (i9 < objArr.length) {
            Object obj = objArr[i9];
            if (obj != null) {
                cVar.a(this, obj);
            } else {
                this.f40306b.append(BuildConfig.TRAVIS);
            }
        } else {
            this.f40306b.append("[ERROR: MISSING LOG ARGUMENT]");
        }
        this.f40307e = i8;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0125  */
    /* JADX WARN: Code duplicated, block: B:106:0x012b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0090  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001e, code lost:
    
        if ((r7 instanceof java.math.BigDecimal) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0035, code lost:
    
        if ((r7 instanceof java.math.BigInteger) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0057, code lost:
    
        if (r0 != false) goto L43;
     */
    @Override // com.google.android.libraries.navigation.internal.yk.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(java.lang.Object r7, com.google.android.libraries.navigation.internal.yg.b r8, com.google.android.libraries.navigation.internal.yg.c r9) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.yg.a.d(java.lang.Object, com.google.android.libraries.navigation.internal.yg.b, com.google.android.libraries.navigation.internal.yg.c):void");
    }
}
