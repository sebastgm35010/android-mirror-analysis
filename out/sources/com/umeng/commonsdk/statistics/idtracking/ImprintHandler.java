package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.analytics.pro.ay;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.bz;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes7.dex */
public class ImprintHandler implements FileLockCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f46976a = "ImprintHandler";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Context f46983k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static FileLockUtil f46984l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f46985m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f46986n = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.umeng.commonsdk.statistics.internal.d f46989e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f46990h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.umeng.commonsdk.statistics.proto.d f46991i = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f46977b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f46978c = ay.b().b(ay.f45986c);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f46979d = "pbl0".getBytes();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Map<String, ArrayList<UMImprintChangeCallback>> f46980f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Object f46981g = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static ImprintHandler f46982j = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Map<String, UMImprintPreProcessCallback> f46987o = new HashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Object f46988p = new Object();

    private ImprintHandler(Context context) {
        f46983k = context.getApplicationContext();
    }

    private static void a(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        synchronized (f46981g) {
            try {
                int i7 = 0;
                if (f46980f.containsKey(str)) {
                    ArrayList<UMImprintChangeCallback> arrayList = f46980f.get(str);
                    int size = arrayList.size();
                    ULog.i("--->>> addCallback: before add: callbacks size is: " + size);
                    while (i7 < size) {
                        if (uMImprintChangeCallback == arrayList.get(i7)) {
                            ULog.i("--->>> addCallback: callback has exist, just exit");
                            return;
                        }
                        i7++;
                    }
                    arrayList.add(uMImprintChangeCallback);
                    ULog.i("--->>> addCallback: after add: callbacks size is: " + arrayList.size());
                } else {
                    ArrayList<UMImprintChangeCallback> arrayList2 = new ArrayList<>();
                    int size2 = arrayList2.size();
                    ULog.i("--->>> addCallback: before add: callbacks size is: " + size2);
                    while (i7 < size2) {
                        if (uMImprintChangeCallback == arrayList2.get(i7)) {
                            ULog.i("--->>> addCallback: callback has exist, just exit");
                            return;
                        }
                        i7++;
                    }
                    arrayList2.add(uMImprintChangeCallback);
                    ULog.i("--->>> addCallback: after add: callbacks size is: " + arrayList2.size());
                    f46980f.put(str, arrayList2);
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f46983k, th);
            }
        }
    }

    private static void b(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        synchronized (f46981g) {
            try {
                if (f46980f.containsKey(str)) {
                    ArrayList<UMImprintChangeCallback> arrayList = f46980f.get(str);
                    if (arrayList.size() > 0) {
                        int size = arrayList.size();
                        ULog.i("--->>> removeCallback: before remove: callbacks size is: " + size);
                        for (int i7 = 0; i7 < size; i7++) {
                            if (uMImprintChangeCallback == arrayList.get(i7)) {
                                ULog.i("--->>> removeCallback: remove index " + i7);
                                arrayList.remove(i7);
                                break;
                            }
                        }
                        ULog.i("--->>> removeCallback: after remove: callbacks size is: " + arrayList.size());
                        if (arrayList.size() == 0) {
                            ULog.i("--->>> removeCallback: remove key from map: key = " + str);
                            f46980f.remove(str);
                        }
                    }
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f46983k, th);
            }
        }
    }

    private boolean c(com.umeng.commonsdk.statistics.proto.d dVar) {
        if (!dVar.i().equals(a(dVar))) {
            return false;
        }
        for (com.umeng.commonsdk.statistics.proto.e eVar : dVar.c().values()) {
            String strH = eVar.h();
            if (!TextUtils.isEmpty(strH)) {
                byte[] bArrReverseHexString = DataHelper.reverseHexString(strH);
                byte[] bArrA = a(eVar);
                for (int i7 = 0; i7 < 4; i7++) {
                    if (bArrReverseHexString[i7] != bArrA[i7]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private com.umeng.commonsdk.statistics.proto.d d(com.umeng.commonsdk.statistics.proto.d dVar) {
        Map<String, com.umeng.commonsdk.statistics.proto.e> mapC = dVar.c();
        if (mapC.containsKey(bc.f46025f)) {
            mapC.remove(bc.f46025f);
            this.f46990h.a(bc.f46025f);
            dVar.a(dVar.f());
            dVar.a(a(dVar));
        }
        return dVar;
    }

    private com.umeng.commonsdk.statistics.proto.d e(com.umeng.commonsdk.statistics.proto.d dVar) {
        ArrayList<UMImprintChangeCallback> arrayList;
        boolean z6;
        ArrayList<UMImprintChangeCallback> arrayList2;
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        Map<String, com.umeng.commonsdk.statistics.proto.e> mapC = dVar.c();
        ArrayList<String> arrayList3 = new ArrayList(mapC.size() / 2);
        Iterator<Map.Entry<String, com.umeng.commonsdk.statistics.proto.e>> it = mapC.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> next = it.next();
            if (next.getValue().d()) {
                String key = next.getKey();
                String str = next.getValue().f47140a;
                synchronized (f46988p) {
                    try {
                        z6 = !TextUtils.isEmpty(key) && f46987o.containsKey(key) && (uMImprintPreProcessCallback = f46987o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z6) {
                    arrayList3.add(key);
                }
                synchronized (f46981g) {
                    try {
                        if (!TextUtils.isEmpty(key) && f46980f.containsKey(key) && (arrayList2 = f46980f.get(key)) != null) {
                            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList2.get(i7).onImprintValueChanged(key, str);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                arrayList3.add(next.getKey());
            }
        }
        for (String str2 : arrayList3) {
            synchronized (f46981g) {
                try {
                    if (!TextUtils.isEmpty(str2) && f46980f.containsKey(str2) && (arrayList = f46980f.get(str2)) != null) {
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            arrayList.get(i8).onImprintValueChanged(str2, null);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            mapC.remove(str2);
        }
        return dVar;
    }

    public static synchronized ImprintHandler getImprintService(Context context) {
        try {
            if (f46982j == null) {
                f46982j = new ImprintHandler(context);
                f46984l = new FileLockUtil();
                f46984l.doFileOperateion(new File(f46983k.getFilesDir(), f46978c), f46982j, 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f46982j;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str) {
        return false;
    }

    public void registImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        a(str, uMImprintChangeCallback);
    }

    public void registPreProcessCallback(String str, UMImprintPreProcessCallback uMImprintPreProcessCallback) {
        if (TextUtils.isEmpty(str) || uMImprintPreProcessCallback == null) {
            return;
        }
        synchronized (f46988p) {
            try {
                if (f46987o.containsKey(str)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> key : " + str + " PreProcesser has registed!");
                } else {
                    f46987o.put(str, uMImprintPreProcessCallback);
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> registPreProcessCallback: key : " + str + " regist success.");
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f46983k, th);
            }
        }
    }

    public void unregistImprintCallback(String str, UMImprintChangeCallback uMImprintChangeCallback) {
        if (TextUtils.isEmpty(str) || uMImprintChangeCallback == null) {
            return;
        }
        b(str, uMImprintChangeCallback);
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<String, String> f46992a = new HashMap();

        a() {
        }

        private synchronized void b(com.umeng.commonsdk.statistics.proto.d dVar) {
            com.umeng.commonsdk.statistics.proto.e eVar;
            if (dVar != null) {
                try {
                    if (dVar.e()) {
                        Map<String, com.umeng.commonsdk.statistics.proto.e> mapC = dVar.c();
                        for (String str : mapC.keySet()) {
                            if (!TextUtils.isEmpty(str) && (eVar = mapC.get(str)) != null) {
                                String strB = eVar.b();
                                if (TextUtils.isEmpty(strB)) {
                                    continue;
                                } else {
                                    this.f46992a.put(str, strB);
                                    if (AnalyticsConstants.UM_DEBUG) {
                                        Log.i(ImprintHandler.f46976a, "imKey is " + str + ", imValue is " + strB);
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }

        public synchronized void a(String str) {
            Map<String, String> map = this.f46992a;
            if (map != null && map.size() > 0 && !TextUtils.isEmpty(str) && this.f46992a.containsKey(str)) {
                this.f46992a.remove(str);
            }
        }

        a(com.umeng.commonsdk.statistics.proto.d dVar) {
            a(dVar);
        }

        public void a(com.umeng.commonsdk.statistics.proto.d dVar) {
            if (dVar == null) {
                return;
            }
            b(dVar);
        }

        public synchronized String a(String str, String str2) {
            if (!TextUtils.isEmpty(str) && this.f46992a.size() > 0) {
                String str3 = this.f46992a.get(str);
                return !TextUtils.isEmpty(str3) ? str3 : str2;
            }
            return str2;
        }
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str, Object obj) {
        return false;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(File file, int i7) {
        if (i7 == 0) {
            f46982j.e();
        } else if (i7 == 1) {
            f46982j.a(file);
        }
        return true;
    }

    public void d() {
        if (this.f46991i == null || f46984l == null) {
            return;
        }
        File file = new File(f46983k.getFilesDir(), f46978c);
        if (!file.exists()) {
            try {
                try {
                    file.createNewFile();
                } catch (IOException e7) {
                    UMCrashManager.reportCrash(f46983k, e7);
                }
            } catch (IOException unused) {
                file.createNewFile();
            }
        }
        f46984l.doFileOperateion(file, f46982j, 1);
    }

    public a c() {
        return this.f46990h;
    }

    public void b(com.umeng.commonsdk.statistics.proto.d dVar) {
        com.umeng.commonsdk.statistics.proto.d dVarA;
        boolean z6;
        if (dVar == null) {
            if (AnalyticsConstants.UM_DEBUG) {
                UMRTLog.d(UMRTLog.RTLOG_TAG, "Imprint is null");
                return;
            }
            return;
        }
        if (!c(dVar)) {
            if (AnalyticsConstants.UM_DEBUG) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "Imprint is not valid");
                return;
            }
            return;
        }
        String str = AnalyticsConstants.OS;
        HashMap map = new HashMap();
        synchronized (this) {
            try {
                com.umeng.commonsdk.statistics.proto.d dVar2 = this.f46991i;
                com.umeng.commonsdk.statistics.proto.d dVarD = d(dVar);
                String strI = null;
                String strI2 = dVar2 == null ? null : dVar2.i();
                if (dVar2 == null) {
                    dVarA = e(dVarD);
                } else {
                    dVarA = a(dVar2, dVarD, map);
                }
                this.f46991i = dVarA;
                if (dVarA != null) {
                    strI = dVarA.i();
                }
                z6 = !a(strI2, strI);
            } catch (Throwable th) {
                throw th;
            }
        }
        com.umeng.commonsdk.statistics.proto.d dVar3 = this.f46991i;
        if (dVar3 != null && z6) {
            this.f46990h.a(dVar3);
            com.umeng.commonsdk.statistics.internal.d dVar4 = this.f46989e;
            if (dVar4 != null) {
                dVar4.onImprintChanged(this.f46990h);
            }
        }
        if (map.size() > 0) {
            synchronized (f46981g) {
                try {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!TextUtils.isEmpty(key) && f46980f.containsKey(key)) {
                            ULog.i("--->>> target imprint key is: " + key + "; value is: " + value);
                            ArrayList<UMImprintChangeCallback> arrayList = f46980f.get(key);
                            if (arrayList != null) {
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    arrayList.get(i7).onImprintValueChanged(key, value);
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (f46988p) {
            try {
                if (f46987o.containsKey(str)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: unregist [" + str + "] success.");
                    f46980f.remove(str);
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> unregistPreProcessCallback: can't find [" + str + "], pls regist first.");
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f46983k, th);
            }
        }
    }

    private void e() {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th;
        File filesDir = f46983k.getFilesDir();
        String str = f46978c;
        File file = new File(filesDir, str);
        synchronized (f46977b) {
            if (file.exists()) {
                byte[] streamToByteArray = null;
                try {
                    fileInputStreamOpenFileInput = f46983k.openFileInput(str);
                    try {
                        try {
                            streamToByteArray = HelperUtils.readStreamToByteArray(fileInputStreamOpenFileInput);
                        } catch (Exception e7) {
                            e = e7;
                            e.printStackTrace();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        HelperUtils.safeClose(fileInputStreamOpenFileInput);
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                    fileInputStreamOpenFileInput = null;
                } catch (Throwable th3) {
                    fileInputStreamOpenFileInput = null;
                    th = th3;
                    HelperUtils.safeClose(fileInputStreamOpenFileInput);
                    throw th;
                }
                HelperUtils.safeClose(fileInputStreamOpenFileInput);
                if (streamToByteArray != null) {
                    try {
                        com.umeng.commonsdk.statistics.proto.d dVar = new com.umeng.commonsdk.statistics.proto.d();
                        new bt().a(dVar, streamToByteArray);
                        this.f46991i = dVar;
                        this.f46990h.a(dVar);
                        this.f46991i = d(this.f46991i);
                    } catch (Exception e9) {
                        e9.printStackTrace();
                    }
                }
            }
        }
    }

    public void a(com.umeng.commonsdk.statistics.internal.d dVar) {
        this.f46989e = dVar;
    }

    public String a(com.umeng.commonsdk.statistics.proto.d dVar) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : new TreeMap(dVar.c()).entrySet()) {
            sb.append((String) entry.getKey());
            if (((com.umeng.commonsdk.statistics.proto.e) entry.getValue()).d()) {
                sb.append(((com.umeng.commonsdk.statistics.proto.e) entry.getValue()).b());
            }
        }
        sb.append(dVar.f47122b);
        return HelperUtils.MD5(sb.toString()).toLowerCase(Locale.US);
    }

    public byte[] a(com.umeng.commonsdk.statistics.proto.e eVar) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(null);
        byteBufferAllocate.putLong(eVar.e());
        byte[] bArrArray = byteBufferAllocate.array();
        byte[] bArr = f46979d;
        byte[] bArr2 = new byte[4];
        for (int i7 = 0; i7 < 4; i7++) {
            bArr2[i7] = (byte) (bArrArray[i7] ^ bArr[i7]);
        }
        return bArr2;
    }

    public byte[] a() {
        try {
            synchronized (this) {
                try {
                    com.umeng.commonsdk.statistics.proto.d dVar = this.f46991i;
                    if (dVar == null) {
                        return null;
                    }
                    if (dVar.b() <= 0) {
                        return null;
                    }
                    return new bz().a(this.f46991i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(f46983k, th2);
            return null;
        }
    }

    public synchronized com.umeng.commonsdk.statistics.proto.d b() {
        return this.f46991i;
    }

    private boolean a(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    private com.umeng.commonsdk.statistics.proto.d a(com.umeng.commonsdk.statistics.proto.d dVar, com.umeng.commonsdk.statistics.proto.d dVar2, Map<String, String> map) {
        UMImprintPreProcessCallback uMImprintPreProcessCallback;
        ArrayList<UMImprintChangeCallback> arrayList;
        if (dVar2 == null) {
            return dVar;
        }
        Map<String, com.umeng.commonsdk.statistics.proto.e> mapC = dVar.c();
        for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar2.c().entrySet()) {
            int i7 = 0;
            if (entry.getValue().d()) {
                String key = entry.getKey();
                String str = entry.getValue().f47140a;
                synchronized (f46988p) {
                    try {
                        if (!TextUtils.isEmpty(key) && f46987o.containsKey(key) && (uMImprintPreProcessCallback = f46987o.get(key)) != null && uMImprintPreProcessCallback.onPreProcessImprintKey(key, str)) {
                            i7 = 1;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i7 == 0) {
                    mapC.put(entry.getKey(), entry.getValue());
                    synchronized (f46981g) {
                        try {
                            if (!TextUtils.isEmpty(key) && f46980f.containsKey(key) && f46980f.get(key) != null) {
                                map.put(key, str);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> merge: [" + key + "] should be ignored.");
                }
            } else {
                String key2 = entry.getKey();
                synchronized (f46981g) {
                    try {
                        if (!TextUtils.isEmpty(key2) && f46980f.containsKey(key2) && (arrayList = f46980f.get(key2)) != null) {
                            while (i7 < arrayList.size()) {
                                arrayList.get(i7).onImprintValueChanged(key2, null);
                                i7++;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                mapC.remove(key2);
                this.f46990h.a(key2);
            }
        }
        dVar.a(dVar2.f());
        dVar.a(a(dVar));
        return dVar;
    }

    private void a(File file) {
        if (this.f46991i == null) {
            return;
        }
        try {
            synchronized (f46977b) {
                try {
                    byte[] bArrA = new bz().a(this.f46991i);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        fileOutputStream.write(bArrA);
                        fileOutputStream.flush();
                        HelperUtils.safeClose(fileOutputStream);
                    } catch (Throwable th) {
                        HelperUtils.safeClose(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }
}
