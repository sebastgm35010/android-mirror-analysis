package kotlin;

import kotlin.jvm.JvmInline;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0087@\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B\u0011\b\u0001\u0012\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u0013J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\r8\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0010\u0010\u0011\u0088\u0001\u0012\u0092\u0001\u00020\r¨\u0006\u0016"}, d2 = {"Lkotlin/ULong;", "", "", "f", "(J)Ljava/lang/String;", "", "e", "(J)I", "", "other", "", "d", "(JLjava/lang/Object;)Z", "", "b", "J", "getData$annotations", "()V", "data", "(J)J", "f0", "Companion", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
@JvmInline
@WasExperimental(markerClass = {ExperimentalUnsignedTypes.class})
public final class ULong implements Comparable<ULong> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long data;

    private /* synthetic */ ULong(long j7) {
        this.data = j7;
    }

    public static final /* synthetic */ ULong a(long j7) {
        return new ULong(j7);
    }

    public static long b(long j7) {
        return j7;
    }

    public static boolean d(long j7, Object obj) {
        return (obj instanceof ULong) && j7 == ((ULong) obj).getData();
    }

    public static int e(long j7) {
        return Long.hashCode(j7);
    }

    public static String f(long j7) {
        return UnsignedKt.c(j7, 10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ULong uLong) {
        return UnsignedKt.b(getData(), uLong.getData());
    }

    public boolean equals(Object obj) {
        return d(this.data, obj);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final /* synthetic */ long getData() {
        return this.data;
    }

    public int hashCode() {
        return e(this.data);
    }

    public String toString() {
        return f(this.data);
    }
}
