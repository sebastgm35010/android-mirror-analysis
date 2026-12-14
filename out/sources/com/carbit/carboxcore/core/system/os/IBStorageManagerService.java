package com.carbit.carboxcore.core.system.os;

import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.storage.StorageVolume;

/* JADX INFO: loaded from: classes.dex */
public interface IBStorageManagerService extends IInterface {

    public static class IL1Iii {
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T> T m959Ooo(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m960Ooo(Parcel parcel, T t6, int i7) {
            if (t6 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t6.writeToParcel(parcel, i7);
            }
        }
    }

    public static abstract class Stub extends Binder implements IBStorageManagerService {
        static final int TRANSACTION_getUriForFile = 2;
        static final int TRANSACTION_getVolumeList = 1;

        public static class Proxy implements IBStorageManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.system.os.IBStorageManagerService";
            }

            @Override // com.carbit.carboxcore.core.system.os.IBStorageManagerService
            public Uri getUriForFile(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.os.IBStorageManagerService");
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (Uri) IL1Iii.m959Ooo(parcelObtain2, Uri.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public StorageVolume[] getVolumeList(int i7, String str, int i8, int i9) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.os.IBStorageManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeInt(i9);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (StorageVolume[]) parcelObtain2.createTypedArray(StorageVolume.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.system.os.IBStorageManagerService");
        }

        public static IBStorageManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.system.os.IBStorageManagerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBStorageManagerService)) ? new Proxy(iBinder) : (IBStorageManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // com.carbit.carboxcore.core.system.os.IBStorageManagerService
        public abstract /* synthetic */ Uri getUriForFile(String str) throws RemoteException;

        public abstract /* synthetic */ StorageVolume[] getVolumeList(int i7, String str, int i8, int i9) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("com.carbit.carboxcore.core.system.os.IBStorageManagerService");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("com.carbit.carboxcore.core.system.os.IBStorageManagerService");
                return true;
            }
            if (i7 == 1) {
                StorageVolume[] volumeList = getVolumeList(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeTypedArray(volumeList, 1);
            } else {
                if (i7 != 2) {
                    return super.onTransact(i7, parcel, parcel2, i8);
                }
                Uri uriForFile = getUriForFile(parcel.readString());
                parcel2.writeNoException();
                IL1Iii.m960Ooo(parcel2, uriForFile, 1);
            }
            return true;
        }
    }

    Uri getUriForFile(String str) throws RemoteException;
}
