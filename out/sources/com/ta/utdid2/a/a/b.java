package com.ta.utdid2.a.a;

import android.annotation.SuppressLint;
import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import net.easyconn.carman.ble.model.PacketCommand;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f45768a = true;

    static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45769a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public byte[] f1325a;

        a() {
        }
    }

    /* JADX INFO: renamed from: com.ta.utdid2.a.a.b$b, reason: collision with other inner class name */
    static class C0182b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int[] f45770a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int[] f45771b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f45772c;
        private int state;
        private int value;

        public C0182b(int i7, byte[] bArr) {
            ((a) this).f1325a = bArr;
            this.f45772c = (i7 & 8) == 0 ? f45770a : f45771b;
            this.state = 0;
            this.value = 0;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
        public boolean a(byte[] bArr, int i7, int i8, boolean z6) {
            int i9 = this.state;
            if (i9 == 6) {
                return false;
            }
            int i10 = i8 + i7;
            int i11 = this.value;
            byte[] bArr2 = ((a) this).f1325a;
            int[] iArr = this.f45772c;
            int i12 = 0;
            int i13 = i11;
            int i14 = i9;
            int i15 = i7;
            while (i15 < i10) {
                if (i14 == 0) {
                    while (true) {
                        int i16 = i15 + 4;
                        if (i16 > i10 || (i13 = (iArr[bArr[i15] & 255] << 18) | (iArr[bArr[i15 + 1] & 255] << 12) | (iArr[bArr[i15 + 2] & 255] << 6) | iArr[bArr[i15 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i12 + 2] = (byte) i13;
                        bArr2[i12 + 1] = (byte) (i13 >> 8);
                        bArr2[i12] = (byte) (i13 >> 16);
                        i12 += 3;
                        i15 = i16;
                    }
                    if (i15 >= i10) {
                        break;
                    }
                }
                int i17 = i15 + 1;
                int i18 = iArr[bArr[i15] & 255];
                if (i14 != 0) {
                    if (i14 != 1) {
                        if (i14 != 2) {
                            if (i14 != 3) {
                                if (i14 != 4) {
                                    if (i14 == 5 && i18 != -1) {
                                        this.state = 6;
                                        return false;
                                    }
                                } else if (i18 == -2) {
                                    i14++;
                                } else if (i18 != -1) {
                                    this.state = 6;
                                    return false;
                                }
                            } else if (i18 >= 0) {
                                int i19 = i18 | (i13 << 6);
                                bArr2[i12 + 2] = (byte) i19;
                                bArr2[i12 + 1] = (byte) (i19 >> 8);
                                bArr2[i12] = (byte) (i19 >> 16);
                                i12 += 3;
                                i13 = i19;
                                i14 = 0;
                            } else if (i18 == -2) {
                                bArr2[i12 + 1] = (byte) (i13 >> 2);
                                bArr2[i12] = (byte) (i13 >> 10);
                                i12 += 2;
                                i14 = 5;
                            } else if (i18 != -1) {
                                this.state = 6;
                                return false;
                            }
                        } else if (i18 >= 0) {
                            i18 |= i13 << 6;
                            i14++;
                            i13 = i18;
                        } else if (i18 == -2) {
                            bArr2[i12] = (byte) (i13 >> 4);
                            i12++;
                            i14 = 4;
                        } else if (i18 != -1) {
                            this.state = 6;
                            return false;
                        }
                    } else if (i18 >= 0) {
                        i18 |= i13 << 6;
                        i14++;
                        i13 = i18;
                    } else if (i18 != -1) {
                        this.state = 6;
                        return false;
                    }
                } else if (i18 >= 0) {
                    i14++;
                    i13 = i18;
                } else if (i18 != -1) {
                    this.state = 6;
                    return false;
                }
                i15 = i17;
            }
            if (!z6) {
                this.state = i14;
                this.value = i13;
                ((a) this).f45769a = i12;
                return true;
            }
            if (i14 == 1) {
                this.state = 6;
                return false;
            }
            if (i14 == 2) {
                bArr2[i12] = (byte) (i13 >> 4);
                i12++;
            } else if (i14 == 3) {
                int i20 = i12 + 1;
                bArr2[i12] = (byte) (i13 >> 10);
                i12 += 2;
                bArr2[i20] = (byte) (i13 >> 2);
            } else if (i14 == 4) {
                this.state = 6;
                return false;
            }
            this.state = i14;
            ((a) this).f45769a = i12;
            return true;
        }
    }

    static class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ boolean f45773a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final byte[] f45774b = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, PacketCommand.COMMAND_EC_BTP_NOTIFY_AP_INFO, PacketCommand.COMMAND_EC_BTP_NOTIFY_CAR_NET_INFO, 84, 85, 86, 87, 88, 89, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final byte[] f45775c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, PacketCommand.COMMAND_EC_BTP_NOTIFY_AP_INFO, PacketCommand.COMMAND_EC_BTP_NOTIFY_CAR_NET_INFO, 84, 85, 86, 87, 88, 89, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        int f1326b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public final boolean f1327b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        public final boolean f1328c;
        private int count;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f45776d;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private final byte[] f1329d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f45777e;

        public c(int i7, byte[] bArr) {
            ((a) this).f1325a = bArr;
            this.f1327b = (i7 & 1) == 0;
            boolean z6 = (i7 & 2) == 0;
            this.f1328c = z6;
            this.f45776d = (i7 & 4) != 0;
            this.f45777e = (i7 & 8) == 0 ? f45774b : f45775c;
            this.f1329d = new byte[2];
            this.f1326b = 0;
            this.count = z6 ? 19 : -1;
        }

        /* JADX WARN: Code duplicated, block: B:101:0x00d4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:12:0x0050  */
        /* JADX WARN: Code duplicated, block: B:27:0x0094  */
        /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:32:0x00dd A[EDGE_INSN: B:32:0x00dd->B:22:0x008a BREAK  A[LOOP:0: B:25:0x0090->B:33:0x00e3]] */
        /* JADX WARN: Code duplicated, block: B:33:0x00e3 A[LOOP:0: B:25:0x0090->B:33:0x00e3, LOOP_END] */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public boolean a(byte[] r19, int r20, int r21, boolean r22) {
            /*
                Method dump skipped, instruction units count: 515
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.a.a.b.c.a(byte[], int, int, boolean):boolean");
        }
    }

    private b() {
    }

    public static byte[] decode(String str, int i7) {
        return decode(str.getBytes(), i7);
    }

    public static byte[] encode(byte[] bArr, int i7) {
        return encode(bArr, 0, bArr.length, i7);
    }

    public static String encodeToString(byte[] bArr, int i7) {
        try {
            return new String(encode(bArr, i7), C.ASCII_NAME);
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }

    public static byte[] decode(byte[] bArr, int i7) {
        return decode(bArr, 0, bArr.length, i7);
    }

    @SuppressLint({"Assert"})
    public static byte[] encode(byte[] bArr, int i7, int i8, int i9) {
        c cVar = new c(i9, null);
        int i10 = (i8 / 3) * 4;
        if (!cVar.f1327b) {
            int i11 = i8 % 3;
            if (i11 == 1) {
                i10 += 2;
            } else if (i11 == 2) {
                i10 += 3;
            }
        } else if (i8 % 3 > 0) {
            i10 += 4;
        }
        if (cVar.f1328c && i8 > 0) {
            i10 += (((i8 - 1) / 57) + 1) * (cVar.f45776d ? 2 : 1);
        }
        ((a) cVar).f1325a = new byte[i10];
        cVar.a(bArr, i7, i8, true);
        if (f45768a || ((a) cVar).f45769a == i10) {
            return ((a) cVar).f1325a;
        }
        throw new AssertionError();
    }

    public static byte[] decode(byte[] bArr, int i7, int i8, int i9) {
        C0182b c0182b = new C0182b(i9, new byte[(i8 * 3) / 4]);
        if (c0182b.a(bArr, i7, i8, true)) {
            int i10 = ((a) c0182b).f45769a;
            byte[] bArr2 = ((a) c0182b).f1325a;
            if (i10 == bArr2.length) {
                return bArr2;
            }
            byte[] bArr3 = new byte[i10];
            System.arraycopy(bArr2, 0, bArr3, 0, i10);
            return bArr3;
        }
        throw new IllegalArgumentException("bad base-64");
    }
}
