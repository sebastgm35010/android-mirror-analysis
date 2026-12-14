package com.carbit.group.geohash;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class GeoHash implements Comparable<GeoHash>, Serializable {
    private static final int BASE32_BITS = 5;
    public static final long FIRST_BIT_FLAGGED = Long.MIN_VALUE;
    public static String TAG = "GeoHash";
    private static final char[] base32;
    private static final long serialVersionUID = -8553214249630252175L;
    private BoundingBox boundingBox;
    private WGS84Point point;
    private static final int[] BITS = {16, 8, 4, 2, 1};
    private static final Map<Character, Integer> decodeMap = new HashMap();
    protected long bits = 0;
    protected byte significantBits = 0;

    static {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'j', 'k', 'm', 'n', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        base32 = cArr;
        int length = cArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            decodeMap.put(Character.valueOf(base32[i7]), Integer.valueOf(i7));
        }
    }

    protected GeoHash() {
    }

    private static void divideRangeDecode(@NonNull GeoHash geoHash, double[] dArr, boolean z6) {
        double d7 = (dArr[0] + dArr[1]) / 2.0d;
        if (z6) {
            geoHash.addOnBitToEnd();
            dArr[0] = d7;
        } else {
            geoHash.addOffBitToEnd();
            dArr[1] = d7;
        }
    }

    private void divideRangeEncode(double d7, double[] dArr) {
        double d8 = (dArr[0] + dArr[1]) / 2.0d;
        if (d7 >= d8) {
            addOnBitToEnd();
            dArr[0] = d8;
        } else {
            addOffBitToEnd();
            dArr[1] = d8;
        }
    }

    private long extractEverySecondBit(long j7, int i7) {
        long j8 = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            if ((j7 & Long.MIN_VALUE) == Long.MIN_VALUE) {
                j8 |= 1;
            }
            j8 <<= 1;
            j7 <<= 2;
        }
        return j8 >>> 1;
    }

    @NonNull
    static GeoHash fromBinaryString(@NonNull String str) {
        GeoHash geoHash = new GeoHash();
        for (int i7 = 0; i7 < str.length(); i7++) {
            if (str.charAt(i7) == '1') {
                geoHash.addOnBitToEnd();
            } else {
                if (str.charAt(i7) != '0') {
                    throw new IllegalArgumentException(str + " is not a valid net.easyconn.carman.geohash as a binary string");
                }
                geoHash.addOffBitToEnd();
            }
        }
        geoHash.bits <<= 64 - geoHash.significantBits;
        return geoHash.recombineLatLonBitsToHash(geoHash.getRightAlignedLatitudeBits(), geoHash.getRightAlignedLongitudeBits());
    }

    public static GeoHash fromGeohashString(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        double[] dArr = {-90.0d, 90.0d};
        double[] dArr2 = {-180.0d, 180.0d};
        GeoHash geoHash = new GeoHash();
        boolean z6 = true;
        for (int i7 = 0; i7 < str.length(); i7++) {
            try {
                int iIntValue = decodeMap.get(Character.valueOf(str.charAt(i7))).intValue();
                for (int i8 = 0; i8 < 5; i8++) {
                    int i9 = BITS[i8];
                    if (z6) {
                        divideRangeDecode(geoHash, dArr2, (i9 & iIntValue) != 0);
                    } else {
                        divideRangeDecode(geoHash, dArr, (i9 & iIntValue) != 0);
                    }
                    z6 = !z6;
                }
            } catch (Exception unused) {
                return null;
            }
        }
        geoHash.point = new WGS84Point((dArr[0] + dArr[1]) / 2.0d, (dArr2[0] + dArr2[1]) / 2.0d);
        setBoundingBox(geoHash, dArr, dArr2);
        geoHash.bits <<= 64 - geoHash.significantBits;
        return geoHash;
    }

    @NonNull
    public static GeoHash fromLongValue(long j7, int i7) {
        double[] dArr = {-90.0d, 90.0d};
        double[] dArr2 = {-180.0d, 180.0d};
        GeoHash geoHash = new GeoHash();
        String binaryString = Long.toBinaryString(j7);
        while (binaryString.length() < 64) {
            binaryString = "0" + binaryString;
        }
        boolean z6 = true;
        for (int i8 = 0; i8 < i7; i8++) {
            if (z6) {
                divideRangeDecode(geoHash, dArr2, binaryString.charAt(i8) != '0');
            } else {
                divideRangeDecode(geoHash, dArr, binaryString.charAt(i8) != '0');
            }
            z6 = !z6;
        }
        geoHash.point = new WGS84Point((dArr[0] + dArr[1]) / 2.0d, (dArr2[0] + dArr2[1]) / 2.0d);
        setBoundingBox(geoHash, dArr, dArr2);
        geoHash.bits <<= 64 - geoHash.significantBits;
        return geoHash;
    }

    @NonNull
    public static GeoHash fromOrd(long j7, int i7) {
        return fromLongValue(j7 << (64 - i7), i7);
    }

    static String geoHashStringWithCharacterPrecision(double d7, double d8, int i7) {
        return withCharacterPrecision(d7, d8, i7).toBase32();
    }

    @Nullable
    public static WGS84Point getCoordinate(@NonNull String str) {
        GeoHash geoHashFromGeohashString;
        if (TextUtils.isEmpty(str) || (geoHashFromGeohashString = fromGeohashString(str)) == null) {
            return null;
        }
        return geoHashFromGeohashString.getBoundingBoxCenterPoint();
    }

    public static String getGeoHash(double d7, double d8) {
        return withCharacterPrecision(d7, d8, 12).toBase32();
    }

    private long mask() {
        byte b7 = this.significantBits;
        if (b7 == 0) {
            return 0L;
        }
        return (-9223372036854775808) >> (b7 - 1);
    }

    private long maskLastNBits(long j7, long j8) {
        return j7 & ((-1) >>> ((int) (64 - j8)));
    }

    private static void setBoundingBox(@NonNull GeoHash geoHash, double[] dArr, double[] dArr2) {
        geoHash.boundingBox = new BoundingBox(new WGS84Point(dArr[0], dArr2[0]), new WGS84Point(dArr[1], dArr2[1]));
    }

    public static long stepsBetween(@NonNull GeoHash geoHash, @NonNull GeoHash geoHash2) {
        if (geoHash.significantBits() == geoHash2.significantBits()) {
            return geoHash2.ord() - geoHash.ord();
        }
        throw new IllegalArgumentException("It is only valid to compare the number of steps between two hashes if they have the same number of significant bits");
    }

    public static GeoHash withBitPrecision(double d7, double d8, int i7) {
        if (Math.abs(d7) > 90.0d || Math.abs(d8) > 180.0d) {
            throw new IllegalArgumentException("Can't have lat/lon values out of (-90,90)/(-180/180)");
        }
        return new GeoHash(d7, d8, i7);
    }

    public static GeoHash withCharacterPrecision(double d7, double d8, int i7) {
        int i8 = i7 * 5;
        return new GeoHash(d7, d8, i8 <= 60 ? i8 : 60);
    }

    protected final void addOffBitToEnd() {
        this.significantBits = (byte) (this.significantBits + 1);
        this.bits <<= 1;
    }

    protected final void addOnBitToEnd() {
        this.significantBits = (byte) (this.significantBits + 1);
        this.bits = (this.bits << 1) | 1;
    }

    public boolean contains(@NonNull WGS84Point wGS84Point) {
        return this.boundingBox.contains(wGS84Point);
    }

    public boolean enclosesCircleAroundPoint(WGS84Point wGS84Point, double d7) {
        return false;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GeoHash)) {
            return false;
        }
        GeoHash geoHash = (GeoHash) obj;
        return geoHash.significantBits == this.significantBits && geoHash.bits == this.bits;
    }

    public GeoHash[] getAdjacent() {
        GeoHash northernNeighbour = getNorthernNeighbour();
        GeoHash easternNeighbour = getEasternNeighbour();
        GeoHash southernNeighbour = getSouthernNeighbour();
        return new GeoHash[]{northernNeighbour, northernNeighbour.getEasternNeighbour(), easternNeighbour, southernNeighbour.getEasternNeighbour(), southernNeighbour, southernNeighbour.getWesternNeighbour(), getWesternNeighbour(), northernNeighbour.getWesternNeighbour()};
    }

    public BoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public WGS84Point getBoundingBoxCenterPoint() {
        return this.boundingBox.getCenterPoint();
    }

    public int getCharacterPrecision() {
        byte b7 = this.significantBits;
        if (b7 % 5 == 0) {
            return b7 / 5;
        }
        throw new IllegalStateException("precision of GeoHash is not divisble by 5: " + this);
    }

    @NonNull
    public GeoHash getEasternNeighbour() {
        long[] rightAlignedLatitudeBits = getRightAlignedLatitudeBits();
        long[] rightAlignedLongitudeBits = getRightAlignedLongitudeBits();
        long j7 = rightAlignedLongitudeBits[0] + 1;
        rightAlignedLongitudeBits[0] = j7;
        rightAlignedLongitudeBits[0] = maskLastNBits(j7, rightAlignedLongitudeBits[1]);
        return recombineLatLonBitsToHash(rightAlignedLatitudeBits, rightAlignedLongitudeBits);
    }

    @NonNull
    public GeoHash getNorthernNeighbour() {
        long[] rightAlignedLatitudeBits = getRightAlignedLatitudeBits();
        long[] rightAlignedLongitudeBits = getRightAlignedLongitudeBits();
        long j7 = rightAlignedLatitudeBits[0] + 1;
        rightAlignedLatitudeBits[0] = j7;
        rightAlignedLatitudeBits[0] = maskLastNBits(j7, rightAlignedLatitudeBits[1]);
        return recombineLatLonBitsToHash(rightAlignedLatitudeBits, rightAlignedLongitudeBits);
    }

    protected int[] getNumberOfLatLonBits() {
        byte b7 = this.significantBits;
        return b7 % 2 == 0 ? new int[]{b7 / 2, b7 / 2} : new int[]{b7 / 2, (b7 / 2) + 1};
    }

    public WGS84Point getPoint() {
        return this.point;
    }

    protected long[] getRightAlignedLatitudeBits() {
        return new long[]{extractEverySecondBit(this.bits << 1, getNumberOfLatLonBits()[0]), getNumberOfLatLonBits()[0]};
    }

    protected long[] getRightAlignedLongitudeBits() {
        return new long[]{extractEverySecondBit(this.bits, getNumberOfLatLonBits()[1]), getNumberOfLatLonBits()[1]};
    }

    @NonNull
    public GeoHash getSouthernNeighbour() {
        long[] rightAlignedLatitudeBits = getRightAlignedLatitudeBits();
        long[] rightAlignedLongitudeBits = getRightAlignedLongitudeBits();
        long j7 = rightAlignedLatitudeBits[0] - 1;
        rightAlignedLatitudeBits[0] = j7;
        rightAlignedLatitudeBits[0] = maskLastNBits(j7, rightAlignedLatitudeBits[1]);
        return recombineLatLonBitsToHash(rightAlignedLatitudeBits, rightAlignedLongitudeBits);
    }

    @NonNull
    public GeoHash getWesternNeighbour() {
        long[] rightAlignedLatitudeBits = getRightAlignedLatitudeBits();
        long[] rightAlignedLongitudeBits = getRightAlignedLongitudeBits();
        long j7 = rightAlignedLongitudeBits[0] - 1;
        rightAlignedLongitudeBits[0] = j7;
        rightAlignedLongitudeBits[0] = maskLastNBits(j7, rightAlignedLongitudeBits[1]);
        return recombineLatLonBitsToHash(rightAlignedLatitudeBits, rightAlignedLongitudeBits);
    }

    public int hashCode() {
        long j7 = this.bits;
        return ((527 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + this.significantBits;
    }

    public long longValue() {
        return this.bits;
    }

    @NonNull
    public GeoHash next(int i7) {
        return fromOrd(ord() + ((long) i7), this.significantBits);
    }

    public long ord() {
        return this.bits >> (64 - this.significantBits);
    }

    @NonNull
    public GeoHash prev() {
        return next(-1);
    }

    @NonNull
    protected GeoHash recombineLatLonBitsToHash(long[] jArr, long[] jArr2) {
        GeoHash geoHash = new GeoHash();
        jArr[0] = jArr[0] << ((int) (64 - jArr[1]));
        jArr2[0] = jArr2[0] << ((int) (64 - jArr2[1]));
        double[] dArr = {-90.0d, 90.0d};
        double[] dArr2 = {-180.0d, 180.0d};
        boolean z6 = false;
        for (int i7 = 0; i7 < jArr[1] + jArr2[1]; i7++) {
            if (z6) {
                divideRangeDecode(geoHash, dArr, (jArr[0] & Long.MIN_VALUE) == Long.MIN_VALUE);
                jArr[0] = jArr[0] << 1;
            } else {
                divideRangeDecode(geoHash, dArr2, (jArr2[0] & Long.MIN_VALUE) == Long.MIN_VALUE);
                jArr2[0] = jArr2[0] << 1;
            }
            z6 = !z6;
        }
        geoHash.bits <<= 64 - geoHash.significantBits;
        setBoundingBox(geoHash, dArr, dArr2);
        geoHash.point = geoHash.boundingBox.getCenterPoint();
        return geoHash;
    }

    public int significantBits() {
        return this.significantBits;
    }

    public String toBase32() {
        if (this.significantBits % 5 != 0) {
            throw new IllegalStateException("Cannot convert a net.easyconn.carman.geohash to base32 if the precision is not a multiple of 5.");
        }
        StringBuilder sb = new StringBuilder();
        long j7 = this.bits;
        int iCeil = (int) Math.ceil(((double) this.significantBits) / 5.0d);
        for (int i7 = 0; i7 < iCeil; i7++) {
            sb.append(base32[(int) (((-576460752303423488L) & j7) >>> 59)]);
            j7 <<= 5;
        }
        return sb.toString();
    }

    public String toBinaryString() {
        StringBuilder sb = new StringBuilder();
        long j7 = this.bits;
        for (int i7 = 0; i7 < this.significantBits; i7++) {
            if ((j7 & Long.MIN_VALUE) == Long.MIN_VALUE) {
                sb.append('1');
            } else {
                sb.append('0');
            }
            j7 <<= 1;
        }
        return sb.toString();
    }

    public String toString() {
        return this.significantBits % 5 == 0 ? String.format("%s -> %s -> %s", Long.toBinaryString(this.bits), this.boundingBox, toBase32()) : String.format("%s -> %s, bits: %d", Long.toBinaryString(this.bits), this.boundingBox, Byte.valueOf(this.significantBits));
    }

    public boolean within(@NonNull GeoHash geoHash) {
        return (this.bits & geoHash.mask()) == geoHash.bits;
    }

    @Override // java.lang.Comparable
    public int compareTo(GeoHash geoHash) {
        int i7;
        long j7 = this.bits;
        long j8 = j7 ^ Long.MIN_VALUE;
        long j9 = j7 ^ Long.MIN_VALUE;
        if (j8 < j9) {
            i7 = -1;
        } else {
            i7 = j8 == j9 ? 0 : 1;
        }
        if (i7 != 0) {
            return i7;
        }
        long j10 = this.significantBits;
        long j11 = geoHash.significantBits;
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    @NonNull
    public GeoHash next() {
        return next(1);
    }

    private GeoHash(double d7, double d8, int i7) {
        this.point = new WGS84Point(d7, d8);
        int iMin = Math.min(i7, 64);
        double[] dArr = {-90.0d, 90.0d};
        double[] dArr2 = {-180.0d, 180.0d};
        boolean z6 = true;
        while (this.significantBits < iMin) {
            if (z6) {
                divideRangeEncode(d8, dArr2);
            } else {
                divideRangeEncode(d7, dArr);
            }
            z6 = !z6;
        }
        setBoundingBox(this, dArr, dArr2);
        this.bits <<= 64 - iMin;
    }
}
