package com.carbit.carbox.CBCore.q;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.carbox.CBCore.o0.iILLL1;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class IL1Iii extends ILil implements IBinder {

    /* JADX INFO: renamed from: 〇o〇0O〇0O, reason: contains not printable characters */
    public IBinder f659o0O0O;

    public IL1Iii(IBinder iBinder) {
        this.f659o0O0O = iBinder;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public int m591O8oO888(IBinder iBinder) {
        if (iBinder == null) {
            return -1;
        }
        this.f659o0O0O = iBinder;
        return -1;
    }

    @Override // android.os.IBinder
    public void dump(@NonNull FileDescriptor fileDescriptor, @Nullable String[] strArr) throws RemoteException {
        this.f659o0O0O.dump(fileDescriptor, strArr);
    }

    @Override // android.os.IBinder
    public void dumpAsync(@NonNull FileDescriptor fileDescriptor, @Nullable String[] strArr) throws RemoteException {
        this.f659o0O0O.dumpAsync(fileDescriptor, strArr);
    }

    @Override // android.os.IBinder
    @Nullable
    public String getInterfaceDescriptor() throws RemoteException {
        return this.f659o0O0O.getInterfaceDescriptor();
    }

    @Override // android.os.IBinder
    public boolean isBinderAlive() {
        return this.f659o0O0O.isBinderAlive();
    }

    @Override // android.os.IBinder
    public void linkToDeath(@NonNull IBinder.DeathRecipient deathRecipient, int i7) throws RemoteException {
        this.f659o0O0O.linkToDeath(deathRecipient, i7);
    }

    @Override // android.os.IBinder
    public boolean pingBinder() {
        return this.f659o0O0O.pingBinder();
    }

    @Override // android.os.IBinder
    @Nullable
    public IInterface queryLocalInterface(@NonNull String str) {
        return (IInterface) m599O();
    }

    @Override // android.os.IBinder
    public boolean transact(int i7, @NonNull Parcel parcel, @Nullable Parcel parcel2, int i8) throws RemoteException {
        return this.f659o0O0O.transact(i7, parcel, parcel2, i8);
    }

    @Override // android.os.IBinder
    public boolean unlinkToDeath(@NonNull IBinder.DeathRecipient deathRecipient, int i7) {
        return this.f659o0O0O.unlinkToDeath(deathRecipient, i7);
    }

    @Override // com.carbit.carbox.CBCore.q.ILil
    /* JADX INFO: renamed from: 〇〇, reason: contains not printable characters */
    public void mo593() {
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m592O8oO888(String str) {
        iILLL1.f529Ooo.m128Ooo().put(str, this);
    }
}
