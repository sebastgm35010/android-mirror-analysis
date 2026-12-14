package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import com.mapbox.search.result.SearchAddress;
import java.io.PrintStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class KeyFrameArray {

    public static class CustomArray {
        private static final int EMPTY = 999;
        int count;
        int[] keys = new int[101];
        CustomAttribute[] values = new CustomAttribute[101];

        public CustomArray() {
            clear();
        }

        public void append(int i7, CustomAttribute customAttribute) {
            if (this.values[i7] != null) {
                remove(i7);
            }
            this.values[i7] = customAttribute;
            int[] iArr = this.keys;
            int i8 = this.count;
            this.count = i8 + 1;
            iArr[i8] = i7;
            Arrays.sort(iArr);
        }

        public void clear() {
            Arrays.fill(this.keys, 999);
            Arrays.fill(this.values, (Object) null);
            this.count = 0;
        }

        public void dump() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.keys, this.count)));
            printStream.print("K: [");
            int i7 = 0;
            while (i7 < this.count) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i7 == 0 ? "" : SearchAddress.SEPARATOR);
                sb.append(valueAt(i7));
                printStream2.print(sb.toString());
                i7++;
            }
            System.out.println("]");
        }

        public int keyAt(int i7) {
            return this.keys[i7];
        }

        public void remove(int i7) {
            this.values[i7] = null;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int i10 = this.count;
                if (i8 >= i10) {
                    this.count = i10 - 1;
                    return;
                }
                int[] iArr = this.keys;
                if (i7 == iArr[i8]) {
                    iArr[i8] = 999;
                    i9++;
                }
                if (i8 != i9) {
                    iArr[i8] = iArr[i9];
                }
                i9++;
                i8++;
            }
        }

        public int size() {
            return this.count;
        }

        public CustomAttribute valueAt(int i7) {
            return this.values[this.keys[i7]];
        }
    }

    public static class CustomVar {
        private static final int EMPTY = 999;
        int count;
        int[] keys = new int[101];
        CustomVariable[] values = new CustomVariable[101];

        public CustomVar() {
            clear();
        }

        public void append(int i7, CustomVariable customVariable) {
            if (this.values[i7] != null) {
                remove(i7);
            }
            this.values[i7] = customVariable;
            int[] iArr = this.keys;
            int i8 = this.count;
            this.count = i8 + 1;
            iArr[i8] = i7;
            Arrays.sort(iArr);
        }

        public void clear() {
            Arrays.fill(this.keys, 999);
            Arrays.fill(this.values, (Object) null);
            this.count = 0;
        }

        public void dump() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.keys, this.count)));
            printStream.print("K: [");
            int i7 = 0;
            while (i7 < this.count) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i7 == 0 ? "" : SearchAddress.SEPARATOR);
                sb.append(valueAt(i7));
                printStream2.print(sb.toString());
                i7++;
            }
            System.out.println("]");
        }

        public int keyAt(int i7) {
            return this.keys[i7];
        }

        public void remove(int i7) {
            this.values[i7] = null;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int i10 = this.count;
                if (i8 >= i10) {
                    this.count = i10 - 1;
                    return;
                }
                int[] iArr = this.keys;
                if (i7 == iArr[i8]) {
                    iArr[i8] = 999;
                    i9++;
                }
                if (i8 != i9) {
                    iArr[i8] = iArr[i9];
                }
                i9++;
                i8++;
            }
        }

        public int size() {
            return this.count;
        }

        public CustomVariable valueAt(int i7) {
            return this.values[this.keys[i7]];
        }
    }

    static class FloatArray {
        private static final int EMPTY = 999;
        int count;
        int[] keys = new int[101];
        float[][] values = new float[101][];

        public FloatArray() {
            clear();
        }

        public void append(int i7, float[] fArr) {
            if (this.values[i7] != null) {
                remove(i7);
            }
            this.values[i7] = fArr;
            int[] iArr = this.keys;
            int i8 = this.count;
            this.count = i8 + 1;
            iArr[i8] = i7;
            Arrays.sort(iArr);
        }

        public void clear() {
            Arrays.fill(this.keys, 999);
            Arrays.fill(this.values, (Object) null);
            this.count = 0;
        }

        public void dump() {
            PrintStream printStream = System.out;
            printStream.println("V: " + Arrays.toString(Arrays.copyOf(this.keys, this.count)));
            printStream.print("K: [");
            int i7 = 0;
            while (i7 < this.count) {
                PrintStream printStream2 = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i7 == 0 ? "" : SearchAddress.SEPARATOR);
                sb.append(Arrays.toString(valueAt(i7)));
                printStream2.print(sb.toString());
                i7++;
            }
            System.out.println("]");
        }

        public int keyAt(int i7) {
            return this.keys[i7];
        }

        public void remove(int i7) {
            this.values[i7] = null;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int i10 = this.count;
                if (i8 >= i10) {
                    this.count = i10 - 1;
                    return;
                }
                int[] iArr = this.keys;
                if (i7 == iArr[i8]) {
                    iArr[i8] = 999;
                    i9++;
                }
                if (i8 != i9) {
                    iArr[i8] = iArr[i9];
                }
                i9++;
                i8++;
            }
        }

        public int size() {
            return this.count;
        }

        public float[] valueAt(int i7) {
            return this.values[this.keys[i7]];
        }
    }
}
