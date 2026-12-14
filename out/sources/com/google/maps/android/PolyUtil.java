package com.google.maps.android;

import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public class PolyUtil {
    public static final double DEFAULT_TOLERANCE = 0.1d;

    private PolyUtil() {
    }

    public static boolean containsLocation(LatLng latLng, List<LatLng> list, boolean z6) {
        return containsLocation(latLng.latitude, latLng.longitude, list, z6);
    }

    public static List<LatLng> decode(String str) {
        int i7;
        int i8;
        int length = str.length();
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < length) {
            int i12 = 1;
            int i13 = 0;
            int i14 = 1;
            while (true) {
                i7 = i9 + 1;
                int iCharAt = str.charAt(i9) - '@';
                i14 += iCharAt << i13;
                i13 += 5;
                if (iCharAt < 31) {
                    break;
                }
                i9 = i7;
            }
            int i15 = ((i14 & 1) != 0 ? ~(i14 >> 1) : i14 >> 1) + i10;
            int i16 = 0;
            while (true) {
                i8 = i7 + 1;
                int iCharAt2 = str.charAt(i7) - '@';
                i12 += iCharAt2 << i16;
                i16 += 5;
                if (iCharAt2 < 31) {
                    break;
                }
                i7 = i8;
            }
            i11 += (i12 & 1) != 0 ? ~(i12 >> 1) : i12 >> 1;
            arrayList.add(new LatLng(((double) i15) * 1.0E-5d, ((double) i11) * 1.0E-5d));
            i10 = i15;
            i9 = i8;
        }
        return arrayList;
    }

    public static double distanceToLine(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        if (latLng2.equals(latLng3)) {
            return SphericalUtil.computeDistanceBetween(latLng3, latLng);
        }
        double radians = Math.toRadians(latLng.latitude);
        double radians2 = Math.toRadians(latLng.longitude);
        double radians3 = Math.toRadians(latLng2.latitude);
        double radians4 = Math.toRadians(latLng2.longitude);
        double radians5 = Math.toRadians(latLng3.latitude);
        double radians6 = Math.toRadians(latLng3.longitude);
        double dCos = Math.cos(radians3);
        double d7 = radians5 - radians3;
        double d8 = (radians6 - radians4) * dCos;
        double d9 = (((radians - radians3) * d7) + (((radians2 - radians4) * dCos) * d8)) / ((d7 * d7) + (d8 * d8));
        if (d9 <= 0.0d) {
            return SphericalUtil.computeDistanceBetween(latLng, latLng2);
        }
        if (d9 >= 1.0d) {
            return SphericalUtil.computeDistanceBetween(latLng, latLng3);
        }
        double d10 = latLng2.latitude;
        double d11 = d10 + ((latLng3.latitude - d10) * d9);
        double d12 = latLng2.longitude;
        return SphericalUtil.computeDistanceBetween(latLng, new LatLng(d11, d12 + (d9 * (latLng3.longitude - d12))));
    }

    public static String encode(List<LatLng> list) {
        StringBuffer stringBuffer = new StringBuffer();
        long j7 = 0;
        long j8 = 0;
        for (LatLng latLng : list) {
            long jRound = Math.round(latLng.latitude * 100000.0d);
            long jRound2 = Math.round(latLng.longitude * 100000.0d);
            encode(jRound - j7, stringBuffer);
            encode(jRound2 - j8, stringBuffer);
            j7 = jRound;
            j8 = jRound2;
        }
        return stringBuffer.toString();
    }

    private static boolean intersects(double d7, double d8, double d9, double d10, double d11, boolean z6) {
        if ((d11 >= 0.0d && d11 >= d9) || ((d11 < 0.0d && d11 < d9) || d10 <= -1.5707963267948966d || d7 <= -1.5707963267948966d || d8 <= -1.5707963267948966d || d7 >= 1.5707963267948966d || d8 >= 1.5707963267948966d || d9 <= -3.141592653589793d)) {
            return false;
        }
        double d12 = (((d9 - d11) * d7) + (d8 * d11)) / d9;
        if (d7 >= 0.0d && d8 >= 0.0d && d10 < d12) {
            return false;
        }
        if ((d7 <= 0.0d && d8 <= 0.0d && d10 >= d12) || d10 >= 1.5707963267948966d) {
            return true;
        }
        if (z6) {
            if (Math.tan(d10) < tanLatGC(d7, d8, d9, d11)) {
                return false;
            }
        } else if (MathUtil.mercator(d10) < mercatorLatRhumb(d7, d8, d9, d11)) {
            return false;
        }
        return true;
    }

    public static boolean isClosedPolygon(List<LatLng> list) {
        return list.get(0).equals(list.get(list.size() - 1));
    }

    public static boolean isLocationOnEdge(LatLng latLng, List<LatLng> list, boolean z6, double d7) {
        return isLocationOnEdgeOrPath(latLng, list, true, z6, d7);
    }

    private static boolean isLocationOnEdgeOrPath(LatLng latLng, List<LatLng> list, boolean z6, boolean z7, double d7) {
        return locationIndexOnEdgeOrPath(latLng, list, z6, z7, d7) >= 0;
    }

    public static boolean isLocationOnPath(LatLng latLng, List<LatLng> list, boolean z6, double d7) {
        return isLocationOnEdgeOrPath(latLng, list, false, z6, d7);
    }

    private static boolean isOnSegmentGC(double d7, double d8, double d9, double d10, double d11, double d12, double d13) {
        double dHavDistance = MathUtil.havDistance(d7, d11, d8 - d12);
        if (dHavDistance <= d13) {
            return true;
        }
        double dHavDistance2 = MathUtil.havDistance(d9, d11, d10 - d12);
        if (dHavDistance2 <= d13) {
            return true;
        }
        double dHavFromSin = MathUtil.havFromSin(MathUtil.sinFromHav(dHavDistance) * sinDeltaBearing(d7, d8, d9, d10, d11, d12));
        if (dHavFromSin > d13) {
            return false;
        }
        double dHavDistance3 = MathUtil.havDistance(d7, d9, d8 - d10);
        double d14 = ((1.0d - (dHavDistance3 * 2.0d)) * dHavFromSin) + dHavDistance3;
        if (dHavDistance > d14 || dHavDistance2 > d14) {
            return false;
        }
        if (dHavDistance3 < 0.74d) {
            return true;
        }
        double d15 = 1.0d - (2.0d * dHavFromSin);
        return MathUtil.sinSumFromHav((dHavDistance - dHavFromSin) / d15, (dHavDistance2 - dHavFromSin) / d15) > 0.0d;
    }

    public static int locationIndexOnEdgeOrPath(LatLng latLng, List<LatLng> list, boolean z6, boolean z7, double d7) {
        char c7;
        int size = list.size();
        if (size == 0) {
            return -1;
        }
        double d8 = d7 / 6371009.0d;
        double dHav = MathUtil.hav(d8);
        double radians = Math.toRadians(latLng.latitude);
        double radians2 = Math.toRadians(latLng.longitude);
        LatLng latLng2 = list.get(z6 ? size - 1 : 0);
        double radians3 = Math.toRadians(latLng2.latitude);
        double radians4 = Math.toRadians(latLng2.longitude);
        if (z7) {
            int i7 = 0;
            double d9 = radians3;
            double d10 = radians4;
            for (LatLng latLng3 : list) {
                double radians5 = Math.toRadians(latLng3.latitude);
                double radians6 = Math.toRadians(latLng3.longitude);
                if (isOnSegmentGC(d9, d10, radians5, radians6, radians, radians2, dHav)) {
                    return Math.max(0, i7 - 1);
                }
                i7++;
                d9 = radians5;
                d10 = radians6;
            }
            return -1;
        }
        double d11 = radians - d8;
        double d12 = radians + d8;
        double dMercator = MathUtil.mercator(radians3);
        double dMercator2 = MathUtil.mercator(radians);
        double[] dArr = new double[3];
        int i8 = 0;
        for (LatLng latLng4 : list) {
            double d13 = dMercator2;
            double radians7 = Math.toRadians(latLng4.latitude);
            double dMercator3 = MathUtil.mercator(radians7);
            double radians8 = Math.toRadians(latLng4.longitude);
            if (Math.max(radians3, radians7) < d11 || Math.min(radians3, radians7) > d12) {
                c7 = 3;
            } else {
                double dWrap = MathUtil.wrap(radians8 - radians4, -3.141592653589793d, 3.141592653589793d);
                double dWrap2 = MathUtil.wrap(radians2 - radians4, -3.141592653589793d, 3.141592653589793d);
                dArr[0] = dWrap2;
                dArr[1] = dWrap2 + 6.283185307179586d;
                dArr[2] = dWrap2 - 6.283185307179586d;
                c7 = 3;
                for (int i9 = 0; i9 < 3; i9++) {
                    double d14 = dArr[i9];
                    double d15 = dMercator3 - dMercator;
                    double d16 = (dWrap * dWrap) + (d15 * d15);
                    double dClamp = d16 > 0.0d ? MathUtil.clamp(((d14 * dWrap) + ((d13 - dMercator) * d15)) / d16, 0.0d, 1.0d) : 0.0d;
                    if (MathUtil.havDistance(radians, MathUtil.inverseMercator(dMercator + (dClamp * d15)), d14 - (dClamp * dWrap)) < dHav) {
                        return Math.max(0, i8 - 1);
                    }
                }
            }
            i8++;
            radians3 = radians7;
            dMercator2 = d13;
            dMercator = dMercator3;
            radians4 = radians8;
        }
        return -1;
    }

    public static int locationIndexOnPath(LatLng latLng, List<LatLng> list, boolean z6, double d7) {
        return locationIndexOnEdgeOrPath(latLng, list, false, z6, d7);
    }

    private static double mercatorLatRhumb(double d7, double d8, double d9, double d10) {
        return ((MathUtil.mercator(d7) * (d9 - d10)) + (MathUtil.mercator(d8) * d10)) / d9;
    }

    public static List<LatLng> simplify(List<LatLng> list, double d7) {
        LatLng latLng;
        int size = list.size();
        if (size < 1) {
            throw new IllegalArgumentException("Polyline must have at least 1 point");
        }
        double d8 = 0.0d;
        if (d7 <= 0.0d) {
            throw new IllegalArgumentException("Tolerance must be greater than zero");
        }
        boolean zIsClosedPolygon = isClosedPolygon(list);
        if (zIsClosedPolygon) {
            latLng = list.get(list.size() - 1);
            list.remove(list.size() - 1);
            list.add(new LatLng(latLng.latitude + 1.0E-11d, latLng.longitude + 1.0E-11d));
        } else {
            latLng = null;
        }
        Stack stack = new Stack();
        double[] dArr = new double[size];
        int i7 = 0;
        dArr[0] = 1.0d;
        int i8 = size - 1;
        dArr[i8] = 1.0d;
        if (size > 2) {
            stack.push(new int[]{0, i8});
            int i9 = 0;
            while (stack.size() > 0) {
                int[] iArr = (int[]) stack.pop();
                double d9 = d8;
                for (int i10 = iArr[0] + 1; i10 < iArr[1]; i10++) {
                    double dDistanceToLine = distanceToLine(list.get(i10), list.get(iArr[0]), list.get(iArr[1]));
                    if (dDistanceToLine > d9) {
                        d9 = dDistanceToLine;
                        i9 = i10;
                    }
                }
                if (d9 > d7) {
                    dArr[i9] = d9;
                    stack.push(new int[]{iArr[0], i9});
                    stack.push(new int[]{i9, iArr[1]});
                }
                d8 = 0.0d;
            }
        }
        if (zIsClosedPolygon) {
            list.remove(list.size() - 1);
            list.add(latLng);
        }
        ArrayList arrayList = new ArrayList();
        for (LatLng latLng2 : list) {
            if (dArr[i7] != 0.0d) {
                arrayList.add(latLng2);
            }
            i7++;
        }
        return arrayList;
    }

    private static double sinDeltaBearing(double d7, double d8, double d9, double d10, double d11, double d12) {
        double dSin = Math.sin(d7);
        double dCos = Math.cos(d9);
        double dCos2 = Math.cos(d11);
        double d13 = d12 - d8;
        double d14 = d10 - d8;
        double dSin2 = Math.sin(d13) * dCos2;
        double dSin3 = Math.sin(d14) * dCos;
        double d15 = dSin * 2.0d;
        double dSin4 = Math.sin(d11 - d7) + (dCos2 * d15 * MathUtil.hav(d13));
        double dSin5 = Math.sin(d9 - d7) + (d15 * dCos * MathUtil.hav(d14));
        double d16 = ((dSin2 * dSin2) + (dSin4 * dSin4)) * ((dSin3 * dSin3) + (dSin5 * dSin5));
        if (d16 <= 0.0d) {
            return 1.0d;
        }
        return ((dSin2 * dSin5) - (dSin4 * dSin3)) / Math.sqrt(d16);
    }

    private static double tanLatGC(double d7, double d8, double d9, double d10) {
        return ((Math.tan(d7) * Math.sin(d9 - d10)) + (Math.tan(d8) * Math.sin(d10))) / Math.sin(d9);
    }

    public static boolean containsLocation(double d7, double d8, List<LatLng> list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return false;
        }
        double radians = Math.toRadians(d7);
        double radians2 = Math.toRadians(d8);
        LatLng latLng = list.get(size - 1);
        double radians3 = Math.toRadians(latLng.latitude);
        double radians4 = Math.toRadians(latLng.longitude);
        int i7 = 0;
        double d9 = radians3;
        for (LatLng latLng2 : list) {
            double dWrap = MathUtil.wrap(radians2 - radians4, -3.141592653589793d, 3.141592653589793d);
            if (radians == d9 && dWrap == 0.0d) {
                return true;
            }
            double radians5 = Math.toRadians(latLng2.latitude);
            double radians6 = Math.toRadians(latLng2.longitude);
            if (intersects(d9, radians5, MathUtil.wrap(radians6 - radians4, -3.141592653589793d, 3.141592653589793d), radians, dWrap, z6)) {
                i7++;
            }
            d9 = radians5;
            radians4 = radians6;
        }
        return (i7 & 1) != 0;
    }

    public static boolean isLocationOnEdge(LatLng latLng, List<LatLng> list, boolean z6) {
        return isLocationOnEdge(latLng, list, z6, 0.1d);
    }

    public static boolean isLocationOnPath(LatLng latLng, List<LatLng> list, boolean z6) {
        return isLocationOnPath(latLng, list, z6, 0.1d);
    }

    public static int locationIndexOnPath(LatLng latLng, List<LatLng> list, boolean z6) {
        return locationIndexOnPath(latLng, list, z6, 0.1d);
    }

    private static void encode(long j7, StringBuffer stringBuffer) {
        long j8 = j7 << 1;
        if (j7 < 0) {
            j8 = ~j8;
        }
        while (j8 >= 32) {
            stringBuffer.append(Character.toChars((int) ((32 | (31 & j8)) + 63)));
            j8 >>= 5;
        }
        stringBuffer.append(Character.toChars((int) (j8 + 63)));
    }
}
