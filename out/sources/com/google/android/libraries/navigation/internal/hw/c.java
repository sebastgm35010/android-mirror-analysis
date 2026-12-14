package com.google.android.libraries.navigation.internal.hw;

import android.app.Application;
import androidx.work.WorkRequest;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import j$.time.Duration;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f26074c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.hw.c");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Duration f26075d = Duration.ofMillis(200);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f26076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f26077b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final bm.a f26078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vt.a f26079f;

    public c(Application application, com.google.android.libraries.navigation.internal.vt.a aVar) {
        String strReplaceAll = application.getString(com.google.android.libraries.navigation.internal.f.h.f24294n).replaceAll("[^\\x00-\\x7F]", "");
        this.f26076a = application;
        this.f26079f = aVar;
        if (DirectionsCriteria.IMPERIAL.equalsIgnoreCase(strReplaceAll)) {
            this.f26078e = bm.a.MILES;
        } else if ("imperial_yards".equalsIgnoreCase(strReplaceAll)) {
            this.f26078e = bm.a.MILES_YARDS;
        } else {
            this.f26078e = bm.a.KILOMETERS;
        }
        this.f26077b = new m(application.getResources());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public static bm.a e(com.google.android.libraries.navigation.internal.vt.a aVar) {
        try {
            bm.a aVar2 = (bm.a) aVar.a().get(f26075d.toMillis(), TimeUnit.MILLISECONDS);
            if (aVar2 == null || aVar2 == bm.a.REGIONAL) {
                return null;
            }
            return aVar2;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException | TimeoutException unused2) {
            return null;
        }
    }

    public static int f(int i7) {
        if (Math.abs(i7) >= 1000) {
            return i7 < 0 ? 1 : 3;
        }
        return 2;
    }

    private static int i(long j7, int i7) {
        return (int) ((((j7 << 8) + ((long) (i7 << 7))) / ((long) i7)) >> 8);
    }

    private static int j(int i7, int i8) {
        return ((i7 + (i8 >> 1)) / i8) * i8;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    private static i k(int i7, bm.a aVar, boolean z6) {
        h hVar;
        long j7 = ((long) i7) * 32808;
        int i8 = 1000;
        if (aVar == bm.a.MILES_YARDS && j7 < 5020000) {
            long j8 = j7 / 3;
            int i9 = ((int) j8) / 10000;
            if (j8 - (((long) i9) * WorkRequest.MIN_BACKOFF_MILLIS) >= 5000) {
                i9++;
            }
            i8 = 1000 * j(i9, 10);
            hVar = h.YARDS;
        } else if (aVar == bm.a.MILES && j7 < 5020000) {
            int i10 = ((int) j7) / 10000;
            if (j7 - (((long) i10) * WorkRequest.MIN_BACKOFF_MILLIS) >= 5000) {
                i10++;
            }
            i8 = 1000 * j(i10, 50);
            hVar = h.FEET;
        } else if (j7 < 50160000) {
            i8 = i(j7, 5280000) * 100;
            hVar = h.MILES_P1;
        } else if (j7 <= 52800000) {
            hVar = h.MILES_P1;
        } else {
            long j9 = j7 / 52800000;
            long j10 = j7 % 52800000;
            long j11 = 0;
            if (j9 < 10 || j10 < 26400000) {
                long jI = i(j10, 5280000);
                if (jI == 10) {
                    j9++;
                } else {
                    j11 = jI;
                }
            } else {
                j9++;
            }
            long j12 = j9 * 1000;
            if (j9 >= 10) {
                hVar = h.MILES;
            } else {
                hVar = h.MILES_P1;
                j12 += j11 * 100;
            }
            i8 = (int) j12;
        }
        return new a(hVar, i8, i7);
    }

    public final i a(int i7, bm.a aVar, boolean z6) {
        int i8;
        int i9;
        h hVar;
        bm.a aVarB = b(aVar);
        if (i7 < 0) {
            return null;
        }
        bm.a aVar2 = bm.a.KILOMETERS;
        int iOrdinal = aVarB.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return k(i7, bm.a.MILES, true);
            }
            if (iOrdinal != 2) {
                return null;
            }
            return k(i7, bm.a.MILES_YARDS, true);
        }
        if (i7 < 975) {
            i7 = j(i7, i7 >= 300 ? 50 : 10);
            i8 = i7 * 1000;
            hVar = h.METERS;
        } else {
            i8 = 1000;
            if (i7 <= 1000) {
                hVar = h.KILOMETERS_P1;
            } else {
                String string = Integer.toString(i7);
                int length = string.length() - 3;
                int i10 = 0;
                int i11 = Integer.parseInt(string.substring(0, length));
                int i12 = Integer.parseInt(string.substring(length));
                if ((i11 < 10 || i12 < 500) && (i9 = i(i12, 100)) != 10) {
                    i10 = i9;
                } else {
                    i11++;
                }
                if (i11 >= 10) {
                    i8 = 1000 * i11;
                    hVar = h.KILOMETERS;
                } else {
                    i8 = (i11 * 1000) + (i10 * 100);
                    hVar = h.KILOMETERS_P1;
                }
            }
        }
        return new a(hVar, i8, i7);
    }

    public final bm.a b(bm.a aVar) {
        bm.a aVar2;
        bm.a aVarE = e(this.f26079f);
        if (aVarE != null) {
            return aVarE;
        }
        if (aVar != null) {
            return (aVar == bm.a.MILES && (aVar2 = this.f26078e) == bm.a.MILES_YARDS) ? aVar2 : aVar;
        }
        return this.f26078e;
    }

    public final CharSequence c(i iVar, boolean z6, m.a aVar, m.a aVar2) {
        int i7;
        if (iVar == null) {
            return "";
        }
        m mVar = this.f26077b;
        bm.a aVar3 = bm.a.KILOMETERS;
        h hVar = ((a) iVar).f26069a;
        switch (hVar) {
            case METERS:
                i7 = !z6 ? com.google.android.libraries.navigation.internal.f.h.f24291k : com.google.android.libraries.navigation.internal.f.h.f24290j;
                break;
            case KILOMETERS:
            case KILOMETERS_P1:
                i7 = !z6 ? com.google.android.libraries.navigation.internal.f.h.f24289i : com.google.android.libraries.navigation.internal.f.h.f24288h;
                break;
            case MILES:
            case MILES_P1:
                i7 = !z6 ? com.google.android.libraries.navigation.internal.f.h.f24293m : com.google.android.libraries.navigation.internal.f.h.f24292l;
                break;
            case YARDS:
                i7 = !z6 ? com.google.android.libraries.navigation.internal.f.h.f24296p : com.google.android.libraries.navigation.internal.f.h.f24295o;
                break;
            case FEET:
                i7 = !z6 ? com.google.android.libraries.navigation.internal.f.h.f24287g : com.google.android.libraries.navigation.internal.f.h.f24286f;
                break;
            default:
                ((com.google.android.libraries.navigation.internal.ye.h) f26074c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(621)).s("Unknown RoundedDistance.Units: %s", hVar);
                i7 = com.google.android.libraries.navigation.internal.f.h.f24290j;
                break;
        }
        k kVarE = mVar.e(i7);
        if (aVar2 != null) {
            m.a aVar4 = kVarE.f26096a;
            aVar4.b(aVar2);
            kVarE.f26096a = aVar4;
        }
        if (aVar != null) {
            l lVar = new l(iVar.d());
            lVar.d(aVar);
            kVarE.a(lVar);
        } else {
            kVarE.a(iVar.d());
        }
        return kVarE.b();
    }

    public final String d(int i7, bm.a aVar, boolean z6, boolean z7) {
        return c(a(i7, aVar, true), z7, null, null).toString();
    }

    public final CharSequence g(int i7, bm.a aVar, m.a aVar2, m.a aVar3) {
        return c(a(i7, aVar, true), true, aVar2, aVar3);
    }

    public final String h(bm bmVar) {
        i iVarA;
        bm.a aVarB;
        int i7 = bmVar.f13467b;
        if ((i7 & 1) != 0) {
            if ((i7 & 4) != 0) {
                aVarB = bm.a.b(bmVar.f13469d);
                if (aVarB == null) {
                    aVarB = bm.a.REGIONAL;
                }
            } else {
                aVarB = null;
            }
            iVarA = a(bmVar.f13468c, aVarB, true);
        } else {
            iVarA = null;
        }
        return c(iVarA, true, null, null).toString();
    }
}
