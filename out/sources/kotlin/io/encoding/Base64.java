package kotlin.io.encoding;

import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@ExperimentalEncodingApi
@SinceKotlin(version = "1.8")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0017\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000f"}, d2 = {"Lkotlin/io/encoding/Base64;", "", "", bc.aB, "Z", "isUrlSafe$kotlin_stdlib", "()Z", "isUrlSafe", "b", "isMimeScheme$kotlin_stdlib", "isMimeScheme", "<init>", "(ZZ)V", bc.aL, "Default", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0})
public class Base64 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f49039d = {13, 10};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Base64 f49040e = new Base64(true, false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Base64 f49041f = new Base64(false, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isUrlSafe;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean isMimeScheme;

    public /* synthetic */ Base64(boolean z6, boolean z7, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, z7);
    }

    private Base64(boolean z6, boolean z7) {
        this.isUrlSafe = z6;
        this.isMimeScheme = z7;
        if (z6 && z7) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }
}
