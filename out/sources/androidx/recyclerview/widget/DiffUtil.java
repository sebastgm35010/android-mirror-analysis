package androidx.recyclerview.widget;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DiffUtil {
    private static final Comparator<Diagonal> DIAGONAL_COMPARATOR = new Comparator<Diagonal>() { // from class: androidx.recyclerview.widget.DiffUtil.1
        @Override // java.util.Comparator
        public int compare(Diagonal diagonal, Diagonal diagonal2) {
            return diagonal.f1589x - diagonal2.f1589x;
        }
    };

    public static abstract class Callback {
        public abstract boolean areContentsTheSame(int i7, int i8);

        public abstract boolean areItemsTheSame(int i7, int i8);

        @Nullable
        public Object getChangePayload(int i7, int i8) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    static class CenteredArray {
        private final int[] mData;
        private final int mMid;

        CenteredArray(int i7) {
            int[] iArr = new int[i7];
            this.mData = iArr;
            this.mMid = iArr.length / 2;
        }

        int[] backingData() {
            return this.mData;
        }

        public void fill(int i7) {
            Arrays.fill(this.mData, i7);
        }

        int get(int i7) {
            return this.mData[i7 + this.mMid];
        }

        void set(int i7, int i8) {
            this.mData[i7 + this.mMid] = i8;
        }
    }

    static class Diagonal {
        public final int size;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final int f1589x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f1590y;

        Diagonal(int i7, int i8, int i9) {
            this.f1589x = i7;
            this.f1590y = i8;
            this.size = i9;
        }

        int endX() {
            return this.f1589x + this.size;
        }

        int endY() {
            return this.f1590y + this.size;
        }
    }

    public static class DiffResult {
        private static final int FLAG_CHANGED = 2;
        private static final int FLAG_MASK = 15;
        private static final int FLAG_MOVED = 12;
        private static final int FLAG_MOVED_CHANGED = 4;
        private static final int FLAG_MOVED_NOT_CHANGED = 8;
        private static final int FLAG_NOT_CHANGED = 1;
        private static final int FLAG_OFFSET = 4;
        public static final int NO_POSITION = -1;
        private final Callback mCallback;
        private final boolean mDetectMoves;
        private final List<Diagonal> mDiagonals;
        private final int[] mNewItemStatuses;
        private final int mNewListSize;
        private final int[] mOldItemStatuses;
        private final int mOldListSize;

        DiffResult(Callback callback, List<Diagonal> list, int[] iArr, int[] iArr2, boolean z6) {
            this.mDiagonals = list;
            this.mOldItemStatuses = iArr;
            this.mNewItemStatuses = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.mCallback = callback;
            this.mOldListSize = callback.getOldListSize();
            this.mNewListSize = callback.getNewListSize();
            this.mDetectMoves = z6;
            addEdgeDiagonals();
            findMatchingItems();
        }

        private void addEdgeDiagonals() {
            Diagonal diagonal = this.mDiagonals.isEmpty() ? null : this.mDiagonals.get(0);
            if (diagonal == null || diagonal.f1589x != 0 || diagonal.f1590y != 0) {
                this.mDiagonals.add(0, new Diagonal(0, 0, 0));
            }
            this.mDiagonals.add(new Diagonal(this.mOldListSize, this.mNewListSize, 0));
        }

        private void findMatchingAddition(int i7) {
            int size = this.mDiagonals.size();
            int iEndY = 0;
            for (int i8 = 0; i8 < size; i8++) {
                Diagonal diagonal = this.mDiagonals.get(i8);
                while (iEndY < diagonal.f1590y) {
                    if (this.mNewItemStatuses[iEndY] == 0 && this.mCallback.areItemsTheSame(i7, iEndY)) {
                        int i9 = this.mCallback.areContentsTheSame(i7, iEndY) ? 8 : 4;
                        this.mOldItemStatuses[i7] = (iEndY << 4) | i9;
                        this.mNewItemStatuses[iEndY] = (i7 << 4) | i9;
                        return;
                    }
                    iEndY++;
                }
                iEndY = diagonal.endY();
            }
        }

        private void findMatchingItems() {
            for (Diagonal diagonal : this.mDiagonals) {
                for (int i7 = 0; i7 < diagonal.size; i7++) {
                    int i8 = diagonal.f1589x + i7;
                    int i9 = diagonal.f1590y + i7;
                    int i10 = this.mCallback.areContentsTheSame(i8, i9) ? 1 : 2;
                    this.mOldItemStatuses[i8] = (i9 << 4) | i10;
                    this.mNewItemStatuses[i9] = (i8 << 4) | i10;
                }
            }
            if (this.mDetectMoves) {
                findMoveMatches();
            }
        }

        private void findMoveMatches() {
            int iEndX = 0;
            for (Diagonal diagonal : this.mDiagonals) {
                while (iEndX < diagonal.f1589x) {
                    if (this.mOldItemStatuses[iEndX] == 0) {
                        findMatchingAddition(iEndX);
                    }
                    iEndX++;
                }
                iEndX = diagonal.endX();
            }
        }

        @Nullable
        private static PostponedUpdate getPostponedUpdate(Collection<PostponedUpdate> collection, int i7, boolean z6) {
            PostponedUpdate next;
            Iterator<PostponedUpdate> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.posInOwnerList == i7 && next.removal == z6) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                PostponedUpdate next2 = it.next();
                if (z6) {
                    next2.currentPos--;
                } else {
                    next2.currentPos++;
                }
            }
            return next;
        }

        public int convertNewPositionToOld(@IntRange(from = 0) int i7) {
            if (i7 >= 0 && i7 < this.mNewListSize) {
                int i8 = this.mNewItemStatuses[i7];
                if ((i8 & 15) == 0) {
                    return -1;
                }
                return i8 >> 4;
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i7 + ", new list size = " + this.mNewListSize);
        }

        public int convertOldPositionToNew(@IntRange(from = 0) int i7) {
            if (i7 >= 0 && i7 < this.mOldListSize) {
                int i8 = this.mOldItemStatuses[i7];
                if ((i8 & 15) == 0) {
                    return -1;
                }
                return i8 >> 4;
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i7 + ", old list size = " + this.mOldListSize);
        }

        public void dispatchUpdatesTo(@NonNull RecyclerView.Adapter adapter) {
            dispatchUpdatesTo(new AdapterListUpdateCallback(adapter));
        }

        public void dispatchUpdatesTo(@NonNull ListUpdateCallback listUpdateCallback) {
            int i7;
            BatchingListUpdateCallback batchingListUpdateCallback = listUpdateCallback instanceof BatchingListUpdateCallback ? (BatchingListUpdateCallback) listUpdateCallback : new BatchingListUpdateCallback(listUpdateCallback);
            int i8 = this.mOldListSize;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i9 = this.mOldListSize;
            int i10 = this.mNewListSize;
            for (int size = this.mDiagonals.size() - 1; size >= 0; size--) {
                Diagonal diagonal = this.mDiagonals.get(size);
                int iEndX = diagonal.endX();
                int iEndY = diagonal.endY();
                while (true) {
                    if (i9 <= iEndX) {
                        break;
                    }
                    i9--;
                    int i11 = this.mOldItemStatuses[i9];
                    if ((i11 & 12) != 0) {
                        int i12 = i11 >> 4;
                        PostponedUpdate postponedUpdate = getPostponedUpdate(arrayDeque, i12, false);
                        if (postponedUpdate != null) {
                            int i13 = (i8 - postponedUpdate.currentPos) - 1;
                            batchingListUpdateCallback.onMoved(i9, i13);
                            if ((i11 & 4) != 0) {
                                batchingListUpdateCallback.onChanged(i13, 1, this.mCallback.getChangePayload(i9, i12));
                            }
                        } else {
                            arrayDeque.add(new PostponedUpdate(i9, (i8 - i9) - 1, true));
                        }
                    } else {
                        batchingListUpdateCallback.onRemoved(i9, 1);
                        i8--;
                    }
                }
                while (i10 > iEndY) {
                    i10--;
                    int i14 = this.mNewItemStatuses[i10];
                    if ((i14 & 12) != 0) {
                        int i15 = i14 >> 4;
                        PostponedUpdate postponedUpdate2 = getPostponedUpdate(arrayDeque, i15, true);
                        if (postponedUpdate2 == null) {
                            arrayDeque.add(new PostponedUpdate(i10, i8 - i9, false));
                        } else {
                            batchingListUpdateCallback.onMoved((i8 - postponedUpdate2.currentPos) - 1, i9);
                            if ((i14 & 4) != 0) {
                                batchingListUpdateCallback.onChanged(i9, 1, this.mCallback.getChangePayload(i15, i10));
                            }
                        }
                    } else {
                        batchingListUpdateCallback.onInserted(i9, 1);
                        i8++;
                    }
                }
                int i16 = diagonal.f1589x;
                int i17 = diagonal.f1590y;
                for (i7 = 0; i7 < diagonal.size; i7++) {
                    if ((this.mOldItemStatuses[i16] & 15) == 2) {
                        batchingListUpdateCallback.onChanged(i16, 1, this.mCallback.getChangePayload(i16, i17));
                    }
                    i16++;
                    i17++;
                }
                i9 = diagonal.f1589x;
                i10 = diagonal.f1590y;
            }
            batchingListUpdateCallback.dispatchLastEvent();
        }
    }

    public static abstract class ItemCallback<T> {
        public abstract boolean areContentsTheSame(@NonNull T t6, @NonNull T t7);

        public abstract boolean areItemsTheSame(@NonNull T t6, @NonNull T t7);

        @Nullable
        public Object getChangePayload(@NonNull T t6, @NonNull T t7) {
            return null;
        }
    }

    private static class PostponedUpdate {
        int currentPos;
        int posInOwnerList;
        boolean removal;

        PostponedUpdate(int i7, int i8, boolean z6) {
            this.posInOwnerList = i7;
            this.currentPos = i8;
            this.removal = z6;
        }
    }

    static class Range {
        int newListEnd;
        int newListStart;
        int oldListEnd;
        int oldListStart;

        public Range() {
        }

        int newSize() {
            return this.newListEnd - this.newListStart;
        }

        int oldSize() {
            return this.oldListEnd - this.oldListStart;
        }

        public Range(int i7, int i8, int i9, int i10) {
            this.oldListStart = i7;
            this.oldListEnd = i8;
            this.newListStart = i9;
            this.newListEnd = i10;
        }
    }

    static class Snake {
        public int endX;
        public int endY;
        public boolean reverse;
        public int startX;
        public int startY;

        Snake() {
        }

        int diagonalSize() {
            return Math.min(this.endX - this.startX, this.endY - this.startY);
        }

        boolean hasAdditionOrRemoval() {
            return this.endY - this.startY != this.endX - this.startX;
        }

        boolean isAddition() {
            return this.endY - this.startY > this.endX - this.startX;
        }

        @NonNull
        Diagonal toDiagonal() {
            if (!hasAdditionOrRemoval()) {
                int i7 = this.startX;
                return new Diagonal(i7, this.startY, this.endX - i7);
            }
            if (this.reverse) {
                return new Diagonal(this.startX, this.startY, diagonalSize());
            }
            return isAddition() ? new Diagonal(this.startX, this.startY + 1, diagonalSize()) : new Diagonal(this.startX + 1, this.startY, diagonalSize());
        }
    }

    private DiffUtil() {
    }

    @Nullable
    private static Snake backward(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2, int i7) {
        int i8;
        int i9;
        int i10;
        boolean z6 = (range.oldSize() - range.newSize()) % 2 == 0;
        int iOldSize = range.oldSize() - range.newSize();
        int i11 = -i7;
        for (int i12 = i11; i12 <= i7; i12 += 2) {
            if (i12 == i11 || (i12 != i7 && centeredArray2.get(i12 + 1) < centeredArray2.get(i12 - 1))) {
                i8 = centeredArray2.get(i12 + 1);
                i9 = i8;
            } else {
                i8 = centeredArray2.get(i12 - 1);
                i9 = i8 - 1;
            }
            int i13 = range.newListEnd - ((range.oldListEnd - i9) - i12);
            int i14 = (i7 == 0 || i9 != i8) ? i13 : i13 + 1;
            while (i9 > range.oldListStart && i13 > range.newListStart && callback.areItemsTheSame(i9 - 1, i13 - 1)) {
                i9--;
                i13--;
            }
            centeredArray2.set(i12, i9);
            if (z6 && (i10 = iOldSize - i12) >= i11 && i10 <= i7 && centeredArray.get(i10) >= i9) {
                Snake snake = new Snake();
                snake.startX = i9;
                snake.startY = i13;
                snake.endX = i8;
                snake.endY = i14;
                snake.reverse = true;
                return snake;
            }
        }
        return null;
    }

    @NonNull
    public static DiffResult calculateDiff(@NonNull Callback callback) {
        return calculateDiff(callback, true);
    }

    @Nullable
    private static Snake forward(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2, int i7) {
        int i8;
        int i9;
        int i10;
        boolean z6 = Math.abs(range.oldSize() - range.newSize()) % 2 == 1;
        int iOldSize = range.oldSize() - range.newSize();
        int i11 = -i7;
        for (int i12 = i11; i12 <= i7; i12 += 2) {
            if (i12 == i11 || (i12 != i7 && centeredArray.get(i12 + 1) > centeredArray.get(i12 - 1))) {
                i8 = centeredArray.get(i12 + 1);
                i9 = i8;
            } else {
                i8 = centeredArray.get(i12 - 1);
                i9 = i8 + 1;
            }
            int i13 = (range.newListStart + (i9 - range.oldListStart)) - i12;
            int i14 = (i7 == 0 || i9 != i8) ? i13 : i13 - 1;
            while (i9 < range.oldListEnd && i13 < range.newListEnd && callback.areItemsTheSame(i9, i13)) {
                i9++;
                i13++;
            }
            centeredArray.set(i12, i9);
            if (z6 && (i10 = iOldSize - i12) >= i11 + 1 && i10 <= i7 - 1 && centeredArray2.get(i10) <= i9) {
                Snake snake = new Snake();
                snake.startX = i8;
                snake.startY = i14;
                snake.endX = i9;
                snake.endY = i13;
                snake.reverse = false;
                return snake;
            }
        }
        return null;
    }

    @Nullable
    private static Snake midPoint(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2) {
        if (range.oldSize() >= 1 && range.newSize() >= 1) {
            int iOldSize = ((range.oldSize() + range.newSize()) + 1) / 2;
            centeredArray.set(1, range.oldListStart);
            centeredArray2.set(1, range.oldListEnd);
            for (int i7 = 0; i7 < iOldSize; i7++) {
                Snake snakeForward = forward(range, callback, centeredArray, centeredArray2, i7);
                if (snakeForward != null) {
                    return snakeForward;
                }
                Snake snakeBackward = backward(range, callback, centeredArray, centeredArray2, i7);
                if (snakeBackward != null) {
                    return snakeBackward;
                }
            }
        }
        return null;
    }

    @NonNull
    public static DiffResult calculateDiff(@NonNull Callback callback, boolean z6) {
        int oldListSize = callback.getOldListSize();
        int newListSize = callback.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Range(0, oldListSize, 0, newListSize));
        int i7 = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        CenteredArray centeredArray = new CenteredArray(i7);
        CenteredArray centeredArray2 = new CenteredArray(i7);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            Range range = (Range) arrayList2.remove(arrayList2.size() - 1);
            Snake snakeMidPoint = midPoint(range, callback, centeredArray, centeredArray2);
            if (snakeMidPoint != null) {
                if (snakeMidPoint.diagonalSize() > 0) {
                    arrayList.add(snakeMidPoint.toDiagonal());
                }
                Range range2 = arrayList3.isEmpty() ? new Range() : (Range) arrayList3.remove(arrayList3.size() - 1);
                range2.oldListStart = range.oldListStart;
                range2.newListStart = range.newListStart;
                range2.oldListEnd = snakeMidPoint.startX;
                range2.newListEnd = snakeMidPoint.startY;
                arrayList2.add(range2);
                range.oldListEnd = range.oldListEnd;
                range.newListEnd = range.newListEnd;
                range.oldListStart = snakeMidPoint.endX;
                range.newListStart = snakeMidPoint.endY;
                arrayList2.add(range);
            } else {
                arrayList3.add(range);
            }
        }
        Collections.sort(arrayList, DIAGONAL_COMPARATOR);
        return new DiffResult(callback, arrayList, centeredArray.backingData(), centeredArray2.backingData(), z6);
    }
}
