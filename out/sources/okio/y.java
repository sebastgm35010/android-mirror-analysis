package okio;

import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f59260h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f59261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f59264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y f59266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public y f59267g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public y() {
        this.f59261a = new byte[8192];
        this.f59265e = true;
        this.f59264d = false;
    }

    public final void a() {
        y yVar = this.f59267g;
        int i7 = 0;
        if (!(yVar != this)) {
            throw new IllegalStateException("cannot compact".toString());
        }
        Intrinsics.g(yVar);
        if (yVar.f59265e) {
            int i8 = this.f59263c - this.f59262b;
            y yVar2 = this.f59267g;
            Intrinsics.g(yVar2);
            int i9 = 8192 - yVar2.f59263c;
            y yVar3 = this.f59267g;
            Intrinsics.g(yVar3);
            if (!yVar3.f59264d) {
                y yVar4 = this.f59267g;
                Intrinsics.g(yVar4);
                i7 = yVar4.f59262b;
            }
            if (i8 > i9 + i7) {
                return;
            }
            y yVar5 = this.f59267g;
            Intrinsics.g(yVar5);
            g(yVar5, i8);
            b();
            z.b(this);
        }
    }

    public final y b() {
        y yVar = this.f59266f;
        if (yVar == this) {
            yVar = null;
        }
        y yVar2 = this.f59267g;
        Intrinsics.g(yVar2);
        yVar2.f59266f = this.f59266f;
        y yVar3 = this.f59266f;
        Intrinsics.g(yVar3);
        yVar3.f59267g = this.f59267g;
        this.f59266f = null;
        this.f59267g = null;
        return yVar;
    }

    public final y c(y segment) {
        Intrinsics.j(segment, "segment");
        segment.f59267g = this;
        segment.f59266f = this.f59266f;
        y yVar = this.f59266f;
        Intrinsics.g(yVar);
        yVar.f59267g = segment;
        this.f59266f = segment;
        return segment;
    }

    public final y d() {
        this.f59264d = true;
        return new y(this.f59261a, this.f59262b, this.f59263c, true, false);
    }

    public final y e(int i7) {
        y yVarC;
        if (!(i7 > 0 && i7 <= this.f59263c - this.f59262b)) {
            throw new IllegalArgumentException("byteCount out of range".toString());
        }
        if (i7 >= 1024) {
            yVarC = d();
        } else {
            yVarC = z.c();
            byte[] bArr = this.f59261a;
            byte[] bArr2 = yVarC.f59261a;
            int i8 = this.f59262b;
            ArraysKt___ArraysJvmKt.j(bArr, bArr2, 0, i8, i8 + i7, 2, null);
        }
        yVarC.f59263c = yVarC.f59262b + i7;
        this.f59262b += i7;
        y yVar = this.f59267g;
        Intrinsics.g(yVar);
        yVar.c(yVarC);
        return yVarC;
    }

    public final y f() {
        byte[] bArr = this.f59261a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.i(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return new y(bArrCopyOf, this.f59262b, this.f59263c, false, true);
    }

    public final void g(y sink, int i7) {
        Intrinsics.j(sink, "sink");
        if (!sink.f59265e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i8 = sink.f59263c;
        if (i8 + i7 > 8192) {
            if (sink.f59264d) {
                throw new IllegalArgumentException();
            }
            int i9 = sink.f59262b;
            if ((i8 + i7) - i9 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f59261a;
            ArraysKt___ArraysJvmKt.j(bArr, bArr, 0, i9, i8, 2, null);
            sink.f59263c -= sink.f59262b;
            sink.f59262b = 0;
        }
        byte[] bArr2 = this.f59261a;
        byte[] bArr3 = sink.f59261a;
        int i10 = sink.f59263c;
        int i11 = this.f59262b;
        ArraysKt___ArraysJvmKt.g(bArr2, bArr3, i10, i11, i11 + i7);
        sink.f59263c += i7;
        this.f59262b += i7;
    }

    public y(byte[] data, int i7, int i8, boolean z6, boolean z7) {
        Intrinsics.j(data, "data");
        this.f59261a = data;
        this.f59262b = i7;
        this.f59263c = i8;
        this.f59264d = z6;
        this.f59265e = z7;
    }
}
