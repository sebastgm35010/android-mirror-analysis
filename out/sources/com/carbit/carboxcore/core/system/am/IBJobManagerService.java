package com.carbit.carboxcore.core.system.am;

import android.app.job.JobInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.carbit.carboxcore.entity.JobRecord;

/* JADX INFO: loaded from: classes.dex */
public interface IBJobManagerService extends IInterface {

    public static class IL1Iii {
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T> T m913Ooo(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m914Ooo(Parcel parcel, T t6, int i7) {
            if (t6 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t6.writeToParcel(parcel, i7);
            }
        }
    }

    public static abstract class Stub extends Binder implements IBJobManagerService {
        static final int TRANSACTION_cancel = 4;
        static final int TRANSACTION_cancelAll = 3;
        static final int TRANSACTION_queryJobRecord = 2;
        static final int TRANSACTION_schedule = 1;

        public static class Proxy implements IBJobManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public int cancel(String str, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBJobManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public void cancelAll(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBJobManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.system.am.IBJobManagerService";
            }

            @Override // com.carbit.carboxcore.core.system.am.IBJobManagerService
            public JobRecord queryJobRecord(String str, int i7, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBJobManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (JobRecord) IL1Iii.m913Ooo(parcelObtain2, JobRecord.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public JobInfo schedule(JobInfo jobInfo, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.am.IBJobManagerService");
                    IL1Iii.m914Ooo(parcelObtain, jobInfo, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (JobInfo) IL1Iii.m913Ooo(parcelObtain2, JobInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.system.am.IBJobManagerService");
        }

        public static IBJobManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.system.am.IBJobManagerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBJobManagerService)) ? new Proxy(iBinder) : (IBJobManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public abstract /* synthetic */ int cancel(String str, int i7, int i8) throws RemoteException;

        public abstract /* synthetic */ void cancelAll(String str, int i7) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            Parcelable parcelableSchedule;
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("com.carbit.carboxcore.core.system.am.IBJobManagerService");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("com.carbit.carboxcore.core.system.am.IBJobManagerService");
                return true;
            }
            if (i7 != 1) {
                if (i7 == 2) {
                    parcelableSchedule = queryJobRecord(parcel.readString(), parcel.readInt(), parcel.readInt());
                } else if (i7 == 3) {
                    cancelAll(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                } else {
                    if (i7 != 4) {
                        return super.onTransact(i7, parcel, parcel2, i8);
                    }
                    int iCancel = cancel(parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iCancel);
                }
                return true;
            }
            parcelableSchedule = schedule((JobInfo) IL1Iii.m913Ooo(parcel, JobInfo.CREATOR), parcel.readInt());
            parcel2.writeNoException();
            IL1Iii.m914Ooo(parcel2, parcelableSchedule, 1);
            return true;
        }

        @Override // com.carbit.carboxcore.core.system.am.IBJobManagerService
        public abstract /* synthetic */ JobRecord queryJobRecord(String str, int i7, int i8) throws RemoteException;

        public abstract /* synthetic */ JobInfo schedule(JobInfo jobInfo, int i7) throws RemoteException;
    }

    JobRecord queryJobRecord(String str, int i7, int i8) throws RemoteException;
}
