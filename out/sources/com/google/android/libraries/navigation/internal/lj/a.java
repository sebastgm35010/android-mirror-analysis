package com.google.android.libraries.navigation.internal.lj;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.google.android.libraries.navigation.internal.la.d;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.m;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nClientIdentity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClientIdentity.kt\ncom/google/android/gms/libs/identity/ClientIdentity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,608:1\n336#1:610\n341#1,7:611\n1#2:609\n1755#3,3:618\n12308#4,2:621\n12511#4,2:623\n13346#4,2:625\n*S KotlinDebug\n*F\n+ 1 ClientIdentity.kt\ncom/google/android/gms/libs/identity/ClientIdentity\n*L\n255#1:610\n264#1:611,7\n278#1:618,3\n284#1:621,2\n292#1:623,2\n301#1:625,2\n*E\n"})
public final class a extends com.google.android.libraries.navigation.internal.la.a {

    @JvmField
    public static final Parcelable.Creator<a> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f28330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f28331f;

    static {
        Process.myUid();
        Process.myPid();
    }

    public a(int i7, String str, String str2, String str3, List list, a aVar) {
        if (aVar != null && aVar.a()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f28326a = i7;
        this.f28327b = str;
        this.f28328c = str2;
        if (str3 == null) {
            str3 = aVar != null ? aVar.f28329d : null;
        }
        this.f28329d = str3;
        if (list == null) {
            list = aVar != null ? aVar.f28330e : null;
            if (list == null) {
                int i8 = er.f39868d;
                list = lr.f40142a;
                Intrinsics.i(list, "of(...)");
            }
        }
        Intrinsics.j(list, "<this>");
        er erVarO = er.o(list);
        Intrinsics.i(erVarO, "copyOf(...)");
        this.f28330e = erVarO;
        this.f28331f = aVar;
    }

    public final boolean a() {
        return this.f28331f != null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f28326a == aVar.f28326a && Intrinsics.e(this.f28327b, aVar.f28327b) && Intrinsics.e(this.f28328c, aVar.f28328c) && Intrinsics.e(this.f28329d, aVar.f28329d) && Intrinsics.e(this.f28331f, aVar.f28331f) && Intrinsics.e(this.f28330e, aVar.f28330e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f28326a), this.f28327b, this.f28328c, this.f28329d, this.f28331f});
    }

    public final String toString() {
        int length = this.f28327b.length() + 18;
        String str = this.f28328c;
        StringBuilder sb = new StringBuilder(length + (str != null ? str.length() : 0));
        sb.append(this.f28326a);
        sb.append("/");
        sb.append(this.f28327b);
        String str2 = this.f28328c;
        if (str2 != null) {
            sb.append("[");
            if (m.I(str2, this.f28327b, false, 2, null)) {
                sb.append((CharSequence) str2, this.f28327b.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        if (this.f28329d != null) {
            sb.append("/");
            sb.append(Integer.toHexString(this.f28329d.hashCode()));
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.j(dest, "dest");
        int i8 = this.f28326a;
        int iA = d.a(dest);
        d.h(dest, 1, i8);
        d.r(dest, 3, this.f28327b);
        d.r(dest, 4, this.f28328c);
        d.r(dest, 6, this.f28329d);
        d.q(dest, 7, this.f28331f, i7);
        d.v(dest, 8, this.f28330e);
        d.c(dest, iA);
    }
}
