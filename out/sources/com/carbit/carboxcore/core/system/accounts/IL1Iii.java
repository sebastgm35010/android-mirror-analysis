package com.carbit.carboxcore.core.system.accounts;

import android.accounts.Account;
import android.accounts.AuthenticatorDescription;
import android.accounts.IAccountAuthenticator;
import android.accounts.IAccountAuthenticatorResponse;
import android.accounts.IAccountManagerResponse;
import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.core.util.AtomicFile;
import androidx.core.util.Preconditions;
import com.carbit.carbox.CBCore.x.LlLLL;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"InlinedApi"})
public class IL1Iii extends IBAccountManagerService.Stub implements com.carbit.carbox.CBCore.f.ILil, com.carbit.carbox.CBCore.k.ILil {

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public static final IL1Iii f946o0O0O = new IL1Iii();

    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public static final Account[] f947 = new Account[0];

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Map<Integer, BUserAccounts> f951Ooo = new HashMap();

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final C0451il f950O8 = new C0451il(null);

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final LinkedList<com.carbit.carbox.CBCore.g.ILil> f952o0o0 = new LinkedList<>();

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final LinkedHashMap<String, AbstractServiceConnectionC0450ILl> f953oO = new LinkedHashMap<>();
    public final Handler Oo0 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public final Context f949O = com.carbit.carboxcore.IL1Iii.m79800oOOo();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final com.carbit.carboxcore.core.system.pm.ILil f948O8oO888 = com.carbit.carboxcore.core.system.pm.ILil.m1100Ooo();

    public class I1I extends AbstractServiceConnectionC0450ILl {

        /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
        public final /* synthetic */ Account f954Oo8ooOo;

        /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
        public final /* synthetic */ String f955Oo;

        /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
        public final /* synthetic */ Bundle f956o0o8;

        /* JADX INFO: renamed from: 〇8〇0, reason: contains not printable characters */
        public final /* synthetic */ boolean f95780;

        /* JADX INFO: renamed from: 〇O8O00oo〇, reason: contains not printable characters */
        public final /* synthetic */ boolean f958O8O00oo;

