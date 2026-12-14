package com.carbit.carboxcore.core.system.pm;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.carbit.carboxcore.entity.pm.InstalledModule;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IBXposedManagerService extends IInterface {

    public static class IL1Iii {
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m1085Ooo(Parcel parcel, List<T> list, int i7) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i8 = 0; i8 < size; i8++) {
                m1083O8oO888(parcel, list.get(i8), i7);
            }
        }

        /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
        public static <T extends Parcelable> void m1083O8oO888(Parcel parcel, T t6, int i7) {
            if (t6 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t6.writeToParcel(parcel, i7);
            }
        }
    }

    public static abstract class Stub extends Binder implements IBXposedManagerService {
        static final int TRANSACTION_getInstalledModules = 5;
        static final int TRANSACTION_isModuleEnable = 3;
        static final int TRANSACTION_isXPEnable = 1;
        static final int TRANSACTION_setModuleEnable = 4;
        static final int TRANSACTION_setXPEnable = 2;

        public static class Proxy implements IBXposedManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public List<InstalledModule> getInstalledModules() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBXposedManagerService");
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(InstalledModule.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.system.pm.IBXposedManagerService";
            }

            public boolean isModuleEnable(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBXposedManagerService");
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public boolean isXPEnable() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBXposedManagerService");
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setModuleEnable(String str, boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBXposedManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setXPEnable(boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.pm.IBXposedManagerService");
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.system.pm.IBXposedManagerService");
        }

        public static IBXposedManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.system.pm.IBXposedManagerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBXposedManagerService)) ? new Proxy(iBinder) : (IBXposedManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public abstract /* synthetic */ List getInstalledModules() throws RemoteException;

        public abstract /* synthetic */ boolean isModuleEnable(String str) throws RemoteException;

        public abstract /* synthetic */ boolean isXPEnable() throws RemoteException;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            int iIsXPEnable;
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("com.carbit.carboxcore.core.system.pm.IBXposedManagerService");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("com.carbit.carboxcore.core.system.pm.IBXposedManagerService");
                return true;
            }
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 == 3) {
                        iIsXPEnable = isModuleEnable(parcel.readString());
                    } else if (i7 == 4) {
                        setModuleEnable(parcel.readString(), parcel.readInt() != 0);
                    } else {
                        if (i7 != 5) {
                            return super.onTransact(i7, parcel, parcel2, i8);
                        }
                        List installedModules = getInstalledModules();
                        parcel2.writeNoException();
                        IL1Iii.m1085Ooo(parcel2, installedModules, 1);
                    }
                    return true;
                }
                setXPEnable(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            }
            iIsXPEnable = isXPEnable();
            parcel2.writeNoException();
            parcel2.writeInt(iIsXPEnable);
            return true;
        }

        public abstract /* synthetic */ void setModuleEnable(String str, boolean z6) throws RemoteException;

        public abstract /* synthetic */ void setXPEnable(boolean z6) throws RemoteException;
    }
}
