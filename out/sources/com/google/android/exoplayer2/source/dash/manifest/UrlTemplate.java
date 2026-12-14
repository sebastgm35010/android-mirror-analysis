package com.google.android.exoplayer2.source.dash.manifest;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class UrlTemplate {
    private static final String BANDWIDTH = "Bandwidth";
    private static final int BANDWIDTH_ID = 3;
    private static final String DEFAULT_FORMAT_TAG = "%01d";
    private static final String ESCAPED_DOLLAR = "$$";
    private static final String NUMBER = "Number";
    private static final int NUMBER_ID = 2;
    private static final String REPRESENTATION = "RepresentationID";
    private static final int REPRESENTATION_ID = 1;
    private static final String TIME = "Time";
    private static final int TIME_ID = 4;
    private final int identifierCount;
    private final String[] identifierFormatTags;
    private final int[] identifiers;
    private final String[] urlPieces;

    private UrlTemplate(String[] strArr, int[] iArr, String[] strArr2, int i7) {
        this.urlPieces = strArr;
        this.identifiers = iArr;
        this.identifierFormatTags = strArr2;
        this.identifierCount = i7;
    }

    public static UrlTemplate compile(String str) {
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        return new UrlTemplate(strArr, iArr, strArr2, parseTemplate(str, strArr, iArr, strArr2));
    }

    private static int parseTemplate(String str, String[] strArr, int[] iArr, String[] strArr2) {
        String strSubstring;
        strArr[0] = "";
        int length = 0;
        int i7 = 0;
        while (length < str.length()) {
            int iIndexOf = str.indexOf("$", length);
            if (iIndexOf == -1) {
                strArr[i7] = strArr[i7] + str.substring(length);
                length = str.length();
            } else if (iIndexOf != length) {
                strArr[i7] = strArr[i7] + str.substring(length, iIndexOf);
                length = iIndexOf;
            } else if (str.startsWith(ESCAPED_DOLLAR, length)) {
                strArr[i7] = strArr[i7] + "$";
                length += 2;
            } else {
                int i8 = length + 1;
                int iIndexOf2 = str.indexOf("$", i8);
                String strSubstring2 = str.substring(i8, iIndexOf2);
                if (strSubstring2.equals(REPRESENTATION)) {
                    iArr[i7] = 1;
                } else {
                    int iIndexOf3 = strSubstring2.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring2.substring(iIndexOf3);
                        if (!strSubstring.endsWith("d") && !strSubstring.endsWith("x") && !strSubstring.endsWith("X")) {
                            strSubstring = strSubstring + "d";
                        }
                        strSubstring2 = strSubstring2.substring(0, iIndexOf3);
                    } else {
                        strSubstring = DEFAULT_FORMAT_TAG;
                    }
                    strSubstring2.hashCode();
                    switch (strSubstring2) {
                        case "Number":
                            iArr[i7] = 2;
                            break;
                        case "Time":
                            iArr[i7] = 4;
                            break;
                        case "Bandwidth":
                            iArr[i7] = 3;
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid template: " + str);
                    }
                    strArr2[i7] = strSubstring;
                }
                i7++;
                strArr[i7] = "";
                length = iIndexOf2 + 1;
            }
        }
        return i7;
    }

    public String buildUri(String str, long j7, int i7, long j8) {
        StringBuilder sb = new StringBuilder();
        int i8 = 0;
        while (true) {
            int i9 = this.identifierCount;
            if (i8 >= i9) {
                sb.append(this.urlPieces[i9]);
                return sb.toString();
            }
            sb.append(this.urlPieces[i8]);
            int i10 = this.identifiers[i8];
            if (i10 == 1) {
                sb.append(str);
            } else if (i10 == 2) {
                sb.append(String.format(Locale.US, this.identifierFormatTags[i8], Long.valueOf(j7)));
            } else if (i10 == 3) {
                sb.append(String.format(Locale.US, this.identifierFormatTags[i8], Integer.valueOf(i7)));
            } else if (i10 == 4) {
                sb.append(String.format(Locale.US, this.identifierFormatTags[i8], Long.valueOf(j8)));
            }
            i8++;
        }
    }
}
