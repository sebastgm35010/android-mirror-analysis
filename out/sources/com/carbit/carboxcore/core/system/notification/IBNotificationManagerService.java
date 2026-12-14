package com.carbit.carboxcore.core.system.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.core.app.l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IBNotificationManagerService extends IInterface {

    public static class IL1Iii {
        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T> T m937Ooo(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m939Ooo(Parcel parcel, List<T> list, int i7) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i8 = 0; i8 < size; i8++) {
                m938Ooo(parcel, list.get(i8), i7);
            }
        }

        /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
        public static <T extends Parcelable> void m938Ooo(Parcel parcel, T t6, int i7) {
            if (t6 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t6.writeToParcel(parcel, i7);
            }
        }
    }

    public static abstract class Stub extends Binder implements IBNotificationManagerService {
        static final int TRANSACTION_cancelNotificationWithTag = 10;
        static final int TRANSACTION_createNotificationChannel = 5;
        static final int TRANSACTION_createNotificationChannelGroup = 7;
        static final int TRANSACTION_deleteNotificationChannel = 6;
        static final int TRANSACTION_deleteNotificationChannelGroup = 8;
        static final int TRANSACTION_enqueueNotificationWithTag = 9;
        static final int TRANSACTION_getNotificationChannel = 1;
        static final int TRANSACTION_getNotificationChannelGroup = 4;
        static final int TRANSACTION_getNotificationChannelGroups = 3;
        static final int TRANSACTION_getNotificationChannels = 2;

        public static class Proxy implements IBNotificationManagerService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
            public void cancelNotificationWithTag(int i7, String str, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
            public void createNotificationChannel(NotificationChannel notificationChannel, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
                    IL1Iii.m938Ooo(parcelObtain, notificationChannel, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
            public void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
                    IL1Iii.m938Ooo(parcelObtain, notificationChannelGroup, 0);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
            public void deleteNotificationChannel(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
            public void deleteNotificationChannelGroup(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
            public void enqueueNotificationWithTag(int i7, String str, Notification notification, int i8) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeString(str);
                    IL1Iii.m938Ooo(parcelObtain, notification, 0);
                    parcelObtain.writeInt(i8);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return "com.carbit.carboxcore.core.system.notification.IBNotificationManagerService";
            }

            @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
            public NotificationChannel getNotificationChannel(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return androidx.core.app.i.a(IL1Iii.m937Ooo(parcelObtain2, NotificationChannel.CREATOR));
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
            public NotificationChannelGroup getNotificationChannelGroup(String str, String str2, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return l.a(IL1Iii.m937Ooo(parcelObtain2, NotificationChannelGroup.CREATOR));
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
            public List<NotificationChannelGroup> getNotificationChannelGroups(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(NotificationChannelGroup.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
            public List<NotificationChannel> getNotificationChannels(String str, int i7) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i7);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(NotificationChannel.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
        }

        public static IBNotificationManagerService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IBNotificationManagerService)) ? new Proxy(iBinder) : (IBNotificationManagerService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
        public abstract /* synthetic */ void cancelNotificationWithTag(int i7, String str, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
        public abstract /* synthetic */ void createNotificationChannel(NotificationChannel notificationChannel, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
        public abstract /* synthetic */ void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
        public abstract /* synthetic */ void deleteNotificationChannel(String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
        public abstract /* synthetic */ void deleteNotificationChannelGroup(String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
        public abstract /* synthetic */ void enqueueNotificationWithTag(int i7, String str, Notification notification, int i8) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
        public abstract /* synthetic */ NotificationChannel getNotificationChannel(String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
        public abstract /* synthetic */ NotificationChannelGroup getNotificationChannelGroup(String str, String str2, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
        public abstract /* synthetic */ List getNotificationChannelGroups(String str, int i7) throws RemoteException;

        @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
        public abstract /* synthetic */ List getNotificationChannels(String str, int i7) throws RemoteException;

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            Parcelable notificationChannel;
            List notificationChannels;
            if (i7 >= 1 && i7 <= 16777215) {
                parcel.enforceInterface("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
            }
            if (i7 == 1598968902) {
                parcel2.writeString("com.carbit.carboxcore.core.system.notification.IBNotificationManagerService");
                return true;
            }
            switch (i7) {
                case 1:
                    notificationChannel = getNotificationChannel(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m938Ooo(parcel2, notificationChannel, 1);
                    return true;
                case 2:
                    notificationChannels = getNotificationChannels(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m939Ooo(parcel2, notificationChannels, 1);
                    return true;
                case 3:
                    notificationChannels = getNotificationChannelGroups(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m939Ooo(parcel2, notificationChannels, 1);
                    return true;
                case 4:
                    notificationChannel = getNotificationChannelGroup(parcel.readString(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    IL1Iii.m938Ooo(parcel2, notificationChannel, 1);
                    return true;
                case 5:
                    createNotificationChannel(androidx.core.app.i.a(IL1Iii.m937Ooo(parcel, NotificationChannel.CREATOR)), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    deleteNotificationChannel(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    createNotificationChannelGroup(l.a(IL1Iii.m937Ooo(parcel, NotificationChannelGroup.CREATOR)), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    deleteNotificationChannelGroup(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 9:
                    enqueueNotificationWithTag(parcel.readInt(), parcel.readString(), (Notification) IL1Iii.m937Ooo(parcel, Notification.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 10:
                    cancelNotificationWithTag(parcel.readInt(), parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i7, parcel, parcel2, i8);
            }
        }
    }

    void cancelNotificationWithTag(int i7, String str, int i8) throws RemoteException;

    void createNotificationChannel(NotificationChannel notificationChannel, int i7) throws RemoteException;

    void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup, int i7) throws RemoteException;

    void deleteNotificationChannel(String str, int i7) throws RemoteException;

    void deleteNotificationChannelGroup(String str, int i7) throws RemoteException;

    void enqueueNotificationWithTag(int i7, String str, Notification notification, int i8) throws RemoteException;

    NotificationChannel getNotificationChannel(String str, int i7) throws RemoteException;

    NotificationChannelGroup getNotificationChannelGroup(String str, String str2, int i7) throws RemoteException;

    List<NotificationChannelGroup> getNotificationChannelGroups(String str, int i7) throws RemoteException;

    List<NotificationChannel> getNotificationChannels(String str, int i7) throws RemoteException;
}
