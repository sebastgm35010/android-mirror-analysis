package com.carbit.carboxcore.core.system.pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IBPackageInstallerService extends IInterface {

    public static class IL1Iii {
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T> T m1075Ooo(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m1076Ooo(Parcel parcel, T t6, int i7) {
            if (t6 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t6.writeToParcel(parcel, i7);
            }
        }
    }

    public static abstract class Stub extends Binder implements IBPackageInstallerService {
        static final int TRANSACTION_clearPackage = 3;
        static final int TRANSACTION_installPackageAsUser = 1;
        static final int TRANSACTION_uninstallPackageAsUser = 2;
        static final int TRANSACTION_updatePackage = 4;

        public static class Proxy implements IBPackageInstallerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public int clearPackage(BPackageSettings bPackageSettings, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageInstallerService");
                    IL1Iii.m1076Ooo(parcelObtain, bPackageSettings, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.system.pm.IBPackageInstallerService";
            }

            public int installPackageAsUser(BPackageSettings bPackageSettings, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageInstallerService");
                    IL1Iii.m1076Ooo(parcelObtain, bPackageSettings, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public int uninstallPackageAsUser(BPackageSettings bPackageSettings, boolean z6, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageInstallerService");
                    IL1Iii.m1076Ooo(parcelObtain, bPackageSettings, 0);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public int updatePackage(BPackageSettings bPackageSettings) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBPackageInstallerService");
                    IL1Iii.m1076Ooo(parcelObtain, bPackageSettings, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.system.pm.IBPackageInstallerService");
        }

        public static IBPackageInstallerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.system.pm.IBPackageInstallerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBPackageInstallerService)) ? new Proxy(iBinder) : (IBPackageInstallerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public abstract /* synthetic */ int clearPackage(BPackageSettings bPackageSettings, int i7) throws RemoteException;

        public abstract /* synthetic */ int installPackageAsUser(BPackageSettings bPackageSettings, int i7) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            int iInstallPackageAsUser;
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("com.carbit.carboxcore.core.system.pm.IBPackageInstallerService");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("com.carbit.carboxcore.core.system.pm.IBPackageInstallerService");
                return true;
            }
            if (i7 == 1) {
                iInstallPackageAsUser = installPackageAsUser((BPackageSettings) IL1Iii.m1075Ooo(parcel, BPackageSettings.CREATOR), parcel.readInt());
            } else if (i7 == 2) {
                iInstallPackageAsUser = uninstallPackageAsUser((BPackageSettings) IL1Iii.m1075Ooo(parcel, BPackageSettings.CREATOR), parcel.readInt() != 0, parcel.readInt());
            } else if (i7 == 3) {
                iInstallPackageAsUser = clearPackage((BPackageSettings) IL1Iii.m1075Ooo(parcel, BPackageSettings.CREATOR), parcel.readInt());
            } else {
                if (i7 != 4) {
                    return super.onTransact(i7, parcel, parcel2, i8);
                }
                iInstallPackageAsUser = updatePackage((BPackageSettings) IL1Iii.m1075Ooo(parcel, BPackageSettings.CREATOR));
            }
            parcel2.writeNoException();
            parcel2.writeInt(iInstallPackageAsUser);
            return true;
        }

        public abstract /* synthetic */ int uninstallPackageAsUser(BPackageSettings bPackageSettings, boolean z6, int i7) throws RemoteException;

        public abstract /* synthetic */ int updatePackage(BPackageSettings bPackageSettings) throws RemoteException;
    }
}
