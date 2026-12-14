package com.huawei.hms.scankit.p;

import android.graphics.Point;
import android.util.SparseArray;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanBase;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Fb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Fb[] f44002a = {new C0656yb(), new Cb(), new Hb(), new Gb(), new Lb(), new C0644vb(), new Jb(), new Kb(), new Ab(), new Ib(), new Db(), new C0640ub(), new C0636tb(), new Bb(), new Eb(), new C0652xb()};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SparseArray<Integer> f44003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f44004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f44005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f44006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String[] f44007f;

    static {
        SparseArray<Integer> sparseArray = new SparseArray<>();
        f44003b = sparseArray;
        sparseArray.put(BarcodeFormat.AZTEC.ordinal(), Integer.valueOf(HmsScanBase.AZTEC_SCAN_TYPE));
        sparseArray.put(BarcodeFormat.CODABAR.ordinal(), Integer.valueOf(HmsScanBase.CODABAR_SCAN_TYPE));
        sparseArray.put(BarcodeFormat.CODE_39.ordinal(), Integer.valueOf(HmsScanBase.CODE39_SCAN_TYPE));
        sparseArray.put(BarcodeFormat.CODE_93.ordinal(), Integer.valueOf(HmsScanBase.CODE93_SCAN_TYPE));
        sparseArray.put(BarcodeFormat.CODE_128.ordinal(), Integer.valueOf(HmsScanBase.CODE128_SCAN_TYPE));
        sparseArray.put(BarcodeFormat.DATA_MATRIX.ordinal(), Integer.valueOf(HmsScanBase.DATAMATRIX_SCAN_TYPE));
        sparseArray.put(BarcodeFormat.EAN_8.ordinal(), Integer.valueOf(HmsScanBase.EAN8_SCAN_TYPE));
        sparseArray.put(BarcodeFormat.EAN_13.ordinal(), Integer.valueOf(HmsScanBase.EAN13_SCAN_TYPE));
        sparseArray.put(BarcodeFormat.ITF.ordinal(), Integer.valueOf(HmsScanBase.ITF14_SCAN_TYPE));
        sparseArray.put(BarcodeFormat.PDF_417.ordinal(), Integer.valueOf(HmsScanBase.PDF417_SCAN_TYPE));
        sparseArray.put(BarcodeFormat.QR_CODE.ordinal(), Integer.valueOf(HmsScanBase.QRCODE_SCAN_TYPE));
        sparseArray.put(BarcodeFormat.UPC_A.ordinal(), Integer.valueOf(HmsScanBase.UPCCODE_A_SCAN_TYPE));
        sparseArray.put(BarcodeFormat.UPC_E.ordinal(), Integer.valueOf(HmsScanBase.UPCCODE_E_SCAN_TYPE));
        f44004c = Pattern.compile("\\d+");
        f44005d = Pattern.compile(ContainerUtils.FIELD_DELIMITER);
        f44006e = Pattern.compile(ContainerUtils.KEY_VALUE_DELIMITER);
        f44007f = new String[0];
    }

    protected static int a(char c7) {
        if (c7 >= '0' && c7 <= '9') {
            return c7 - '0';
        }
        if (c7 >= 'a' && c7 <= 'f') {
            return c7 - 'W';
        }
        if (c7 < 'A' || c7 > 'F') {
            return -1;
        }
        return c7 - '7';
    }

    protected static String b(String str) {
        int iIndexOf = str.indexOf(92);
        if (iIndexOf < 0) {
            return str;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length - 1);
        sb.append(str.toCharArray(), 0, iIndexOf);
        boolean z6 = false;
        while (iIndexOf < length) {
            char cCharAt = str.charAt(iIndexOf);
            if (z6 || cCharAt != '\\') {
                sb.append(cCharAt);
                z6 = false;
            } else {
                z6 = true;
            }
            iIndexOf++;
        }
        return sb.toString();
    }

    public static HmsScan c(com.huawei.hms.scankit.aiscan.common.x xVar) {
        if (xVar == null) {
            return null;
        }
        for (Fb fb : f44002a) {
            HmsScan hmsScanB = fb.b(xVar);
            if (hmsScanB != null) {
                return hmsScanB;
            }
        }
        return new HmsScan(xVar.i(), a(xVar.b()), xVar.i(), HmsScan.PURE_TEXT_FORM, xVar.g(), a(xVar.h()), null, null).setZoomValue(xVar.j());
    }

    public abstract HmsScan b(com.huawei.hms.scankit.aiscan.common.x xVar);

    protected static int a(BarcodeFormat barcodeFormat) {
        if (barcodeFormat == null) {
            return HmsScanBase.FORMAT_UNKNOWN;
        }
        Integer num = f44003b.get(barcodeFormat.ordinal());
        return num == null ? HmsScanBase.FORMAT_UNKNOWN : num.intValue();
    }

    protected static Point[] a(com.huawei.hms.scankit.aiscan.common.z[] zVarArr) {
        if (zVarArr != null && zVarArr.length > 0) {
            Point[] pointArr = new Point[zVarArr.length];
            for (int i7 = 0; i7 < zVarArr.length; i7++) {
                if (zVarArr[i7] != null) {
                    pointArr[i7] = new Point((int) zVarArr[i7].b(), (int) zVarArr[i7].c());
                }
            }
            return pointArr;
        }
        return new Point[0];
    }

    private static int b(CharSequence charSequence, int i7) {
        int i8 = 0;
        for (int i9 = i7 - 1; i9 >= 0 && charSequence.charAt(i9) == '\\'; i9--) {
            i8++;
        }
        return i8;
    }

    static String b(String str, String str2, char c7, boolean z6) {
        String str3;
        String[] strArrA = a(str, str2, c7, z6);
        return (strArrA == null || strArrA.length == 0 || (str3 = strArrA[0]) == null) ? "" : str3;
    }

    protected static String a(com.huawei.hms.scankit.aiscan.common.x xVar) {
        String strI = xVar.i();
        if (strI == null) {
            return "";
        }
        return strI.startsWith("\ufeff") ? strI.substring(1) : strI;
    }

    public static HmsScan[] a(com.huawei.hms.scankit.aiscan.common.x[] xVarArr) {
        if (xVarArr != null && xVarArr.length > 0) {
            HmsScan[] hmsScanArr = new HmsScan[xVarArr.length];
            for (int i7 = 0; i7 < xVarArr.length; i7++) {
                com.huawei.hms.scankit.aiscan.common.x xVar = xVarArr[i7];
                if (xVar == null) {
                    hmsScanArr[i7] = null;
                } else {
                    hmsScanArr[i7] = c(xVar);
                }
            }
            return hmsScanArr;
        }
        return new HmsScan[0];
    }

    protected static boolean a(CharSequence charSequence, int i7) {
        return charSequence != null && i7 > 0 && i7 == charSequence.length() && f44004c.matcher(charSequence).matches();
    }

    static String[] a(String str, String str2, char c7, boolean z6) {
        int length = str2.length();
        ArrayList arrayList = null;
        int i7 = 0;
        while (i7 < length) {
            int iIndexOf = str2.indexOf(str, i7);
            if (iIndexOf < 0) {
                break;
            }
            int length2 = iIndexOf + str.length();
            boolean z7 = true;
            ArrayList arrayList2 = arrayList;
            int length3 = length2;
            while (z7) {
                int iIndexOf2 = str2.indexOf(c7, length3);
                if (iIndexOf2 < 0) {
                    length3 = str2.length();
                } else if (b(str2, iIndexOf2) % 2 != 0) {
                    length3 = iIndexOf2 + 1;
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(3);
                    }
                    String strB = b(str2.substring(length2, iIndexOf2));
                    if (z6) {
                        strB = strB.trim();
                    }
                    arrayList2.add(strB);
                    length3 = iIndexOf2 + 1;
                }
                z7 = false;
            }
            i7 = length3;
            arrayList = arrayList2;
        }
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(f44007f);
    }

    protected static String a(String str) {
        if (str == null) {
            return str;
        }
        int length = str.length();
        while (length > 0 && str.charAt(length - 1) <= ' ') {
            length--;
        }
        return length < str.length() ? str.substring(0, length) : str;
    }
}
