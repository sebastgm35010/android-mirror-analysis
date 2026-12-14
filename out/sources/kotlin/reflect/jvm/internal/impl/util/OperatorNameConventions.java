package kotlin.reflect.jvm.internal.impl.util;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.t;
import kotlin.collections.w;
import kotlin.collections.x;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes7.dex */
public final class OperatorNameConventions {
    public static final Name A;
    public static final Name B;
    public static final Name C;
    public static final Name D;
    public static final Name E;
    public static final Name F;
    public static final Name G;
    public static final Name H;
    public static final Name I;
    public static final Name J;
    public static final Name K;
    public static final Name L;
    public static final Name M;
    public static final Name N;
    public static final Name O;
    public static final Name P;
    public static final Set Q;
    public static final Set R;
    public static final Set S;
    public static final Set T;
    public static final Set U;
    public static final Set V;
    public static final Set W;
    public static final Set X;
    public static final Set Y;
    public static final Map Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final OperatorNameConventions f52445a = new OperatorNameConventions();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final Set f52446a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Name f52447b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final Map f52448b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Name f52449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Name f52450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Name f52451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Name f52452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Name f52453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Name f52454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Name f52455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Name f52456j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Name f52457k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Name f52458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Name f52459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Name f52460n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Name f52461o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Regex f52462p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Name f52463q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Name f52464r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Name f52465s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Name f52466t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Name f52467u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Name f52468v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Name f52469w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Name f52470x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Name f52471y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Name f52472z;

