package no.nordicsemi.android.support.v18.scanner;

import android.os.ParcelUuid;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f58945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f58946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f58947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f58948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f58949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f58950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f58951g;

    private n(List list, SparseArray sparseArray, Map map, int i7, int i8, String str, byte[] bArr) {
        this.f58946b = list;
        this.f58947c = sparseArray;
        this.f58948d = map;
        this.f58950f = str;
        this.f58945a = i7;
        this.f58949e = i8;
        this.f58951g = bArr;
    }

    private static byte[] a(byte[] bArr, int i7, int i8) {
        byte[] bArr2 = new byte[i8];
        System.arraycopy(bArr, i7, bArr2, 0, i8);
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:40:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b3 A[Catch: Exception -> 0x00ce, TryCatch #0 {Exception -> 0x00ce, blocks: (B:6:0x0010, B:8:0x0013, B:11:0x001e, B:17:0x0034, B:46:0x00bb, B:19:0x0039, B:20:0x003d, B:22:0x004a, B:23:0x004f, B:25:0x0058, B:26:0x005d, B:28:0x0064, B:29:0x0069, B:30:0x006d, B:32:0x0077, B:34:0x008c, B:35:0x0091, B:42:0x00a1, B:44:0x00b3, B:45:0x00b8, B:47:0x00bf), top: B:51:0x0010 }] */
    static n g(byte[] bArr) {
        int i7;
        if (bArr == null) {
            return null;
        }
        int i8 = 0;
        HashMap map = null;
        String str = null;
        int i9 = -1;
        byte b7 = -2147483648;
        ArrayList arrayList = null;
        SparseArray sparseArray = null;
        while (i8 < bArr.length) {
            try {
                int i10 = i8 + 1;
                int i11 = bArr[i8] & 255;
                if (i11 == 0) {
                    return new n(arrayList, sparseArray, map, i9, b7, str, bArr);
                }
                int i12 = i11 - 1;
                int i13 = i8 + 2;
                int i14 = bArr[i10] & 255;
                if (i14 == 22) {
                    if (i14 == 32) {
                        i7 = 4;
                    } else if (i14 == 33) {
                        i7 = 16;
                    } else {
                        i7 = 2;
                    }
                    ParcelUuid parcelUuidA = j.a(a(bArr, i13, i7));
                    byte[] bArrA = a(bArr, i13 + i7, i12 - i7);
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(parcelUuidA, bArrA);
                } else if (i14 == 255) {
                    int i15 = ((bArr[i8 + 3] & 255) << 8) + (255 & bArr[i13]);
                    byte[] bArrA2 = a(bArr, i8 + 4, i11 - 3);
                    if (sparseArray == null) {
                        sparseArray = new SparseArray();
                    }
                    sparseArray.put(i15, bArrA2);
                } else if (i14 != 32 && i14 != 33) {
                    switch (i14) {
                        case 1:
                            i9 = bArr[i13] & 255;
                            break;
                        case 2:
                        case 3:
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            h(bArr, i13, i12, 2, arrayList);
                            break;
                        case 4:
                        case 5:
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            h(bArr, i13, i12, 4, arrayList);
                            break;
                        case 6:
                        case 7:
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            h(bArr, i13, i12, 16, arrayList);
                            break;
                        case 8:
                        case 9:
                            str = new String(a(bArr, i13, i12));
                            break;
                        case 10:
                            b7 = bArr[i13];
                            break;
                    }
                } else {
                    if (i14 == 32) {
                        i7 = 4;
                    } else if (i14 == 33) {
                        i7 = 16;
                    } else {
                        i7 = 2;
                    }
                    ParcelUuid parcelUuidA2 = j.a(a(bArr, i13, i7));
                    byte[] bArrA3 = a(bArr, i13 + i7, i12 - i7);
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(parcelUuidA2, bArrA3);
                }
                i8 = i13 + i12;
            } catch (Exception unused) {
                Log.e("ScanRecord", "unable to parse scan record: " + Arrays.toString(bArr));
                return new n(null, null, null, -1, Integer.MIN_VALUE, null, bArr);
            }
        }
        return new n(arrayList, sparseArray, map, i9, b7, str, bArr);
    }

    private static int h(byte[] bArr, int i7, int i8, int i9, List list) {
        while (i8 > 0) {
            list.add(j.a(a(bArr, i7, i9)));
            i8 -= i9;
            i7 += i9;
        }
        return i7;
    }

    public byte[] b() {
        return this.f58951g;
    }

    public String c() {
        return this.f58950f;
    }

    public byte[] d(int i7) {
        SparseArray sparseArray = this.f58947c;
        if (sparseArray == null) {
            return null;
        }
        return (byte[]) sparseArray.get(i7);
    }

    public byte[] e(ParcelUuid parcelUuid) {
        Map map;
        if (parcelUuid == null || (map = this.f58948d) == null) {
            return null;
        }
        return (byte[]) map.get(parcelUuid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f58951g, ((n) obj).f58951g);
    }

    public List f() {
        return this.f58946b;
    }

    public String toString() {
        return "ScanRecord [advertiseFlags=" + this.f58945a + ", serviceUuids=" + this.f58946b + ", manufacturerSpecificData=" + i.a(this.f58947c) + ", serviceData=" + i.b(this.f58948d) + ", txPowerLevel=" + this.f58949e + ", deviceName=" + this.f58950f + "]";
    }
}
