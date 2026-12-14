package com.liulishuo.filedownloader.notification;

import android.util.SparseArray;
import com.liulishuo.filedownloader.notification.BaseNotificationItem;

/* JADX INFO: loaded from: classes5.dex */
public class FileDownloadNotificationHelper<T extends BaseNotificationItem> {
    private final SparseArray<T> notificationArray = new SparseArray<>();

    public void add(T t6) {
        this.notificationArray.remove(t6.getId());
        this.notificationArray.put(t6.getId(), t6);
    }

    public void cancel(int i7) {
        BaseNotificationItem baseNotificationItemRemove = remove(i7);
        if (baseNotificationItemRemove == null) {
            return;
        }
        baseNotificationItemRemove.cancel();
    }

    public void clear() {
        SparseArray<T> sparseArrayClone = this.notificationArray.clone();
        this.notificationArray.clear();
        for (int i7 = 0; i7 < sparseArrayClone.size(); i7++) {
            sparseArrayClone.get(sparseArrayClone.keyAt(i7)).cancel();
        }
    }

    public boolean contains(int i7) {
        return get(i7) != null;
    }

    public T get(int i7) {
        return this.notificationArray.get(i7);
    }

    public T remove(int i7) {
        T t6 = (T) get(i7);
        if (t6 == null) {
            return null;
        }
        this.notificationArray.remove(i7);
        return t6;
    }

    public void showIndeterminate(int i7, int i8) {
        BaseNotificationItem baseNotificationItem = get(i7);
        if (baseNotificationItem == null) {
            return;
        }
        baseNotificationItem.updateStatus(i8);
        baseNotificationItem.show(false);
    }

    public void showProgress(int i7, int i8, int i9) {
        BaseNotificationItem baseNotificationItem = get(i7);
        if (baseNotificationItem == null) {
            return;
        }
        baseNotificationItem.updateStatus(3);
        baseNotificationItem.update(i8, i9);
    }
}
