package com.google.android.libraries.navigation.internal.xa;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.xg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f39146a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f39149d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f39148c = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.xg.a f39147b = new k(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f39150e = new Object() { // from class: com.google.android.libraries.navigation.internal.xa.b
    };

    /* JADX WARN: Type inference failed for: r3v2, types: [com.google.android.libraries.navigation.internal.xa.b] */
    public d(c cVar) {
        this.f39146a = cVar.f39144a;
    }

    private final boolean h(Uri uri) {
        return (TextUtils.isEmpty(uri.getAuthority()) || this.f39146a.getPackageName().equals(uri.getAuthority())) ? false : true;
    }

    private static final void i() throws com.google.android.libraries.navigation.internal.xc.b {
        throw new com.google.android.libraries.navigation.internal.xc.b("Android backend cannot perform remote operations without a remote backend");
    }

    @Override // com.google.android.libraries.navigation.internal.xg.b
    protected final Uri a(Uri uri) throws IOException {
        if (h(uri)) {
            throw new com.google.android.libraries.navigation.internal.xc.d("Operation across authorities is not allowed.");
        }
        File fileC = c(uri);
        i iVar = new i();
        iVar.f39162a.path(fileC.getAbsolutePath());
        return iVar.f39162a.encodedFragment(com.google.android.libraries.navigation.internal.xd.e.a(iVar.f39163b.g())).build();
    }

    @Override // com.google.android.libraries.navigation.internal.xg.b
    protected final com.google.android.libraries.navigation.internal.xg.a b() {
        return this.f39147b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    @Override // com.google.android.libraries.navigation.internal.xg.b, com.google.android.libraries.navigation.internal.xg.a
    public final File c(Uri uri) throws IOException {
        byte b7;
        File filesDir;
        String str;
        Account account;
        if (h(uri)) {
            throw new IOException("operation is not permitted in other authorities.");
        }
        h hVar = new h(this.f39146a);
        if (!uri.getScheme().equals("android")) {
            throw new com.google.android.libraries.navigation.internal.xc.d("Scheme must be 'android'");
        }
        if (uri.getPathSegments().isEmpty()) {
            throw new com.google.android.libraries.navigation.internal.xc.d(String.format("Path must start with a valid logical location: %s", uri));
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new com.google.android.libraries.navigation.internal.xc.d("Did not expect uri to have query");
        }
        ArrayList arrayList = new ArrayList(uri.getPathSegments());
        switch ((String) arrayList.get(0)) {
            case "external":
                b7 = 5;
                break;
            case "cache":
                b7 = 3;
                break;
            case "files":
                b7 = 2;
                break;
            case "managed":
                b7 = 4;
                break;
            case "directboot-cache":
                b7 = 1;
                break;
            case "directboot-files":
                b7 = 0;
                break;
            default:
                b7 = -1;
                break;
        }
        if (b7 == 0) {
            filesDir = hVar.f39161a.createDeviceProtectedStorageContext().getFilesDir();
        } else if (b7 == 1) {
            filesDir = hVar.f39161a.createDeviceProtectedStorageContext().getCacheDir();
        } else if (b7 == 2) {
            filesDir = e.a(hVar.f39161a);
        } else if (b7 == 3) {
            filesDir = hVar.f39161a.getCacheDir();
        } else if (b7 == 4) {
            File file = new File(e.a(hVar.f39161a), "managed");
            if (arrayList.size() >= 3) {
                try {
                    String str2 = (String) arrayList.get(2);
                    Account account2 = a.f39143a;
                    if ("shared".equals(str2)) {
                        account = a.f39143a;
                    } else {
                        int iIndexOf = str2.indexOf(58);
                        com.google.android.libraries.navigation.internal.xd.f.a(iIndexOf >= 0, "Malformed account", new Object[0]);
                        account = new Account(str2.substring(iIndexOf + 1), str2.substring(0, iIndexOf));
                    }
                    if (!a.a(account)) {
                        throw new com.google.android.libraries.navigation.internal.xc.d("AccountManager cannot be null");
                    }
                } catch (IllegalArgumentException e7) {
                    throw new com.google.android.libraries.navigation.internal.xc.d(e7);
                }
            }
            filesDir = file;
        } else {
            if (b7 != 5) {
                throw new com.google.android.libraries.navigation.internal.xc.d(String.format("Path must start with a valid logical location: %s", uri));
            }
            filesDir = hVar.f39161a.getExternalFilesDir(null);
        }
        File file2 = new File(filesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
        Context context = this.f39146a;
        if (com.google.android.libraries.navigation.internal.mv.a.c() && !com.google.android.libraries.navigation.internal.mv.a.a(context)) {
            synchronized (this.f39148c) {
                try {
                    if (this.f39149d == null) {
                        this.f39149d = e.a(this.f39146a.createDeviceProtectedStorageContext()).getParentFile().getAbsolutePath();
                    }
                    str = this.f39149d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!file2.getAbsolutePath().startsWith(str)) {
                throw new com.google.android.libraries.navigation.internal.xc.b("Cannot access credential-protected data from direct boot");
            }
        }
        return file2;
    }

    @Override // com.google.android.libraries.navigation.internal.xg.b, com.google.android.libraries.navigation.internal.xg.a
    public final InputStream d(Uri uri) throws IOException {
        if (!h(uri)) {
            return b().d(a(uri));
        }
        i();
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.xg.a
    public final String e() {
        return "android";
    }

    @Override // com.google.android.libraries.navigation.internal.xg.b, com.google.android.libraries.navigation.internal.xg.a
    public final boolean f(Uri uri) throws IOException {
        if (!h(uri)) {
            return b().f(a(uri));
        }
        i();
        throw null;
    }
}
