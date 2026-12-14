package com.google.android.libraries.navigation.internal.aeh;

import android.graphics.Matrix;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import org.xml.sax.Attributes;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final float f18174a = 72.0f;

    /* JADX WARN: Code duplicated, block: B:51:0x01df  */
    /* JADX WARN: Code duplicated, block: B:55:0x01f4 A[ADDED_TO_REGION, EDGE_INSN: B:55:0x01f4->B:54:0x01f4 BREAK  A[LOOP:0: B:3:0x000f->B:53:0x01e6], REMOVE, SYNTHETIC] */
    public static Matrix a(String str) {
        float fFloatValue;
        float fFloatValue2;
        int iIndexOf;
        int i7;
        int i8 = 6;
        int i9 = 7;
        Matrix matrix = new Matrix();
        String strReplaceFirst = str;
        while (true) {
            if (!strReplaceFirst.startsWith("matrix(")) {
                if (!strReplaceFirst.startsWith("translate(")) {
                    if (!strReplaceFirst.startsWith("scale(")) {
                        if (!strReplaceFirst.startsWith("skewX(")) {
                            if (!strReplaceFirst.startsWith("skewY(")) {
                                i8 = 6;
                                if (strReplaceFirst.startsWith("rotate(")) {
                                    i9 = 7;
                                    j jVarB = b(strReplaceFirst.substring(7));
                                    if (jVarB.f18137a.size() > 0) {
                                        float fFloatValue3 = ((Float) jVarB.f18137a.get(0)).floatValue();
                                        if (jVarB.f18137a.size() > 2) {
                                            fFloatValue2 = ((Float) jVarB.f18137a.get(1)).floatValue();
                                            fFloatValue = ((Float) jVarB.f18137a.get(2)).floatValue();
                                        } else {
                                            fFloatValue = 0.0f;
                                            fFloatValue2 = 0.0f;
                                        }
                                        matrix.preTranslate(fFloatValue2, fFloatValue);
                                        matrix.preRotate(fFloatValue3);
                                        matrix.preTranslate(-fFloatValue2, -fFloatValue);
                                    }
                                }
                                iIndexOf = strReplaceFirst.indexOf(")");
                                if (iIndexOf <= 0) {
                                    break;
                                }
                                break;
                                break;
                            }
                            i8 = 6;
                            j jVarB2 = b(strReplaceFirst.substring(6));
                            if (jVarB2.f18137a.size() > 0) {
                                matrix.preSkew(0.0f, (float) Math.tan(((Float) jVarB2.f18137a.get(0)).floatValue()));
                            }
                        } else {
                            j jVarB3 = b(strReplaceFirst.substring(6));
                            if (jVarB3.f18137a.size() > 0) {
                                matrix.preSkew((float) Math.tan(((Float) jVarB3.f18137a.get(0)).floatValue()), 0.0f);
                                i8 = 6;
                            }
                        }
                        i9 = 7;
                        iIndexOf = strReplaceFirst.indexOf(")");
                        if (iIndexOf <= 0) {
                            break;
                            break;
                        }
                        break;
                        break;
                    }
                    j jVarB4 = b(strReplaceFirst.substring(6));
                    if (jVarB4.f18137a.size() > 0) {
                        float fFloatValue4 = ((Float) jVarB4.f18137a.get(0)).floatValue();
                        matrix.preScale(fFloatValue4, jVarB4.f18137a.size() > 1 ? ((Float) jVarB4.f18137a.get(1)).floatValue() : fFloatValue4);
                    }
                } else {
                    j jVarB5 = b(strReplaceFirst.substring(10));
                    if (jVarB5.f18137a.size() > 0) {
                        matrix.preTranslate(((Float) jVarB5.f18137a.get(0)).floatValue(), jVarB5.f18137a.size() > 1 ? ((Float) jVarB5.f18137a.get(1)).floatValue() : 0.0f);
                    }
                }
            } else {
                j jVarB6 = b(strReplaceFirst.substring(i9));
                if (jVarB6.f18137a.size() == i8) {
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{((Float) jVarB6.f18137a.get(0)).floatValue(), ((Float) jVarB6.f18137a.get(2)).floatValue(), ((Float) jVarB6.f18137a.get(4)).floatValue(), ((Float) jVarB6.f18137a.get(1)).floatValue(), ((Float) jVarB6.f18137a.get(3)).floatValue(), ((Float) jVarB6.f18137a.get(5)).floatValue(), 0.0f, 0.0f, 1.0f});
                    matrix.preConcat(matrix2);
                }
                iIndexOf = strReplaceFirst.indexOf(")");
                if (iIndexOf <= 0 || strReplaceFirst.length() <= (i7 = iIndexOf + 1)) {
                    break;
                }
                strReplaceFirst = strReplaceFirst.substring(i7).replaceFirst("[\\s,]*", "");
            }
            i8 = 6;
            i9 = 7;
            iIndexOf = strReplaceFirst.indexOf(")");
            if (iIndexOf <= 0) {
                break;
                break;
            }
            break;
            break;
        }
        return matrix;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:5:0x0012 A[PHI: r5
  0x0012: PHI (r5v10 int) = (r5v1 int), (r5v1 int), (r5v2 int) binds: [B:4:0x0010, B:7:0x0018, B:24:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    public static j b(String str) {
        int length = str.length();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        boolean z6 = false;
        for (int i8 = 1; i8 < length; i8++) {
            if (!z6) {
                char cCharAt = str.charAt(i8);
                switch (cCharAt) {
                    case '\t':
                    case '\n':
                    case ' ':
                    case ',':
                    case '-':
                        int i9 = i8 + 1;
                        String strSubstring = str.substring(i7, i8);
                        if (strSubstring.trim().length() > 0) {
                            arrayList.add(Float.valueOf(Float.parseFloat(strSubstring)));
                            boolean z7 = cCharAt != '-';
                            i7 = cCharAt == '-' ? i8 : i9;
                            z6 = z7;
                        } else {
                            i7++;
                            z6 = false;
                        }
                        break;
                    case ')':
                    case 'A':
                    case 'C':
                    case 'H':
                    case 'L':
                    case 'M':
                    case 'Q':
                    case 'S':
                    case 'T':
                    case 'V':
                    case 'Z':
                    case 'a':
                    case 'c':
                    case 'h':
                    case 'l':
                    case 'm':
                    case 'q':
                    case 's':
                    case 't':
                    case 'v':
                    case 'z':
                        String strSubstring2 = str.substring(i7, i8);
                        if (strSubstring2.trim().length() > 0) {
                            arrayList.add(Float.valueOf(Float.parseFloat(strSubstring2)));
                        }
                        break;
                    default:
                        z6 = false;
                        break;
                }
                return new j(arrayList);
            }
            z6 = false;
        }
        String strSubstring3 = str.substring(i7);
        if (strSubstring3.length() > 0) {
            try {
                arrayList.add(Float.valueOf(Float.parseFloat(strSubstring3)));
            } catch (NumberFormatException unused) {
            }
        }
        return new j(arrayList);
    }

    public static String c(String str) {
        return str.replaceAll("\"", "&quot;").replaceAll("'", "&apos").replaceAll("<", "&lt;").replaceAll(">", "&gt;").replaceAll(ContainerUtils.FIELD_DELIMITER, "&amp;");
    }

    public static String d(String str, Attributes attributes) {
        int length = attributes.getLength();
        for (int i7 = 0; i7 < length; i7++) {
            if (attributes.getLocalName(i7).equals(str)) {
                return attributes.getValue(i7);
            }
        }
        return null;
    }
}
