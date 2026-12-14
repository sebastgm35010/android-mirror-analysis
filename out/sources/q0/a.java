package q0;

import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import net.easyconn.carman.ble.model.PacketCommand;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: q0.a$a, reason: collision with other inner class name */
    static abstract class AbstractC0334a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f59845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f59846b;

        AbstractC0334a() {
        }
    }

    static class b extends AbstractC0334a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int[] f59847f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int[] f59848g = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f59849c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f59850d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f59851e;

        public b(int i7, byte[] bArr) {
            this.f59845a = bArr;
            this.f59851e = (i7 & 8) == 0 ? f59847f : f59848g;
            this.f59849c = 0;
            this.f59850d = 0;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
        public boolean a(byte[] bArr, int i7, int i8, boolean z6) {
            int i9 = this.f59849c;
            if (i9 == 6) {
                return false;
            }
            int i10 = i8 + i7;
            int i11 = this.f59850d;
            byte[] bArr2 = this.f59845a;
            int[] iArr = this.f59851e;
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
                                        this.f59849c = 6;
                                        return false;
                                    }
                                } else if (i18 == -2) {
                                    i14++;
                                } else if (i18 != -1) {
                                    this.f59849c = 6;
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
                                this.f59849c = 6;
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
                            this.f59849c = 6;
                            return false;
                        }
                    } else if (i18 >= 0) {
                        i18 |= i13 << 6;
                        i14++;
                        i13 = i18;
                    } else if (i18 != -1) {
                        this.f59849c = 6;
                        return false;
                    }
                } else if (i18 >= 0) {
                    i14++;
                    i13 = i18;
                } else if (i18 != -1) {
                    this.f59849c = 6;
                    return false;
                }
                i15 = i17;
            }
            if (!z6) {
                this.f59849c = i14;
                this.f59850d = i13;
                this.f59846b = i12;
                return true;
            }
            if (i14 == 1) {
                this.f59849c = 6;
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
                this.f59849c = 6;
                return false;
            }
            this.f59849c = i14;
            this.f59846b = i12;
            return true;
        }
    }

    static class c extends AbstractC0334a {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final byte[] f59852j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, PacketCommand.COMMAND_EC_BTP_NOTIFY_AP_INFO, PacketCommand.COMMAND_EC_BTP_NOTIFY_CAR_NET_INFO, 84, 85, 86, 87, 88, 89, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final byte[] f59853k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, PacketCommand.COMMAND_EC_BTP_NOTIFY_AP_INFO, PacketCommand.COMMAND_EC_BTP_NOTIFY_CAR_NET_INFO, 84, 85, 86, 87, 88, 89, SocksProxyConstants.V4_REPLY_REQUEST_GRANTED, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f59854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59855d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f59856e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f59857f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f59858g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f59859h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final byte[] f59860i;

        public c(int i7, byte[] bArr) {
            this.f59845a = bArr;
            this.f59857f = (i7 & 1) == 0;
            boolean z6 = (i7 & 2) == 0;
            this.f59858g = z6;
            this.f59859h = (i7 & 4) != 0;
            this.f59860i = (i7 & 8) == 0 ? f59852j : f59853k;
            this.f59854c = new byte[2];
            this.f59855d = 0;
            this.f59856e = z6 ? 19 : -1;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0050  */
        /* JADX WARN: Code duplicated, block: B:27:0x0094  */
        /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:32:0x00dd A[EDGE_INSN: B:32:0x00dd->B:22:0x008a BREAK  A[LOOP:0: B:25:0x0090->B:33:0x00e3]] */
        /* JADX WARN: Code duplicated, block: B:33:0x00e3 A[LOOP:0: B:25:0x0090->B:33:0x00e3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:89:0x00d4 A[SYNTHETIC] */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public boolean a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instruction units count: 479
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: q0.a.c.a(byte[], int, int, boolean):boolean");
        }
    }

    public static byte[] a(String str, int i7) {
        return b(str.getBytes(), i7);
    }

    public static byte[] b(byte[] bArr, int i7) {
        return c(bArr, 0, bArr.length, i7);
    }

    public static byte[] c(byte[] bArr, int i7, int i8, int i9) {
        b bVar = new b(i9, new byte[(i8 * 3) / 4]);
        if (!bVar.a(bArr, i7, i8, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i10 = bVar.f59846b;
        byte[] bArr2 = bVar.f59845a;
        if (i10 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArr2, 0, bArr3, 0, i10);
        return bArr3;
    }

    public static byte[] d(byte[] bArr, int i7) {
        return e(bArr, 0, bArr.length, i7);
    }

    public static byte[] e(byte[] bArr, int i7, int i8, int i9) {
        c cVar = new c(i9, null);
        int i10 = (i8 / 3) * 4;
        if (!cVar.f59857f) {
            int i11 = i8 % 3;
            if (i11 == 1) {
                i10 += 2;
            } else if (i11 == 2) {
                i10 += 3;
            }
        } else if (i8 % 3 > 0) {
            i10 += 4;
        }
        if (cVar.f59858g && i8 > 0) {
            i10 += (((i8 - 1) / 57) + 1) * (cVar.f59859h ? 2 : 1);
        }
        cVar.f59845a = new byte[i10];
        cVar.a(bArr, i7, i8, true);
        return cVar.f59845a;
    }

    public static String f(byte[] bArr, int i7) {
        try {
            return new String(d(bArr, i7), C.ASCII_NAME);
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }
}
