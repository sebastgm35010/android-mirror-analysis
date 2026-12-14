package com.huawei.hms.scankit;

import android.graphics.Bitmap;
import android.util.Log;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.p.L;
import com.huawei.hms.scankit.p.Za;
import com.huawei.hms.scankit.p._a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f43924a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f43925b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f43926c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f43927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static LinkedList<L> f43928e = new LinkedList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static LinkedList<com.huawei.hms.scankit.aiscan.common.p> f43929f = new LinkedList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static LinkedList<com.huawei.hms.scankit.aiscan.common.p> f43930g = new LinkedList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f43931h;

    static {
        f43931h = !_a.f44290a || _a.f44292c;
        if (DynamicModuleInitializer.getContext() == null) {
            Log.e("ScankitDecode", "static initializer: context null");
            return;
        }
        Log.i("ScankitDecode", "static initializer: InitModuleBegin");
        z.c(DynamicModuleInitializer.getContext(), "detect.ms");
        z.d(DynamicModuleInitializer.getContext(), "anchors.bin");
        z.a(DynamicModuleInitializer.getContext(), "angle.ms");
        z.b(DynamicModuleInitializer.getContext(), "corner.ms");
        Log.i("ScankitDecode", "static initializer: InitModuleEnd");
    }

    public static com.huawei.hms.scankit.aiscan.common.x a(List<BarcodeFormat> list, m mVar) {
        if (list.size() > 0) {
            return mVar.d(list, null);
        }
        return null;
    }

    public static com.huawei.hms.scankit.aiscan.common.x[] b(Bitmap bitmap, E e7) {
        byte[] bArrB;
        try {
            e7.f43591a = bitmap.getWidth();
            int height = bitmap.getHeight();
            e7.f43592b = height;
            int i7 = e7.f43591a;
            int[] iArr = new int[i7 * height];
            bitmap.getPixels(iArr, 0, i7, 0, 0, i7, height);
            bArrB = new com.huawei.hms.scankit.aiscan.common.s(e7.f43591a, e7.f43592b, iArr).b();
        } catch (IllegalArgumentException unused) {
            com.huawei.hms.scankit.util.a.b("exception", "IllegalArgumentException");
            bArrB = null;
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b("exception", "Exception");
            bArrB = null;
        } catch (OutOfMemoryError unused3) {
            com.huawei.hms.scankit.util.a.b("exception", "OutOfMemoryError");
            bArrB = null;
        } catch (UnsatisfiedLinkError unused4) {
            com.huawei.hms.scankit.util.a.b("exception", "UnsatisfiedLinkError");
            bArrB = null;
        } catch (UnsupportedOperationException unused5) {
            com.huawei.hms.scankit.util.a.b("exception", "UnsupportedArgumentException");
            bArrB = null;
        }
        return b(bArrB, e7);
    }

    private static com.huawei.hms.scankit.aiscan.common.m c(byte[] bArr, E e7) {
        int i7 = e7.f43591a;
        int i8 = e7.f43592b;
        if (!e7.f43594d) {
            return new com.huawei.hms.scankit.aiscan.common.r(bArr, i7, i8, 0, 0, i7, i8, false);
        }
        byte[] bArr2 = new byte[i7 * i8];
        for (int i9 = 0; i9 < i8; i9++) {
            for (int i10 = 0; i10 < i7; i10++) {
                bArr2[(((i10 * i8) + i8) - i9) - 1] = bArr[(i9 * i7) + i10];
            }
        }
        e7.f43591a = i8;
        e7.f43592b = i7;
        return new com.huawei.hms.scankit.aiscan.common.r(bArr2, i8, i7, 0, 0, i8, i7, false);
    }

    public static com.huawei.hms.scankit.aiscan.common.x[] a(Bitmap bitmap, E e7) {
        byte[] bArrB;
        try {
            e7.f43591a = bitmap.getWidth();
            int height = bitmap.getHeight();
            e7.f43592b = height;
            int i7 = e7.f43591a;
            int[] iArr = new int[i7 * height];
            bitmap.getPixels(iArr, 0, i7, 0, 0, i7, height);
            bArrB = new com.huawei.hms.scankit.aiscan.common.s(e7.f43591a, e7.f43592b, iArr).b();
        } catch (IllegalArgumentException unused) {
            com.huawei.hms.scankit.util.a.b("exception", "IllegalArgumentException");
            bArrB = null;
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b("exception", "Exception");
            bArrB = null;
        } catch (OutOfMemoryError unused3) {
            com.huawei.hms.scankit.util.a.b("exception", "OutOfMemoryError");
            bArrB = null;
        } catch (UnsatisfiedLinkError unused4) {
            com.huawei.hms.scankit.util.a.b("exception", "UnsatisfiedLinkError");
            bArrB = null;
        } catch (UnsupportedOperationException unused5) {
            com.huawei.hms.scankit.util.a.b("exception", "UnsupportedArgumentException");
            bArrB = null;
        }
        return a(bArrB, e7);
    }

    public static com.huawei.hms.scankit.aiscan.common.x[] b(byte[] bArr, E e7) {
        com.huawei.hms.scankit.aiscan.common.x[] xVarArr = new com.huawei.hms.scankit.aiscan.common.x[0];
        try {
            return a(bArr, e7, true);
        } catch (IllegalArgumentException unused) {
            com.huawei.hms.scankit.util.a.b("exception", "IllegalArgumentException");
            return xVarArr;
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b("exception", "Exception");
            return xVarArr;
        } catch (OutOfMemoryError unused3) {
            com.huawei.hms.scankit.util.a.b("exception", "OutOfMemoryError");
            return xVarArr;
        } catch (UnsatisfiedLinkError unused4) {
            com.huawei.hms.scankit.util.a.b("exception", "UnsatisfiedLinkError");
            return xVarArr;
        } catch (UnsupportedOperationException unused5) {
            com.huawei.hms.scankit.util.a.b("exception", "UnsupportedArgumentException");
            return xVarArr;
        }
    }

    public static com.huawei.hms.scankit.aiscan.common.x[] a(ByteBuffer byteBuffer, E e7) {
        return a(byteBuffer.array(), e7);
    }

    public static com.huawei.hms.scankit.aiscan.common.x[] a(byte[] bArr, E e7) {
        com.huawei.hms.scankit.aiscan.common.x[] xVarArr = new com.huawei.hms.scankit.aiscan.common.x[0];
        try {
            com.huawei.hms.scankit.aiscan.common.x[] xVarArrA = a(bArr, e7, false);
            int length = xVarArrA.length;
            int[] iArr = new int[length];
            int i7 = 0;
            int i8 = 0;
            while (i7 < xVarArrA.length) {
                int i9 = i7 + 1;
                for (int i10 = i9; i10 < xVarArrA.length; i10++) {
                    if (com.huawei.hms.scankit.aiscan.common.E.a(xVarArrA[i7].h(), xVarArrA[i10].h()) > 0.7d) {
                        iArr[i10] = 1;
                        i8++;
                    }
                }
                i7 = i9;
            }
            int length2 = xVarArrA.length - i8;
            xVarArr = new com.huawei.hms.scankit.aiscan.common.x[length2];
            for (int i11 = 0; i11 < length2; i11++) {
                int i12 = i11;
                while (i12 < length && iArr[i12] == 1) {
                    i12++;
                }
                xVarArr[i11] = xVarArrA[i12];
            }
        } catch (IllegalArgumentException unused) {
            com.huawei.hms.scankit.util.a.b("exception", "IllegalArgumentException");
        } catch (Exception unused2) {
            com.huawei.hms.scankit.util.a.b("exception", "Exception");
        } catch (OutOfMemoryError unused3) {
            com.huawei.hms.scankit.util.a.b("exception", "OutOfMemoryError");
        } catch (UnsatisfiedLinkError unused4) {
            com.huawei.hms.scankit.util.a.b("exception", "UnsatisfiedLinkError");
        } catch (UnsupportedOperationException unused5) {
            com.huawei.hms.scankit.util.a.b("exception", "UnsupportedArgumentException");
        }
        return xVarArr;
    }

    public static com.huawei.hms.scankit.aiscan.common.x[] b(com.huawei.hms.scankit.aiscan.common.m mVar, E e7) {
        boolean zB;
        com.huawei.hms.scankit.aiscan.common.x xVar;
        com.huawei.hms.scankit.util.a.c("ScankitDecode", "scankit mode:FULLSDK20800300");
        _a.a(e7);
        List<L> arrayList = new ArrayList<>();
        if (e7.f43591a >= 30 && e7.f43592b >= 30 && mVar != null) {
            List<List<BarcodeFormat>> listA = Za.a(e7.f43593c);
            List<BarcodeFormat> list = listA.get(0);
            List<BarcodeFormat> list2 = listA.get(1);
            List<BarcodeFormat> list3 = listA.get(2);
            List<BarcodeFormat> list4 = listA.get(3);
            List<BarcodeFormat> list5 = listA.get(4);
            m mVar2 = new m(mVar);
            com.huawei.hms.scankit.aiscan.common.x xVarA = null;
            com.huawei.hms.scankit.aiscan.common.x xVarA2 = (!f43924a || f43926c) ? null : a(list, mVar2);
            if (a(xVarA2)) {
                arrayList = mVar2.a(0, _a.f44302m);
            }
            if (arrayList.size() > 0) {
                xVarA2 = b(arrayList, mVar2, listA);
            } else if (_a.f44292c || !_a.f44290a || _a.f44291b) {
                if (a(xVarA2) && list3.size() > 0) {
                    xVarA2 = mVar2.c(list3, null);
                }
                if (a(xVarA2) && list2.size() > 0 && f43931h) {
                    xVarA2 = mVar2.a(list2, (L) null);
                }
                if (a(xVarA2) && list5.size() > 0) {
                    xVarA2 = mVar2.b(list5, null);
                }
                if (a(xVarA2) && list4.size() > 0) {
                    xVarA2 = mVar2.b(list4, null);
                }
            }
            boolean z6 = (f43924a || !f43925b || f43926c) ? false : true;
            if (e7.f43595e && a(xVarA2) && z6) {
                xVarA2 = a(list, mVar2);
                f43925b = false;
            }
            float fMax = 1.0f;
            if (_a.f44292c) {
                zB = false;
                xVar = null;
            } else {
                zB = mVar2.b();
                int i7 = _a.f44296g - 1;
                if (i7 <= 0) {
                    i7 = 0;
                }
                _a.f44296g = i7;
                if (arrayList.size() > 0) {
                    zB = zB || mVar2.a(arrayList);
                }
                if (zB && mVar2.a(mVar2.a()) < 20.0f) {
                    zB = false;
                }
                if (mVar2.e() > 0.0f) {
                    fMax = Math.max(1.0f, mVar2.e());
                } else {
                    fMax = Math.max(1.0f, Math.max(mVar2.c(), mVar2.d()));
                }
                com.huawei.hms.scankit.aiscan.common.x xVarA3 = m.a(arrayList, mVar2);
                xVarA = m.a(mVar2);
                xVar = xVarA3;
            }
            if (xVarA != null && xVarA.f() == -2) {
                f43927d++;
            } else {
                f43927d = 0;
            }
            if (xVarA2 != null && xVarA2.i() != null) {
                com.huawei.hms.scankit.util.a.c("ScankitDecode", "ScanCode successful");
                f43927d = 0;
                return new com.huawei.hms.scankit.aiscan.common.x[]{xVarA2};
            }
            if (zB) {
                com.huawei.hms.scankit.util.a.c("ScankitDecode", "ScanCode need zoom");
                com.huawei.hms.scankit.aiscan.common.x xVar2 = new com.huawei.hms.scankit.aiscan.common.x(fMax);
                xVar2.b(true);
                f43927d = 0;
                return new com.huawei.hms.scankit.aiscan.common.x[]{xVar2};
            }
            if (arrayList.size() > 0 && xVar != null) {
                com.huawei.hms.scankit.util.a.c("ScankitDecode", "ScanCode need exposure");
                f43927d = 0;
                return new com.huawei.hms.scankit.aiscan.common.x[]{xVar};
            }
            if (xVarA != null && f43927d == 3) {
                xVarA.a(true);
                xVarA.a(-1);
                com.huawei.hms.scankit.util.a.c("ScankitDecode", "ScanCode need globalexposure");
                f43927d = 0;
                return new com.huawei.hms.scankit.aiscan.common.x[]{xVarA};
            }
            com.huawei.hms.scankit.util.a.c("ScankitDecode", "ScanCode null");
            return new com.huawei.hms.scankit.aiscan.common.x[0];
        }
        throw new IllegalArgumentException("widthOrHeight is Illeagle");
    }

    public static com.huawei.hms.scankit.aiscan.common.x[] a(com.huawei.hms.scankit.aiscan.common.m mVar, E e7) {
        com.huawei.hms.scankit.aiscan.common.x xVarA;
        List arrayList = new ArrayList();
        _a.a(e7);
        _a.a(1);
        if (e7.f43591a >= 30 && e7.f43592b >= 30 && mVar != null) {
            List<List<BarcodeFormat>> listA = Za.a(e7.f43593c);
            List<BarcodeFormat> list = listA.get(0);
            List<BarcodeFormat> list2 = listA.get(1);
            List<BarcodeFormat> list3 = listA.get(2);
            List<BarcodeFormat> list4 = listA.get(3);
            m mVar2 = new m(mVar);
            List<L> listA2 = mVar2.a(1, _a.f44302m);
            if (listA2.size() > 0) {
                arrayList = a(listA2, mVar2, listA);
            } else if ((_a.f44292c || !_a.f44290a) && (xVarA = a(mVar2, list, list2, list3, list4)) != null && xVarA.i() != null) {
                arrayList.add(xVarA);
            }
            List<com.huawei.hms.scankit.aiscan.common.x> listA3 = com.huawei.hms.scankit.aiscan.common.E.a(arrayList);
            if (listA3.size() > 0) {
                return (com.huawei.hms.scankit.aiscan.common.x[]) listA3.toArray(new com.huawei.hms.scankit.aiscan.common.x[0]);
            }
            return new com.huawei.hms.scankit.aiscan.common.x[0];
        }
        throw new IllegalArgumentException("width or Height is Illeagle");
    }

    private static com.huawei.hms.scankit.aiscan.common.x a(m mVar, List<BarcodeFormat> list, List<BarcodeFormat> list2, List<BarcodeFormat> list3, List<BarcodeFormat> list4) {
        com.huawei.hms.scankit.aiscan.common.x xVarE = list.size() > 0 ? mVar.e(list, null) : null;
        if (a(xVarE) && list3.size() > 0) {
            xVarE = mVar.c(list3, null);
        }
        if (a(xVarE) && list2.size() > 0 && f43931h) {
            xVarE = mVar.a(list2, (L) null);
        }
        return (!a(xVarE) || list4.size() <= 0) ? xVarE : mVar.b(list4, null);
    }

    public static List<com.huawei.hms.scankit.aiscan.common.x> a(List<L> list, m mVar, List<List<BarcodeFormat>> list2) {
        com.huawei.hms.scankit.aiscan.common.x xVarF;
        List<BarcodeFormat> list3 = list2.get(0);
        List<BarcodeFormat> list4 = list2.get(1);
        List<BarcodeFormat> list5 = list2.get(2);
        List<BarcodeFormat> list6 = list2.get(3);
        List<BarcodeFormat> list7 = list2.get(4);
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (true) {
            com.huawei.hms.scankit.aiscan.common.x xVarA = null;
            if (i7 >= list.size()) {
                break;
            }
            mVar.f43940i.a();
            L l6 = list.get(i7);
            boolean z6 = l6.g() == 5.0f;
            boolean z7 = l6.g() == 1.0f;
            boolean z8 = l6.g() == 3.0f;
            boolean z9 = l6.g() == 2.0f;
            boolean z10 = l6.g() == 4.0f;
            if (_a.f44291b) {
                z6 = l6.g() == 1.0f;
                z7 = l6.g() == 2.0f;
                z8 = l6.g() == 2.0f;
                z10 = l6.g() == 1.0f;
                z9 = l6.g() == 2.0f;
            }
            mVar.a(l6);
            if (a((com.huawei.hms.scankit.aiscan.common.x) null) && list3.size() > 0 && z7) {
                xVarA = mVar.d(list3, l6);
            }
            if (a(xVarA) && list6.size() > 0 && z8) {
                xVarA = mVar.b(list6, l6);
            }
            if (a(xVarA) && list5.size() > 0 && z10) {
                xVarA = mVar.c(list5, l6);
            }
            if (a(xVarA) && list7.size() > 0 && z9) {
                xVarA = mVar.b(list7, l6);
            }
            if (a(xVarA) && list4.size() > 0 && z6) {
                xVarA = mVar.a(list4, l6);
            }
            if (xVarA != null && xVarA.i() != null) {
                arrayList.add(xVarA);
            }
            i7++;
        }
        if (arrayList.size() == 0 && list3.size() > 0 && (xVarF = mVar.f(list3, null)) != null && xVarF.i() != null) {
            arrayList.add(xVarF);
        }
        return arrayList;
    }

    public static com.huawei.hms.scankit.aiscan.common.x b(List<L> list, m mVar, List<List<BarcodeFormat>> list2) {
        List<BarcodeFormat> list3 = list2.get(0);
        List<BarcodeFormat> list4 = list2.get(1);
        List<BarcodeFormat> list5 = list2.get(2);
        List<BarcodeFormat> list6 = list2.get(3);
        List<BarcodeFormat> list7 = list2.get(4);
        com.huawei.hms.scankit.aiscan.common.x xVarA = null;
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (i7 > 0) {
                mVar.f43940i.a();
            }
            L l6 = list.get(i7);
            boolean z6 = l6.g() == 5.0f;
            boolean z7 = l6.g() == 1.0f;
            boolean z8 = l6.g() == 2.0f;
            boolean z9 = l6.g() == 3.0f;
            boolean z10 = l6.g() == 4.0f;
            if (_a.f44291b) {
                z6 = l6.g() == 1.0f;
                z7 = l6.g() == 2.0f;
                z8 = l6.g() == 2.0f;
                z9 = l6.g() == 2.0f;
                z10 = l6.g() == 1.0f;
            }
            mVar.a(l6);
            if (a(xVarA) && list3.size() > 0 && z7) {
                f43925b = true;
                xVarA = mVar.d(list3, l6);
            }
            if (a(xVarA) && list6.size() > 0 && z9) {
                xVarA = mVar.b(list6, l6);
            }
            if (a(xVarA) && list7.size() > 0 && z8) {
                xVarA = mVar.b(list7, l6);
            }
            if (a(xVarA) && list5.size() > 0 && z10) {
                xVarA = mVar.c(list5, l6);
            }
            if (a(xVarA) && list4.size() > 0 && z6) {
                xVarA = mVar.a(list4, l6);
            }
            if (xVarA != null && xVarA.i() != null) {
                break;
            }
        }
        return xVarA;
    }

    public static void a(boolean z6) {
        _a.f44290a = z6;
    }

    private static void a() {
        f43926c = false;
        f43928e = new LinkedList<>();
        f43929f = new LinkedList<>();
        f43930g = new LinkedList<>();
    }

    public static com.huawei.hms.scankit.aiscan.common.x[] a(byte[] bArr, E e7, boolean z6) {
        int i7;
        int i8;
        LinkedList linkedList = new LinkedList();
        a();
        int iMin = Math.min(e7.f43591a, e7.f43592b);
        float f7 = iMin;
        float fMax = Math.max(e7.f43591a, e7.f43592b) / f7;
        int i9 = (int) (f7 * 1.78f);
        com.huawei.hms.scankit.aiscan.common.m mVarC = c(bArr, e7);
        E e8 = new E(e7);
        if (iMin > 500 && e7.f43591a >= e7.f43592b && e7.f43595e && fMax > 3.0f) {
            f43926c = true;
            e8.f43591a = i9;
            int i10 = e7.f43591a - 1;
            while (i10 >= 0) {
                i10 -= i9;
                int i11 = i10 >= 0 ? i10 : 0;
                e8.f43598h = i11;
                e8.f43599i = 0;
                a(mVarC, i11, 0, e8);
            }
            Collections.sort(f43928e);
            com.huawei.hms.scankit.aiscan.common.x xVarA = a(mVarC, e8, linkedList, z6, true, i9);
            if (xVarA != null) {
                return new com.huawei.hms.scankit.aiscan.common.x[]{xVarA};
            }
            f43928e = new LinkedList<>();
            Collections.sort(f43929f);
            HashSet hashSet = new HashSet();
            for (com.huawei.hms.scankit.aiscan.common.p pVar : f43929f) {
                if (hashSet.add(Integer.valueOf(pVar.f43776b)) && (i8 = pVar.f43776b) >= i9 && i8 <= (e7.f43591a - 1) - i9) {
                    e8.f43591a = i9;
                    e8.f43600j = true;
                    int i12 = i8 - (i9 / 2);
                    e8.f43598h = i12;
                    e8.f43599i = 0;
                    a(mVarC, i12, 0, e8);
                }
            }
            Collections.sort(f43928e);
            com.huawei.hms.scankit.aiscan.common.x xVarA2 = a(mVarC, e8, linkedList, z6, true, i9);
            if (xVarA2 != null) {
                return new com.huawei.hms.scankit.aiscan.common.x[]{xVarA2};
            }
        } else if (iMin > 500 && e7.f43595e && fMax > 3.0f) {
            f43926c = true;
            e8.f43592b = i9;
            int i13 = e7.f43592b - 1;
            while (i13 >= 0) {
                i13 -= i9;
                int i14 = i13 >= 0 ? i13 : 0;
                e8.f43598h = 0;
                e8.f43599i = i14;
                a(mVarC, 0, i14, e8);
            }
            Collections.sort(f43928e);
            com.huawei.hms.scankit.aiscan.common.x xVarA3 = a(mVarC, e7, linkedList, z6, false, i9);
            if (xVarA3 != null) {
                return new com.huawei.hms.scankit.aiscan.common.x[]{xVarA3};
            }
            f43928e = new LinkedList<>();
            Collections.sort(f43930g);
            HashSet hashSet2 = new HashSet();
            for (com.huawei.hms.scankit.aiscan.common.p pVar2 : f43930g) {
                if (hashSet2.add(Integer.valueOf(pVar2.f43776b)) && (i7 = pVar2.f43776b) >= i9 && i7 <= (e7.f43592b - 1) - i9) {
                    int i15 = i7 - (i9 / 2);
                    e8.f43592b = i9;
                    e8.f43600j = true;
                    e8.f43598h = 0;
                    e8.f43599i = i15;
                    a(mVarC, 0, i15, e8);
                }
            }
            Collections.sort(f43928e);
            com.huawei.hms.scankit.aiscan.common.x xVarA4 = a(mVarC, e7, linkedList, z6, false, i9);
            if (xVarA4 != null) {
                return new com.huawei.hms.scankit.aiscan.common.x[]{xVarA4};
            }
        } else {
            f43926c = false;
            if (z6) {
                return b(mVarC, e7);
            }
            return a(mVarC, e7);
        }
        com.huawei.hms.scankit.aiscan.common.x[] xVarArr = new com.huawei.hms.scankit.aiscan.common.x[linkedList.size()];
        linkedList.toArray(xVarArr);
        return xVarArr;
    }

    private static void a(com.huawei.hms.scankit.aiscan.common.m mVar, int i7, int i8, E e7) {
        _a.a(e7);
        byte[] bArrB = mVar.a(i7, i8, e7.f43591a, e7.f43592b).b();
        int i9 = e7.f43591a;
        int i10 = e7.f43592b;
        List<L> listA = new m(new com.huawei.hms.scankit.aiscan.common.r(bArrB, i9, i10, 0, 0, i9, i10, false)).a(0, _a.f44302m);
        if (!e7.f43600j) {
            a(listA, e7);
        }
        for (L l6 : listA) {
            l6.a(e7.f43598h, e7.f43599i);
            f43928e.offer(l6);
        }
    }

    private static com.huawei.hms.scankit.aiscan.common.x a(com.huawei.hms.scankit.aiscan.common.m mVar, E e7, LinkedList<com.huawei.hms.scankit.aiscan.common.x> linkedList, boolean z6, boolean z7, int i7) {
        m mVar2 = new m(mVar);
        List<List<BarcodeFormat>> listA = Za.a(e7.f43593c);
        if (z6) {
            com.huawei.hms.scankit.aiscan.common.x xVarB = b(f43928e, mVar2, listA);
            if (xVarB == null || xVarB.i() == null) {
                return null;
            }
            return xVarB;
        }
        Iterator<com.huawei.hms.scankit.aiscan.common.x> it = a(f43928e, mVar2, listA).iterator();
        while (it.hasNext()) {
            linkedList.offer(it.next());
        }
        return null;
    }

    private static void a(List<L> list, E e7) {
        for (L l6 : list) {
            if (l6.d() < e7.f43591a * 0.1f) {
                f43929f.offer(new com.huawei.hms.scankit.aiscan.common.p(l6, e7.f43598h));
            } else {
                float fD = l6.d() + l6.f();
                int i7 = e7.f43591a;
                if (fD > i7 * 0.9f) {
                    f43929f.offer(new com.huawei.hms.scankit.aiscan.common.p(l6, e7.f43598h + i7));
                }
            }
            if (l6.e() < e7.f43592b * 0.1f) {
                f43930g.offer(new com.huawei.hms.scankit.aiscan.common.p(l6, e7.f43599i));
            } else {
                float fE = l6.e() + l6.c();
                int i8 = e7.f43592b;
                if (fE > i8 * 0.9f) {
                    f43930g.offer(new com.huawei.hms.scankit.aiscan.common.p(l6, e7.f43599i + i8));
                }
            }
        }
    }

    private static boolean a(com.huawei.hms.scankit.aiscan.common.x xVar) {
        return xVar == null || xVar.i() == null;
    }
}
