package kotlin.random;

import com.umeng.analytics.pro.bc;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0000\u0018\u0000 \u00172\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001\u0018J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0016\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000b¨\u0006\u0019"}, d2 = {"Lkotlin/random/XorWowRandom;", "Lkotlin/random/Random;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", bc.aM, "()I", "bitCount", "g", "(I)I", "g0", "I", "x", "h0", "y", "i0", bc.aJ, "j0", "w", "k0", bc.aK, "l0", "addend", "m0", bc.aB, "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nXorWowRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XorWowRandom.kt\nkotlin/random/XorWowRandom\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
public final class XorWowRandom extends Random implements Serializable {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final a f49174m0 = new a(null);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private int x;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    private int y;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private int z;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private int w;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private int v;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private int addend;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // kotlin.random.Random
    public int g(int bitCount) {
        return RandomKt.e(h(), bitCount);
    }

    @Override // kotlin.random.Random
    public int h() {
        int i7 = this.x;
        int i8 = i7 ^ (i7 >>> 2);
        this.x = this.y;
        this.y = this.z;
        this.z = this.w;
        int i9 = this.v;
        this.w = i9;
        int i10 = ((i8 ^ (i8 << 1)) ^ i9) ^ (i9 << 4);
        this.v = i10;
        int i11 = this.addend + 362437;
        this.addend = i11;
        return i10 + i11;
    }
}
