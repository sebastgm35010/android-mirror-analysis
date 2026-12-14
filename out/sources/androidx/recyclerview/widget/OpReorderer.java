package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class OpReorderer {
    final Callback mCallback;

    interface Callback {
        AdapterHelper.UpdateOp obtainUpdateOp(int i7, int i8, int i9, Object obj);

        void recycleUpdateOp(AdapterHelper.UpdateOp updateOp);
    }

    OpReorderer(Callback callback) {
        this.mCallback = callback;
    }

    private int getLastMoveOutOfOrder(List<AdapterHelper.UpdateOp> list) {
        boolean z6 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).cmd != 8) {
                z6 = true;
            } else if (z6) {
                return size;
            }
        }
        return -1;
    }

    private void swapMoveAdd(List<AdapterHelper.UpdateOp> list, int i7, AdapterHelper.UpdateOp updateOp, int i8, AdapterHelper.UpdateOp updateOp2) {
        int i9 = updateOp.itemCount;
        int i10 = updateOp2.positionStart;
        int i11 = i9 < i10 ? -1 : 0;
        int i12 = updateOp.positionStart;
        if (i12 < i10) {
            i11++;
        }
        if (i10 <= i12) {
            updateOp.positionStart = i12 + updateOp2.itemCount;
        }
        int i13 = updateOp2.positionStart;
        if (i13 <= i9) {
            updateOp.itemCount = i9 + updateOp2.itemCount;
        }
        updateOp2.positionStart = i13 + i11;
        list.set(i7, updateOp2);
        list.set(i8, updateOp);
    }

    private void swapMoveOp(List<AdapterHelper.UpdateOp> list, int i7, int i8) {
        AdapterHelper.UpdateOp updateOp = list.get(i7);
        AdapterHelper.UpdateOp updateOp2 = list.get(i8);
        int i9 = updateOp2.cmd;
        if (i9 == 1) {
            swapMoveAdd(list, i7, updateOp, i8, updateOp2);
        } else if (i9 == 2) {
            swapMoveRemove(list, i7, updateOp, i8, updateOp2);
        } else {
            if (i9 != 4) {
                return;
            }
            swapMoveUpdate(list, i7, updateOp, i8, updateOp2);
        }
    }

    void reorderOps(List<AdapterHelper.UpdateOp> list) {
        while (true) {
            int lastMoveOutOfOrder = getLastMoveOutOfOrder(list);
            if (lastMoveOutOfOrder == -1) {
                return;
            } else {
                swapMoveOp(list, lastMoveOutOfOrder, lastMoveOutOfOrder + 1);
            }
        }
    }

    void swapMoveRemove(List<AdapterHelper.UpdateOp> list, int i7, AdapterHelper.UpdateOp updateOp, int i8, AdapterHelper.UpdateOp updateOp2) {
        boolean z6;
        int i9 = updateOp.positionStart;
        int i10 = updateOp.itemCount;
        boolean z7 = false;
        if (i9 < i10) {
            if (updateOp2.positionStart == i9 && updateOp2.itemCount == i10 - i9) {
                z6 = false;
                z7 = true;
            } else {
                z6 = false;
            }
        } else if (updateOp2.positionStart == i10 + 1 && updateOp2.itemCount == i9 - i10) {
            z6 = true;
            z7 = true;
        } else {
            z6 = true;
        }
        int i11 = updateOp2.positionStart;
        if (i10 < i11) {
            updateOp2.positionStart = i11 - 1;
        } else {
            int i12 = updateOp2.itemCount;
            if (i10 < i11 + i12) {
                updateOp2.itemCount = i12 - 1;
                updateOp.cmd = 2;
                updateOp.itemCount = 1;
                if (updateOp2.itemCount == 0) {
                    list.remove(i8);
                    this.mCallback.recycleUpdateOp(updateOp2);
                    return;
                }
                return;
            }
        }
        int i13 = updateOp.positionStart;
        int i14 = updateOp2.positionStart;
        AdapterHelper.UpdateOp updateOpObtainUpdateOp = null;
        if (i13 <= i14) {
            updateOp2.positionStart = i14 + 1;
        } else {
            int i15 = updateOp2.itemCount;
            if (i13 < i14 + i15) {
                updateOpObtainUpdateOp = this.mCallback.obtainUpdateOp(2, i13 + 1, (i14 + i15) - i13, null);
                updateOp2.itemCount = updateOp.positionStart - updateOp2.positionStart;
            }
        }
        if (z7) {
            list.set(i7, updateOp2);
            list.remove(i8);
            this.mCallback.recycleUpdateOp(updateOp);
            return;
        }
        if (z6) {
            if (updateOpObtainUpdateOp != null) {
                int i16 = updateOp.positionStart;
                if (i16 > updateOpObtainUpdateOp.positionStart) {
                    updateOp.positionStart = i16 - updateOpObtainUpdateOp.itemCount;
                }
                int i17 = updateOp.itemCount;
                if (i17 > updateOpObtainUpdateOp.positionStart) {
                    updateOp.itemCount = i17 - updateOpObtainUpdateOp.itemCount;
                }
            }
            int i18 = updateOp.positionStart;
            if (i18 > updateOp2.positionStart) {
                updateOp.positionStart = i18 - updateOp2.itemCount;
            }
            int i19 = updateOp.itemCount;
            if (i19 > updateOp2.positionStart) {
                updateOp.itemCount = i19 - updateOp2.itemCount;
            }
        } else {
            if (updateOpObtainUpdateOp != null) {
                int i20 = updateOp.positionStart;
                if (i20 >= updateOpObtainUpdateOp.positionStart) {
                    updateOp.positionStart = i20 - updateOpObtainUpdateOp.itemCount;
                }
                int i21 = updateOp.itemCount;
                if (i21 >= updateOpObtainUpdateOp.positionStart) {
                    updateOp.itemCount = i21 - updateOpObtainUpdateOp.itemCount;
                }
            }
            int i22 = updateOp.positionStart;
            if (i22 >= updateOp2.positionStart) {
                updateOp.positionStart = i22 - updateOp2.itemCount;
            }
            int i23 = updateOp.itemCount;
            if (i23 >= updateOp2.positionStart) {
                updateOp.itemCount = i23 - updateOp2.itemCount;
            }
        }
        list.set(i7, updateOp2);
        if (updateOp.positionStart != updateOp.itemCount) {
            list.set(i8, updateOp);
        } else {
            list.remove(i8);
        }
        if (updateOpObtainUpdateOp != null) {
            list.add(i7, updateOpObtainUpdateOp);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    void swapMoveUpdate(List<AdapterHelper.UpdateOp> list, int i7, AdapterHelper.UpdateOp updateOp, int i8, AdapterHelper.UpdateOp updateOp2) {
        AdapterHelper.UpdateOp updateOpObtainUpdateOp;
        int i9;
        int i10;
        int i11;
        int i12 = updateOp.itemCount;
        int i13 = updateOp2.positionStart;
        AdapterHelper.UpdateOp updateOpObtainUpdateOp2 = null;
        if (i12 >= i13) {
            int i14 = updateOp2.itemCount;
            if (i12 < i13 + i14) {
                updateOp2.itemCount = i14 - 1;
                updateOpObtainUpdateOp = this.mCallback.obtainUpdateOp(4, updateOp.positionStart, 1, updateOp2.payload);
            }
            i9 = updateOp.positionStart;
            i10 = updateOp2.positionStart;
            if (i9 <= i10) {
                updateOp2.positionStart = i10 + 1;
            } else {
                i11 = updateOp2.itemCount;
                if (i9 < i10 + i11) {
                    int i15 = (i10 + i11) - i9;
                    updateOpObtainUpdateOp2 = this.mCallback.obtainUpdateOp(4, i9 + 1, i15, updateOp2.payload);
                    updateOp2.itemCount -= i15;
                }
            }
            list.set(i8, updateOp);
            if (updateOp2.itemCount > 0) {
                list.set(i7, updateOp2);
            } else {
                list.remove(i7);
                this.mCallback.recycleUpdateOp(updateOp2);
            }
            if (updateOpObtainUpdateOp != null) {
                list.add(i7, updateOpObtainUpdateOp);
            }
            if (updateOpObtainUpdateOp2 != null) {
                list.add(i7, updateOpObtainUpdateOp2);
            }
        }
        updateOp2.positionStart = i13 - 1;
        updateOpObtainUpdateOp = null;
        i9 = updateOp.positionStart;
        i10 = updateOp2.positionStart;
        if (i9 <= i10) {
            updateOp2.positionStart = i10 + 1;
        } else {
            i11 = updateOp2.itemCount;
            if (i9 < i10 + i11) {
                int i16 = (i10 + i11) - i9;
                updateOpObtainUpdateOp2 = this.mCallback.obtainUpdateOp(4, i9 + 1, i16, updateOp2.payload);
                updateOp2.itemCount -= i16;
            }
        }
        list.set(i8, updateOp);
        if (updateOp2.itemCount > 0) {
            list.set(i7, updateOp2);
        } else {
            list.remove(i7);
            this.mCallback.recycleUpdateOp(updateOp2);
        }
        if (updateOpObtainUpdateOp != null) {
            list.add(i7, updateOpObtainUpdateOp);
        }
        if (updateOpObtainUpdateOp2 != null) {
            list.add(i7, updateOpObtainUpdateOp2);
        }
    }
}
