package com.huawei.hianalytics.mn.no.mn;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public final class no {
    public static final Charset mn = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private static no f42970no;
    private rs op;

    /* JADX INFO: renamed from: com.huawei.hianalytics.mn.no.mn.no$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] mn;

        static {
            int[] iArr = new int[mn.values().length];
            mn = iArr;
            try {
                iArr[mn.AES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                mn[mn.HMCSHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                mn[mn.RSA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                mn[mn.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum mn {
        AES(16),
        RSA(128),
        HMCSHA256(16),
        OTHER(0);

        private int qr;

        mn(int i7) {
            this.qr = i7;
        }

        public final int mn() {
            return this.qr;
        }
    }

    private no() {
    }

    public static no mn() {
        if (f42970no == null) {
            no();
        }
        return f42970no;
    }

    public final String no(mn mnVar) {
        return pq.mn(mnVar.mn());
    }

    private static synchronized void no() {
        if (f42970no == null) {
            f42970no = new no();
        }
    }

    public final rs mn(mn mnVar) {
        rs mnVar2;
        int i7 = AnonymousClass1.mn[mnVar.ordinal()];
        if (i7 == 1) {
            mnVar2 = new com.huawei.hianalytics.mn.no.mn.mn();
        } else {
            if (i7 != 2) {
                if (i7 != 3) {
                    com.huawei.hianalytics.mn.no.qr.mn.no("CryptFactory", "crypt type is other");
                } else {
                    mnVar2 = new st();
                }
                return this.op;
            }
            mnVar2 = new qr();
        }
        this.op = mnVar2;
        return this.op;
    }

    public final String mn(String str) {
        return op.mn(str);
    }

    public final byte[] no(String str) {
        return pq.mn(str);
    }

    public final String mn(char[] cArr, byte[] bArr) {
        return op.mn(cArr, bArr);
    }
}
