package com.carbit.carbox.CBCore.p;

import android.accounts.Account;
import android.accounts.AuthenticatorDescription;
import android.accounts.IAccountManagerResponse;
import android.os.Bundle;
import android.os.RemoteException;
import com.carbit.carboxcore.core.system.accounts.IBAccountManagerService;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii extends ILL<IBAccountManagerService> {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final IL1Iii f535Ooo = new IL1Iii();

    public static IL1Iii Oo0() {
        return f535Ooo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m363O8oO888(Account account) {
        try {
            m396O8oO888().accountAuthenticated(account, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇O, reason: contains not printable characters */
    public AuthenticatorDescription[] m381O() {
        try {
            return m396O8oO888().getAuthenticatorTypes(com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public Map m383O8(Account account) {
        try {
            return m396O8oO888().getPackagesAndVisibilityForAccount(account, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m388Ooo(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z6, Bundle bundle) {
        try {
            m396O8oO888().addAccountAsUser(iAccountManagerResponse, str, str2, strArr, z6, bundle, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public String m392o0o0(Account account) {
        try {
            return m396O8oO888().getPassword(account, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public boolean m394oO(Account account) {
        try {
            return m396O8oO888().removeAccountExplicitly(account, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m372O8oO888(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z6, Bundle bundle) {
        try {
            m396O8oO888().addAccount(iAccountManagerResponse, str, str2, strArr, z6, bundle, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    @Override // com.carbit.carbox.CBCore.p.ILL
    /* JADX INFO: renamed from: 〇O8 */
    public String mo360O8() {
        return "account_manager";
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m386Ooo(Account account) {
        try {
            m396O8oO888().clearPassword(account, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public void m393o0o0(Account account, String str) {
        try {
            m396O8oO888().setPassword(account, str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m377O8oO888(Account account, String str, Bundle bundle) {
        try {
            return m396O8oO888().addAccountExplicitly(account, str, bundle, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public void m384O8(String str, String str2) {
        try {
            m396O8oO888().invalidateAuthToken(str, str2, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m389Ooo(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr) {
        try {
            m396O8oO888().getAccountsByFeatures(iAccountManagerResponse, str, strArr, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m378O8oO888(Account account, String str, Bundle bundle, Map map) {
        try {
            return m396O8oO888().addAccountExplicitlyWithVisibility(account, str, bundle, map, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public String m382O8(Account account, String str) {
        try {
            return m396O8oO888().peekAuthToken(account, str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public Account[] m391Ooo(String str, String str2) {
        try {
            return m396O8oO888().getAccountsByTypeForPackage(str, str2, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m367O8oO888(IAccountManagerResponse iAccountManagerResponse, Account account, Bundle bundle, boolean z6) {
        try {
            m396O8oO888().confirmCredentialsAsUser(iAccountManagerResponse, account, bundle, z6, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public String m385Ooo(Account account, String str) {
        try {
            return m396O8oO888().getUserData(account, str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m366O8oO888(IAccountManagerResponse iAccountManagerResponse, Account account, int i7, int i8) {
        try {
            m396O8oO888().copyAccountToUser(iAccountManagerResponse, account, i7, i8);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m387Ooo(Account account, String str, String str2) {
        try {
            m396O8oO888().setUserData(account, str, str2, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m373O8oO888(IAccountManagerResponse iAccountManagerResponse, String str, boolean z6) {
        try {
            m396O8oO888().editProperties(iAccountManagerResponse, str, z6, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m390Ooo(String[] strArr, String str) {
        try {
            m396O8oO888().unregisterAccountListener(strArr, str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m374O8oO888(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr) {
        try {
            m396O8oO888().getAccountByTypeAndFeatures(iAccountManagerResponse, str, strArr, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m361O8oO888(Account account, String str) {
        try {
            return m396O8oO888().getAccountVisibility(account, str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return 3;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Map m362O8oO888(String str, String str2) {
        try {
            return m396O8oO888().getAccountsAndVisibilityForPackage(str, str2, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Account[] m379O8oO888(String str) {
        try {
            return m396O8oO888().getAccountsAsUser(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public Account[] m380O8oO888(String str, int i7) {
        try {
            return m396O8oO888().getAccountsForPackage(str, i7, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m369O8oO888(IAccountManagerResponse iAccountManagerResponse, Account account, String str, boolean z6, boolean z7, Bundle bundle) {
        try {
            m396O8oO888().getAuthToken(iAccountManagerResponse, account, str, z6, z7, bundle, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m371O8oO888(IAccountManagerResponse iAccountManagerResponse, String str, String str2) {
        try {
            m396O8oO888().getAuthTokenLabel(iAccountManagerResponse, str, str2, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m375O8oO888(String[] strArr, String str) {
        try {
            m396O8oO888().registerAccountListener(strArr, str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m370O8oO888(IAccountManagerResponse iAccountManagerResponse, Account account, boolean z6) {
        try {
            m396O8oO888().removeAccountAsUser(iAccountManagerResponse, account, z6, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public boolean m376O8oO888(Account account, String str, int i7) {
        try {
            return m396O8oO888().setAccountVisibility(account, str, i7, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m365O8oO888(Account account, String str, String str2) {
        try {
            m396O8oO888().setAuthToken(account, str, str2, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m364O8oO888(Account account, String str, int i7, boolean z6) {
        try {
            m396O8oO888().updateAppPermission(account, str, i7, z6);
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m368O8oO888(IAccountManagerResponse iAccountManagerResponse, Account account, String str, boolean z6, Bundle bundle) {
        try {
            m396O8oO888().updateCredentials(iAccountManagerResponse, account, str, z6, bundle, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }
}
