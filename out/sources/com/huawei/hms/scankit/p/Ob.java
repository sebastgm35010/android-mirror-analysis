package com.huawei.hms.scankit.p;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.ml.scan.HmsBuildBitmapOption;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Hashtable;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class Ob implements Pb {
    @Override // com.huawei.hms.scankit.p.Pb
    public C0654y a(String str, BarcodeFormat barcodeFormat, int i7, int i8, Map<Jc, ?> map) throws WriterException {
        Pb c0629rc;
        switch (Nb.f44114a[barcodeFormat.ordinal()]) {
            case 1:
                c0629rc = new C0629rc();
                break;
            case 2:
                c0629rc = new C0649wc();
                break;
            case 3:
                c0629rc = new C0626qc();
                break;
            case 4:
                c0629rc = new C0641uc();
                break;
            case 5:
                c0629rc = new Gc();
                break;
            case 6:
                c0629rc = new C0618oc();
                break;
            case 7:
                c0629rc = new C0622pc();
                break;
            case 8:
                c0629rc = new C0614nc();
                break;
            case 9:
                c0629rc = new C0633sc();
                break;
            case 10:
                c0629rc = new C0653xc();
                break;
            case 11:
                c0629rc = new C0610mc();
                break;
            case 12:
                c0629rc = new Yb();
                break;
            case 13:
                c0629rc = new Qb();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format " + barcodeFormat);
        }
        return c0629rc.a(str, barcodeFormat, i7, i8, map);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    /* JADX WARN: Code duplicated, block: B:154:0x0216  */
    /* JADX WARN: Code duplicated, block: B:157:0x0229 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:158:0x022a A[Catch: Exception -> 0x01c9, IllegalArgumentException -> 0x01cc, OutOfMemoryError -> 0x01cf, TryCatch #7 {OutOfMemoryError -> 0x01cf, blocks: (B:105:0x0127, B:108:0x012d, B:110:0x0131, B:112:0x014f, B:115:0x0156, B:119:0x01a9, B:121:0x01ad, B:123:0x01b1, B:125:0x01b5, B:127:0x01b9, B:138:0x01e3, B:134:0x01d2, B:136:0x01d8, B:137:0x01de, B:139:0x01e6, B:140:0x01e9, B:155:0x0223, B:158:0x022a, B:162:0x023c, B:164:0x0242, B:166:0x024d, B:165:0x0248, B:167:0x0250, B:168:0x0253), top: B:200:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0239  */
    /* JADX WARN: Code duplicated, block: B:162:0x023c A[Catch: Exception -> 0x01c9, IllegalArgumentException -> 0x01cc, OutOfMemoryError -> 0x01cf, TryCatch #7 {OutOfMemoryError -> 0x01cf, blocks: (B:105:0x0127, B:108:0x012d, B:110:0x0131, B:112:0x014f, B:115:0x0156, B:119:0x01a9, B:121:0x01ad, B:123:0x01b1, B:125:0x01b5, B:127:0x01b9, B:138:0x01e3, B:134:0x01d2, B:136:0x01d8, B:137:0x01de, B:139:0x01e6, B:140:0x01e9, B:155:0x0223, B:158:0x022a, B:162:0x023c, B:164:0x0242, B:166:0x024d, B:165:0x0248, B:167:0x0250, B:168:0x0253), top: B:200:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0242 A[Catch: Exception -> 0x01c9, IllegalArgumentException -> 0x01cc, OutOfMemoryError -> 0x01cf, TryCatch #7 {OutOfMemoryError -> 0x01cf, blocks: (B:105:0x0127, B:108:0x012d, B:110:0x0131, B:112:0x014f, B:115:0x0156, B:119:0x01a9, B:121:0x01ad, B:123:0x01b1, B:125:0x01b5, B:127:0x01b9, B:138:0x01e3, B:134:0x01d2, B:136:0x01d8, B:137:0x01de, B:139:0x01e6, B:140:0x01e9, B:155:0x0223, B:158:0x022a, B:162:0x023c, B:164:0x0242, B:166:0x024d, B:165:0x0248, B:167:0x0250, B:168:0x0253), top: B:200:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0248 A[Catch: Exception -> 0x01c9, IllegalArgumentException -> 0x01cc, OutOfMemoryError -> 0x01cf, TryCatch #7 {OutOfMemoryError -> 0x01cf, blocks: (B:105:0x0127, B:108:0x012d, B:110:0x0131, B:112:0x014f, B:115:0x0156, B:119:0x01a9, B:121:0x01ad, B:123:0x01b1, B:125:0x01b5, B:127:0x01b9, B:138:0x01e3, B:134:0x01d2, B:136:0x01d8, B:137:0x01de, B:139:0x01e6, B:140:0x01e9, B:155:0x0223, B:158:0x022a, B:162:0x023c, B:164:0x0242, B:166:0x024d, B:165:0x0248, B:167:0x0250, B:168:0x0253), top: B:200:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x027a  */
    /* JADX WARN: Code duplicated, block: B:185:0x029d  */
    /* JADX WARN: Code duplicated, block: B:186:0x02a2  */
    /* JADX WARN: Multi-variable type inference failed */
    public Bitmap a(String str, int i7, int i8, int i9, HmsBuildBitmapOption hmsBuildBitmapOption) throws WriterException {
        int i10;
        BarcodeFormat barcodeFormat;
        BarcodeFormat barcodeFormat2;
        BarcodeFormat barcodeFormat3;
        Object[] objArr;
        BarcodeFormat barcodeFormat4;
        BarcodeFormat barcodeFormat5;
        C0654y c0654yA;
        int iD;
        int iB;
        int[] iArr;
        int i11;
        Bitmap bitmapCreateBitmap;
        float f7;
        Bitmap bitmapA;
        int i12;
        Bundle bundleA = com.huawei.hms.hmsscankit.g.a(str, i7, i8, i9, hmsBuildBitmapOption);
        Bitmap bitmap = 0;
        bitmap = 0;
        bitmap = 0;
        Bitmap bitmap2 = 0;
        Bitmap bitmap3 = 0;
        if (i8 > 0 && i9 > 0 && i8 <= 5120 && i9 <= 5120) {
            if (!TextUtils.isEmpty(str)) {
                if (str.length() <= 2953) {
                    int i13 = HmsScanBase.QRCODE_SCAN_TYPE;
                    if (i7 == i13) {
                        i10 = 1;
                    } else if (i7 == HmsScanBase.PDF417_SCAN_TYPE) {
                        i10 = i8 / 30;
                    } else if (i7 == HmsScanBase.EAN13_SCAN_TYPE || i7 == HmsScanBase.EAN8_SCAN_TYPE || i7 == HmsScanBase.CODE39_SCAN_TYPE || i7 == HmsScanBase.CODE93_SCAN_TYPE || i7 == HmsScanBase.CODE128_SCAN_TYPE || i7 == HmsScanBase.CODABAR_SCAN_TYPE || i7 == HmsScanBase.ITF14_SCAN_TYPE || i7 == HmsScanBase.UPCCODE_A_SCAN_TYPE || i7 == HmsScanBase.UPCCODE_E_SCAN_TYPE) {
                        i10 = 6;
                    } else {
                        i10 = 1;
                    }
                    Pa pa = Pa.L;
                    String string = pa.toString();
                    int i14 = ViewCompat.MEASURED_STATE_MASK;
                    int i15 = -197381;
                    if (hmsBuildBitmapOption != null) {
                        int i16 = hmsBuildBitmapOption.margin;
                        if (i16 != 1) {
                            i10 = i16;
                        }
                        int i17 = hmsBuildBitmapOption.bimapColor;
                        if (i17 != -1) {
                            i14 = i17;
                        }
                        int i18 = hmsBuildBitmapOption.bitmapBackgroundColor;
                        i15 = i18 != -1 ? i18 : -197381;
                        HmsBuildBitmapOption.ErrorCorrectionLevel errorCorrectionLevel = hmsBuildBitmapOption.QRErrorCorrection;
                        string = errorCorrectionLevel == null ? pa.toString() : errorCorrectionLevel.value;
                    }
                    int i19 = i15;
                    int i20 = i14;
                    int i21 = i10;
                    Hashtable hashtable = new Hashtable();
                    hashtable.put(Jc.CHARACTER_SET, "utf-8");
                    hashtable.put(Jc.MARGIN, Integer.valueOf(i21));
                    try {
                        try {
                            try {
                                try {
                                    if (i7 == HmsScanBase.AZTEC_SCAN_TYPE) {
                                        barcodeFormat = BarcodeFormat.AZTEC;
                                    } else if (i7 == HmsScanBase.DATAMATRIX_SCAN_TYPE) {
                                        barcodeFormat = BarcodeFormat.DATA_MATRIX;
                                    } else {
                                        if (i7 == HmsScanBase.PDF417_SCAN_TYPE) {
                                            barcodeFormat2 = BarcodeFormat.PDF_417;
                                            hashtable.put(Jc.ERROR_CORRECTION, 2);
                                        } else if (i7 == i13) {
                                            barcodeFormat = BarcodeFormat.QR_CODE;
                                            hashtable.put(Jc.ERROR_CORRECTION, string);
                                        } else if (i7 == HmsScanBase.CODABAR_SCAN_TYPE) {
                                            barcodeFormat2 = BarcodeFormat.CODABAR;
                                        } else if (i7 == HmsScanBase.CODE39_SCAN_TYPE) {
                                            barcodeFormat2 = BarcodeFormat.CODE_39;
                                        } else if (i7 == HmsScanBase.CODE93_SCAN_TYPE) {
                                            barcodeFormat2 = BarcodeFormat.CODE_93;
                                        } else if (i7 == HmsScanBase.CODE128_SCAN_TYPE) {
                                            barcodeFormat2 = BarcodeFormat.CODE_128;
                                        } else if (i7 == HmsScanBase.EAN8_SCAN_TYPE) {
                                            barcodeFormat2 = BarcodeFormat.EAN_8;
                                        } else if (i7 == HmsScanBase.EAN13_SCAN_TYPE) {
                                            barcodeFormat2 = BarcodeFormat.EAN_13;
                                        } else if (i7 == HmsScanBase.ITF14_SCAN_TYPE) {
                                            barcodeFormat2 = BarcodeFormat.ITF;
                                        } else if (i7 == HmsScanBase.UPCCODE_A_SCAN_TYPE) {
                                            barcodeFormat2 = BarcodeFormat.UPC_A;
                                        } else if (i7 == HmsScanBase.UPCCODE_E_SCAN_TYPE) {
                                            barcodeFormat2 = BarcodeFormat.UPC_E;
                                        } else {
                                            barcodeFormat = BarcodeFormat.QR_CODE;
                                            hashtable.put(Jc.ERROR_CORRECTION, string);
                                        }
                                        barcodeFormat3 = barcodeFormat2;
                                        objArr = true;
                                        if (hmsBuildBitmapOption == null && hmsBuildBitmapOption.logoBitmap != null && barcodeFormat3 != BarcodeFormat.QR_CODE) {
                                            throw new WriterException("Non-QR code should not contains logos");
                                        }
                                        if (barcodeFormat3 != BarcodeFormat.QR_CODE && hmsBuildBitmapOption != null && hmsBuildBitmapOption.logoBitmap != null) {
                                            hashtable.put(Jc.ERROR_CORRECTION, Pa.H.toString());
                                            hashtable.put(Jc.LOGO, Boolean.TRUE);
                                            C0654y c0654yA2 = a(str, barcodeFormat3, i8, i9, hashtable);
                                            if (c0654yA2 == null) {
                                                return null;
                                            }
                                            int iD2 = (c0654yA2.d() - (i21 * 2)) / 8;
                                            int iD3 = c0654yA2.d() / 2;
                                            int iB2 = c0654yA2.b() / 2;
                                            Matrix matrix = new Matrix();
                                            float f8 = iD2 * 2.0f;
                                            matrix.setScale(f8 / hmsBuildBitmapOption.logoBitmap.getWidth(), f8 / hmsBuildBitmapOption.logoBitmap.getHeight());
                                            Bitmap bitmap4 = hmsBuildBitmapOption.logoBitmap;
                                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap4, 0, 0, bitmap4.getWidth(), hmsBuildBitmapOption.logoBitmap.getHeight(), matrix, false);
                                            int[] iArr2 = new int[i8 * i8];
                                            for (int i22 = 0; i22 < i8; i22++) {
                                                for (int i23 = 0; i23 < i8; i23++) {
                                                    if (i23 > iD3 - iD2 && i23 < iD3 + iD2 && i22 > iB2 - iD2 && i22 < iB2 + iD2) {
                                                        iArr2[(i22 * i8) + i23] = bitmapCreateBitmap2.getPixel((i23 - iD3) + iD2, (i22 - iB2) + iD2);
                                                    } else if (c0654yA2.b(i23, i22)) {
                                                        iArr2[(i22 * i8) + i23] = i20;
                                                    } else {
                                                        iArr2[(i22 * i8) + i23] = i19;
                                                    }
                                                }
                                            }
                                            bitmapCreateBitmap = Bitmap.createBitmap(i8, i8, Bitmap.Config.ARGB_8888);
                                            bitmapCreateBitmap.setPixels(iArr2, 0, i8, 0, 0, i8, i8);
                                        } else {
                                            c0654yA = a(str, barcodeFormat3, i8, i9, hashtable);
                                            if (c0654yA == null) {
                                                return null;
                                            }
                                            iD = c0654yA.d();
                                            iB = c0654yA.b();
                                            iArr = new int[iD * iB];
                                            for (i11 = 0; i11 < iB; i11++) {
                                                for (i12 = 0; i12 < iD; i12++) {
                                                    if (c0654yA.b(i12, i11)) {
                                                        iArr[(i11 * iD) + i12] = i20;
                                                    } else {
                                                        iArr[(i11 * iD) + i12] = i19;
                                                    }
                                                }
                                            }
                                            bitmapCreateBitmap = Bitmap.createBitmap(iD, iB, Bitmap.Config.ARGB_8888);
                                            bitmapCreateBitmap.setPixels(iArr, 0, iD, 0, 0, iD, iB);
                                            float f9 = iD;
                                            f7 = f9 / i8;
                                            float f10 = iB;
                                            float f11 = f10 / i9;
                                            if (f7 != 1.0f || f11 == 1.0f || objArr != true) {
                                                com.huawei.hms.scankit.util.a.a("MultiFormatWriter", "wMultiple == 1f || hMultiple == 1f || !reFormFlag");
                                            } else if (f7 > f11) {
                                                bitmapA = com.huawei.hms.scankit.util.b.a(bitmapCreateBitmap, i8, (int) (f10 / f7));
                                            } else {
                                                bitmapA = com.huawei.hms.scankit.util.b.a(bitmapCreateBitmap, (int) (f9 / f11), i9);
                                            }
                                            if (bitmapA != null) {
                                                com.huawei.hms.hmsscankit.g.a(0, bitmapA, bundleA);
                                            } else {
                                                com.huawei.hms.hmsscankit.g.a(-1015, bitmapA, bundleA);
                                            }
                                            return bitmapA;
                                        }
                                        bitmapA = bitmapCreateBitmap;
                                        if (bitmapA != null) {
                                            com.huawei.hms.hmsscankit.g.a(0, bitmapA, bundleA);
                                        } else {
                                            com.huawei.hms.hmsscankit.g.a(-1015, bitmapA, bundleA);
                                        }
                                        return bitmapA;
                                    }
                                    if (barcodeFormat3 != BarcodeFormat.QR_CODE) {
                                        c0654yA = a(str, barcodeFormat3, i8, i9, hashtable);
                                        if (c0654yA == null) {
                                            return null;
                                        }
                                        iD = c0654yA.d();
                                        iB = c0654yA.b();
                                        iArr = new int[iD * iB];
                                        while (i11 < iB) {
                                            while (i12 < iD) {
                                                if (c0654yA.b(i12, i11)) {
                                                    iArr[(i11 * iD) + i12] = i20;
                                                } else {
                                                    iArr[(i11 * iD) + i12] = i19;
                                                }
                                            }
                                        }
                                        bitmapCreateBitmap = Bitmap.createBitmap(iD, iB, Bitmap.Config.ARGB_8888);
                                        bitmapCreateBitmap.setPixels(iArr, 0, iD, 0, 0, iD, iB);
                                        float f12 = iD;
                                        f7 = f12 / i8;
                                        float f13 = iB;
                                        float f14 = f13 / i9;
                                        if (f7 != 1.0f) {
                                        }
                                        com.huawei.hms.scankit.util.a.a("MultiFormatWriter", "wMultiple == 1f || hMultiple == 1f || !reFormFlag");
                                        bitmapA = bitmapCreateBitmap;
                                    } else {
                                        c0654yA = a(str, barcodeFormat3, i8, i9, hashtable);
                                        if (c0654yA == null) {
                                            return null;
                                        }
                                        iD = c0654yA.d();
                                        iB = c0654yA.b();
                                        iArr = new int[iD * iB];
                                        while (i11 < iB) {
                                            while (i12 < iD) {
                                                if (c0654yA.b(i12, i11)) {
                                                    iArr[(i11 * iD) + i12] = i20;
                                                } else {
                                                    iArr[(i11 * iD) + i12] = i19;
                                                }
                                            }
                                        }
                                        bitmapCreateBitmap = Bitmap.createBitmap(iD, iB, Bitmap.Config.ARGB_8888);
                                        bitmapCreateBitmap.setPixels(iArr, 0, iD, 0, 0, iD, iB);
                                        float f15 = iD;
                                        f7 = f15 / i8;
                                        float f16 = iB;
                                        float f17 = f16 / i9;
                                        if (f7 != 1.0f) {
                                        }
                                        com.huawei.hms.scankit.util.a.a("MultiFormatWriter", "wMultiple == 1f || hMultiple == 1f || !reFormFlag");
                                        bitmapA = bitmapCreateBitmap;
                                    }
                                    if (bitmapA != null) {
                                        com.huawei.hms.hmsscankit.g.a(0, bitmapA, bundleA);
                                    } else {
                                        com.huawei.hms.hmsscankit.g.a(-1015, bitmapA, bundleA);
                                    }
                                    return bitmapA;
                                } catch (IllegalArgumentException e7) {
                                    e = e7;
                                    bitmap3 = hmsBuildBitmapOption;
                                    com.huawei.hms.hmsscankit.g.a(-1016, bitmap3, bundleA);
                                    throw new WriterException(e.getMessage(), barcodeFormat5.toString());
                                } catch (Exception e8) {
                                    e = e8;
                                    bitmap = hmsBuildBitmapOption;
                                    com.huawei.hms.hmsscankit.g.a(-1013, bitmap, bundleA);
                                    throw new WriterException(e.getMessage(), barcodeFormat4.toString());
                                } catch (OutOfMemoryError e9) {
                                    e = e9;
                                    bitmap2 = hmsBuildBitmapOption;
                                    com.huawei.hms.hmsscankit.g.a(-1014, bitmap2, bundleA);
                                    throw new WriterException(e.getMessage());
                                }
                            } catch (IllegalArgumentException e10) {
                                e = e10;
                                com.huawei.hms.hmsscankit.g.a(-1016, bitmap3, bundleA);
                                throw new WriterException(e.getMessage(), barcodeFormat5.toString());
                            } catch (Exception e11) {
                                e = e11;
                                com.huawei.hms.hmsscankit.g.a(-1013, bitmap, bundleA);
                                throw new WriterException(e.getMessage(), barcodeFormat4.toString());
                            }
                        } catch (OutOfMemoryError e12) {
                            e = e12;
                        }
                    } catch (IllegalArgumentException e13) {
                        e = e13;
                        barcodeFormat5 = barcodeFormat3;
                    } catch (Exception e14) {
                        e = e14;
                        barcodeFormat4 = barcodeFormat3;
                    }
                    barcodeFormat3 = barcodeFormat;
                    objArr = false;
                    if (hmsBuildBitmapOption == null) {
                    }
                } else {
                    com.huawei.hms.hmsscankit.g.a(-1012, (Bitmap) null, bundleA);
                    throw new WriterException("IllegalArgumentException:contents.length > 2953");
                }
            } else {
                com.huawei.hms.hmsscankit.g.a(-1011, (Bitmap) null, bundleA);
                throw new WriterException("Content is empty");
            }
        } else {
            com.huawei.hms.hmsscankit.g.a(-1010, (Bitmap) null, bundleA);
            throw new WriterException("IllegalArgumentException:width & height should >0 & <5120");
        }
    }
}