    static {
        Name nameM = Name.m("getValue");
        Intrinsics.i(nameM, "identifier(...)");
        f52447b = nameM;
        Name nameM2 = Name.m("setValue");
        Intrinsics.i(nameM2, "identifier(...)");
        f52449c = nameM2;
        Name nameM3 = Name.m("provideDelegate");
        Intrinsics.i(nameM3, "identifier(...)");
        f52450d = nameM3;
        Name nameM4 = Name.m("equals");
        Intrinsics.i(nameM4, "identifier(...)");
        f52451e = nameM4;
        Name nameM5 = Name.m("hashCode");
        Intrinsics.i(nameM5, "identifier(...)");
        f52452f = nameM5;
        Name nameM6 = Name.m("compareTo");
        Intrinsics.i(nameM6, "identifier(...)");
        f52453g = nameM6;
        Name nameM7 = Name.m("contains");
        Intrinsics.i(nameM7, "identifier(...)");
        f52454h = nameM7;
        Name nameM8 = Name.m("invoke");
        Intrinsics.i(nameM8, "identifier(...)");
        f52455i = nameM8;
        Name nameM9 = Name.m("iterator");
        Intrinsics.i(nameM9, "identifier(...)");
        f52456j = nameM9;
        Name nameM10 = Name.m("get");
        Intrinsics.i(nameM10, "identifier(...)");
        f52457k = nameM10;
        Name nameM11 = Name.m("set");
        Intrinsics.i(nameM11, "identifier(...)");
        f52458l = nameM11;
        Name nameM12 = Name.m("next");
        Intrinsics.i(nameM12, "identifier(...)");
        f52459m = nameM12;
        Name nameM13 = Name.m("hasNext");
        Intrinsics.i(nameM13, "identifier(...)");
        f52460n = nameM13;
        Name nameM14 = Name.m("toString");
        Intrinsics.i(nameM14, "identifier(...)");
        f52461o = nameM14;
        f52462p = new Regex("component\\d+");
        Name nameM15 = Name.m("and");
        Intrinsics.i(nameM15, "identifier(...)");
        f52463q = nameM15;
        Name nameM16 = Name.m("or");
        Intrinsics.i(nameM16, "identifier(...)");
        f52464r = nameM16;
        Name nameM17 = Name.m("xor");
        Intrinsics.i(nameM17, "identifier(...)");
        f52465s = nameM17;
        Name nameM18 = Name.m("inv");
        Intrinsics.i(nameM18, "identifier(...)");
        f52466t = nameM18;
        Name nameM19 = Name.m("shl");
        Intrinsics.i(nameM19, "identifier(...)");
        f52467u = nameM19;
        Name nameM20 = Name.m("shr");
        Intrinsics.i(nameM20, "identifier(...)");
        f52468v = nameM20;
        Name nameM21 = Name.m("ushr");
        Intrinsics.i(nameM21, "identifier(...)");
        f52469w = nameM21;
        Name nameM22 = Name.m("inc");
        Intrinsics.i(nameM22, "identifier(...)");
        f52470x = nameM22;
        Name nameM23 = Name.m("dec");
        Intrinsics.i(nameM23, "identifier(...)");
        f52471y = nameM23;
        Name nameM24 = Name.m("plus");
        Intrinsics.i(nameM24, "identifier(...)");
        f52472z = nameM24;
        Name nameM25 = Name.m("minus");
        Intrinsics.i(nameM25, "identifier(...)");
        A = nameM25;
        Name nameM26 = Name.m("not");
        Intrinsics.i(nameM26, "identifier(...)");
        B = nameM26;
        Name nameM27 = Name.m("unaryMinus");
        Intrinsics.i(nameM27, "identifier(...)");
        C = nameM27;
        Name nameM28 = Name.m("unaryPlus");
        Intrinsics.i(nameM28, "identifier(...)");
        D = nameM28;
        Name nameM29 = Name.m("times");
        Intrinsics.i(nameM29, "identifier(...)");
        E = nameM29;
        Name nameM30 = Name.m(TtmlNode.TAG_DIV);
        Intrinsics.i(nameM30, "identifier(...)");
        F = nameM30;
        Name nameM31 = Name.m("mod");
        Intrinsics.i(nameM31, "identifier(...)");
        G = nameM31;
        Name nameM32 = Name.m("rem");
        Intrinsics.i(nameM32, "identifier(...)");
        H = nameM32;
        Name nameM33 = Name.m("rangeTo");
        Intrinsics.i(nameM33, "identifier(...)");
        I = nameM33;
        Name nameM34 = Name.m("rangeUntil");
        Intrinsics.i(nameM34, "identifier(...)");
        J = nameM34;
        Name nameM35 = Name.m("timesAssign");
        Intrinsics.i(nameM35, "identifier(...)");
        K = nameM35;
        Name nameM36 = Name.m("divAssign");
        Intrinsics.i(nameM36, "identifier(...)");
        L = nameM36;
        Name nameM37 = Name.m("modAssign");
        Intrinsics.i(nameM37, "identifier(...)");
        M = nameM37;
        Name nameM38 = Name.m("remAssign");
        Intrinsics.i(nameM38, "identifier(...)");
        N = nameM38;
        Name nameM39 = Name.m("plusAssign");
        Intrinsics.i(nameM39, "identifier(...)");
        O = nameM39;
        Name nameM40 = Name.m("minusAssign");
        Intrinsics.i(nameM40, "identifier(...)");
        P = nameM40;
        Q = x.h(nameM22, nameM23, nameM28, nameM27, nameM26, nameM18);
        R = x.h(nameM28, nameM27, nameM26, nameM18);
        Set setH = x.h(nameM29, nameM24, nameM25, nameM30, nameM31, nameM32, nameM33, nameM34);
        S = setH;
        T = x.h(nameM29, nameM24, nameM25, nameM30, nameM31, nameM32);
        Set setH2 = x.h(nameM15, nameM16, nameM17, nameM18, nameM19, nameM20, nameM21);
        U = setH2;
        V = x.h(nameM15, nameM16, nameM17, nameM19, nameM20, nameM21);
        W = y.k(y.k(setH, setH2), x.h(nameM4, nameM7, nameM6));
        Set setH3 = x.h(nameM35, nameM36, nameM37, nameM38, nameM39, nameM40);
        X = setH3;
        Y = x.h(nameM, nameM2, nameM3);
        Z = t.l(TuplesKt.a(nameM31, nameM32), TuplesKt.a(nameM37, nameM38));
        f52446a0 = y.k(w.d(nameM11), setH3);
        f52448b0 = t.l(TuplesKt.a(nameM22, "++"), TuplesKt.a(nameM23, "--"), TuplesKt.a(nameM28, "+"), TuplesKt.a(nameM27, "-"), TuplesKt.a(nameM26, "!"), TuplesKt.a(nameM29, "*"), TuplesKt.a(nameM24, "+"), TuplesKt.a(nameM25, "-"), TuplesKt.a(nameM30, "/"), TuplesKt.a(nameM32, "%"), TuplesKt.a(nameM33, ".."), TuplesKt.a(nameM34, "..<"));
    }

    private OperatorNameConventions() {
    }
}
