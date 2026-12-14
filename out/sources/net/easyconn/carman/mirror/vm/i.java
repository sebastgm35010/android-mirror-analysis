package net.easyconn.carman.mirror.vm;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import java.math.BigDecimal;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f56175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f56176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigDecimal f56177c;

    public interface b {
        void a(String str, c cVar, BigDecimal bigDecimal);
    }

    public enum c {
        RESOLUTION_TYPE_FULL_SCREEN("0:0", "全屏"),
        RESOLUTION_TYPE_3X4("3:4", "3:4"),
        RESOLUTION_TYPE_4X3("4:3", "4:3"),
        RESOLUTION_TYPE_16X9("16:9", "16:9"),
        RESOLUTION_TYPE_2X1("2:1", "2:1"),
        RESOLUTION_TYPE_DEFAULT("0:0", "全屏");

        private final String describe;
        private final String ratio;

        c(String str, String str2) {
            this.ratio = str;
            this.describe = str2;
        }

        public String k() {
            return this.describe;
        }

        public String l() {
            return this.ratio;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "ResolutionType(" + this.ratio + " ," + this.describe + ")";
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final i f56178a = new i();
    }

    private c b(String str) {
        if (str == null) {
            return c.RESOLUTION_TYPE_FULL_SCREEN;
        }
        c cVar = c.RESOLUTION_TYPE_4X3;
        if (TextUtils.equals(str, cVar.ratio)) {
            return cVar;
        }
        c cVar2 = c.RESOLUTION_TYPE_3X4;
        if (TextUtils.equals(str, cVar2.ratio)) {
            return cVar2;
        }
        c cVar3 = c.RESOLUTION_TYPE_16X9;
        if (TextUtils.equals(str, cVar3.ratio)) {
            return cVar3;
        }
        c cVar4 = c.RESOLUTION_TYPE_2X1;
        return TextUtils.equals(str, cVar4.ratio) ? cVar4 : c.RESOLUTION_TYPE_FULL_SCREEN;
    }

    public static i c() {
        return d.f56178a;
    }

    public void a(String str) {
        L.d("Vm2DpiResolutionManager", "clearData: packageName=" + str + " , result= " + h.d().getWritableDatabase().delete("dynamic_dpi_resolution", h.f56170f0 + " = ? ", new String[]{str}));
    }

    public BigDecimal d() {
        return this.f56177c;
    }

    public c e() {
        return this.f56176b;
    }

    public void f(String str, BigDecimal bigDecimal) throws Throwable {
        L.d("Vm2DpiResolutionManager", "modifyDpi: packageName=" + str + " ,dpiRatio=" + bigDecimal);
        String string = bigDecimal.toString();
        ContentValues contentValues = new ContentValues();
        contentValues.put(h.f56171g0, string);
        int iUpdate = h.d().getWritableDatabase().update("dynamic_dpi_resolution", contentValues, h.f56170f0 + " = ? ", new String[]{str});
        if (iUpdate == 0) {
            contentValues.put(h.f56170f0, str);
            contentValues.put(h.f56172h0, c.RESOLUTION_TYPE_FULL_SCREEN.l());
            L.d("Vm2DpiResolutionManager", "modifyDpi: insert finished: rowId=" + h.d().getWritableDatabase().insert("dynamic_dpi_resolution", null, contentValues));
        } else {
            L.d("Vm2DpiResolutionManager", "modifyDpi: update finished: rowsAffected=" + iUpdate);
        }
        h(str);
    }

    public void g(String str, c cVar) {
        L.d("Vm2DpiResolutionManager", "modifyResolution: packageName=" + str + " ,resolutionType=" + cVar);
        ContentValues contentValues = new ContentValues();
        contentValues.put(h.f56172h0, cVar.ratio);
        int iUpdate = h.d().getWritableDatabase().update("dynamic_dpi_resolution", contentValues, h.f56170f0 + " = ? ", new String[]{str});
        if (iUpdate != 0) {
            L.d("Vm2DpiResolutionManager", "modifyResolution: update finished: rowsAffected=" + iUpdate);
            return;
        }
        contentValues.put(h.f56170f0, str);
        contentValues.put(h.f56171g0, "1");
        L.d("Vm2DpiResolutionManager", "modifyResolution: insert finished: rowId=" + h.d().getWritableDatabase().insert("dynamic_dpi_resolution", null, contentValues));
    }

    /* JADX WARN: Code duplicated, block: B:56:0x014b  */
    public void h(String str) throws Throwable {
        Cursor cursor;
        L.d("Vm2DpiResolutionManager", "queryResolutionAndDpi: " + str);
        try {
            Cursor cursorQuery = h.d().getWritableDatabase().query("dynamic_dpi_resolution", new String[]{h.f56171g0, h.f56172h0}, h.f56170f0 + " = ? ", new String[]{str}, null, null, null);
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("queryResolutionAndDpi: cursor.getCount()=");
                sb.append(cursorQuery == null ? null : Integer.valueOf(cursorQuery.getCount()));
                L.d("Vm2DpiResolutionManager", sb.toString());
                if (cursorQuery == null || cursorQuery.getCount() <= 0) {
                    c cVarB = c.RESOLUTION_TYPE_FULL_SCREEN;
                    BigDecimal bigDecimal = new BigDecimal("1");
                    for (WhiteAndBlackAppListResponse.AppListBean appListBean : VM2AppApi.f56023d.f()) {
                        if (appListBean.getPackageName().equals(str)) {
                            cVarB = b(appListBean.getDisplay_scale());
                            bigDecimal = new BigDecimal(appListBean.getDisplay_dpi() == null ? "1" : appListBean.getDisplay_dpi());
                        }
                    }
                    k(cVarB);
                    j(bigDecimal);
                    b bVar = this.f56175a;
                    if (bVar != null) {
                        bVar.a(str, cVarB, bigDecimal);
                    }
                } else {
                    cursorQuery.moveToFirst();
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    BigDecimal bigDecimal2 = new BigDecimal(string);
                    c cVar = c.RESOLUTION_TYPE_FULL_SCREEN;
                    c cVar2 = c.RESOLUTION_TYPE_4X3;
                    if (TextUtils.equals(string2, cVar2.ratio)) {
                        cVar = cVar2;
                    } else {
                        cVar2 = c.RESOLUTION_TYPE_3X4;
                        if (!TextUtils.equals(string2, cVar2.ratio)) {
                            cVar2 = c.RESOLUTION_TYPE_16X9;
                            if (!TextUtils.equals(string2, cVar2.ratio)) {
                                cVar2 = c.RESOLUTION_TYPE_2X1;
                                if (TextUtils.equals(string2, cVar2.ratio)) {
                                }
                            }
                        }
                        cVar = cVar2;
                    }
                    k(cVar);
                    j(bigDecimal2);
                    b bVar2 = this.f56175a;
                    if (bVar2 != null) {
                        bVar2.a(str, cVar, bigDecimal2);
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e7) {
                e = e7;
                cursor = cursorQuery;
                try {
                    L.e("Vm2DpiResolutionManager", "queryResolutionAndDpi: " + e);
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Exception e8) {
            e = e8;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    public void i(b bVar) {
        this.f56175a = bVar;
        L.d("Vm2DpiResolutionManager", "setCallback: " + bVar);
    }

    public void j(BigDecimal bigDecimal) {
        L.d("Vm2DpiResolutionManager", "setmDpiRatio: " + bigDecimal);
        this.f56177c = bigDecimal;
    }

    public void k(c cVar) {
        L.d("Vm2DpiResolutionManager", "setmResolutionType: " + cVar);
        this.f56176b = cVar;
    }

    private i() {
        this.f56176b = c.RESOLUTION_TYPE_FULL_SCREEN;
        this.f56177c = new BigDecimal("1");
    }
}
