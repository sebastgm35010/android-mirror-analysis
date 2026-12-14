package com.carbit.carboxcore.core.system.accounts;

import android.accounts.Account;
import android.accounts.AuthenticatorDescription;
import android.accounts.IAccountManagerResponse;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface IBAccountManagerService extends IInterface {

    public static class IL1Iii {
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T> T m855Ooo(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m856Ooo(Parcel parcel, T t6, int i7) {
            if (t6 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t6.writeToParcel(parcel, i7);
            }
        }
    }

    public static abstract class Stub extends Binder implements IBAccountManagerService {
        static final int TRANSACTION_accountAuthenticated = 26;
        static final int TRANSACTION_addAccount = 21;
        static final int TRANSACTION_addAccountAsUser = 22;
        static final int TRANSACTION_addAccountExplicitly = 9;
        static final int TRANSACTION_addAccountExplicitlyWithVisibility = 29;
        static final int TRANSACTION_clearPassword = 17;
        static final int TRANSACTION_confirmCredentialsAsUser = 25;
        static final int TRANSACTION_copyAccountToUser = 12;
        static final int TRANSACTION_editProperties = 24;
        static final int TRANSACTION_getAccountByTypeAndFeatures = 7;
        static final int TRANSACTION_getAccountVisibility = 31;
        static final int TRANSACTION_getAccountsAndVisibilityForPackage = 32;
        static final int TRANSACTION_getAccountsAsUser = 6;
        static final int TRANSACTION_getAccountsByFeatures = 8;
        static final int TRANSACTION_getAccountsByTypeForPackage = 5;
        static final int TRANSACTION_getAccountsForPackage = 4;
        static final int TRANSACTION_getAuthToken = 20;
        static final int TRANSACTION_getAuthTokenLabel = 27;
        static final int TRANSACTION_getAuthenticatorTypes = 3;
        static final int TRANSACTION_getPackagesAndVisibilityForAccount = 28;
        static final int TRANSACTION_getPassword = 1;
        static final int TRANSACTION_getUserData = 2;
        static final int TRANSACTION_invalidateAuthToken = 13;
        static final int TRANSACTION_peekAuthToken = 14;
        static final int TRANSACTION_registerAccountListener = 33;
        static final int TRANSACTION_removeAccountAsUser = 10;
        static final int TRANSACTION_removeAccountExplicitly = 11;
        static final int TRANSACTION_setAccountVisibility = 30;
        static final int TRANSACTION_setAuthToken = 15;
        static final int TRANSACTION_setPassword = 16;
        static final int TRANSACTION_setUserData = 18;
        static final int TRANSACTION_unregisterAccountListener = 34;
        static final int TRANSACTION_updateAppPermission = 19;
        static final int TRANSACTION_updateCredentials = 23;

        public static class Proxy implements IBAccountManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public boolean accountAuthenticated(Account account, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(26, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void addAccount(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z6, Bundle bundle, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStrongInterface(iAccountManagerResponse);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    IL1Iii.m856Ooo(parcelObtain, bundle, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void addAccountAsUser(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z6, Bundle bundle, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStrongInterface(iAccountManagerResponse);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    IL1Iii.m856Ooo(parcelObtain, bundle, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public boolean addAccountExplicitly(Account account, String str, Bundle bundle, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeString(str);
                    IL1Iii.m856Ooo(parcelObtain, bundle, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public boolean addAccountExplicitlyWithVisibility(Account account, String str, Bundle bundle, Map map, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeString(str);
                    IL1Iii.m856Ooo(parcelObtain, bundle, 0);
                    parcelObtain.writeMap(map);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(29, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void clearPassword(Account account, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void confirmCredentialsAsUser(IAccountManagerResponse iAccountManagerResponse, Account account, Bundle bundle, boolean z6, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStrongInterface(iAccountManagerResponse);
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    IL1Iii.m856Ooo(parcelObtain, bundle, 0);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void copyAccountToUser(IAccountManagerResponse iAccountManagerResponse, Account account, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStrongInterface(iAccountManagerResponse);
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void editProperties(IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStrongInterface(iAccountManagerResponse);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void getAccountByTypeAndFeatures(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStrongInterface(iAccountManagerResponse);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public int getAccountVisibility(Account account, String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(31, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public Map getAccountsAndVisibilityForPackage(String str, String str2, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(32, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public Account[] getAccountsAsUser(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Account[]) parcelObtain2.createTypedArray(Account.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void getAccountsByFeatures(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStrongInterface(iAccountManagerResponse);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public Account[] getAccountsByTypeForPackage(String str, String str2, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Account[]) parcelObtain2.createTypedArray(Account.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public Account[] getAccountsForPackage(String str, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Account[]) parcelObtain2.createTypedArray(Account.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void getAuthToken(IAccountManagerResponse iAccountManagerResponse, Account account, String str, boolean z6, boolean z7, Bundle bundle, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStrongInterface(iAccountManagerResponse);
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    parcelObtain.writeInt(z7 ? 1 : 0);
                    IL1Iii.m856Ooo(parcelObtain, bundle, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void getAuthTokenLabel(IAccountManagerResponse iAccountManagerResponse, String str, String str2, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStrongInterface(iAccountManagerResponse);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public AuthenticatorDescription[] getAuthenticatorTypes(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (AuthenticatorDescription[]) parcelObtain2.createTypedArray(AuthenticatorDescription.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.system.accounts.IBAccountManagerService";
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public Map getPackagesAndVisibilityForAccount(Account account, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(28, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readHashMap(getClass().getClassLoader());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public String getPassword(Account account, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public String getUserData(Account account, String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void invalidateAuthToken(String str, String str2, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public String peekAuthToken(Account account, String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void registerAccountListener(String[] strArr, String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(33, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void removeAccountAsUser(IAccountManagerResponse iAccountManagerResponse, Account account, boolean z6, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStrongInterface(iAccountManagerResponse);
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public boolean removeAccountExplicitly(Account account, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public boolean setAccountVisibility(Account account, String str, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(30, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void setAuthToken(Account account, String str, String str2, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void setPassword(Account account, String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void setUserData(Account account, String str, String str2, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void unregisterAccountListener(String[] strArr, String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(34, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void updateAppPermission(Account account, String str, int i7, boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    this.mRemote.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
            public void updateCredentials(IAccountManagerResponse iAccountManagerResponse, Account account, String str, boolean z6, Bundle bundle, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                    parcelObtain.writeStrongInterface(iAccountManagerResponse);
                    IL1Iii.m856Ooo(parcelObtain, account, 0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    IL1Iii.m856Ooo(parcelObtain, bundle, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
        }

        public static IBAccountManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBAccountManagerService)) ? new Proxy(iBinder) : (IBAccountManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ boolean accountAuthenticated(Account account, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void addAccount(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z6, Bundle bundle, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void addAccountAsUser(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z6, Bundle bundle, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ boolean addAccountExplicitly(Account account, String str, Bundle bundle, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ boolean addAccountExplicitlyWithVisibility(Account account, String str, Bundle bundle, Map map, int i7) throws RemoteException;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void clearPassword(Account account, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void confirmCredentialsAsUser(IAccountManagerResponse iAccountManagerResponse, Account account, Bundle bundle, boolean z6, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void copyAccountToUser(IAccountManagerResponse iAccountManagerResponse, Account account, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void editProperties(IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void getAccountByTypeAndFeatures(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ int getAccountVisibility(Account account, String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ Map getAccountsAndVisibilityForPackage(String str, String str2, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ Account[] getAccountsAsUser(String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void getAccountsByFeatures(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ Account[] getAccountsByTypeForPackage(String str, String str2, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ Account[] getAccountsForPackage(String str, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void getAuthToken(IAccountManagerResponse iAccountManagerResponse, Account account, String str, boolean z6, boolean z7, Bundle bundle, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void getAuthTokenLabel(IAccountManagerResponse iAccountManagerResponse, String str, String str2, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ AuthenticatorDescription[] getAuthenticatorTypes(int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ Map getPackagesAndVisibilityForAccount(Account account, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ String getPassword(Account account, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ String getUserData(Account account, String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void invalidateAuthToken(String str, String str2, int i7) throws RemoteException;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            String password;
            Map packagesAndVisibilityForAccount;
            int iAddAccountExplicitly;
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("com.carbit.carboxcore.core.system.accounts.IBAccountManagerService");
                return true;
            }
            switch (i7) {
                case 1:
                    password = getPassword((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(password);
                    return true;
                case 2:
                    password = getUserData((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(password);
                    return true;
                case 3:
                    AuthenticatorDescription[] authenticatorTypes = getAuthenticatorTypes(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeTypedArray(authenticatorTypes, 1);
                    return true;
                case 4:
                    Account[] accountsForPackage = getAccountsForPackage(parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeTypedArray(accountsForPackage, 1);
                    return true;
                case 5:
                    Account[] accountsByTypeForPackage = getAccountsByTypeForPackage(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeTypedArray(accountsByTypeForPackage, 1);
                    return true;
                case 6:
                    Account[] accountsAsUser = getAccountsAsUser(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeTypedArray(accountsAsUser, 1);
                    return true;
                case 7:
                    getAccountByTypeAndFeatures(IAccountManagerResponse.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.createStringArray(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    getAccountsByFeatures(IAccountManagerResponse.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.createStringArray(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 9:
                    iAddAccountExplicitly = addAccountExplicitly((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readString(), (Bundle) IL1Iii.m855Ooo(parcel, Bundle.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iAddAccountExplicitly);
                    return true;
                case 10:
                    removeAccountAsUser(IAccountManagerResponse.Stub.asInterface(parcel.readStrongBinder()), (Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readInt() != 0, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    iAddAccountExplicitly = removeAccountExplicitly((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iAddAccountExplicitly);
                    return true;
                case 12:
                    copyAccountToUser(IAccountManagerResponse.Stub.asInterface(parcel.readStrongBinder()), (Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    invalidateAuthToken(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 14:
                    password = peekAuthToken((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(password);
                    return true;
                case 15:
                    setAuthToken((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 16:
                    setPassword((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 17:
                    clearPassword((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    setUserData((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 19:
                    updateAppPermission((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 20:
                    getAuthToken(IAccountManagerResponse.Stub.asInterface(parcel.readStrongBinder()), (Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, (Bundle) IL1Iii.m855Ooo(parcel, Bundle.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 21:
                    addAccount(IAccountManagerResponse.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.createStringArray(), parcel.readInt() != 0, (Bundle) IL1Iii.m855Ooo(parcel, Bundle.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 22:
                    addAccountAsUser(IAccountManagerResponse.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.createStringArray(), parcel.readInt() != 0, (Bundle) IL1Iii.m855Ooo(parcel, Bundle.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 23:
                    updateCredentials(IAccountManagerResponse.Stub.asInterface(parcel.readStrongBinder()), (Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readString(), parcel.readInt() != 0, (Bundle) IL1Iii.m855Ooo(parcel, Bundle.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 24:
                    editProperties(IAccountManagerResponse.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.readInt() != 0, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 25:
                    confirmCredentialsAsUser(IAccountManagerResponse.Stub.asInterface(parcel.readStrongBinder()), (Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), (Bundle) IL1Iii.m855Ooo(parcel, Bundle.CREATOR), parcel.readInt() != 0, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 26:
                    iAddAccountExplicitly = accountAuthenticated((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iAddAccountExplicitly);
                    return true;
                case 27:
                    getAuthTokenLabel(IAccountManagerResponse.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 28:
                    packagesAndVisibilityForAccount = getPackagesAndVisibilityForAccount((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeMap(packagesAndVisibilityForAccount);
                    return true;
                case 29:
                    iAddAccountExplicitly = addAccountExplicitlyWithVisibility((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readString(), (Bundle) IL1Iii.m855Ooo(parcel, Bundle.CREATOR), parcel.readHashMap(getClass().getClassLoader()), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iAddAccountExplicitly);
                    return true;
                case 30:
                    iAddAccountExplicitly = setAccountVisibility((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iAddAccountExplicitly);
                    return true;
                case 31:
                    iAddAccountExplicitly = getAccountVisibility((Account) IL1Iii.m855Ooo(parcel, Account.CREATOR), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iAddAccountExplicitly);
                    return true;
                case 32:
                    packagesAndVisibilityForAccount = getAccountsAndVisibilityForPackage(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeMap(packagesAndVisibilityForAccount);
                    return true;
                case 33:
                    registerAccountListener(parcel.createStringArray(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 34:
                    unregisterAccountListener(parcel.createStringArray(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ String peekAuthToken(Account account, String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void registerAccountListener(String[] strArr, String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void removeAccountAsUser(IAccountManagerResponse iAccountManagerResponse, Account account, boolean z6, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ boolean removeAccountExplicitly(Account account, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ boolean setAccountVisibility(Account account, String str, int i7, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void setAuthToken(Account account, String str, String str2, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void setPassword(Account account, String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void setUserData(Account account, String str, String str2, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void unregisterAccountListener(String[] strArr, String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void updateAppPermission(Account account, String str, int i7, boolean z6) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.accounts.IBAccountManagerService
        public abstract /* synthetic */ void updateCredentials(IAccountManagerResponse iAccountManagerResponse, Account account, String str, boolean z6, Bundle bundle, int i7) throws RemoteException;
    }

    boolean accountAuthenticated(Account account, int i7) throws RemoteException;

    void addAccount(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z6, Bundle bundle, int i7) throws RemoteException;

    void addAccountAsUser(IAccountManagerResponse iAccountManagerResponse, String str, String str2, String[] strArr, boolean z6, Bundle bundle, int i7) throws RemoteException;

    boolean addAccountExplicitly(Account account, String str, Bundle bundle, int i7) throws RemoteException;

    boolean addAccountExplicitlyWithVisibility(Account account, String str, Bundle bundle, Map map, int i7) throws RemoteException;

    void clearPassword(Account account, int i7) throws RemoteException;

    void confirmCredentialsAsUser(IAccountManagerResponse iAccountManagerResponse, Account account, Bundle bundle, boolean z6, int i7) throws RemoteException;

    void copyAccountToUser(IAccountManagerResponse iAccountManagerResponse, Account account, int i7, int i8) throws RemoteException;

    void editProperties(IAccountManagerResponse iAccountManagerResponse, String str, boolean z6, int i7) throws RemoteException;

    void getAccountByTypeAndFeatures(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i7) throws RemoteException;

    int getAccountVisibility(Account account, String str, int i7) throws RemoteException;

    Map getAccountsAndVisibilityForPackage(String str, String str2, int i7) throws RemoteException;

    Account[] getAccountsAsUser(String str, int i7) throws RemoteException;

    void getAccountsByFeatures(IAccountManagerResponse iAccountManagerResponse, String str, String[] strArr, int i7) throws RemoteException;

    Account[] getAccountsByTypeForPackage(String str, String str2, int i7) throws RemoteException;

    Account[] getAccountsForPackage(String str, int i7, int i8) throws RemoteException;

    void getAuthToken(IAccountManagerResponse iAccountManagerResponse, Account account, String str, boolean z6, boolean z7, Bundle bundle, int i7) throws RemoteException;

    void getAuthTokenLabel(IAccountManagerResponse iAccountManagerResponse, String str, String str2, int i7) throws RemoteException;

    AuthenticatorDescription[] getAuthenticatorTypes(int i7) throws RemoteException;

    Map getPackagesAndVisibilityForAccount(Account account, int i7) throws RemoteException;

    String getPassword(Account account, int i7) throws RemoteException;

    String getUserData(Account account, String str, int i7) throws RemoteException;

    void invalidateAuthToken(String str, String str2, int i7) throws RemoteException;

    String peekAuthToken(Account account, String str, int i7) throws RemoteException;

    void registerAccountListener(String[] strArr, String str, int i7) throws RemoteException;

    void removeAccountAsUser(IAccountManagerResponse iAccountManagerResponse, Account account, boolean z6, int i7) throws RemoteException;

    boolean removeAccountExplicitly(Account account, int i7) throws RemoteException;

    boolean setAccountVisibility(Account account, String str, int i7, int i8) throws RemoteException;

    void setAuthToken(Account account, String str, String str2, int i7) throws RemoteException;

    void setPassword(Account account, String str, int i7) throws RemoteException;

    void setUserData(Account account, String str, String str2, int i7) throws RemoteException;

    void unregisterAccountListener(String[] strArr, String str, int i7) throws RemoteException;

    void updateAppPermission(Account account, String str, int i7, boolean z6) throws RemoteException;

    void updateCredentials(IAccountManagerResponse iAccountManagerResponse, Account account, String str, boolean z6, Bundle bundle, int i7) throws RemoteException;
}
