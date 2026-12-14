package kotlin.io.encoding;

import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.SourceDebugExtension;
import net.easyconn.carman.ble.model.PacketCommand;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u000b\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u001a\u0010\t\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\b\"\u0014\u0010\u000b\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0002\"\u001a\u0010\u000e\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\f\u0010\u0006\u0012\u0004\b\r\u0010\b¨\u0006\u000f"}, d2 = {"", bc.aB, "[B", "base64EncodeMap", "", "b", "[I", "getBase64DecodeMap$annotations", "()V", "base64DecodeMap", bc.aL, "base64UrlEncodeMap", "d", "getBase64UrlDecodeMap$annotations", "base64UrlDecodeMap", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBase64.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Base64.kt\nkotlin/io/encoding/Base64Kt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,643:1\n13421#2,3:644\n13421#2,3:647\n*S KotlinDebug\n*F\n+ 1 Base64.kt\nkotlin/io/encoding/Base64Kt\n*L\n580#1:644,3\n597#1:647,3\n*E\n"})
public final class Base64Kt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f49044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f49045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f49046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f49047d;

    static {
        byte[] bArr = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, PacketCommand.COMMAND_EC_BTP_NOTIFY_AP_INFO, PacketCommand.COMMAND_EC_BTP_NOTIFY_CAR_NET_INFO, 84, 85, 86, 87, 88, 89, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        f49044a = bArr;
        int[] iArr = new int[256];
        int i7 = 0;
        ArraysKt___ArraysJvmKt.p(iArr, -1, 0, 0, 6, null);
        iArr[61] = -2;
        int length = bArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            iArr[bArr[i8]] = i9;
            i8++;
            i9++;
        }
        f49045b = iArr;
        byte[] bArr2 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, PacketCommand.COMMAND_EC_BTP_NOTIFY_AP_INFO, PacketCommand.COMMAND_EC_BTP_NOTIFY_CAR_NET_INFO, 84, 85, 86, 87, 88, 89, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        f49046c = bArr2;
        int[] iArr2 = new int[256];
        ArraysKt___ArraysJvmKt.p(iArr2, -1, 0, 0, 6, null);
        iArr2[61] = -2;
        int length2 = bArr2.length;
        int i10 = 0;
        while (i7 < length2) {
            iArr2[bArr2[i7]] = i10;
            i7++;
            i10++;
        }
        f49047d = iArr2;
    }
}
