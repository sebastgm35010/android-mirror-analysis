package com.carbit.carboxcore.fake.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.core.content.ContextCompat;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.mapbox.search.result.SearchAddress;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class FileProvider extends ContentProvider {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public IL1Iii f1228O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final String[] f1226Ooo = {"_display_name", "_size"};

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static final File f1225O8 = new File("/");

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public static final HashMap<String, IL1Iii> f1227o0o0 = new HashMap<>();

    public interface IL1Iii {
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        Uri mo1258O8oO888(File file);

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        File mo1259O8oO888(Uri uri);
    }

    public static class ILil implements IL1Iii {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final String f1229O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final HashMap<String, File> f1230Ooo = new HashMap<>();

        public ILil(String str) {
            this.f1229O8oO888 = str;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public void m1260O8oO888(String str, File file) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Name must not be empty");
            }
            try {
                this.f1230Ooo.put(str, file.getCanonicalFile());
            } catch (IOException e7) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e7);
            }
        }

        @Override // com.carbit.carboxcore.fake.provider.FileProvider.IL1Iii
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public File mo1259O8oO888(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = this.f1230Ooo.get(strDecode);
            if (file == null) {
                throw new IllegalArgumentException("Unable to find configured root for " + uri);
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (canonicalFile.getPath().startsWith(file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        }

        @Override // com.carbit.carboxcore.fake.provider.FileProvider.IL1Iii
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public Uri mo1258O8oO888(File file) {
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry<String, File> entry = null;
                for (Map.Entry<String, File> entry2 : this.f1230Ooo.entrySet()) {
                    String path = entry2.getValue().getPath();
                    if (canonicalPath.startsWith(path) && (entry == null || path.length() > entry.getValue().getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
                }
                String path2 = entry.getValue().getPath();
                boolean zEndsWith = path2.endsWith("/");
                int length = path2.length();
                if (!zEndsWith) {
                    length++;
                }
                return new Uri.Builder().scheme("content").authority(this.f1229O8oO888).encodedPath(Uri.encode(entry.getKey()) + '/' + Uri.encode(canonicalPath.substring(length), "/")).build();
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static File m1254O8oO888(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static IL1Iii m1257Ooo(Context context, String str) throws XmlPullParserException, IOException {
        ILil iLil = new ILil(str);
        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(str, 128);
        if (providerInfoResolveContentProvider == null) {
            throw new IllegalArgumentException("Couldn't find meta-data for provider with authority " + str);
        }
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfoResolveContentProvider.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
        if (xmlResourceParserLoadXmlMetaData == null) {
            throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
        }
        while (true) {
            int next = xmlResourceParserLoadXmlMetaData.next();
            if (next == 1) {
                return iLil;
            }
            if (next == 2) {
                String name = xmlResourceParserLoadXmlMetaData.getName();
                File externalStorageDirectory = null;
                String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "name");
                String attributeValue2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, FileDownloadModel.PATH);
                if ("root-path".equals(name)) {
                    externalStorageDirectory = f1225O8;
                } else if ("files-path".equals(name)) {
                    externalStorageDirectory = context.getFilesDir();
                } else if ("cache-path".equals(name)) {
                    externalStorageDirectory = context.getCacheDir();
                } else if ("external-path".equals(name)) {
                    externalStorageDirectory = Environment.getExternalStorageDirectory();
                } else if ("external-files-path".equals(name)) {
                    File[] externalFilesDirs = ContextCompat.getExternalFilesDirs(context, null);
                    if (externalFilesDirs.length > 0) {
                        externalStorageDirectory = externalFilesDirs[0];
                    }
                } else if ("external-cache-path".equals(name)) {
                    File[] externalCacheDirs = ContextCompat.getExternalCacheDirs(context);
                    if (externalCacheDirs.length > 0) {
                        externalStorageDirectory = externalCacheDirs[0];
                    }
                } else if ("external-media-path".equals(name)) {
                    File[] externalMediaDirs = context.getExternalMediaDirs();
                    if (externalMediaDirs.length > 0) {
                        externalStorageDirectory = externalMediaDirs[0];
                    }
                }
                if (externalStorageDirectory != null) {
                    iLil.m1260O8oO888(attributeValue, m1254O8oO888(externalStorageDirectory, attributeValue2));
                }
            }
        }
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        LlLLL.m693O8oO888("CarboxFileProvider", "attachInfo: context=" + context + ", info=" + providerInfo + SearchAddress.SEPARATOR + this);
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        this.f1228O8oO888 = m1252O8oO888(context, providerInfo.authority);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return this.f1228O8oO888.mo1259O8oO888(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File fileMo1259O8oO888 = this.f1228O8oO888.mo1259O8oO888(uri);
        int iLastIndexOf = fileMo1259O8oO888.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileMo1259O8oO888.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        LlLLL.m693O8oO888("CarboxFileProvider", "onCreate: " + this);
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        LlLLL.m693O8oO888("CarboxFileProvider", "openFile: mode=" + str + ", uri=" + uri);
        File fileMo1259O8oO888 = this.f1228O8oO888.mo1259O8oO888(uri);
        StringBuilder sb = new StringBuilder();
        sb.append("openFile: file=");
        sb.append(fileMo1259O8oO888);
        LlLLL.m693O8oO888("CarboxFileProvider", sb.toString());
        return ParcelFileDescriptor.open(fileMo1259O8oO888, m1250O8oO888(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i7;
        File fileMo1259O8oO888 = this.f1228O8oO888.mo1259O8oO888(uri);
        if (strArr == null) {
            strArr = f1226Ooo;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i8 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i8] = "_display_name";
                i7 = i8 + 1;
                objArr[i8] = fileMo1259O8oO888.getName();
            } else {
                if ("_size".equals(str3)) {
                    strArr3[i8] = "_size";
                    i7 = i8 + 1;
                    objArr[i8] = Long.valueOf(fileMo1259O8oO888.length());
                }
            }
            i8 = i7;
        }
        String[] strArrM1256O8oO888 = m1256O8oO888(strArr3, i8);
        Object[] objArrM1255O8oO888 = m1255O8oO888(objArr, i8);
        MatrixCursor matrixCursor = new MatrixCursor(strArrM1256O8oO888, 1);
        matrixCursor.addRow(objArrM1255O8oO888);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Object[] m1255O8oO888(Object[] objArr, int i7) {
        Object[] objArr2 = new Object[i7];
        System.arraycopy(objArr, 0, objArr2, 0, i7);
        return objArr2;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String[] m1256O8oO888(String[] strArr, int i7) {
        String[] strArr2 = new String[i7];
        System.arraycopy(strArr, 0, strArr2, 0, i7);
        return strArr2;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static File m1253O8oO888(Context context, String str, Uri uri) {
        return m1252O8oO888(context, str).mo1259O8oO888(uri);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static IL1Iii m1252O8oO888(Context context, String str) {
        IL1Iii iL1IiiM1257Ooo;
        HashMap<String, IL1Iii> map = f1227o0o0;
        synchronized (map) {
            try {
                iL1IiiM1257Ooo = map.get(str);
                if (iL1IiiM1257Ooo == null) {
                    try {
                        iL1IiiM1257Ooo = m1257Ooo(context, str);
                        map.put(str, iL1IiiM1257Ooo);
                    } catch (IOException e7) {
                        e = e7;
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                    } catch (XmlPullParserException e8) {
                        e = e8;
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iL1IiiM1257Ooo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Uri m1251O8oO888(Context context, String str, File file) {
        return m1252O8oO888(context, str).mo1258O8oO888(file);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static int m1250O8oO888(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException("Invalid mode: " + str);
    }
}
