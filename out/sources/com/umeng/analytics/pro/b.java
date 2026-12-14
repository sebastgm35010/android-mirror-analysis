package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends IInterface {

    public static class a implements b {
        @Override // com.umeng.analytics.pro.b
        public void a(int i7, long j7, boolean z6, float f7, double d7, String str) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.umeng.analytics.pro.b
        public void a(int i7, Bundle bundle) throws RemoteException {
        }
    }

    void a(int i7, long j7, boolean z6, float f7, double d7, String str) throws RemoteException;

    void a(int i7, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.b$b, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0187b extends Binder implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final int f46011a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f46012b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f46013c = "com.hihonor.cloudservice.oaid.IOAIDCallBack";

        /* JADX INFO: renamed from: com.umeng.analytics.pro.b$b$a */
        private static class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static b f46014a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private IBinder f46015b;

            a(IBinder iBinder) {
                this.f46015b = iBinder;
            }

            public String a() {
                return AbstractBinderC0187b.f46013c;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f46015b;
            }

            @Override // com.umeng.analytics.pro.b
            public void a(int i7, long j7, boolean z6, float f7, double d7, String str) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0187b.f46013c);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeLong(j7);
                    parcelObtain.writeInt(z6 ? 1 : 0);
                    parcelObtain.writeFloat(f7);
                    parcelObtain.writeDouble(d7);
                    parcelObtain.writeString(str);
                    try {
                        if (this.f46015b.transact(1, parcelObtain, parcelObtain2, 0) || AbstractBinderC0187b.a() == null) {
                            parcelObtain2.readException();
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            AbstractBinderC0187b.a().a(i7, j7, z6, f7, d7, str);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.umeng.analytics.pro.b
            public void a(int i7, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(AbstractBinderC0187b.f46013c);
                    parcelObtain.writeInt(i7);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f46015b.transact(2, parcelObtain, parcelObtain2, 0) && AbstractBinderC0187b.a() != null) {
                        AbstractBinderC0187b.a().a(i7, bundle);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0187b() {
            attachInterface(this, f46013c);
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f46013c);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new a(iBinder) : (b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) throws RemoteException {
            if (i7 == 1) {
                parcel.enforceInterface(f46013c);
                a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i7 != 2) {
                if (i7 != 1598968902) {
                    return super.onTransact(i7, parcel, parcel2, i8);
                }
                parcel2.writeString(f46013c);
                return true;
            }
            parcel.enforceInterface(f46013c);
            a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }

        public static boolean a(b bVar) {
            if (a.f46014a != null || bVar == null) {
                return false;
            }
            a.f46014a = bVar;
            return true;
        }

        public static b a() {
            return a.f46014a;
        }
    }
}
