package com.ta.utdid2.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import com.ta.utdid2.a.a.g;
import com.umeng.analytics.pro.bc;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private SharedPreferences f1336a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private b f1338a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private d f1339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f45785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f45786c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f45787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f45788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f45789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f45790i;
    private Context mContext;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharedPreferences.Editor f45784a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private b.a f1337a = null;

    /* JADX WARN: Code duplicated, block: B:59:0x0137  */
    public c(Context context, String str, String str2, boolean z6, boolean z7) throws Throwable {
        long j7;
        long j8;
        this.f45788g = false;
        this.f45789h = false;
        String externalStorageState = null;
        this.f1336a = null;
        this.f1338a = null;
        this.f1339a = null;
        this.f45787f = z6;
        this.f45790i = z7;
        this.f45785b = str2;
        this.f45786c = str;
        this.mContext = context;
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str2, 0);
            this.f1336a = sharedPreferences;
            j7 = sharedPreferences.getLong(bc.aO, 0L);
        } else {
            j7 = 0;
        }
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        if (g.m2446a(externalStorageState)) {
            this.f45789h = false;
            this.f45788g = false;
        } else if (externalStorageState.equals("mounted")) {
            this.f45789h = true;
            this.f45788g = true;
        } else if (externalStorageState.equals("mounted_ro")) {
            this.f45788g = true;
            this.f45789h = false;
        } else {
            this.f45789h = false;
            this.f45788g = false;
        }
        if ((!this.f45788g && !this.f45789h) || context == null || g.m2446a(str)) {
            j8 = 0;
        } else {
            d dVarA = a(str);
            this.f1339a = dVarA;
            if (dVarA != null) {
                try {
                    b bVarA = dVarA.a(str2, 0);
                    this.f1338a = bVarA;
                    j8 = bVarA.getLong(bc.aO, 0L);
                    try {
                        if (z7) {
                            j7 = this.f1336a.getLong("t2", 0L);
                            j8 = this.f1338a.getLong("t2", 0L);
                            if (j7 < j8 && j7 > 0) {
                                a(this.f1336a, this.f1338a);
                                this.f1338a = this.f1339a.a(str2, 0);
                            } else if (j7 > j8 && j8 > 0) {
                                a(this.f1338a, this.f1336a);
                                this.f1336a = context.getSharedPreferences(str2, 0);
                            } else if (j7 == 0 && j8 > 0) {
                                a(this.f1338a, this.f1336a);
                                this.f1336a = context.getSharedPreferences(str2, 0);
                            } else if ((j8 == 0 && j7 > 0) || j7 == j8) {
                                a(this.f1336a, this.f1338a);
                                this.f1338a = this.f1339a.a(str2, 0);
                            }
                        } else if (j7 > j8) {
                            a(this.f1336a, this.f1338a);
                            this.f1338a = this.f1339a.a(str2, 0);
                        } else if (j7 < j8) {
                            a(this.f1338a, this.f1336a);
                            this.f1336a = context.getSharedPreferences(str2, 0);
                        } else if (j7 == j8) {
                            a(this.f1336a, this.f1338a);
                            this.f1338a = this.f1339a.a(str2, 0);
                        }
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    j8 = 0;
                }
            } else {
                j8 = 0;
            }
        }
        if (j7 != j8 || (j7 == 0 && j8 == 0)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z8 = this.f45790i;
            if (!z8 || (z8 && j7 == 0 && j8 == 0)) {
                SharedPreferences sharedPreferences2 = this.f1336a;
                if (sharedPreferences2 != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                    editorEdit.putLong("t2", jCurrentTimeMillis);
                    editorEdit.commit();
                }
                try {
                    b bVar = this.f1338a;
                    if (bVar != null) {
                        b.a aVarA = bVar.a();
                        aVarA.a("t2", jCurrentTimeMillis);
                        aVarA.commit();
                    }
                } catch (Exception unused3) {
                }
            }
        }
    }

    private d a(String str) {
        File fileM2447a = m2447a(str);
        if (fileM2447a == null) {
            return null;
        }
        d dVar = new d(fileM2447a.getAbsolutePath());
        this.f1339a = dVar;
        return dVar;
    }

    private void b() throws Throwable {
        b bVar;
        SharedPreferences sharedPreferences;
        if (this.f45784a == null && (sharedPreferences = this.f1336a) != null) {
            this.f45784a = sharedPreferences.edit();
        }
        if (this.f45789h && this.f1337a == null && (bVar = this.f1338a) != null) {
            this.f1337a = bVar.a();
        }
        c();
    }

    private boolean c() throws Throwable {
        b bVar = this.f1338a;
        if (bVar == null) {
            return false;
        }
        boolean zB = bVar.b();
        if (!zB) {
            commit();
        }
        return zB;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    public boolean commit() throws Throwable {
        boolean z6;
        String externalStorageState;
        Context context;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editor = this.f45784a;
        if (editor == null) {
            z6 = true;
        } else {
            if (!this.f45790i && this.f1336a != null) {
                editor.putLong(bc.aO, jCurrentTimeMillis);
            }
            if (this.f45784a.commit()) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        if (this.f1336a != null && (context = this.mContext) != null) {
            this.f1336a = context.getSharedPreferences(this.f45785b, 0);
        }
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (Exception e7) {
            e7.printStackTrace();
            externalStorageState = null;
        }
        if (!g.m2446a(externalStorageState)) {
            if (externalStorageState.equals("mounted")) {
                if (this.f1338a == null) {
                    d dVarA = a(this.f45786c);
                    if (dVarA != null) {
                        b bVarA = dVarA.a(this.f45785b, 0);
                        this.f1338a = bVarA;
                        if (this.f45790i) {
                            a(bVarA, this.f1336a);
                        } else {
                            a(this.f1336a, bVarA);
                        }
                        this.f1337a = this.f1338a.a();
                    }
                } else {
                    try {
                        b.a aVar = this.f1337a;
                        if (aVar != null && !aVar.commit()) {
                            z6 = false;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            if (externalStorageState.equals("mounted") || (externalStorageState.equals("mounted_ro") && this.f1338a != null)) {
                try {
                    d dVar = this.f1339a;
                    if (dVar != null) {
                        this.f1338a = dVar.a(this.f45785b, 0);
                    }
                } catch (Exception unused2) {
                }
            }
        }
        return z6;
    }

    public String getString(String str) throws Throwable {
        c();
        SharedPreferences sharedPreferences = this.f1336a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!g.m2446a(string)) {
                return string;
            }
        }
        b bVar = this.f1338a;
        return bVar != null ? bVar.getString(str, "") : "";
    }

    public void putString(String str, String str2) throws Throwable {
        if (g.m2446a(str) || str.equals(bc.aO)) {
            return;
        }
        b();
        SharedPreferences.Editor editor = this.f45784a;
        if (editor != null) {
            editor.putString(str, str2);
        }
        b.a aVar = this.f1337a;
        if (aVar != null) {
            aVar.a(str, str2);
        }
    }

    public void remove(String str) throws Throwable {
        if (g.m2446a(str) || str.equals(bc.aO)) {
            return;
        }
        b();
        SharedPreferences.Editor editor = this.f45784a;
        if (editor != null) {
            editor.remove(str);
        }
        b.a aVar = this.f1337a;
        if (aVar != null) {
            aVar.a(str);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private File m2447a(String str) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return null;
        }
        File file = new File(String.format("%s%s%s", externalStorageDirectory.getAbsolutePath(), File.separator, str));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private void a(SharedPreferences sharedPreferences, b bVar) {
        b.a aVarA;
        if (sharedPreferences == null || bVar == null || (aVarA = bVar.a()) == null) {
            return;
        }
        aVarA.b();
        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                aVarA.a(key, (String) value);
            } else if (value instanceof Integer) {
                aVarA.a(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                aVarA.a(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                aVarA.a(key, ((Float) value).floatValue());
            } else if (value instanceof Boolean) {
                aVarA.a(key, ((Boolean) value).booleanValue());
            }
        }
        try {
            aVarA.commit();
        } catch (Exception unused) {
        }
    }

    private void a(b bVar, SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit;
        if (bVar == null || sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.clear();
        for (Map.Entry<String, ?> entry : bVar.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                editorEdit.putString(key, (String) value);
            } else if (value instanceof Integer) {
                editorEdit.putInt(key, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                editorEdit.putLong(key, ((Long) value).longValue());
            } else if (value instanceof Float) {
                editorEdit.putFloat(key, ((Float) value).floatValue());
            } else if (value instanceof Boolean) {
                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
            }
        }
        editorEdit.commit();
    }
}
