package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class PathParser {
    private static final String LOGTAG = "PathParser";

    private static class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegOrDot;

        ExtractFloatResult() {
        }
    }

    private PathParser() {
    }

    private static void addNode(ArrayList<PathDataNode> arrayList, char c7, float[] fArr) {
        arrayList.add(new PathDataNode(c7, fArr));
    }

    public static boolean canMorph(@Nullable PathDataNode[] pathDataNodeArr, @Nullable PathDataNode[] pathDataNodeArr2) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr.length != pathDataNodeArr2.length) {
            return false;
        }
        for (int i7 = 0; i7 < pathDataNodeArr.length; i7++) {
            PathDataNode pathDataNode = pathDataNodeArr[i7];
            char c7 = pathDataNode.mType;
            PathDataNode pathDataNode2 = pathDataNodeArr2[i7];
            if (c7 != pathDataNode2.mType || pathDataNode.mParams.length != pathDataNode2.mParams.length) {
                return false;
            }
        }
        return true;
    }

    static float[] copyOfRange(float[] fArr, int i7, int i8) {
        if (i7 > i8) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i7 < 0 || i7 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i9 = i8 - i7;
        int iMin = Math.min(i9, length - i7);
        float[] fArr2 = new float[i9];
        System.arraycopy(fArr, i7, fArr2, 0, iMin);
        return fArr2;
    }

    public static PathDataNode[] createNodesFromPathData(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i7 = 1;
        int i8 = 0;
        while (i7 < str.length()) {
            int iNextStart = nextStart(str, i7);
            String strTrim = str.substring(i8, iNextStart).trim();
            if (strTrim.length() > 0) {
                addNode(arrayList, strTrim.charAt(0), getFloats(strTrim));
            }
            i8 = iNextStart;
            i7 = iNextStart + 1;
        }
        if (i7 - i8 == 1 && i8 < str.length()) {
            addNode(arrayList, str.charAt(i8), new float[0]);
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[arrayList.size()]);
    }

    public static Path createPathFromPathData(String str) {
        Path path = new Path();
        PathDataNode[] pathDataNodeArrCreateNodesFromPathData = createNodesFromPathData(str);
        if (pathDataNodeArrCreateNodesFromPathData == null) {
            return null;
        }
        try {
            PathDataNode.nodesToPath(pathDataNodeArrCreateNodesFromPathData, path);
            return path;
        } catch (RuntimeException e7) {
            throw new RuntimeException("Error in parsing " + str, e7);
        }
    }

    public static PathDataNode[] deepCopyNodes(PathDataNode[] pathDataNodeArr) {
        if (pathDataNodeArr == null) {
            return null;
        }
        PathDataNode[] pathDataNodeArr2 = new PathDataNode[pathDataNodeArr.length];
        for (int i7 = 0; i7 < pathDataNodeArr.length; i7++) {
            pathDataNodeArr2[i7] = new PathDataNode(pathDataNodeArr[i7]);
        }
        return pathDataNodeArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    private static void extract(String str, int i7, ExtractFloatResult extractFloatResult) {
        extractFloatResult.mEndWithNegOrDot = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        for (int i8 = i7; i8 < str.length(); i8++) {
            char cCharAt = str.charAt(i8);
            if (cCharAt == ' ') {
                z6 = false;
                z8 = true;
            } else if (cCharAt != 'E' && cCharAt != 'e') {
                switch (cCharAt) {
                    case ',':
                        z6 = false;
                        z8 = true;
                        break;
                    case '-':
                        if (i8 == i7 || z6) {
                            z6 = false;
                        } else {
                            extractFloatResult.mEndWithNegOrDot = true;
                            z6 = false;
                            z8 = true;
                        }
                        break;
                    case '.':
                        if (z7) {
                            extractFloatResult.mEndWithNegOrDot = true;
                            z6 = false;
                            z8 = true;
                        } else {
                            z6 = false;
                            z7 = true;
                        }
                        break;
                    default:
                        z6 = false;
                        break;
                }
            } else {
                z6 = true;
            }
            if (z8) {
                extractFloatResult.mEndPosition = i8;
            }
        }
        extractFloatResult.mEndPosition = i8;
    }

    private static float[] getFloats(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            ExtractFloatResult extractFloatResult = new ExtractFloatResult();
            int length = str.length();
            int i7 = 1;
            int i8 = 0;
            while (i7 < length) {
                extract(str, i7, extractFloatResult);
                int i9 = extractFloatResult.mEndPosition;
                if (i7 < i9) {
                    fArr[i8] = Float.parseFloat(str.substring(i7, i9));
                    i8++;
                }
                i7 = extractFloatResult.mEndWithNegOrDot ? i9 : i9 + 1;
            }
            return copyOfRange(fArr, 0, i8);
        } catch (NumberFormatException e7) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e7);
        }
    }

    public static boolean interpolatePathDataNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2, PathDataNode[] pathDataNodeArr3, float f7) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr3 == null) {
            throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes cannot be null");
        }
        if (pathDataNodeArr.length != pathDataNodeArr2.length || pathDataNodeArr2.length != pathDataNodeArr3.length) {
            throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes must have the same length");
        }
        if (!canMorph(pathDataNodeArr2, pathDataNodeArr3)) {
            return false;
        }
        for (int i7 = 0; i7 < pathDataNodeArr.length; i7++) {
            pathDataNodeArr[i7].interpolatePathDataNode(pathDataNodeArr2[i7], pathDataNodeArr3[i7], f7);
        }
        return true;
    }

    private static int nextStart(String str, int i7) {
        while (i7 < str.length()) {
            char cCharAt = str.charAt(i7);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                return i7;
            }
            i7++;
        }
        return i7;
    }

    public static void updateNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        for (int i7 = 0; i7 < pathDataNodeArr2.length; i7++) {
            pathDataNodeArr[i7].mType = pathDataNodeArr2[i7].mType;
            int i8 = 0;
            while (true) {
                float[] fArr = pathDataNodeArr2[i7].mParams;
                if (i8 < fArr.length) {
                    pathDataNodeArr[i7].mParams[i8] = fArr[i8];
                    i8++;
                }
            }
        }
    }

    public static class PathDataNode {
        public float[] mParams;
        public char mType;

        PathDataNode(char c7, float[] fArr) {
            this.mType = c7;
            this.mParams = fArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private static void addCommand(Path path, float[] fArr, char c7, char c8, float[] fArr2) {
            int i7;
            int i8;
            int i9;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            char c9 = c8;
            boolean z6 = false;
            float f15 = fArr[0];
            float f16 = fArr[1];
            float f17 = fArr[2];
            float f18 = fArr[3];
            float f19 = fArr[4];
            float f20 = fArr[5];
            switch (c9) {
                case 'A':
                case 'a':
                    i7 = 7;
                    i8 = i7;
                    break;
                case 'C':
                case 'c':
                    i7 = 6;
                    i8 = i7;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i8 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i8 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i8 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f19, f20);
                    f15 = f19;
                    f17 = f15;
                    f16 = f20;
                    f18 = f16;
                    i8 = 2;
                    break;
            }
            float f21 = f15;
            float f22 = f16;
            float f23 = f19;
            float f24 = f20;
            int i10 = 0;
            char c10 = c7;
            while (i10 < fArr2.length) {
                if (c9 != 'A') {
                    if (c9 == 'C') {
                        i9 = i10;
                        int i11 = i9 + 2;
                        int i12 = i9 + 3;
                        int i13 = i9 + 4;
                        int i14 = i9 + 5;
                        path.cubicTo(fArr2[i9], fArr2[i9 + 1], fArr2[i11], fArr2[i12], fArr2[i13], fArr2[i14]);
                        f21 = fArr2[i13];
                        float f25 = fArr2[i14];
                        float f26 = fArr2[i11];
                        float f27 = fArr2[i12];
                        f22 = f25;
                        f18 = f27;
                        f17 = f26;
                    } else if (c9 == 'H') {
                        i9 = i10;
                        path.lineTo(fArr2[i9], f22);
                        f21 = fArr2[i9];
                    } else if (c9 == 'Q') {
                        i9 = i10;
                        int i15 = i9 + 1;
                        int i16 = i9 + 2;
                        int i17 = i9 + 3;
                        path.quadTo(fArr2[i9], fArr2[i15], fArr2[i16], fArr2[i17]);
                        float f28 = fArr2[i9];
                        float f29 = fArr2[i15];
                        f21 = fArr2[i16];
                        f22 = fArr2[i17];
                        f17 = f28;
                        f18 = f29;
                    } else if (c9 == 'V') {
                        i9 = i10;
                        path.lineTo(f21, fArr2[i9]);
                        f22 = fArr2[i9];
                    } else if (c9 != 'a') {
                        if (c9 != 'c') {
                            if (c9 == 'h') {
                                path.rLineTo(fArr2[i10], 0.0f);
                                f21 += fArr2[i10];
                            } else if (c9 != 'q') {
                                if (c9 == 'v') {
                                    path.rLineTo(0.0f, fArr2[i10]);
                                    f10 = fArr2[i10];
                                } else if (c9 == 'L') {
                                    int i18 = i10 + 1;
                                    path.lineTo(fArr2[i10], fArr2[i18]);
                                    f21 = fArr2[i10];
                                    f22 = fArr2[i18];
                                } else if (c9 == 'M') {
                                    f21 = fArr2[i10];
                                    f22 = fArr2[i10 + 1];
                                    if (i10 > 0) {
                                        path.lineTo(f21, f22);
                                    } else {
                                        path.moveTo(f21, f22);
                                        i9 = i10;
                                        f24 = f22;
                                        f23 = f21;
                                    }
                                } else if (c9 == 'S') {
                                    if (c10 == 'c' || c10 == 's' || c10 == 'C' || c10 == 'S') {
                                        f21 = (f21 * 2.0f) - f17;
                                        f22 = (f22 * 2.0f) - f18;
                                    }
                                    float f30 = f22;
                                    float f31 = f21;
                                    int i19 = i10 + 1;
                                    int i20 = i10 + 2;
                                    int i21 = i10 + 3;
                                    path.cubicTo(f31, f30, fArr2[i10], fArr2[i19], fArr2[i20], fArr2[i21]);
                                    f7 = fArr2[i10];
                                    f8 = fArr2[i19];
                                    f21 = fArr2[i20];
                                    f22 = fArr2[i21];
                                    f17 = f7;
                                    f18 = f8;
                                } else if (c9 == 'T') {
                                    if (c10 == 'q' || c10 == 't' || c10 == 'Q' || c10 == 'T') {
                                        f21 = (f21 * 2.0f) - f17;
                                        f22 = (f22 * 2.0f) - f18;
                                    }
                                    int i22 = i10 + 1;
                                    path.quadTo(f21, f22, fArr2[i10], fArr2[i22]);
                                    i9 = i10;
                                    f18 = f22;
                                    f17 = f21;
                                    f21 = fArr2[i10];
                                    f22 = fArr2[i22];
                                } else if (c9 == 'l') {
                                    int i23 = i10 + 1;
                                    path.rLineTo(fArr2[i10], fArr2[i23]);
                                    f21 += fArr2[i10];
                                    f10 = fArr2[i23];
                                } else if (c9 == 'm') {
                                    float f32 = fArr2[i10];
                                    f21 += f32;
                                    float f33 = fArr2[i10 + 1];
                                    f22 += f33;
                                    if (i10 > 0) {
                                        path.rLineTo(f32, f33);
                                    } else {
                                        path.rMoveTo(f32, f33);
                                        i9 = i10;
                                        f24 = f22;
                                        f23 = f21;
                                    }
                                } else if (c9 == 's') {
                                    if (c10 == 'c' || c10 == 's' || c10 == 'C' || c10 == 'S') {
                                        float f34 = f21 - f17;
                                        f11 = f22 - f18;
                                        f12 = f34;
                                    } else {
                                        f12 = 0.0f;
                                        f11 = 0.0f;
                                    }
                                    int i24 = i10 + 1;
                                    int i25 = i10 + 2;
                                    int i26 = i10 + 3;
                                    path.rCubicTo(f12, f11, fArr2[i10], fArr2[i24], fArr2[i25], fArr2[i26]);
                                    f7 = fArr2[i10] + f21;
                                    f8 = fArr2[i24] + f22;
                                    f21 += fArr2[i25];
                                    f9 = fArr2[i26];
                                } else if (c9 == 't') {
                                    if (c10 == 'q' || c10 == 't' || c10 == 'Q' || c10 == 'T') {
                                        f13 = f21 - f17;
                                        f14 = f22 - f18;
                                    } else {
                                        f14 = 0.0f;
                                        f13 = 0.0f;
                                    }
                                    int i27 = i10 + 1;
                                    path.rQuadTo(f13, f14, fArr2[i10], fArr2[i27]);
                                    float f35 = f13 + f21;
                                    float f36 = f14 + f22;
                                    f21 += fArr2[i10];
                                    f22 += fArr2[i27];
                                    f18 = f36;
                                    f17 = f35;
                                }
                                f22 += f10;
                            } else {
                                int i28 = i10 + 1;
                                int i29 = i10 + 2;
                                int i30 = i10 + 3;
                                path.rQuadTo(fArr2[i10], fArr2[i28], fArr2[i29], fArr2[i30]);
                                f7 = fArr2[i10] + f21;
                                f8 = fArr2[i28] + f22;
                                f21 += fArr2[i29];
                                f9 = fArr2[i30];
                            }
                            i9 = i10;
                        } else {
                            int i31 = i10 + 2;
                            int i32 = i10 + 3;
                            int i33 = i10 + 4;
                            int i34 = i10 + 5;
                            path.rCubicTo(fArr2[i10], fArr2[i10 + 1], fArr2[i31], fArr2[i32], fArr2[i33], fArr2[i34]);
                            f7 = fArr2[i31] + f21;
                            f8 = fArr2[i32] + f22;
                            f21 += fArr2[i33];
                            f9 = fArr2[i34];
                        }
                        f22 += f9;
                        f17 = f7;
                        f18 = f8;
                        i9 = i10;
                    } else {
                        int i35 = i10 + 5;
                        int i36 = i10 + 6;
                        i9 = i10;
                        drawArc(path, f21, f22, fArr2[i35] + f21, fArr2[i36] + f22, fArr2[i10], fArr2[i10 + 1], fArr2[i10 + 2], fArr2[i10 + 3] != 0.0f, fArr2[i10 + 4] != 0.0f);
                        f21 += fArr2[i35];
                        f22 += fArr2[i36];
                    }
                    i10 = i9 + i8;
                    c10 = c8;
                    c9 = c10;
                    z6 = false;
                } else {
                    i9 = i10;
                    int i37 = i9 + 5;
                    int i38 = i9 + 6;
                    drawArc(path, f21, f22, fArr2[i37], fArr2[i38], fArr2[i9], fArr2[i9 + 1], fArr2[i9 + 2], fArr2[i9 + 3] != 0.0f, fArr2[i9 + 4] != 0.0f);
                    f21 = fArr2[i37];
                    f22 = fArr2[i38];
                }
                f18 = f22;
                f17 = f21;
                i10 = i9 + i8;
                c10 = c8;
                c9 = c10;
                z6 = false;
            }
            fArr[z6 ? 1 : 0] = f21;
            fArr[1] = f22;
            fArr[2] = f17;
            fArr[3] = f18;
            fArr[4] = f23;
            fArr[5] = f24;
        }

        private static void arcToBezier(Path path, double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15) {
            double d16 = d9;
            int iCeil = (int) Math.ceil(Math.abs((d15 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d13);
            double dSin = Math.sin(d13);
            double dCos2 = Math.cos(d14);
            double dSin2 = Math.sin(d14);
            double d17 = -d16;
            double d18 = d17 * dCos;
            double d19 = d10 * dSin;
            double d20 = (d18 * dSin2) - (d19 * dCos2);
            double d21 = d17 * dSin;
            double d22 = d10 * dCos;
            double d23 = (dSin2 * d21) + (dCos2 * d22);
            double d24 = d15 / ((double) iCeil);
            double d25 = d23;
            double d26 = d20;
            int i7 = 0;
            double d27 = d11;
            double d28 = d12;
            double d29 = d14;
            while (i7 < iCeil) {
                double d30 = d29 + d24;
                double dSin3 = Math.sin(d30);
                double dCos3 = Math.cos(d30);
                double d31 = (d7 + ((d16 * dCos) * dCos3)) - (d19 * dSin3);
                double d32 = d8 + (d16 * dSin * dCos3) + (d22 * dSin3);
                double d33 = (d18 * dSin3) - (d19 * dCos3);
                double d34 = (dSin3 * d21) + (dCos3 * d22);
                double d35 = d30 - d29;
                double dTan = Math.tan(d35 / 2.0d);
                double dSin4 = (Math.sin(d35) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d36 = d27 + (d26 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d36, (float) (d28 + (d25 * dSin4)), (float) (d31 - (dSin4 * d33)), (float) (d32 - (dSin4 * d34)), (float) d31, (float) d32);
                i7++;
                d24 = d24;
                dSin = dSin;
                d27 = d31;
                d21 = d21;
                dCos = dCos;
                d29 = d30;
                d25 = d34;
                d26 = d33;
                iCeil = iCeil;
                d28 = d32;
                d16 = d9;
            }
        }

        private static void drawArc(Path path, float f7, float f8, float f9, float f10, float f11, float f12, float f13, boolean z6, boolean z7) {
            double d7;
            double d8;
            double radians = Math.toRadians(f13);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d9 = f7;
            double d10 = d9 * dCos;
            double d11 = f8;
            double d12 = f11;
            double d13 = (d10 + (d11 * dSin)) / d12;
            double d14 = (((double) (-f7)) * dSin) + (d11 * dCos);
            double d15 = f12;
            double d16 = d14 / d15;
            double d17 = f10;
            double d18 = ((((double) f9) * dCos) + (d17 * dSin)) / d12;
            double d19 = ((((double) (-f9)) * dSin) + (d17 * dCos)) / d15;
            double d20 = d13 - d18;
            double d21 = d16 - d19;
            double d22 = (d13 + d18) / 2.0d;
            double d23 = (d16 + d19) / 2.0d;
            double d24 = (d20 * d20) + (d21 * d21);
            if (d24 == 0.0d) {
                Log.w(PathParser.LOGTAG, " Points are coincident");
                return;
            }
            double d25 = (1.0d / d24) - 0.25d;
            if (d25 < 0.0d) {
                Log.w(PathParser.LOGTAG, "Points are too far apart " + d24);
                float fSqrt = (float) (Math.sqrt(d24) / 1.99999d);
                drawArc(path, f7, f8, f9, f10, f11 * fSqrt, f12 * fSqrt, f13, z6, z7);
                return;
            }
            double dSqrt = Math.sqrt(d25);
            double d26 = d20 * dSqrt;
            double d27 = dSqrt * d21;
            if (z6 == z7) {
                d7 = d22 - d27;
                d8 = d23 + d26;
            } else {
                d7 = d22 + d27;
                d8 = d23 - d26;
            }
            double dAtan2 = Math.atan2(d16 - d8, d13 - d7);
            double dAtan3 = Math.atan2(d19 - d8, d18 - d7) - dAtan2;
            if (z7 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d28 = d7 * d12;
            double d29 = d8 * d15;
            arcToBezier(path, (d28 * dCos) - (d29 * dSin), (d28 * dSin) + (d29 * dCos), d12, d15, d9, d11, radians, dAtan2, dAtan3);
        }

        public static void nodesToPath(PathDataNode[] pathDataNodeArr, Path path) {
            float[] fArr = new float[6];
            char c7 = 'm';
            for (int i7 = 0; i7 < pathDataNodeArr.length; i7++) {
                PathDataNode pathDataNode = pathDataNodeArr[i7];
                addCommand(path, fArr, c7, pathDataNode.mType, pathDataNode.mParams);
                c7 = pathDataNodeArr[i7].mType;
            }
        }

        public void interpolatePathDataNode(PathDataNode pathDataNode, PathDataNode pathDataNode2, float f7) {
            this.mType = pathDataNode.mType;
            int i7 = 0;
            while (true) {
                float[] fArr = pathDataNode.mParams;
                if (i7 >= fArr.length) {
                    return;
                }
                this.mParams[i7] = (fArr[i7] * (1.0f - f7)) + (pathDataNode2.mParams[i7] * f7);
                i7++;
            }
        }

        PathDataNode(PathDataNode pathDataNode) {
            this.mType = pathDataNode.mType;
            float[] fArr = pathDataNode.mParams;
            this.mParams = PathParser.copyOfRange(fArr, 0, fArr.length);
        }
    }
}
