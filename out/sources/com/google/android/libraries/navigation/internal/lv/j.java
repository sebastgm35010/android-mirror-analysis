package com.google.android.libraries.navigation.internal.lv;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kv.aa;
import com.google.android.libraries.navigation.internal.kv.q;
import com.google.android.libraries.navigation.internal.kv.r;
import com.google.android.libraries.navigation.internal.kz.ab;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.google.android.libraries.navigation.internal.kz.bb;
import com.google.android.libraries.navigation.internal.kz.p;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.locks.Lock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends ab implements com.google.android.libraries.navigation.internal.lu.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f28560t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p f28561u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Bundle f28562v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final Integer f28563w;

    public j(Context context, Looper looper, boolean z6, p pVar, Bundle bundle, q qVar, r rVar) {
        super(context, looper, 44, pVar, qVar, rVar);
        this.f28560t = true;
        this.f28561u = pVar;
        this.f28562v = bundle;
        this.f28563w = pVar.f28218g;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.ab, com.google.android.libraries.navigation.internal.kz.k, com.google.android.libraries.navigation.internal.kv.i
    public final int a() {
        return 12451000;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new f(iBinder);
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final String c() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final String d() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.libraries.navigation.internal.lu.e
    public final void e() {
        h(new com.google.android.libraries.navigation.internal.kz.h(this));
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k, com.google.android.libraries.navigation.internal.kv.i
    public final boolean n() {
        return this.f28560t;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    @Override // com.google.android.libraries.navigation.internal.lu.e
    public final void s(e eVar) {
        com.google.android.libraries.navigation.internal.ko.a aVar;
        try {
            Account account = this.f28561u.f28212a;
            if (account == null) {
                account = new Account("<<default account>>", "com.google");
            }
            if ("<<default account>>".equals(account.name)) {
                Context context = this.f28182b;
                ba.j(context);
                Lock lock = com.google.android.libraries.navigation.internal.kp.a.f27692a;
                lock.lock();
                try {
                    try {
                        if (com.google.android.libraries.navigation.internal.kp.a.f27693b == null) {
                            com.google.android.libraries.navigation.internal.kp.a.f27693b = new com.google.android.libraries.navigation.internal.kp.a(context.getApplicationContext());
                        }
                        com.google.android.libraries.navigation.internal.kp.a aVar2 = com.google.android.libraries.navigation.internal.kp.a.f27693b;
                        lock.unlock();
                        String strA = aVar2.a("defaultGoogleSignInAccount");
                        if (TextUtils.isEmpty(strA)) {
                            aVar = null;
                        } else {
                            String strA2 = aVar2.a("googleSignInAccount:" + strA);
                            if (strA2 != null) {
                                try {
                                    if (TextUtils.isEmpty(strA2)) {
                                        aVar = null;
                                    } else {
                                        JSONObject jSONObject = new JSONObject(strA2);
                                        String strOptString = jSONObject.optString("photoUrl");
                                        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
                                        long j7 = Long.parseLong(jSONObject.getString("expirationTime"));
                                        HashSet hashSet = new HashSet();
                                        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
                                        int length = jSONArray.length();
                                        for (int i7 = 0; i7 < length; i7++) {
                                            hashSet.add(new aa(jSONArray.getString(i7)));
                                        }
                                        String strOptString2 = jSONObject.optString("id");
                                        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
                                        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
                                        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
                                        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
                                        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
                                        String string = jSONObject.getString("obfuscatedIdentifier");
                                        ba.h(string);
                                        aVar = new com.google.android.libraries.navigation.internal.ko.a(strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j7, string, new ArrayList(hashSet), strOptString6, strOptString7);
                                        aVar.f27685f = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
                                    }
                                } catch (JSONException unused) {
                                }
                            } else {
                                aVar = null;
                            }
                        }
                    } catch (Throwable th) {
                        com.google.android.libraries.navigation.internal.kp.a.f27692a.unlock();
                        throw th;
                    }
                } catch (RemoteException unused2) {
                    return;
                }
            } else {
                aVar = null;
            }
            Integer num = this.f28563w;
            ba.j(num);
            ((g) u()).e(new k(1, new bb(2, account, num.intValue(), aVar)), eVar);
        } catch (RemoteException unused3) {
            eVar.c(new m(1, new com.google.android.libraries.navigation.internal.ku.a(8, null), null));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final Bundle t() {
        if (!this.f28182b.getPackageName().equals(this.f28561u.f28215d)) {
            this.f28562v.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f28561u.f28215d);
        }
        return this.f28562v;
    }
}
