package net.easyconn.carman.thirdapp;

import android.content.pm.ResolveInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.List;
import net.easyconn.carman.thirdapp.entity.AppInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface IAppAction extends IInterface {

    public static abstract class Stub extends Binder implements IAppAction {
        static final int TRANSACTION_getAllLauncherPackage = 3;
        static final int TRANSACTION_getInstalledApps = 1;
        static final int TRANSACTION_setDefaultOrientation = 5;
        static final int TRANSACTION_setNeedUpdate = 2;
        static final int TRANSACTION_sortList = 4;

        private static class Proxy implements IAppAction {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // net.easyconn.carman.thirdapp.IAppAction
            public List<ResolveInfo> getAllLauncherPackage() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.thirdapp.IAppAction");
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(ResolveInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.thirdapp.IAppAction
            public List<AppInfo> getInstalledApps() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.thirdapp.IAppAction");
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(AppInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "net.easyconn.carman.thirdapp.IAppAction";
            }

            @Override // net.easyconn.carman.thirdapp.IAppAction
            public void setDefaultOrientation(int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.thirdapp.IAppAction");
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.thirdapp.IAppAction
            public void setNeedUpdate(boolean z6) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.thirdapp.IAppAction");
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // net.easyconn.carman.thirdapp.IAppAction
            public void sortList(List<AppInfo> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("net.easyconn.carman.thirdapp.IAppAction");
                    a.b(parcelObtain, list, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "net.easyconn.carman.thirdapp.IAppAction");
        }

        public static IAppAction asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("net.easyconn.carman.thirdapp.IAppAction");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IAppAction)) ? new Proxy(iBinder) : (IAppAction) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public abstract /* synthetic */ List getAllLauncherPackage() throws RemoteException;

        public abstract /* synthetic */ List getInstalledApps() throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("net.easyconn.carman.thirdapp.IAppAction");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("net.easyconn.carman.thirdapp.IAppAction");
                return true;
            }
            if (i7 == 1) {
                List installedApps = getInstalledApps();
                parcel2.writeNoException();
                a.b(parcel2, installedApps, 1);
            } else if (i7 == 2) {
                setNeedUpdate(parcel.readInt() != 0);
                parcel2.writeNoException();
            } else if (i7 == 3) {
                List allLauncherPackage = getAllLauncherPackage();
                parcel2.writeNoException();
                a.b(parcel2, allLauncherPackage, 1);
            } else if (i7 == 4) {
                sortList(parcel.createTypedArrayList(AppInfo.CREATOR));
                parcel2.writeNoException();
            } else {
                if (i7 != 5) {
                    return super.onTransact(i7, parcel, parcel2, i8);
                }
                setDefaultOrientation(parcel.readInt());
                parcel2.writeNoException();
            }
            return true;
        }

        public abstract /* synthetic */ void setDefaultOrientation(int i7) throws RemoteException;

        public abstract /* synthetic */ void setNeedUpdate(boolean z6) throws RemoteException;

        public abstract /* synthetic */ void sortList(List list) throws RemoteException;
    }

    public static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Parcel parcel, List list, int i7) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i8 = 0; i8 < size; i8++) {
                c(parcel, (Parcelable) list.get(i8), i7);
            }
        }

        private static void c(Parcel parcel, Parcelable parcelable, int i7) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i7);
            }
        }
    }

    List getAllLauncherPackage();

    List getInstalledApps();

    void setDefaultOrientation(int i7);

    void setNeedUpdate(boolean z6);

    void sortList(List list);
}
