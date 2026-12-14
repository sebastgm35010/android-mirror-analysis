package com.carbit.carboxcore.core.system.location;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.carbit.carboxcore.entity.location.BCell;
import com.carbit.carboxcore.entity.location.BLocation;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IBLocationManagerService extends IInterface {

    public static class IL1Iii {
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T> T m923Ooo(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m925Ooo(Parcel parcel, List<T> list, int i7) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i8 = 0; i8 < size; i8++) {
                m924Ooo(parcel, list.get(i8), i7);
            }
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m924Ooo(Parcel parcel, T t6, int i7) {
            if (t6 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t6.writeToParcel(parcel, i7);
            }
        }
    }

    public static abstract class Stub extends Binder implements IBLocationManagerService {
        static final int TRANSACTION_getAllCell = 12;
        static final int TRANSACTION_getCell = 11;
        static final int TRANSACTION_getGlobalLocation = 16;
        static final int TRANSACTION_getGlobalNeighboringCell = 10;
        static final int TRANSACTION_getLocation = 14;
        static final int TRANSACTION_getNeighboringCell = 6;
        static final int TRANSACTION_getPattern = 1;
        static final int TRANSACTION_removeUpdates = 18;
        static final int TRANSACTION_requestLocationUpdates = 17;
        static final int TRANSACTION_setAllCell = 4;
        static final int TRANSACTION_setCell = 3;
        static final int TRANSACTION_setGlobalAllCell = 8;
        static final int TRANSACTION_setGlobalCell = 7;
        static final int TRANSACTION_setGlobalLocation = 15;
        static final int TRANSACTION_setGlobalNeighboringCell = 9;
        static final int TRANSACTION_setLocation = 13;
        static final int TRANSACTION_setNeighboringCell = 5;
        static final int TRANSACTION_setPattern = 2;

        public static class Proxy implements IBLocationManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService
            public List<BCell> getAllCell(int i7, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(BCell.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService
            public BCell getCell(int i7, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (BCell) IL1Iii.m923Ooo(parcelObtain2, BCell.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public BLocation getGlobalLocation() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (BLocation) IL1Iii.m923Ooo(parcelObtain2, BLocation.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public List<BCell> getGlobalNeighboringCell() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(BCell.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.system.location.IBLocationManagerService";
            }

            @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService
            public BLocation getLocation(int i7, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (BLocation) IL1Iii.m923Ooo(parcelObtain2, BLocation.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService
            public List<BCell> getNeighboringCell(int i7, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(BCell.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public int getPattern(int i7, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService
            public void removeUpdates(IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    parcelObtain.writeStrongBinder(iBinder);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService
            public void requestLocationUpdates(IBinder iBinder, String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setAllCell(int i7, String str, List<BCell> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    IL1Iii.m925Ooo(parcelObtain, list, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setCell(int i7, String str, BCell bCell) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    IL1Iii.m924Ooo(parcelObtain, bCell, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setGlobalAllCell(List<BCell> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    IL1Iii.m925Ooo(parcelObtain, list, 0);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setGlobalCell(BCell bCell) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    IL1Iii.m924Ooo(parcelObtain, bCell, 0);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setGlobalLocation(BLocation bLocation) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    IL1Iii.m924Ooo(parcelObtain, bLocation, 0);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setGlobalNeighboringCell(List<BCell> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    IL1Iii.m925Ooo(parcelObtain, list, 0);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setLocation(int i7, String str, BLocation bLocation) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    IL1Iii.m924Ooo(parcelObtain, bLocation, 0);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setNeighboringCell(int i7, String str, List<BCell> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    IL1Iii.m925Ooo(parcelObtain, list, 0);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void setPattern(int i7, String str, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.system.location.IBLocationManagerService");
        }

        public static IBLocationManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBLocationManagerService)) ? new Proxy(iBinder) : (IBLocationManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService
        public abstract /* synthetic */ List getAllCell(int i7, String str) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService
        public abstract /* synthetic */ BCell getCell(int i7, String str) throws RemoteException;

        public abstract /* synthetic */ BLocation getGlobalLocation() throws RemoteException;

        public abstract /* synthetic */ List getGlobalNeighboringCell() throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService
        public abstract /* synthetic */ BLocation getLocation(int i7, String str) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService
        public abstract /* synthetic */ List getNeighboringCell(int i7, String str) throws RemoteException;

        public abstract /* synthetic */ int getPattern(int i7, String str) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            List neighboringCell;
            Parcelable cell;
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("com.carbit.carboxcore.core.system.location.IBLocationManagerService");
                return true;
            }
            switch (i7) {
                case 1:
                    int pattern = getPattern(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(pattern);
                    return true;
                case 2:
                    setPattern(parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    setCell(parcel.readInt(), parcel.readString(), (BCell) IL1Iii.m923Ooo(parcel, BCell.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    setAllCell(parcel.readInt(), parcel.readString(), parcel.createTypedArrayList(BCell.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    setNeighboringCell(parcel.readInt(), parcel.readString(), parcel.createTypedArrayList(BCell.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    neighboringCell = getNeighboringCell(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    IL1Iii.m925Ooo(parcel2, neighboringCell, 1);
                    return true;
                case 7:
                    setGlobalCell((BCell) IL1Iii.m923Ooo(parcel, BCell.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 8:
                    setGlobalAllCell(parcel.createTypedArrayList(BCell.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    setGlobalNeighboringCell(parcel.createTypedArrayList(BCell.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 10:
                    neighboringCell = getGlobalNeighboringCell();
                    parcel2.writeNoException();
                    IL1Iii.m925Ooo(parcel2, neighboringCell, 1);
                    return true;
                case 11:
                    cell = getCell(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    IL1Iii.m924Ooo(parcel2, cell, 1);
                    return true;
                case 12:
                    neighboringCell = getAllCell(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    IL1Iii.m925Ooo(parcel2, neighboringCell, 1);
                    return true;
                case 13:
                    setLocation(parcel.readInt(), parcel.readString(), (BLocation) IL1Iii.m923Ooo(parcel, BLocation.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 14:
                    cell = getLocation(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    IL1Iii.m924Ooo(parcel2, cell, 1);
                    return true;
                case 15:
                    setGlobalLocation((BLocation) IL1Iii.m923Ooo(parcel, BLocation.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 16:
                    cell = getGlobalLocation();
                    parcel2.writeNoException();
                    IL1Iii.m924Ooo(parcel2, cell, 1);
                    return true;
                case 17:
                    requestLocationUpdates(parcel.readStrongBinder(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    removeUpdates(parcel.readStrongBinder());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }

        @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService
        public abstract /* synthetic */ void removeUpdates(IBinder iBinder) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.location.IBLocationManagerService
        public abstract /* synthetic */ void requestLocationUpdates(IBinder iBinder, String str, int i7) throws RemoteException;

        public abstract /* synthetic */ void setAllCell(int i7, String str, List list) throws RemoteException;

        public abstract /* synthetic */ void setCell(int i7, String str, BCell bCell) throws RemoteException;

        public abstract /* synthetic */ void setGlobalAllCell(List list) throws RemoteException;

        public abstract /* synthetic */ void setGlobalCell(BCell bCell) throws RemoteException;

        public abstract /* synthetic */ void setGlobalLocation(BLocation bLocation) throws RemoteException;

        public abstract /* synthetic */ void setGlobalNeighboringCell(List list) throws RemoteException;

        public abstract /* synthetic */ void setLocation(int i7, String str, BLocation bLocation) throws RemoteException;

        public abstract /* synthetic */ void setNeighboringCell(int i7, String str, List list) throws RemoteException;

        public abstract /* synthetic */ void setPattern(int i7, String str, int i8) throws RemoteException;
    }

    List<BCell> getAllCell(int i7, String str) throws RemoteException;

    BCell getCell(int i7, String str) throws RemoteException;

    BLocation getLocation(int i7, String str) throws RemoteException;

    List<BCell> getNeighboringCell(int i7, String str) throws RemoteException;

    void removeUpdates(IBinder iBinder) throws RemoteException;

    void requestLocationUpdates(IBinder iBinder, String str, int i7) throws RemoteException;
}