        /* JADX INFO: renamed from: 〇oO00O, reason: contains not printable characters */
        public final /* synthetic */ String f959oO00O;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I1I(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, boolean z7, String str2, boolean z8, Bundle bundle, Account account, String str3, boolean z9, boolean z10, String str4) {
            super(IL1Iii.this, bUserAccounts, iAccountManagerResponse, str, z6, z7, str2, z8);
            this.f956o0o8 = bundle;
            this.f954Oo8ooOo = account;
            this.f955Oo = str3;
            this.f95780 = z9;
            this.f958O8O00oo = z10;
            this.f959oO00O = str4;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public String mo897O8oO888(long j7) {
            this.f956o0o8.keySet();
            return super.mo897O8oO888(j7) + ", getAuthToken, " + this.f954Oo8ooOo + ", authTokenType " + this.f955Oo + ", loginOptions " + this.f956o0o8 + ", notifyOnAuthFailure " + this.f95780;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl, android.accounts.IAccountAuthenticatorResponse
        public void onResult(Bundle bundle) {
            String string;
            if (bundle != null && (string = bundle.getString("authtoken")) != null) {
                String string2 = bundle.getString("authAccount");
                String string3 = bundle.getString("accountType");
                if (TextUtils.isEmpty(string3) || TextUtils.isEmpty(string2)) {
                    onError(5, "the type and name should not be empty");
                    return;
                }
                Account account = new Account(string2, string3);
                if (!this.f958O8O00oo) {
                    IL1Iii.this.m893Ooo(this.f973O80Oo0O, account, this.f955Oo, string);
                }
                long j7 = bundle.getLong("android.accounts.expiry", 0L);
                if (this.f958O8O00oo && j7 > System.currentTimeMillis()) {
                    IL1Iii.this.m879O8oO888(this.f973O80Oo0O, this.f954Oo8ooOo, this.f959oO00O, this.f955Oo, string, j7);
                }
            }
            super.onResult(bundle);
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public void mo898o0o0() throws RemoteException {
            this.f972OO8.getAuthToken(this, this.f954Oo8ooOo, this.f955Oo, this.f956o0o8);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.accounts.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class BinderC0045IL1Iii extends IAccountManagerResponse.Stub {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final /* synthetic */ IAccountManagerResponse f960O8oO888;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public final /* synthetic */ int f961O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final /* synthetic */ String f962Ooo;

        public BinderC0045IL1Iii(IAccountManagerResponse iAccountManagerResponse, String str, int i7) {
            this.f960O8oO888 = iAccountManagerResponse;
            this.f962Ooo = str;
            this.f961O8 = i7;
        }

        @Override // android.accounts.IAccountManagerResponse
        public void onError(int i7, String str) {
        }

        @Override // android.accounts.IAccountManagerResponse
        public void onResult(Bundle bundle) {
            Parcelable[] parcelableArray = bundle.getParcelableArray("accounts");
            Account[] accountArr = new Account[parcelableArray.length];
            for (int i7 = 0; i7 < parcelableArray.length; i7++) {
                accountArr[i7] = (Account) parcelableArray[i7];
            }
            IL1Iii.this.m878O8oO888(this.f960O8oO888, accountArr, this.f962Ooo, this.f961O8);
        }
    }

    public static final class ILL {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final AuthenticatorDescription f964O8oO888;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final ServiceInfo f965Ooo;

        public ILL(AuthenticatorDescription authenticatorDescription, ServiceInfo serviceInfo) {
            this.f964O8oO888 = authenticatorDescription;
            this.f965Ooo = serviceInfo;
        }
    }

    public class ILil extends AbstractServiceConnectionC0450ILl {

        /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
        public final /* synthetic */ IAccountManagerResponse f966Oo8ooOo;

        /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
        public final /* synthetic */ BUserAccounts f967Oo;

        /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
        public final /* synthetic */ Account f968o0o8;

        /* JADX INFO: renamed from: 〇8〇0, reason: contains not printable characters */
        public final /* synthetic */ int f96980;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ILil(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, boolean z7, String str2, boolean z8, Account account, IAccountManagerResponse iAccountManagerResponse2, BUserAccounts bUserAccounts2, int i7) {
            super(IL1Iii.this, bUserAccounts, iAccountManagerResponse, str, z6, z7, str2, z8);
            this.f968o0o8 = account;
            this.f966Oo8ooOo = iAccountManagerResponse2;
            this.f967Oo = bUserAccounts2;
            this.f96980 = i7;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo897O8oO888(long j7) {
            return super.mo897O8oO888(j7) + ", getAccountCredentialsForClone, " + this.f968o0o8.type;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl, android.accounts.IAccountAuthenticatorResponse
        public void onResult(Bundle bundle) {
            if (bundle != null && bundle.getBoolean("booleanResult", false)) {
                IL1Iii.this.m877O8oO888(this.f966Oo8ooOo, bundle, this.f968o0o8, this.f967Oo, this.f96980);
            }
            super.onResult(bundle);
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: 〇o0〇o0 */
        public void mo898o0o0() throws RemoteException {
            this.f972OO8.getAccountCredentialsForCloning(this, this.f968o0o8);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.accounts.IL1Iii$IL丨丨l, reason: invalid class name and case insensitive filesystem */
    public abstract class AbstractServiceConnectionC0450ILl extends IAccountAuthenticatorResponse.Stub implements IBinder.DeathRecipient, ServiceConnection {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public IAccountManagerResponse f971O8oO888;

        /* JADX INFO: renamed from: OO〇8, reason: contains not printable characters */
        public IAccountAuthenticator f972OO8;
        public final boolean Oo0;

        /* JADX INFO: renamed from: O〇80Oo0O, reason: contains not printable characters */
        public final BUserAccounts f973O80Oo0O;

        /* JADX INFO: renamed from: oo0〇OO〇O8, reason: contains not printable characters */
        public final boolean f974oo0OOO8;

        /* JADX INFO: renamed from: 〇00oOOo, reason: contains not printable characters */
        public int f97500oOOo;

        /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
        public final boolean f976O;

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public final boolean f977O8;

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public final String f978Ooo;

        /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
        public final long f979o0o0;

        /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
        public final String f980oO;

        /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
        public int f981o0O0O;

        /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
        public int f982;

        public AbstractServiceConnectionC0450ILl(IL1Iii iL1Iii, BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, boolean z7, String str2, boolean z8) {
            this(bUserAccounts, iAccountManagerResponse, str, z6, z7, str2, z8, false);
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public void m899O8oO888() {
            Log.isLoggable("BAccountManagerService", 2);
            if (m901O8oO888(this.f978Ooo)) {
                return;
            }
            m904oO();
            onError(1, "bind failure");
        }

        public final void Oo0() {
            if (this.f972OO8 != null) {
                this.f972OO8 = null;
                IL1Iii.this.f949O.unbindService(this);
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.f971O8oO888 = null;
            close();
        }

        public final void close() {
            synchronized (IL1Iii.this.f953oO) {
                try {
                    if (IL1Iii.this.f953oO.remove(toString()) == null) {
                        return;
                    }
                    IAccountManagerResponse iAccountManagerResponse = this.f971O8oO888;
                    if (iAccountManagerResponse != null) {
                        iAccountManagerResponse.asBinder().unlinkToDeath(this, 0);
                        this.f971O8oO888 = null;
                    }
                    m903Ooo();
                    Oo0();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.accounts.IAccountAuthenticatorResponse
        public void onError(int i7, String str) {
            this.f97500oOOo++;
            IAccountManagerResponse iAccountManagerResponseM902O8 = m902O8();
            if (iAccountManagerResponseM902O8 != null) {
                if (Log.isLoggable("BAccountManagerService", 2)) {
                    iAccountManagerResponseM902O8.toString();
                }
                try {
                    iAccountManagerResponseM902O8.onError(i7, str);
                    return;
                } catch (RemoteException unused) {
                }
            }
            Log.isLoggable("BAccountManagerService", 2);
        }

        @Override // android.accounts.IAccountAuthenticatorResponse
        public void onRequestContinued() {
            this.f982++;
        }

        public void onResult(Bundle bundle) {
            Intent intent;
            boolean z6 = true;
            this.f981o0O0O++;
            if (bundle != null) {
                boolean z7 = bundle.getBoolean("booleanResult", false);
                boolean z8 = bundle.containsKey("authAccount") && bundle.containsKey("accountType");
                if (!this.f976O || (!z7 && !z8)) {
                    z6 = false;
                }
                if (z6 || this.Oo0) {
                    boolean zM884O8oO888 = IL1Iii.this.m884O8oO888(this.f980oO, this.f978Ooo, this.f973O80Oo0O.f945Ooo);
                    if (z6 && zM884O8oO888) {
                        IL1Iii.this.m890O8(this.f973O80Oo0O, new Account(this.f980oO, this.f978Ooo));
                    }
                    if (this.Oo0) {
                        bundle.putLong("lastAuthenticatedTime", zM884O8oO888 ? this.f973O80Oo0O.m848O8(new Account(this.f980oO, this.f978Ooo)) : -1L);
                    }
                }
            }
            if (bundle != null) {
                intent = (Intent) bundle.getParcelable("intent");
                if (intent != null && !m900O8oO888(Binder.getCallingUid(), intent)) {
                    onError(5, "invalid intent in bundle returned");
                    return;
                }
            } else {
                intent = null;
            }
            IAccountManagerResponse iAccountManagerResponseM902O8 = (this.f977O8 && bundle != null && bundle.containsKey("intent")) ? this.f971O8oO888 : m902O8();
            if (iAccountManagerResponseM902O8 != null) {
                try {
                    if (bundle == null) {
                        if (Log.isLoggable("BAccountManagerService", 2)) {
                            iAccountManagerResponseM902O8.toString();
                        }
                        iAccountManagerResponseM902O8.onError(5, "null bundle returned");
                        return;
                    }
                    if (this.f974oo0OOO8) {
                        bundle.remove("authtoken");
                    }
                    if (Log.isLoggable("BAccountManagerService", 2)) {
                        iAccountManagerResponseM902O8.toString();
                    }
                    if (bundle.getInt("errorCode", -1) <= 0 || intent != null) {
                        iAccountManagerResponseM902O8.onResult(bundle);
                    } else {
                        iAccountManagerResponseM902O8.onError(bundle.getInt("errorCode"), bundle.getString("errorMessage"));
                    }
                } catch (RemoteException unused) {
                    Log.isLoggable("BAccountManagerService", 2);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.f972OO8 = IAccountAuthenticator.Stub.asInterface(iBinder);
            try {
                mo898o0o0();
            } catch (RemoteException unused) {
                onError(1, "remote exception");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            this.f972OO8 = null;
            IAccountManagerResponse iAccountManagerResponseM902O8 = m902O8();
            if (iAccountManagerResponseM902O8 != null) {
                try {
                    iAccountManagerResponseM902O8.onError(1, "disconnected");
                } catch (RemoteException unused) {
                    Log.isLoggable("BAccountManagerService", 2);
                }
            }
        }

        /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
        public IAccountManagerResponse m902O8() {
            IAccountManagerResponse iAccountManagerResponse = this.f971O8oO888;
            if (iAccountManagerResponse == null) {
                return null;
            }
            close();
            return iAccountManagerResponse;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public void m903Ooo() {
            IL1Iii.this.Oo0.removeMessages(3, this);
        }

        /* JADX INFO: renamed from: 〇o0〇o0 */
        public abstract void mo898o0o0() throws RemoteException;

        /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
        public String m904oO() {
            return mo897O8oO888(SystemClock.elapsedRealtime());
        }

        public AbstractServiceConnectionC0450ILl(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, boolean z7, String str2, boolean z8, boolean z9) {
            this.f981o0O0O = 0;
            this.f982 = 0;
            this.f97500oOOo = 0;
            this.f972OO8 = null;
            if (str == null) {
                throw new IllegalArgumentException("accountType is null");
            }
            this.f973O80Oo0O = bUserAccounts;
            this.f974oo0OOO8 = z7;
            this.f971O8oO888 = iAccountManagerResponse;
            this.f978Ooo = str;
            this.f977O8 = z6;
            this.f979o0o0 = SystemClock.elapsedRealtime();
            this.f980oO = str2;
            this.Oo0 = z8;
            this.f976O = z9;
            synchronized (IL1Iii.this.f953oO) {
                IL1Iii.this.f953oO.put(toString(), this);
            }
            if (iAccountManagerResponse != null) {
                try {
                    iAccountManagerResponse.asBinder().linkToDeath(this, 0);
                } catch (RemoteException unused) {
                    this.f971O8oO888 = null;
                    binderDied();
                }
            }
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final boolean m901O8oO888(String str) {
            ILL ill = IL1Iii.this.f950O8.f1009O8oO888.get(str);
            if (ill == null) {
                Log.isLoggable("BAccountManagerService", 2);
                return false;
            }
            Intent intent = new Intent();
            intent.setAction("android.accounts.AccountAuthenticator");
            ServiceInfo serviceInfo = ill.f965Ooo;
            ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
            intent.setComponent(componentName);
            intent.putExtra("_cAr_b_oX_|_UserId", this.f973O80Oo0O.f945Ooo);
            if (Log.isLoggable("BAccountManagerService", 2)) {
                componentName.toString();
            }
            if (IL1Iii.this.f949O.bindService(intent, this, 1)) {
                return true;
            }
            if (Log.isLoggable("BAccountManagerService", 2)) {
                componentName.toString();
            }
            return false;
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public boolean m900O8oO888(int i7, Intent intent) {
            if (intent.getClipData() == null) {
                intent.setClipData(ClipData.newPlainText(null, null));
            }
            intent.setFlags(intent.getFlags() & (-196));
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return IL1Iii.this.f948O8oO888.resolveActivity(intent, 0, null, this.f973O80Oo0O.f945Ooo) != null;
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo897O8oO888(long j7) {
            StringBuilder sb = new StringBuilder();
            sb.append("Session: expectLaunch ");
            sb.append(this.f977O8);
            sb.append(", connected ");
            sb.append(this.f972OO8 != null);
            sb.append(", stats (");
            sb.append(this.f981o0O0O);
            sb.append("/");
            sb.append(this.f982);
            sb.append("/");
            sb.append(this.f97500oOOo);
            sb.append("), lifetime ");
            sb.append((j7 - this.f979o0o0) / 1000.0d);
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.accounts.IL1Iii$I丨L, reason: invalid class name */
    public class IL extends AbstractServiceConnectionC0450ILl {

        /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
        public final /* synthetic */ String[] f983Oo8ooOo;

        /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
        public final /* synthetic */ Bundle f984Oo;

        /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
        public final /* synthetic */ String f985o0o8;

        /* JADX INFO: renamed from: 〇8〇0, reason: contains not printable characters */
        public final /* synthetic */ String f98680;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IL(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, boolean z7, String str2, boolean z8, boolean z9, String str3, String[] strArr, Bundle bundle, String str4) {
            super(bUserAccounts, iAccountManagerResponse, str, z6, z7, str2, z8, z9);
            this.f985o0o8 = str3;
            this.f983Oo8ooOo = strArr;
            this.f984Oo = bundle;
            this.f98680 = str4;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo897O8oO888(long j7) {
            return super.mo897O8oO888(j7) + ", addAccount, accountType " + this.f98680 + ", requiredFeatures " + Arrays.toString(this.f983Oo8ooOo);
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: 〇o0〇o0 */
        public void mo898o0o0() throws RemoteException {
            this.f972OO8.addAccount(this, this.f978Ooo, this.f985o0o8, this.f983Oo8ooOo, this.f984Oo);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.accounts.IL1Iii$I丨iL, reason: invalid class name */
    public class IiL extends AbstractServiceConnectionC0450ILl {

        /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
        public final /* synthetic */ String f988Oo8ooOo;

        /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
        public final /* synthetic */ String f990o0o8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IiL(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, boolean z7, String str2, boolean z8, String str3, String str4) {
            super(IL1Iii.this, bUserAccounts, iAccountManagerResponse, str, z6, z7, str2, z8);
            this.f990o0o8 = str3;
            this.f988Oo8ooOo = str4;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo897O8oO888(long j7) {
            return super.mo897O8oO888(j7) + ", getAuthTokenLabel, " + this.f990o0o8 + ", authTokenType " + this.f988Oo8ooOo;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl, android.accounts.IAccountAuthenticatorResponse
        public void onResult(Bundle bundle) {
            if (bundle != null) {
                String string = bundle.getString("authTokenLabelKey");
                Bundle bundle2 = new Bundle();
                bundle2.putString("authTokenLabelKey", string);
                super.onResult(bundle2);
            }
            super.onResult(null);
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: 〇o0〇o0 */
        public void mo898o0o0() throws RemoteException {
            this.f972OO8.getAuthTokenLabel(this, this.f988Oo8ooOo);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.accounts.IL1Iii$Ll丨1, reason: invalid class name */
    public class Ll1 extends AbstractServiceConnectionC0450ILl {

        /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
        public volatile Account[] f991Oo8ooOo;

        /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
        public volatile ArrayList<Account> f992Oo;

        /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
        public final String[] f993o0o8;

        /* JADX INFO: renamed from: 〇8〇0, reason: contains not printable characters */
        public volatile int f99480;

        /* JADX INFO: renamed from: 〇O8O00oo〇, reason: contains not printable characters */
        public final String f995O8O00oo;

        /* JADX INFO: renamed from: 〇oO00O, reason: contains not printable characters */
        public final boolean f996oO00O;

        public Ll1(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i7, String str2, boolean z6) {
            super(IL1Iii.this, bUserAccounts, iAccountManagerResponse, str, false, true, null, false);
            this.f991Oo8ooOo = null;
            this.f992Oo = null;
            this.f99480 = 0;
            this.f993o0o8 = strArr;
            this.f995O8O00oo = str2;
            this.f996oO00O = z6;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo897O8oO888(long j7) {
            StringBuilder sb = new StringBuilder();
            sb.append(super.mo897O8oO888(j7));
            sb.append(", getAccountsByTypeAndFeatures, ");
            String[] strArr = this.f993o0o8;
            sb.append(strArr != null ? TextUtils.join(",", strArr) : null);
            return sb.toString();
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl, android.accounts.IAccountAuthenticatorResponse
        public void onResult(Bundle bundle) {
            this.f981o0O0O++;
            if (bundle == null) {
                onError(5, "null bundle");
                return;
            }
            if (bundle.getBoolean("booleanResult", false)) {
                this.f992Oo.add(this.f991Oo8ooOo[this.f99480]);
            }
            this.f99480++;
            m905O();
        }

        /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
        public void m905O() {
            if (this.f99480 >= this.f991Oo8ooOo.length) {
                m906o0O0O();
                return;
            }
            IAccountAuthenticator iAccountAuthenticator = this.f972OO8;
            if (iAccountAuthenticator == null) {
                if (Log.isLoggable("BAccountManagerService", 2)) {
                    m904oO();
                }
            } else {
                try {
                    iAccountAuthenticator.hasFeatures(this, this.f991Oo8ooOo[this.f99480], this.f993o0o8);
                } catch (RemoteException unused) {
                    onError(1, "remote exception");
                }
            }
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: 〇o0〇o0 */
        public void mo898o0o0() throws RemoteException {
            this.f991Oo8ooOo = IL1Iii.this.m887O8oO888(this.f973O80Oo0O, this.f978Ooo, this.f995O8O00oo, this.f996oO00O);
            this.f992Oo = new ArrayList<>(this.f991Oo8ooOo.length);
            this.f99480 = 0;
            m905O();
        }

        /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
        public void m906o0O0O() {
            IAccountManagerResponse iAccountManagerResponseM902O8 = m902O8();
            if (iAccountManagerResponseM902O8 != null) {
                try {
                    int size = this.f992Oo.size();
                    Account[] accountArr = new Account[size];
                    for (int i7 = 0; i7 < size; i7++) {
                        accountArr[i7] = this.f992Oo.get(i7);
                    }
                    if (Log.isLoggable("BAccountManagerService", 2)) {
                        iAccountManagerResponseM902O8.toString();
                    }
                    Bundle bundle = new Bundle();
                    bundle.putParcelableArray("accounts", accountArr);
                    iAccountManagerResponseM902O8.onResult(bundle);
                } catch (RemoteException unused) {
                    Log.isLoggable("BAccountManagerService", 2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.accounts.IL1Iii$L丨1丨1丨I, reason: invalid class name */
    public class L11I extends AbstractServiceConnectionC0450ILl {

        /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
        public final /* synthetic */ int f997Oo8ooOo;

        /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
        public final /* synthetic */ Bundle f998Oo;

        /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
        public final /* synthetic */ Account f999o0o8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public L11I(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, boolean z7, String str2, boolean z8, Account account, int i7, Bundle bundle) {
            super(IL1Iii.this, bUserAccounts, iAccountManagerResponse, str, z6, z7, str2, z8);
            this.f999o0o8 = account;
            this.f997Oo8ooOo = i7;
            this.f998Oo = bundle;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo897O8oO888(long j7) {
            return super.mo897O8oO888(j7) + ", getAccountCredentialsForClone, " + this.f999o0o8.type;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl, android.accounts.IAccountAuthenticatorResponse
        public void onError(int i7, String str) {
            super.onError(i7, str);
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl, android.accounts.IAccountAuthenticatorResponse
        public void onResult(Bundle bundle) {
            super.onResult(bundle);
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: 〇o0〇o0 */
        public void mo898o0o0() throws RemoteException {
            IL1Iii iL1Iii = IL1Iii.this;
            for (Account account : iL1Iii.m886O8oO888(this.f997Oo8ooOo, iL1Iii.f949O.getPackageName())) {
                if (account.equals(this.f999o0o8)) {
                    this.f972OO8.addAccountFromCredentials(this, this.f999o0o8, this.f998Oo);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.accounts.IL1Iii$iI丨LLL1, reason: invalid class name */
    public class iILLL1 extends AbstractServiceConnectionC0450ILl {

        /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
        public final /* synthetic */ String f1002o0o8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public iILLL1(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, boolean z7, String str2, boolean z8, String str3) {
            super(IL1Iii.this, bUserAccounts, iAccountManagerResponse, str, z6, z7, str2, z8);
            this.f1002o0o8 = str3;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo897O8oO888(long j7) {
            return super.mo897O8oO888(j7) + ", editProperties, accountType " + this.f1002o0o8;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: 〇o0〇o0 */
        public void mo898o0o0() throws RemoteException {
            this.f972OO8.editProperties(this, this.f978Ooo);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.accounts.IL1Iii$lIi丨I, reason: invalid class name */
    public class lIiI extends AbstractServiceConnectionC0450ILl {

        /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
        public final Account f1004o0o8;

        public lIiI(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, Account account, boolean z6) {
            super(IL1Iii.this, bUserAccounts, iAccountManagerResponse, account.type, z6, true, account.name, false);
            this.f1004o0o8 = account;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo897O8oO888(long j7) {
            return super.mo897O8oO888(j7) + ", removeAccount, account " + this.f1004o0o8;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl, android.accounts.IAccountAuthenticatorResponse
        public void onResult(Bundle bundle) {
            if (bundle != null && bundle.containsKey("booleanResult") && !bundle.containsKey("intent")) {
                if (bundle.getBoolean("booleanResult")) {
                    IL1Iii.this.m894Ooo(this.f973O80Oo0O, this.f1004o0o8);
                }
                IAccountManagerResponse iAccountManagerResponseM902O8 = m902O8();
                if (iAccountManagerResponseM902O8 != null) {
                    if (Log.isLoggable("BAccountManagerService", 2)) {
                        iAccountManagerResponseM902O8.toString();
                    }
                    try {
                        iAccountManagerResponseM902O8.onResult(bundle);
                    } catch (RemoteException e7) {
                        LlLLL.m698Ooo("BAccountManagerService", "Error calling onResult()", e7);
                    }
                }
            }
            super.onResult(bundle);
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: 〇o0〇o0 */
        public void mo898o0o0() throws RemoteException {
            this.f972OO8.getAccountRemovalAllowed(this, this.f1004o0o8);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.accounts.IL1Iii$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends AbstractServiceConnectionC0450ILl {

        /* JADX INFO: renamed from: O〇o8ooOo〇, reason: contains not printable characters */
        public final /* synthetic */ String f1005Oo8ooOo;

        /* JADX INFO: renamed from: O〇〇〇o, reason: contains not printable characters */
        public final /* synthetic */ Bundle f1006Oo;

        /* JADX INFO: renamed from: o0o8〇, reason: contains not printable characters */
        public final /* synthetic */ Account f1007o0o8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public lLi1LL(BUserAccounts bUserAccounts, IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, boolean z7, String str2, boolean z8, boolean z9, Account account, String str3, Bundle bundle) {
            super(bUserAccounts, iAccountManagerResponse, str, z6, z7, str2, z8, z9);
            this.f1007o0o8 = account;
            this.f1005Oo8ooOo = str3;
            this.f1006Oo = bundle;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: O8〇oO8〇88 */
        public String mo897O8oO888(long j7) {
            Bundle bundle = this.f1006Oo;
            if (bundle != null) {
                bundle.keySet();
            }
            return super.mo897O8oO888(j7) + ", updateCredentials, " + this.f1007o0o8 + ", authTokenType " + this.f1005Oo8ooOo + ", loginOptions " + this.f1006Oo;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IL1Iii.AbstractServiceConnectionC0450ILl
        /* JADX INFO: renamed from: 〇o0〇o0 */
        public void mo898o0o0() throws RemoteException {
            this.f972OO8.updateCredentials(this, this.f1007o0o8, this.f1005Oo8ooOo, this.f1006Oo);
        }
    }

    /* JADX INFO: renamed from: com.carbit.carboxcore.core.system.accounts.IL1Iii$丨il, reason: invalid class name and case insensitive filesystem */
    public static final class C0451il {

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public final Map<String, ILL> f1009O8oO888;

        private C0451il() {
            this.f1009O8oO888 = new HashMap();
        }

        public /* synthetic */ C0451il(BinderC0045IL1Iii binderC0045IL1Iii) {
            this();
        }
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public boolean accountAuthenticated(Account account, int i7) {
        Objects.requireNonNull(account, "account cannot be null");
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        if (bUserAccountsM870O8oO888 == null) {
            return false;
        }
        return m890O8(bUserAccountsM870O8oO888, account);
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void addAccount(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z6, Bundle bundle, int i7) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("accountType is null");
        }
        new IL(m870O8oO888(i7), iAccountManagerResponse, str, z6, true, null, false, true, str2, strArr, bundle == null ? new Bundle() : bundle, str).m899O8oO888();
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void addAccountAsUser(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z6, Bundle bundle, int i7) {
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public boolean addAccountExplicitly(Account account, String str, Bundle bundle, int i7) {
        return addAccountExplicitlyWithVisibility(account, str, bundle, null, i7);
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public boolean addAccountExplicitlyWithVisibility(Account account, String str, Bundle bundle, Map map, int i7) {
        return m883O8oO888(m870O8oO888(i7), account, str, bundle, (Map<String, Integer>) map);
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void clearPassword(Account account, int i7) {
        setPassword(account, null, i7);
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void confirmCredentialsAsUser(IAccountManagerResponse iAccountManagerResponse, Account account, Bundle bundle, boolean z6, int i7) {
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void copyAccountToUser(IAccountManagerResponse iAccountManagerResponse, Account account, int i7, int i8) {
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        BUserAccounts bUserAccountsM870O8oO889 = m870O8oO888(i8);
        if (bUserAccountsM870O8oO888 != null && bUserAccountsM870O8oO889 != null) {
            LlLLL.m693O8oO888("BAccountManagerService", "Copying account " + account.toString() + " from user " + i7 + " to user " + i8);
            new ILil(bUserAccountsM870O8oO888, iAccountManagerResponse, account.type, false, false, account.name, false, account, iAccountManagerResponse, bUserAccountsM870O8oO889, i7).m899O8oO888();
            return;
        }
        if (iAccountManagerResponse != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("booleanResult", false);
            try {
                iAccountManagerResponse.onResult(bundle);
            } catch (RemoteException e7) {
                LlLLL.Oo0("BAccountManagerService", "Failed to report error back to the client." + e7);
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void editProperties(IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, int i7) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("accountType is null");
        }
        new iILLL1(m870O8oO888(i7), iAccountManagerResponse, str, z6, true, null, false, str).m899O8oO888();
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void getAccountByTypeAndFeatures(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i7) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("accountType is null");
        }
        String strM889O8 = m889O8();
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        if (com.carbit.carbox.CBCore.x.ILil.m671O8oO888(strArr)) {
            m878O8oO888(iAccountManagerResponse, m887O8oO888(bUserAccountsM870O8oO888, str, strM889O8, true), strM889O8, i7);
        } else {
            new Ll1(bUserAccountsM870O8oO888, new BinderC0045IL1Iii(iAccountManagerResponse, strM889O8, i7), str, strArr, i7, strM889O8, true).m899O8oO888();
        }
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public int getAccountVisibility(Account account, String str, int i7) {
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "packageName cannot be null");
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        if ("android:accounts:key_legacy_visible".equals(str)) {
            int iM869O8oO888 = m869O8oO888(account, str, bUserAccountsM870O8oO888);
            if (iM869O8oO888 != 0) {
                return iM869O8oO888;
            }
            return 2;
        }
        if (!"android:accounts:key_legacy_not_visible".equals(str)) {
            return m891Ooo(account, str, bUserAccountsM870O8oO888).intValue();
        }
        int iM869O8oO889 = m869O8oO888(account, str, bUserAccountsM870O8oO888);
        if (iM869O8oO889 != 0) {
            return iM869O8oO889;
        }
        return 4;
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public Map getAccountsAndVisibilityForPackage(String str, String str2, int i7) {
        Integer num;
        HashMap map = new HashMap();
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        synchronized (bUserAccountsM870O8oO888.f943O8oO888) {
            try {
                for (BAccount bAccount : bUserAccountsM870O8oO888.f944O8) {
                    if (bAccount.f938O8oO888.type.equals(str2) && (num = bUserAccountsM870O8oO888.m847O(bAccount.f938O8oO888).get(str)) != null) {
                        map.put(bAccount.f938O8oO888, num);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map;
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public Account[] getAccountsAsUser(String str, int i7) {
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        ArrayList arrayList = new ArrayList();
        synchronized (bUserAccountsM870O8oO888.f943O8oO888) {
            try {
                for (BAccount bAccount : bUserAccountsM870O8oO888.f944O8) {
                    if (bAccount.f938O8oO888.type.equals(str)) {
                        arrayList.add(bAccount.f938O8oO888);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (Account[]) arrayList.toArray(new Account[0]);
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void getAccountsByFeatures(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i7) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (str == null) {
            throw new IllegalArgumentException("accountType is null");
        }
        String strM889O8 = m889O8();
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        if (strArr != null && strArr.length != 0) {
            new Ll1(bUserAccountsM870O8oO888, iAccountManagerResponse, str, strArr, i7, strM889O8, false).m899O8oO888();
            return;
        }
        Account[] accountArrM887O8oO888 = m887O8oO888(bUserAccountsM870O8oO888, str, strM889O8, false);
        Bundle bundle = new Bundle();
        bundle.putParcelableArray("accounts", accountArrM887O8oO888);
        m876O8oO888(iAccountManagerResponse, bundle);
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public Account[] getAccountsByTypeForPackage(String str, String str2, int i7) {
        Integer num;
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        ArrayList arrayList = new ArrayList();
        synchronized (bUserAccountsM870O8oO888.f943O8oO888) {
            try {
                for (BAccount bAccount : bUserAccountsM870O8oO888.f944O8) {
                    if (bAccount.f938O8oO888.type.equals(str) && (num = bAccount.f941o0o0.get(str2)) != null && num.intValue() == 1) {
                        arrayList.add(bAccount.f938O8oO888);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (Account[]) arrayList.toArray(new Account[0]);
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public Account[] getAccountsForPackage(String str, int i7, int i8) {
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i8);
        ArrayList arrayList = new ArrayList();
        synchronized (bUserAccountsM870O8oO888.f943O8oO888) {
            try {
                for (BAccount bAccount : bUserAccountsM870O8oO888.f944O8) {
                    Integer num = bAccount.f941o0o0.get(str);
                    if (num != null && num.intValue() == 1) {
                        arrayList.add(bAccount.f938O8oO888);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (Account[]) arrayList.toArray(new Account[0]);
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void getAuthToken(IAccountManagerResponse iAccountManagerResponse, Account account, String str, boolean z6, boolean z7, Bundle bundle, int i7) {
        String strM873O8oO888;
        String strM872O8oO888;
        Preconditions.checkArgument(iAccountManagerResponse != null, "response cannot be null");
        try {
            if (account == null) {
                LlLLL.Oo0("BAccountManagerService", "getAuthToken called with null account");
                iAccountManagerResponse.onError(7, "account is null");
                return;
            }
            if (str == null) {
                LlLLL.Oo0("BAccountManagerService", "getAuthToken called with null authTokenType");
                iAccountManagerResponse.onError(7, "authTokenType is null");
                return;
            }
            BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
            ILL ill = this.f950O8.f1009O8oO888.get(account.type);
            boolean z8 = ill != null && ill.f964O8oO888.customTokens;
            String string = bundle.getString("androidPackageName");
            bundle.putInt("callerUid", Binder.getCallingUid());
            bundle.putInt("callerPid", Binder.getCallingPid());
            if (z6) {
                bundle.putBoolean("notifyOnAuthFailure", true);
            }
            if (!z8 && (strM872O8oO888 = m872O8oO888(bUserAccountsM870O8oO888, account, str)) != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("authtoken", strM872O8oO888);
                bundle2.putString("authAccount", account.name);
                bundle2.putString("accountType", account.type);
                m876O8oO888(iAccountManagerResponse, bundle2);
                return;
            }
            if (!z8 || (strM873O8oO888 = m873O8oO888(bUserAccountsM870O8oO888, account, str, string)) == null) {
                new I1I(bUserAccountsM870O8oO888, iAccountManagerResponse, account.type, z7, false, account.name, false, bundle, account, str, z6, z8, string).m899O8oO888();
                return;
            }
            Log.isLoggable("BAccountManagerService", 2);
            Bundle bundle3 = new Bundle();
            bundle3.putString("authtoken", strM873O8oO888);
            bundle3.putString("authAccount", account.name);
            bundle3.putString("accountType", account.type);
            m876O8oO888(iAccountManagerResponse, bundle3);
        } catch (RemoteException e7) {
            LlLLL.Oo0("BAccountManagerService", "Failed to report error back to the client." + e7);
        }
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void getAuthTokenLabel(IAccountManagerResponse iAccountManagerResponse, String str, String str2, int i7) {
        Preconditions.checkArgument(str != null, "accountType cannot be null");
        Preconditions.checkArgument(str2 != null, "authTokenType cannot be null");
        new IiL(m870O8oO888(i7), iAccountManagerResponse, str, false, false, null, false, str, str2).m899O8oO888();
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public AuthenticatorDescription[] getAuthenticatorTypes(int i7) {
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        ArrayList arrayList = new ArrayList();
        synchronized (bUserAccountsM870O8oO888.f943O8oO888) {
            try {
                LlLLL.m693O8oO888("BAccountManagerService", "getAuthenticatorTypes: userAccounts.accounts.size=" + bUserAccountsM870O8oO888.f944O8.size());
                for (BAccount bAccount : bUserAccountsM870O8oO888.f944O8) {
                    LlLLL.m693O8oO888("BAccountManagerService", "getAuthenticatorTypes: account.account=" + bAccount.f938O8oO888);
                    ILL ill = this.f950O8.f1009O8oO888.get(bAccount.f938O8oO888.type);
                    if (ill != null) {
                        arrayList.add(ill.f964O8oO888);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return (AuthenticatorDescription[]) arrayList.toArray(new AuthenticatorDescription[0]);
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public String getPassword(Account account, int i7) {
        if (Log.isLoggable("BAccountManagerService", 2)) {
            Objects.toString(account);
            Binder.getCallingUid();
            Binder.getCallingPid();
        }
        if (account != null) {
            return m871O8oO888(m870O8oO888(i7), account);
        }
        throw new IllegalArgumentException("account is null");
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public String getUserData(Account account, String str, int i7) {
        if (Log.isLoggable("BAccountManagerService", 2)) {
            String.format("getUserData( account: %s, key: %s, callerUid: %s, pid: %s", account, str, Integer.valueOf(Binder.getCallingUid()), Integer.valueOf(Binder.getCallingPid()));
        }
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "key cannot be null");
        return m892Ooo(m870O8oO888(i7), account, str);
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void invalidateAuthToken(String str, String str2, int i7) {
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        synchronized (bUserAccountsM870O8oO888.f943O8oO888) {
            try {
                boolean z6 = false;
                for (BAccount bAccount : bUserAccountsM870O8oO888.f944O8) {
                    if (bAccount.f938O8oO888.type.equals(str)) {
                        bAccount.f939O8.values().remove(str2);
                        z6 = true;
                    }
                }
                if (z6) {
                    m896oO();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f952o0o0) {
            try {
                Iterator<com.carbit.carbox.CBCore.g.ILil> it = this.f952o0o0.iterator();
                while (it.hasNext()) {
                    com.carbit.carbox.CBCore.g.ILil next = it.next();
                    if (next.f363Ooo.type.equals(str) && next.f361O8oO888 == i7 && next.f364o0o0.equals(str2)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public String peekAuthToken(Account account, String str, int i7) {
        String str2;
        Objects.requireNonNull(account, "Account cannot be null");
        Objects.requireNonNull(str, "AuthTokenType cannot be null");
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        if (bUserAccountsM870O8oO888 == null) {
            return null;
        }
        synchronized (bUserAccountsM870O8oO888.f943O8oO888) {
            str2 = bUserAccountsM870O8oO888.Oo0(account).get(str);
        }
        return str2;
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void registerAccountListener(String[] strArr, String str, int i7) throws RemoteException {
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void removeAccountAsUser(IAccountManagerResponse iAccountManagerResponse, Account account, boolean z6, int i7) {
        Preconditions.checkArgument(account != null, "Account cannot be null");
        Preconditions.checkArgument(iAccountManagerResponse != null, "Response cannot be null");
        new lIiI(m870O8oO888(i7), iAccountManagerResponse, account, z6).m899O8oO888();
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public boolean removeAccountExplicitly(Account account, int i7) {
        Binder.getCallingUid();
        if (Log.isLoggable("BAccountManagerService", 2)) {
            Objects.toString(account);
            Binder.getCallingPid();
        }
        if (account != null) {
            return m894Ooo(m870O8oO888(i7), account);
        }
        Log.e("BAccountManagerService", "account is null");
        return false;
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public boolean setAccountVisibility(Account account, String str, int i7, int i8) {
        Objects.requireNonNull(account, "account cannot be null");
        Objects.requireNonNull(str, "packageName cannot be null");
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i8);
        if (bUserAccountsM870O8oO888 == null) {
            return false;
        }
        return m882O8oO888(account, str, i7, bUserAccountsM870O8oO888);
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void setAuthToken(Account account, String str, String str2, int i7) {
        Objects.requireNonNull(account, "Account cannot be null");
        Objects.requireNonNull(str, "AuthTokenType cannot be null");
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        if (bUserAccountsM870O8oO888 == null) {
            return;
        }
        synchronized (bUserAccountsM870O8oO888.f943O8oO888) {
            bUserAccountsM870O8oO888.Oo0(account).put(str, str2);
            m896oO();
        }
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void setPassword(Account account, String str, int i7) {
        Objects.requireNonNull(account, "Account cannot be null");
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        if (bUserAccountsM870O8oO888 == null) {
            return;
        }
        synchronized (bUserAccountsM870O8oO888.f943O8oO888) {
            BAccount bAccountM850o0o0 = bUserAccountsM870O8oO888.m850o0o0(account);
            bAccountM850o0o0.f940Ooo = str;
            bAccountM850o0o0.f942oO.clear();
            m896oO();
        }
        synchronized (this.f952o0o0) {
            try {
                Iterator<com.carbit.carbox.CBCore.g.ILil> it = this.f952o0o0.iterator();
                while (it.hasNext()) {
                    com.carbit.carbox.CBCore.g.ILil next = it.next();
                    if (next.f363Ooo.equals(account) && next.f361O8oO888 == i7) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void setUserData(Account account, String str, String str2, int i7) {
        if (str == null) {
            throw new IllegalArgumentException("key is null");
        }
        if (account == null) {
            throw new IllegalArgumentException("account is null");
        }
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        if (bUserAccountsM870O8oO888 == null) {
            return;
        }
        synchronized (bUserAccountsM870O8oO888.f943O8oO888) {
            bUserAccountsM870O8oO888.m851oO(account).put(str, str2);
            m896oO();
        }
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void unregisterAccountListener(String[] strArr, String str, int i7) {
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void updateAppPermission(Account account, String str, int i7, boolean z6) {
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    public void updateCredentials(IAccountManagerResponse iAccountManagerResponse, Account account, String str, boolean z6, Bundle bundle, int i7) {
        if (iAccountManagerResponse == null) {
            throw new IllegalArgumentException("response is null");
        }
        if (account == null) {
            throw new IllegalArgumentException("account is null");
        }
        new lLi1LL(m870O8oO888(i7), iAccountManagerResponse, account.type, z6, true, account.name, false, true, account, str, bundle).m899O8oO888();
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final String m889O8() {
        int callingPid = Binder.getCallingPid();
        com.carbit.carbox.CBCore.f.I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(callingPid);
        if (i1iM216O8oO888 != null) {
            return i1iM216O8oO888.m209Ooo();
        }
        throw new IllegalArgumentException("ProcessRecord is null, PID: " + callingPid);
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final void m895o0o0() throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        Exception e7;
        Parcel parcelObtain = Parcel.obtain();
        try {
            if (!com.carbit.carbox.CBCore.e.ILil.m169O8oO888().exists()) {
                parcelObtain.recycle();
                com.carbit.carbox.CBCore.x.I1I.m662O8oO888(null);
                return;
            }
            fileInputStream = new FileInputStream(com.carbit.carbox.CBCore.e.ILil.m169O8oO888());
            try {
                try {
                    byte[] bArrM721Ooo = com.carbit.carbox.CBCore.x.iILLL1.m721Ooo(fileInputStream);
                    parcelObtain.unmarshall(bArrM721Ooo, 0, bArrM721Ooo.length);
                    parcelObtain.setDataPosition(0);
                    HashMap hashMap = parcelObtain.readHashMap(BUserAccounts.class.getClassLoader());
                    if (hashMap == null) {
                        parcelObtain.recycle();
                        com.carbit.carbox.CBCore.x.I1I.m662O8oO888(fileInputStream);
                        return;
                    }
                    synchronized (this.f951Ooo) {
                        try {
                            this.f951Ooo.clear();
                            for (Integer num : hashMap.keySet()) {
                                this.f951Ooo.put(num, (BUserAccounts) hashMap.get(num));
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    parcelObtain.recycle();
                    com.carbit.carbox.CBCore.x.I1I.m662O8oO888(fileInputStream);
                    return;
                } catch (Exception e8) {
                    e7 = e8;
                    e7.printStackTrace();
                    parcelObtain.recycle();
                    com.carbit.carbox.CBCore.x.I1I.m662O8oO888(fileInputStream);
                }
            } catch (Throwable th3) {
                th = th3;
            }
            th = th3;
            parcelObtain.recycle();
            com.carbit.carbox.CBCore.x.I1I.m662O8oO888(fileInputStream);
            throw th;
        } catch (Exception e9) {
            fileInputStream = null;
            e7 = e9;
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
        }
        e7.printStackTrace();
        parcelObtain.recycle();
        com.carbit.carbox.CBCore.x.I1I.m662O8oO888(fileInputStream);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final void m896oO() {
        int i7 = 1;
        synchronized (this.f951Ooo) {
            Parcel parcelObtain = Parcel.obtain();
            AtomicFile atomicFile = new AtomicFile(com.carbit.carbox.CBCore.e.ILil.m169O8oO888());
            try {
                parcelObtain.writeMap(this.f951Ooo);
                FileOutputStream fileOutputStreamStartWrite = null;
                try {
                    try {
                        fileOutputStreamStartWrite = atomicFile.startWrite();
                        com.carbit.carbox.CBCore.x.iILLL1.m712O8oO888(parcelObtain, fileOutputStreamStartWrite);
                        atomicFile.finishWrite(fileOutputStreamStartWrite);
                        Closeable[] closeableArr = {fileOutputStreamStartWrite};
                        com.carbit.carbox.CBCore.x.I1I.m662O8oO888(closeableArr);
                        i7 = closeableArr;
                    } catch (Throwable th) {
                        Closeable[] closeableArr2 = new Closeable[i7];
                        closeableArr2[0] = fileOutputStreamStartWrite;
                        com.carbit.carbox.CBCore.x.I1I.m662O8oO888(closeableArr2);
                        throw th;
                    }
                } catch (IOException e7) {
                    e7.printStackTrace();
                    atomicFile.failWrite(fileOutputStreamStartWrite);
                    Closeable[] closeableArr3 = {fileOutputStreamStartWrite};
                    com.carbit.carbox.CBCore.x.I1I.m662O8oO888(closeableArr3);
                    i7 = closeableArr3;
                }
                parcelObtain.recycle();
            } catch (Throwable th2) {
                parcelObtain.recycle();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static IL1Iii m865Ooo() {
        return f946o0O0O;
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public final boolean m890O8(BUserAccounts bUserAccounts, Account account) {
        bUserAccounts.m852o0O0O(account);
        return true;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final String m892Ooo(BUserAccounts bUserAccounts, Account account, String str) {
        String str2;
        if (bUserAccounts == null) {
            return null;
        }
        synchronized (bUserAccounts.f943O8oO888) {
            str2 = bUserAccounts.m851oO(account).get(str);
        }
        return str2;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final boolean m894Ooo(BUserAccounts bUserAccounts, Account account) {
        boolean zM849Ooo;
        synchronized (bUserAccounts.f943O8oO888) {
            try {
                zM849Ooo = bUserAccounts.m849Ooo(account);
                if (zM849Ooo) {
                    m896oO();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zM849Ooo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final boolean m883O8oO888(BUserAccounts bUserAccounts, Account account, String str, Bundle bundle, Map<String, Integer> map) {
        if (bUserAccounts == null) {
            bUserAccounts = new BUserAccounts();
        }
        synchronized (bUserAccounts.f943O8oO888) {
            try {
                if (bUserAccounts.m850o0o0(account) != null) {
                    LlLLL.m693O8oO888("BAccountManagerService", "skipping since insertExtra failed for key " + account);
                    return false;
                }
                BAccount bAccountM844O8oO888 = bUserAccounts.m844O8oO888(account);
                bAccountM844O8oO888.f940Ooo = str;
                if (bundle != null) {
                    for (String str2 : bundle.keySet()) {
                        bAccountM844O8oO888.m840O8oO888(str2, bundle.getString(str2));
                    }
                }
                if (map != null) {
                    for (Map.Entry<String, Integer> entry : map.entrySet()) {
                        m882O8oO888(account, entry.getKey(), entry.getValue().intValue(), bUserAccounts);
                    }
                }
                m896oO();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final Integer m891Ooo(Account account, @NonNull String str, BUserAccounts bUserAccounts) {
        int iM869O8oO888;
        if (bUserAccounts == null || bUserAccounts.m850o0o0(account) == null || (iM869O8oO888 = m869O8oO888(account, str, bUserAccounts)) == 0) {
            return 3;
        }
        return Integer.valueOf(iM869O8oO888);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m877O8oO888(IAccountManagerResponse iAccountManagerResponse, Bundle bundle, Account account, BUserAccounts bUserAccounts, int i7) {
        new L11I(bUserAccounts, iAccountManagerResponse, account.type, false, false, account.name, false, account, i7, bundle).m899O8oO888();
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m893Ooo(BUserAccounts bUserAccounts, Account account, String str, String str2) {
        if (bUserAccounts == null) {
            return;
        }
        synchronized (bUserAccounts.f943O8oO888) {
            bUserAccounts.Oo0(account).put(str, str2);
            m896oO();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Account[] m888O8oO888(BUserAccounts bUserAccounts, Account[] accountArr, String str, boolean z6) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Account account : accountArr) {
            Integer numM891Ooo = m891Ooo(account, str, bUserAccounts);
            int iIntValue = numM891Ooo.intValue();
            if (iIntValue == 1 || iIntValue == 2 || (z6 && iIntValue == 4)) {
                linkedHashMap.put(account, numM891Ooo);
            }
        }
        return (Account[]) linkedHashMap.keySet().toArray(new Account[0]);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m881O8oO888(List<ResolveInfo> list, Map<String, ILL> map, com.carbit.carbox.CBCore.g.IL1Iii iL1Iii) {
        AuthenticatorDescription authenticatorDescriptionM857O8oO888;
        for (ResolveInfo resolveInfo : list) {
            XmlResourceParser xmlResourceParserM238O8oO888 = iL1Iii.m238O8oO888(this.f949O, resolveInfo.serviceInfo, "android.accounts.AccountAuthenticator");
            if (xmlResourceParserM238O8oO888 != null) {
                try {
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParserM238O8oO888);
                    if ("account-authenticator".equals(xmlResourceParserM238O8oO888.getName()) && (authenticatorDescriptionM857O8oO888 = m857O8oO888(iL1Iii.m237O8oO888(this.f949O, resolveInfo.serviceInfo.applicationInfo), resolveInfo.serviceInfo.packageName, attributeSetAsAttributeSet)) != null) {
                        LlLLL.m693O8oO888("BAccountManagerService", "generateServicesMap: desc.type=" + authenticatorDescriptionM857O8oO888.type + ", info.serviceInfo=" + resolveInfo.serviceInfo.packageName + ", info.serviceInfo.permission=" + resolveInfo.serviceInfo.permission);
                        map.put(authenticatorDescriptionM857O8oO888.type, new ILL(authenticatorDescriptionM857O8oO888, resolveInfo.serviceInfo));
                    }
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final int m869O8oO888(Account account, String str, BUserAccounts bUserAccounts) {
        int iIntValue;
        synchronized (bUserAccounts.f943O8oO888) {
            try {
                Integer num = m875O8oO888(account, bUserAccounts).get(str);
                iIntValue = num != null ? num.intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Account[] m886O8oO888(int i7, String str) {
        return (Account[]) m870O8oO888(i7).f944O8.toArray(new Account[0]);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Account[] m887O8oO888(BUserAccounts bUserAccounts, String str, String str2, boolean z6) {
        Account[] accountArrM846O8oO888;
        if (str != null) {
            synchronized (bUserAccounts.f943O8oO888) {
                accountArrM846O8oO888 = bUserAccounts.m846O8oO888(str);
            }
            return accountArrM846O8oO888 == null ? f947 : m888O8oO888(bUserAccounts, (Account[]) Arrays.copyOf(accountArrM846O8oO888, accountArrM846O8oO888.length), str2, z6);
        }
        synchronized (this.f951Ooo) {
            try {
                Iterator<BUserAccounts> it = this.f951Ooo.values().iterator();
                int length = 0;
                while (it.hasNext()) {
                    length += it.next().m845O8oO888().length;
                }
                if (length == 0) {
                    return f947;
                }
                Account[] accountArr = new Account[length];
                Iterator<BUserAccounts> it2 = this.f951Ooo.values().iterator();
                int length2 = 0;
                while (it2.hasNext()) {
                    Account[] accountArrM845O8oO888 = it2.next().m845O8oO888();
                    System.arraycopy(accountArrM845O8oO888, 0, accountArr, length2, accountArrM845O8oO888.length);
                    length2 += accountArrM845O8oO888.length;
                }
                return m888O8oO888(bUserAccounts, accountArr, str2, z6);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService.Stub, com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public HashMap<?, ?> getPackagesAndVisibilityForAccount(Account account, int i7) {
        return new HashMap<>();
    }

    @NonNull
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Map<String, Integer> m875O8oO888(Account account, BUserAccounts bUserAccounts) {
        return bUserAccounts.m847O(account);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public BUserAccounts m870O8oO888(int i7) {
        BUserAccounts bUserAccounts;
        synchronized (this.f951Ooo) {
            try {
                if (this.f951Ooo.get(Integer.valueOf(i7)) == null) {
                    this.f951Ooo.put(Integer.valueOf(i7), new BUserAccounts());
                }
                bUserAccounts = this.f951Ooo.get(Integer.valueOf(i7));
            } catch (Throwable th) {
                throw th;
            }
        }
        return bUserAccounts;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m878O8oO888(IAccountManagerResponse iAccountManagerResponse, Account[] accountArr, String str, int i7) {
        if (m885O8oO888(accountArr, str, i7)) {
            return;
        }
        if (accountArr.length != 1) {
            m876O8oO888(iAccountManagerResponse, new Bundle());
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("authAccount", accountArr[0].name);
        bundle.putString("accountType", accountArr[0].type);
        m876O8oO888(iAccountManagerResponse, bundle);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final boolean m884O8oO888(String str, String str2, int i7) {
        BUserAccounts bUserAccountsM870O8oO888 = m870O8oO888(i7);
        return (bUserAccountsM870O8oO888 == null || bUserAccountsM870O8oO888.m850o0o0(new Account(str, str2)) == null) ? false : true;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m880O8oO888(String str) {
        this.f950O8.f1009O8oO888.clear();
        Intent intent = new Intent("android.accounts.AccountAuthenticator");
        if (str != null) {
            intent.setPackage(str);
        }
        m881O8oO888(this.f948O8oO888.queryIntentServices(intent, intent.resolveTypeIfNeeded(com.carbit.carboxcore.IL1Iii.m79800oOOo().getContentResolver()), 128, -1), this.f950O8.f1009O8oO888, new com.carbit.carbox.CBCore.g.IL1Iii());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final boolean m885O8oO888(Account[] accountArr, String str, int i7) {
        if (accountArr.length < 1) {
            return false;
        }
        return accountArr.length > 1 || m891Ooo(accountArr[0], str, m870O8oO888(i7)).intValue() == 4;
    }

    @Override // com.carbit.carbox.CBCore.k.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo298O8oO888(String str, int i7) {
        m880O8oO888(str);
    }

    @Override // com.carbit.carbox.CBCore.k.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo300O8oO888(String str, boolean z6, int i7) {
        m880O8oO888((String) null);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m876O8oO888(IAccountManagerResponse iAccountManagerResponse, Bundle bundle) {
        if (bundle == null) {
            Log.e("BAccountManagerService", "the result is unexpectedly null", new Exception());
        }
        if (Log.isLoggable("BAccountManagerService", 2)) {
            Objects.toString(iAccountManagerResponse);
        }
        try {
            iAccountManagerResponse.onResult(bundle);
        } catch (RemoteException unused) {
            Log.isLoggable("BAccountManagerService", 2);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static AuthenticatorDescription m857O8oO888(Resources resources, String str, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, com.carbit.carbox.CBCore.x.ILil.m672O8oO888(com.carbit.carbox.CBCore.x0.IL1Iii.f900Ooo.m128Ooo()));
        try {
            String string = typedArrayObtainAttributes.getString(com.carbit.carbox.CBCore.x0.IL1Iii.f901o0o0.m128Ooo().intValue());
            int resourceId = typedArrayObtainAttributes.getResourceId(com.carbit.carbox.CBCore.x0.IL1Iii.f898O.m128Ooo().intValue(), 0);
            int resourceId2 = typedArrayObtainAttributes.getResourceId(com.carbit.carbox.CBCore.x0.IL1Iii.Oo0.m128Ooo().intValue(), 0);
            int resourceId3 = typedArrayObtainAttributes.getResourceId(com.carbit.carbox.CBCore.x0.IL1Iii.f903o0O0O.m128Ooo().intValue(), 0);
            int resourceId4 = typedArrayObtainAttributes.getResourceId(com.carbit.carbox.CBCore.x0.IL1Iii.f899O8.m128Ooo().intValue(), 0);
            boolean z6 = typedArrayObtainAttributes.getBoolean(com.carbit.carbox.CBCore.x0.IL1Iii.f902oO.m128Ooo().intValue(), false);
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return new AuthenticatorDescription(string, str, resourceId, resourceId2, resourceId3, resourceId4, z6);
        } finally {
            typedArrayObtainAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public String m872O8oO888(BUserAccounts bUserAccounts, Account account, String str) {
        String str2;
        if (bUserAccounts == null) {
            return null;
        }
        synchronized (bUserAccounts.f943O8oO888) {
            str2 = bUserAccounts.Oo0(account).get(str);
        }
        return str2;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public String m873O8oO888(BUserAccounts bUserAccounts, Account account, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.f952o0o0) {
            try {
                Iterator<com.carbit.carbox.CBCore.g.ILil> it = this.f952o0o0.iterator();
                while (it.hasNext()) {
                    com.carbit.carbox.CBCore.g.ILil next = it.next();
                    if (next.f361O8oO888 == bUserAccounts.f945Ooo && next.f363Ooo.equals(account) && next.f365oO.equals(str) && next.Oo0.equals(str2)) {
                        if (next.f362O8 > jCurrentTimeMillis) {
                            return next.f364o0o0;
                        }
                        it.remove();
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public String m871O8oO888(BUserAccounts bUserAccounts, Account account) {
        if (bUserAccounts == null) {
            return null;
        }
        synchronized (bUserAccounts.f943O8oO888) {
            try {
                BAccount bAccountM850o0o0 = bUserAccounts.m850o0o0(account);
                if (bAccountM850o0o0 == null) {
                    return null;
                }
                return bAccountM850o0o0.f940Ooo;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m879O8oO888(BUserAccounts bUserAccounts, Account account, String str, String str2, String str3, long j7) {
        if (account == null || str2 == null || str == null) {
            return;
        }
        com.carbit.carbox.CBCore.g.ILil iLil = new com.carbit.carbox.CBCore.g.ILil(bUserAccounts.f945Ooo, account, str, str2, str3, j7);
        synchronized (this.f952o0o0) {
            this.f952o0o0.add(iLil);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final boolean m882O8oO888(Account account, String str, int i7, BUserAccounts bUserAccounts) {
        synchronized (bUserAccounts.f943O8oO888) {
            try {
                BAccount bAccountM850o0o0 = bUserAccounts.m850o0o0(account);
                if (bAccountM850o0o0 == null) {
                    return false;
                }
                bAccountM850o0o0.f941o0o0.put(str, Integer.valueOf(i7));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carbox.CBCore.f.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo220O8oO888() throws Throwable {
        m895o0o0();
        m880O8oO888((String) null);
        this.f948O8oO888.m1108O8oO888(this);
    }
}
