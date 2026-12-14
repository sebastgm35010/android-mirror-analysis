package net.easyconn.carman.common.ftp;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import j4.d0;
import j4.e0;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import l2.c0;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.api.CheckUpdateBatchOta;
import net.easyconn.carman.common.httpapi.api.UpdateReport;
import net.easyconn.carman.common.httpapi.model.CheckUpdateOtaRequestData;
import net.easyconn.carman.common.httpapi.model.CheckUpdateOtaUpdateData;
import net.easyconn.carman.common.httpapi.request.CheckUpdateBatchOtaRequest;
import net.easyconn.carman.common.httpapi.request.UpdateReportRequest;
import net.easyconn.carman.common.httpapi.response.CheckUpdateBatchOtaResponse;
import net.easyconn.carman.common.httpapi.response.UpdateReportResponse;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static p f54965k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MirrorOtaTransferDialog f54966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MirrorOtaTransferDialog f54967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MirrorStandardDialog f54968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MirrorStandardDialog f54969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MirrorStandardDialog f54970e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MirrorStandardDialog f54971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Vector f54972g = new Vector();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Vector f54973h = new Vector();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f54974i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l f54975j;

    class a implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f54976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f54977b;

        a(Context context, String str) {
            this.f54976a = context;
            this.f54977b = str;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(UpdateReportResponse updateReportResponse, String str) {
            p.this.A(this.f54976a, this.f54977b);
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
        }
    }

    class b implements HttpApiBase.JsonHttpResponseListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f54979a;

        b(m mVar) {
            this.f54979a = mVar;
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void onSuccess(CheckUpdateBatchOtaResponse checkUpdateBatchOtaResponse, String str) {
            CheckUpdateBatchOtaResponse.CheckUpdateBatchOtaData data;
            List<CheckUpdateOtaUpdateData> listP0 = p.this.p0((checkUpdateBatchOtaResponse == null || (data = checkUpdateBatchOtaResponse.getData()) == null) ? null : data.getHasUpdateItems());
            if (listP0 == null || listP0.size() <= 0) {
                final m mVar = this.f54979a;
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.ftp.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        mVar.a(null, null);
                    }
                });
                return;
            }
            final ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            for (CheckUpdateOtaUpdateData checkUpdateOtaUpdateData : listP0) {
                if (p.this.O(checkUpdateOtaUpdateData)) {
                    arrayList2.add(checkUpdateOtaUpdateData);
                } else {
                    arrayList.add(checkUpdateOtaUpdateData);
                }
            }
            if (arrayList.size() > 0) {
                p.this.f54972g.addAll(arrayList);
                L.d("OtaManager", "requestOtaUpdate() mRemoteUpdateCacheDataList: " + p.this.f54972g);
            }
            if (arrayList2.size() > 0) {
                p.this.f54973h.addAll(arrayList2);
                L.d("OtaManager", "requestOtaUpdate() mLocalDownloadedCacheDataList: " + p.this.f54973h);
            }
            final m mVar2 = this.f54979a;
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.ftp.r
                @Override // java.lang.Runnable
                public final void run() {
                    mVar2.a(arrayList2, arrayList);
                }
            });
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            final m mVar = this.f54979a;
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.ftp.q
                @Override // java.lang.Runnable
                public final void run() {
                    mVar.a(null, null);
                }
            });
        }
    }

    class c implements net.easyconn.carman.common.ftp.b.InterfaceC0282b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f54981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f54982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f54983c;

        c(Context context, int i7, int i8) {
            this.f54981a = context;
            this.f54982b = i7;
            this.f54983c = i8;
        }

        @Override // net.easyconn.carman.common.ftp.b.InterfaceC0282b
        public void a(String str) {
            L.d("OtaManager", "startOtaFtpServer onCreateFailure");
            e0 e0Var = new e0(this.f54981a);
            e0Var.a(this.f54982b);
            e0Var.b(this.f54983c);
            e0Var.e(false);
            e0Var.c(-1);
            e0Var.d(str);
            h0.k(this.f54981a).m().e(e0Var);
        }

        @Override // net.easyconn.carman.common.ftp.b.InterfaceC0282b
        public void b() {
            L.d("OtaManager", "startOtaFtpServer onCreateSuccess");
            e0 e0Var = new e0(this.f54981a);
            e0Var.a(this.f54982b);
            e0Var.b(this.f54983c);
            e0Var.e(true);
            e0Var.c(0);
            h0.k(this.f54981a).m().e(e0Var);
        }
    }

    class d extends MirrorStandardDialog.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f54985a;

        d(Runnable runnable) {
            this.f54985a = runnable;
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onEnterClick() {
            this.f54985a.run();
        }
    }

    class e extends MirrorStandardDialog.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f54987a;

        e(Runnable runnable) {
            this.f54987a = runnable;
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onEnterClick() {
            this.f54987a.run();
        }
    }

    class f implements MirrorDialog.b {
        f() {
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
        public void a(int i7) {
            p.this.f54968c = null;
        }
    }

    class g extends MirrorStandardDialog.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f54990a;

        g(Runnable runnable) {
            this.f54990a = runnable;
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onCenterEnterClick() {
            this.f54990a.run();
        }
    }

    class h implements MirrorDialog.b {
        h() {
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorDialog.b
        public void a(int i7) {
            p.this.f54969d = null;
        }
    }

    class i extends MirrorStandardDialog.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f54993a;

        i(Runnable runnable) {
            this.f54993a = runnable;
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
        public void onCenterEnterClick() {
            this.f54993a.run();
        }
    }

    class j implements MirrorOtaTransferDialog.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f54995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f54996b;

        j(Context context, List list) {
            this.f54995a = context;
            this.f54996b = list;
        }

        @Override // net.easyconn.carman.common.ftp.MirrorOtaTransferDialog.c
        public void a(List list) {
            d0 d0Var = new d0(this.f54995a);
            d0Var.b(p.w(this.f54996b));
            h0.k(this.f54995a).m().e(d0Var);
        }

        @Override // net.easyconn.carman.common.ftp.MirrorOtaTransferDialog.c
        public void onCancel() {
            d0 d0Var = new d0(this.f54995a);
            d0Var.a(-5);
            h0.k(this.f54995a).m().e(d0Var);
        }
    }

    class k implements MirrorOtaTransferDialog.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f54998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f54999b;

        k(Context context, List list) {
            this.f54998a = context;
            this.f54999b = list;
        }

        @Override // net.easyconn.carman.common.ftp.MirrorOtaTransferDialog.c
        public void a(List list) {
            d0 d0Var = new d0(this.f54998a);
            d0Var.b(p.w(this.f54999b));
            h0.k(this.f54998a).m().e(d0Var);
        }

        @Override // net.easyconn.carman.common.ftp.MirrorOtaTransferDialog.c
        public void onCancel() {
            d0 d0Var = new d0(this.f54998a);
            d0Var.a(-5);
            h0.k(this.f54998a).m().e(d0Var);
        }
    }

    public interface l {
        void a();
    }

    public interface m {
        void a(List list, List list2);
    }

    private p() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(Context context, String str) {
        File file = new File(L(), str);
        if (file.exists()) {
            file.delete();
        }
    }

    private void B(Context context, final String str, String str2, final String str3) {
        File fileL = L();
        File file = new File(fileL, str + FileUtils.FILE_EXTENSION_SEPARATOR + str2 + ".req");
        if (file.exists()) {
            file.delete();
        }
        File[] fileArrListFiles = fileL.listFiles(new FilenameFilter() { // from class: net.easyconn.carman.common.ftp.f
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str4) {
                return p.Q(str, str3, file2, str4);
            }
        });
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
    }

    private void D(final Context context, final JSONObject jSONObject) {
        net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.common.ftp.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f54961b.R(jSONObject, context);
            }
        });
    }

    public static p E() {
        if (f54965k == null) {
            synchronized (p.class) {
                try {
                    if (f54965k == null) {
                        f54965k = new p();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f54965k;
    }

    public static File F(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        return new File(L(), checkUpdateOtaUpdateData.getDownloadIcoName());
    }

    public static File G(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        return new File(L(), checkUpdateOtaUpdateData.getDownloadMd5Name());
    }

    public static File H(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        return new File(L(), checkUpdateOtaUpdateData.getDownloadPkgName());
    }

    private List J() {
        File[] fileArrListFiles = L().listFiles(new FilenameFilter() { // from class: net.easyconn.carman.common.ftp.g
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return p.S(file, str);
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            String strC = c0.c(net.easyconn.carman.common.base.x.a(), file.getName(), "");
            if (!TextUtils.isEmpty(strC)) {
                L.d("OtaManager", "getLocalOtaLog() " + strC);
                try {
                    JSONObject jSONObject = new JSONObject(strC);
                    int i7 = jSONObject.getInt("fileLength");
                    String string = jSONObject.getString("fileMd5");
                    if (i7 == 0) {
                        arrayList.add(file);
                    } else if (y.o(file, string)) {
                        arrayList.add(file);
                    } else if (file.delete()) {
                        L.d("OtaManager", "getLocalOtaLog() delete file " + file.getAbsolutePath() + " md5: " + string);
                    }
                } catch (JSONException e7) {
                    e7.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    private List K() {
        try {
            File[] fileArrListFiles = L().listFiles(new FilenameFilter() { // from class: net.easyconn.carman.common.ftp.m
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return p.T(file, str);
                }
            });
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                CheckUpdateOtaRequestData checkUpdateOtaRequestDataU = u(file.getName());
                if (checkUpdateOtaRequestDataU != null) {
                    arrayList.add(checkUpdateOtaRequestDataU);
                }
            }
            return arrayList;
        } catch (Exception e7) {
            L.e("OtaManager", e7);
            return null;
        }
    }

    public static File L() {
        return FileStorageManager.getOtaDir();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        File fileH = H(checkUpdateOtaUpdateData);
        if (!fileH.exists()) {
            L.w("OtaManager", "local ota update data pkgFile: " + fileH.getAbsolutePath() + " not exist");
            return false;
        }
        File fileF = F(checkUpdateOtaUpdateData);
        if (!fileF.exists()) {
            L.w("OtaManager", "local ota update data iconFile: " + fileF.getAbsolutePath() + " not exist");
            return false;
        }
        File fileG = G(checkUpdateOtaUpdateData);
        if (fileG.exists()) {
            return TextUtils.equals(y.m(fileG), checkUpdateOtaUpdateData.getPkgMd5());
        }
        L.w("OtaManager", "local ota update data md5File: " + fileG.getAbsolutePath() + " not exist");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean P(String str, File file, String str2) {
        return str2.endsWith(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean Q(String str, String str2, File file, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
        sb.append(str2);
        return str3.startsWith(sb.toString()) && !str3.endsWith(".req");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(JSONObject jSONObject, Context context) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray != null) {
                for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i7);
                    String strOptString = jSONObject2.optString("fileName");
                    String strOptString2 = jSONObject2.optString("filePath");
                    int iOptInt = jSONObject2.optInt("fileLength");
                    String strOptString3 = jSONObject2.optString("fileMd5");
                    File fileL = L();
                    c0.d(context, strOptString, jSONObject2.toString());
                    if (iOptInt != 0) {
                        File file = new File(fileL, strOptString2);
                        if (file.exists()) {
                            String strB = l2.p.b(file);
                            if (TextUtils.isEmpty(strB) || !strB.equalsIgnoreCase(strOptString3)) {
                                A(context, strOptString);
                            } else {
                                B(context, strOptString.split("\\.")[0], strOptString.split("\\.")[1], strOptString.split("\\.")[2]);
                                if (NetUtils.isOpenNetWork(context)) {
                                    o0(context, strOptString, fileL + strOptString2);
                                }
                            }
                        } else {
                            A(context, strOptString);
                        }
                    } else {
                        B(context, strOptString.split("\\.")[0], strOptString.split("\\.")[1], strOptString.split("\\.")[2]);
                        if (NetUtils.isOpenNetWork(context)) {
                            o0(context, strOptString, fileL + strOptString2);
                        }
                    }
                }
            }
        } catch (JSONException e7) {
            L.e("OtaManager", e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean S(File file, String str) {
        return str.endsWith(".log");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean T(File file, String str) {
        return str.endsWith(".req");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(List list, List list2) {
        for (m mVar : new ArrayList(this.f54974i)) {
            if (mVar != null) {
                mVar.a(list, list2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(Context context, final List list, final List list2) {
        if ((list != null && list.size() > 0) || (list2 != null && list2.size() > 0)) {
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.common.ftp.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54958b.U(list, list2);
                }
            }, 1200L);
        } else {
            h0.k(context).m().e(new d0(context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(JSONObject jSONObject, final Context context) {
        int iOptInt = jSONObject.optInt("type");
        if (iOptInt != 1) {
            if (iOptInt != 2) {
                return;
            }
            D(context, jSONObject);
            return;
        }
        z(".req", ".bin");
        List listT = t(jSONObject);
        if (listT.isEmpty()) {
            L.e("OtaManager", "otaFileList isEmpty json: " + jSONObject);
            return;
        }
        y(listT);
        if (NetUtils.isOpenNetWork(context)) {
            d0(new m() { // from class: net.easyconn.carman.common.ftp.j
                @Override // net.easyconn.carman.common.ftp.p.m
                public final void a(List list, List list2) {
                    this.f54956a.V(context, list, list2);
                }
            });
            return;
        }
        d0 d0Var = new d0(context);
        d0Var.a(-3);
        h0.k(context).m().e(d0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean X(net.easyconn.carman.common.ftp.d dVar, File file, String str) {
        return str.startsWith(dVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y() {
        List<File> listJ = J();
        if (listJ == null || listJ.size() <= 0) {
            return;
        }
        for (File file : listJ) {
            o0(net.easyconn.carman.common.base.x.a(), file.getName(), file.getAbsolutePath());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean Z(File file, String str) {
        return str.endsWith("bin");
    }

    private void o0(Context context, String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length != 5) {
            return;
        }
        String string = SpUtil.getString(net.easyconn.carman.common.base.x.a(), ClientVerify.SP_KEY_HUID, "");
        String str3 = strArrSplit[0];
        int i7 = Integer.parseInt(strArrSplit[1]);
        int i8 = Integer.parseInt(strArrSplit[2]);
        boolean zEqualsIgnoreCase = "succ".equalsIgnoreCase(strArrSplit[3]);
        UpdateReport updateReport = new UpdateReport();
        UpdateReportRequest updateReportRequest = new UpdateReportRequest();
        UpdateReportRequest.UpdateReportData updateReportData = new UpdateReportRequest.UpdateReportData();
        updateReportData.setEcId(string);
        updateReportData.setSoftwareId(str3);
        updateReportData.setPreVersionCode(i7);
        updateReportData.setProVersionCode(i8);
        updateReportData.setIsSuccess(zEqualsIgnoreCase ? 1 : 0);
        updateReportRequest.setData(updateReportData);
        updateReport.setBody(updateReportRequest);
        updateReport.setUploadFilePath(str, str2);
        updateReport.setOnJsonHttpResponseListener(new a(context, str));
        updateReport.post();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List p0(List list) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        File fileL = L();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CheckUpdateOtaUpdateData checkUpdateOtaUpdateData = (CheckUpdateOtaUpdateData) it.next();
            File[] fileArrListFiles = fileL.listFiles(new FilenameFilter() { // from class: net.easyconn.carman.common.ftp.o
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str) {
                    return p.Z(file, str);
                }
            });
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileArrListFiles) {
                    try {
                        net.easyconn.carman.common.ftp.d dVar = new net.easyconn.carman.common.ftp.d(file.getName());
                        if (dVar.a().equalsIgnoreCase(checkUpdateOtaUpdateData.getSoftwareId()) && dVar.b() >= checkUpdateOtaUpdateData.getVersionCode()) {
                            it.remove();
                            L.d("OtaManager", String.format("verifyFilterBinFile() delete remoteData because has localFileData %s", dVar));
                            break;
                        }
                    } catch (Exception e7) {
                        L.e("OtaManager", e7);
                    }
                }
            }
        }
        return new ArrayList(list);
    }

    private static List t(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i7);
                net.easyconn.carman.common.ftp.c cVar = new net.easyconn.carman.common.ftp.c();
                cVar.f(jSONObjectOptJSONObject.optString("fileName"));
                cVar.g(jSONObjectOptJSONObject.optString("filePath"));
                cVar.c(jSONObjectOptJSONObject.optString("binFile"));
                cVar.e(jSONObjectOptJSONObject.optString("fileMd5"));
                cVar.d(jSONObjectOptJSONObject.optInt("fileLength"));
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    private static CheckUpdateOtaRequestData u(String str) {
        if (str == null) {
            return null;
        }
        try {
            if (str.length() <= 0) {
                return null;
            }
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length <= 2) {
                return null;
            }
            CheckUpdateOtaRequestData checkUpdateOtaRequestData = new CheckUpdateOtaRequestData();
            checkUpdateOtaRequestData.setSoftwareId(strArrSplit[0]);
            checkUpdateOtaRequestData.setVersionCode(Integer.parseInt(strArrSplit[1]));
            return checkUpdateOtaRequestData;
        } catch (Exception e7) {
            L.e("OtaManager", e7);
            return null;
        }
    }

    private static net.easyconn.carman.sdk_communication.x v(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        net.easyconn.carman.sdk_communication.x xVar = new net.easyconn.carman.sdk_communication.x();
        xVar.i(checkUpdateOtaUpdateData.getSoftwareId());
        xVar.k(checkUpdateOtaUpdateData.getVersionCode());
        xVar.l(checkUpdateOtaUpdateData.getVersionCodeDesc());
        xVar.n(checkUpdateOtaUpdateData.getPkgTitle());
        xVar.m(checkUpdateOtaUpdateData.getDetail());
        xVar.d(checkUpdateOtaUpdateData.getIsFullDist());
        xVar.g(checkUpdateOtaUpdateData.getName());
        xVar.j(checkUpdateOtaUpdateData.getPkgSize());
        xVar.h(checkUpdateOtaUpdateData.getDownloadPkgName());
        xVar.c(checkUpdateOtaUpdateData.getDownloadIcoName());
        xVar.e(checkUpdateOtaUpdateData.getDownloadMd5Name());
        xVar.b(checkUpdateOtaUpdateData.getCreatedAt());
        xVar.f(checkUpdateOtaUpdateData.getUpdatedAt());
        return xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List w(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(v((CheckUpdateOtaUpdateData) it.next()));
        }
        return arrayList;
    }

    private void x(File file) {
        if (file.exists()) {
            L.d("OtaManager", "createFile() exist file " + file.getAbsolutePath());
            return;
        }
        try {
            if (file.createNewFile()) {
                L.d("OtaManager", "createFile() create new file " + file.getAbsolutePath());
            }
        } catch (IOException e7) {
            L.e("OtaManager", e7);
        }
    }

    private void y(List list) {
        File fileL = L();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            net.easyconn.carman.common.ftp.c cVar = (net.easyconn.carman.common.ftp.c) it.next();
            String strB = cVar.b();
            String strA = cVar.a();
            if (strB != null && strB.length() > 0) {
                x(new File(fileL, strB));
            }
            if (strA != null && strA.length() > 0) {
                x(new File(fileL, strA));
            }
        }
    }

    private void z(String... strArr) {
        File fileL = L();
        for (final String str : strArr) {
            File[] fileArrListFiles = fileL.listFiles(new FilenameFilter() { // from class: net.easyconn.carman.common.ftp.n
                @Override // java.io.FilenameFilter
                public final boolean accept(File file, String str2) {
                    return p.P(str, file, str2);
                }
            });
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileArrListFiles) {
                    if (file.delete()) {
                        L.d("OtaManager", String.format("deleteFile() delete exist %s file %s", str, file.getAbsolutePath()));
                    }
                }
            }
        }
    }

    public void C(Context context, CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        d0 d0Var = new d0(context);
        d0Var.b(Collections.singletonList(v(checkUpdateOtaUpdateData)));
        h0.k(context).m().e(d0Var);
    }

    public List I() {
        return this.f54973h;
    }

    public CheckUpdateOtaUpdateData M(String str) {
        if (str == null || str.length() <= 0 || this.f54972g.size() <= 0) {
            return null;
        }
        for (CheckUpdateOtaUpdateData checkUpdateOtaUpdateData : this.f54972g) {
            if (str.equalsIgnoreCase(checkUpdateOtaUpdateData.getDownloadPkgName())) {
                return checkUpdateOtaUpdateData;
            }
        }
        return null;
    }

    public List N() {
        return this.f54972g;
    }

    public void a0(final JSONObject jSONObject) {
        final Application applicationA = net.easyconn.carman.common.base.x.a();
        net.easyconn.carman.j.r(new Runnable() { // from class: net.easyconn.carman.common.ftp.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f54952b.W(jSONObject, applicationA);
            }
        });
    }

    public void b0(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return;
            }
            for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i7);
                if (jSONObject2.getDouble("progress") == 1.0d) {
                    try {
                        l lVar = this.f54975j;
                        if (lVar != null) {
                            lVar.a();
                        }
                        final net.easyconn.carman.common.ftp.d dVar = new net.easyconn.carman.common.ftp.d(jSONObject2.optString("file"));
                        File[] fileArrListFiles = L().listFiles(new FilenameFilter() { // from class: net.easyconn.carman.common.ftp.i
                            @Override // java.io.FilenameFilter
                            public final boolean accept(File file, String str) {
                                return p.X(dVar, file, str);
                            }
                        });
                        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                            for (File file : fileArrListFiles) {
                                if (file.delete()) {
                                    L.d("OtaManager", "delete file on progress finish " + file.getAbsolutePath());
                                }
                            }
                        }
                    } catch (Exception e7) {
                        L.e("OtaManager", e7);
                    }
                }
            }
        } catch (JSONException e8) {
            L.e("OtaManager", e8);
        }
    }

    public void c0(m mVar) {
        if (this.f54974i.contains(mVar)) {
            return;
        }
        this.f54974i.add(mVar);
    }

    public synchronized void d0(m mVar) {
        List listK = K();
        if (listK != null && !listK.isEmpty()) {
            this.f54973h.clear();
            this.f54972g.clear();
            CheckUpdateBatchOta checkUpdateBatchOta = new CheckUpdateBatchOta();
            checkUpdateBatchOta.setBody(new CheckUpdateBatchOtaRequest(listK));
            checkUpdateBatchOta.setOnJsonHttpResponseListener(new b(mVar));
            checkUpdateBatchOta.post();
            return;
        }
        mVar.a(null, null);
    }

    public void e0(l lVar) {
        this.f54975j = lVar;
    }

    public void f0(Runnable runnable) {
        MirrorStandardDialog mirrorStandardDialog = this.f54971f;
        if (mirrorStandardDialog == null || !mirrorStandardDialog.isShowing()) {
            MirrorStandardDialog mirrorStandardDialog2 = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardDialog.class);
            this.f54971f = mirrorStandardDialog2;
            if (mirrorStandardDialog2 != null) {
                mirrorStandardDialog2.setCanceledOnTouchOutside(false);
                this.f54971f.setCancelable(false);
                this.f54971f.setContent(R.string.ota_download_str);
                this.f54971f.setActionListener(new e(runnable));
                this.f54971f.show();
            }
        }
    }

    public void g0(Runnable runnable) {
        MirrorStandardDialog mirrorStandardDialog = this.f54969d;
        if (mirrorStandardDialog == null || !mirrorStandardDialog.isShowing()) {
            MirrorStandardDialog mirrorStandardDialog2 = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardDialog.class);
            this.f54969d = mirrorStandardDialog2;
            if (mirrorStandardDialog2 != null) {
                mirrorStandardDialog2.setCancelable(false);
                this.f54969d.setCanceledOnTouchOutside(false);
                this.f54969d.setContent(R.string.ota_transfer_finish);
                this.f54969d.setCenterEnterText(R.string.dialog_enter);
                this.f54969d.setOnDismissListener(new h());
                this.f54969d.setActionListener(new i(runnable));
                this.f54969d.show();
            }
        }
    }

    public void h0(Context context, List list) {
        MirrorOtaTransferDialog mirrorOtaTransferDialog = this.f54967b;
        if (mirrorOtaTransferDialog != null) {
            if (mirrorOtaTransferDialog.isShowing()) {
                this.f54967b.dismiss();
            }
            this.f54967b = null;
        }
        MirrorOtaTransferDialog mirrorOtaTransferDialog2 = (MirrorOtaTransferDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorOtaTransferDialog.class);
        this.f54967b = mirrorOtaTransferDialog2;
        if (mirrorOtaTransferDialog2 != null) {
            mirrorOtaTransferDialog2.setTitle(R.string.ota_has_download_package);
            this.f54967b.setTransferDataList(list);
            this.f54967b.setActionListener(new k(context, list));
            this.f54967b.show();
        }
    }

    public void i0(Runnable runnable) {
        MirrorStandardDialog mirrorStandardDialog = this.f54970e;
        if (mirrorStandardDialog == null || !mirrorStandardDialog.isShowing()) {
            MirrorStandardDialog mirrorStandardDialog2 = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorStandardDialog.class);
            this.f54970e = mirrorStandardDialog2;
            if (mirrorStandardDialog2 != null) {
                mirrorStandardDialog2.setContent(R.string.ota_download_str);
                this.f54970e.setCancelable(false);
                this.f54970e.setCanceledOnTouchOutside(false);
                this.f54970e.setActionListener(new d(runnable));
                this.f54970e.show();
            }
        }
    }

    public void j0(Runnable runnable) {
        MirrorStandardDialog mirrorStandardDialog = this.f54968c;
        if (mirrorStandardDialog == null || !mirrorStandardDialog.isShowing()) {
            MirrorStandardDialog mirrorStandardDialog2 = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorStandardDialog.class);
            this.f54968c = mirrorStandardDialog2;
            if (mirrorStandardDialog2 != null) {
                mirrorStandardDialog2.setCancelable(false);
                this.f54968c.setCanceledOnTouchOutside(false);
                this.f54968c.setContent(R.string.ota_transfer_finish);
                this.f54968c.setCenterEnterText(R.string.dialog_enter);
                this.f54968c.setOnDismissListener(new f());
                this.f54968c.setActionListener(new g(runnable));
                this.f54968c.show();
            }
        }
    }

    public void k0(Context context, List list) {
        MirrorOtaTransferDialog mirrorOtaTransferDialog = this.f54966a;
        if (mirrorOtaTransferDialog != null) {
            if (mirrorOtaTransferDialog.isShowing()) {
                this.f54966a.dismiss();
            }
            this.f54966a = null;
        }
        MirrorOtaTransferDialog mirrorOtaTransferDialog2 = (MirrorOtaTransferDialog) net.easyconn.carman.common.base.mirror.d.f(MirrorOtaTransferDialog.class);
        this.f54966a = mirrorOtaTransferDialog2;
        if (mirrorOtaTransferDialog2 != null) {
            mirrorOtaTransferDialog2.setTitle(R.string.ota_has_download_package);
            this.f54966a.setTransferDataList(list);
            this.f54966a.setActionListener(new j(context, list));
            this.f54966a.show();
        }
    }

    public void l0(String str, String str2, int i7, int i8) {
        net.easyconn.carman.common.ftp.b.c().f(i7, i8, str, str2, new c(net.easyconn.carman.common.base.x.a(), i8, i7));
    }

    public void m0(m mVar) {
        this.f54974i.remove(mVar);
    }

    public void n0() {
        if (NetUtils.isOpenNetWork(net.easyconn.carman.common.base.x.a())) {
            net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.common.ftp.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54949b.Y();
                }
            });
        }
    }
}
