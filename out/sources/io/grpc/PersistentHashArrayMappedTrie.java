package io.grpc;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
final class PersistentHashArrayMappedTrie {

    static final class CollisionLeaf<K, V> implements Node<K, V> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final K[] keys;
        private final V[] values;

        CollisionLeaf(K k7, V v6, K k8, V v7) {
            this(new Object[]{k7, k8}, new Object[]{v6, v7});
        }

        private int indexOfKey(K k7) {
            int i7 = 0;
            while (true) {
                K[] kArr = this.keys;
                if (i7 >= kArr.length) {
                    return -1;
                }
                if (kArr[i7] == k7) {
                    return i7;
                }
                i7++;
            }
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public V get(K k7, int i7, int i8) {
            int i9 = 0;
            while (true) {
                K[] kArr = this.keys;
                if (i9 >= kArr.length) {
                    return null;
                }
                if (kArr[i9] == k7) {
                    return this.values[i9];
                }
                i9++;
            }
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public Node<K, V> put(K k7, V v6, int i7, int i8) {
            int iHashCode = this.keys[0].hashCode();
            if (iHashCode != i7) {
                return CompressedIndex.combine(new Leaf(k7, v6), i7, this, iHashCode, i8);
            }
            int iIndexOfKey = indexOfKey(k7);
            if (iIndexOfKey != -1) {
                K[] kArr = this.keys;
                Object[] objArrCopyOf = Arrays.copyOf(kArr, kArr.length);
                Object[] objArrCopyOf2 = Arrays.copyOf(this.values, this.keys.length);
                objArrCopyOf[iIndexOfKey] = k7;
                objArrCopyOf2[iIndexOfKey] = v6;
                return new CollisionLeaf(objArrCopyOf, objArrCopyOf2);
            }
            K[] kArr2 = this.keys;
            Object[] objArrCopyOf3 = Arrays.copyOf(kArr2, kArr2.length + 1);
            Object[] objArrCopyOf4 = Arrays.copyOf(this.values, this.keys.length + 1);
            K[] kArr3 = this.keys;
            objArrCopyOf3[kArr3.length] = k7;
            objArrCopyOf4[kArr3.length] = v6;
            return new CollisionLeaf(objArrCopyOf3, objArrCopyOf4);
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public int size() {
            return this.values.length;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("CollisionLeaf(");
            for (int i7 = 0; i7 < this.values.length; i7++) {
                sb.append("(key=");
                sb.append(this.keys[i7]);
                sb.append(" value=");
                sb.append(this.values[i7]);
                sb.append(") ");
            }
            sb.append(")");
            return sb.toString();
        }

        private CollisionLeaf(K[] kArr, V[] vArr) {
            this.keys = kArr;
            this.values = vArr;
        }
    }

    static final class CompressedIndex<K, V> implements Node<K, V> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int BITS = 5;
        private static final int BITS_MASK = 31;
        final int bitmap;
        private final int size;
        final Node<K, V>[] values;

        private CompressedIndex(int i7, Node<K, V>[] nodeArr, int i8) {
            this.bitmap = i7;
            this.values = nodeArr;
            this.size = i8;
        }

        static <K, V> Node<K, V> combine(Node<K, V> node, int i7, Node<K, V> node2, int i8, int i9) {
            int iIndexBit = indexBit(i7, i9);
            int iIndexBit2 = indexBit(i8, i9);
            if (iIndexBit == iIndexBit2) {
                Node nodeCombine = combine(node, i7, node2, i8, i9 + 5);
                return new CompressedIndex(iIndexBit, new Node[]{nodeCombine}, nodeCombine.size());
            }
            if (uncompressedIndex(i7, i9) > uncompressedIndex(i8, i9)) {
                node2 = node;
                node = node2;
            }
            return new CompressedIndex(iIndexBit | iIndexBit2, new Node[]{node, node2}, node.size() + node2.size());
        }

        private int compressedIndex(int i7) {
            return Integer.bitCount((i7 - 1) & this.bitmap);
        }

        private static int indexBit(int i7, int i8) {
            return 1 << uncompressedIndex(i7, i8);
        }

        private static int uncompressedIndex(int i7, int i8) {
            return (i7 >>> i8) & 31;
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public V get(K k7, int i7, int i8) {
            int iIndexBit = indexBit(i7, i8);
            if ((this.bitmap & iIndexBit) == 0) {
                return null;
            }
            return this.values[compressedIndex(iIndexBit)].get(k7, i7, i8 + 5);
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public Node<K, V> put(K k7, V v6, int i7, int i8) {
            int iIndexBit = indexBit(i7, i8);
            int iCompressedIndex = compressedIndex(iIndexBit);
            int i9 = this.bitmap;
            if ((i9 & iIndexBit) != 0) {
                Node<K, V>[] nodeArr = this.values;
                Node[] nodeArr2 = (Node[]) Arrays.copyOf(nodeArr, nodeArr.length);
                nodeArr2[iCompressedIndex] = this.values[iCompressedIndex].put(k7, v6, i7, i8 + 5);
                return new CompressedIndex(this.bitmap, nodeArr2, (size() + nodeArr2[iCompressedIndex].size()) - this.values[iCompressedIndex].size());
            }
            int i10 = i9 | iIndexBit;
            Node<K, V>[] nodeArr3 = this.values;
            Node[] nodeArr4 = new Node[nodeArr3.length + 1];
            System.arraycopy(nodeArr3, 0, nodeArr4, 0, iCompressedIndex);
            nodeArr4[iCompressedIndex] = new Leaf(k7, v6);
            Node<K, V>[] nodeArr5 = this.values;
            System.arraycopy(nodeArr5, iCompressedIndex, nodeArr4, iCompressedIndex + 1, nodeArr5.length - iCompressedIndex);
            return new CompressedIndex(i10, nodeArr4, size() + 1);
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public int size() {
            return this.size;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("CompressedIndex(");
            sb.append(String.format("bitmap=%s ", Integer.toBinaryString(this.bitmap)));
            for (Node<K, V> node : this.values) {
                sb.append(node);
                sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            sb.append(")");
            return sb.toString();
        }
    }

    static final class Leaf<K, V> implements Node<K, V> {
        private final K key;
        private final V value;

        public Leaf(K k7, V v6) {
            this.key = k7;
            this.value = v6;
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public V get(K k7, int i7, int i8) {
            if (this.key == k7) {
                return this.value;
            }
            return null;
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public Node<K, V> put(K k7, V v6, int i7, int i8) {
            int iHashCode = this.key.hashCode();
            if (iHashCode != i7) {
                return CompressedIndex.combine(new Leaf(k7, v6), i7, this, iHashCode, i8);
            }
            return this.key == k7 ? new Leaf(k7, v6) : new CollisionLeaf(this.key, this.value, k7, v6);
        }

        @Override // io.grpc.PersistentHashArrayMappedTrie.Node
        public int size() {
            return 1;
        }

        public String toString() {
            return String.format("Leaf(key=%s value=%s)", this.key, this.value);
        }
    }

    interface Node<K, V> {
        V get(K k7, int i7, int i8);

        Node<K, V> put(K k7, V v6, int i7, int i8);

        int size();
    }

    private PersistentHashArrayMappedTrie() {
    }

    static <K, V> V get(Node<K, V> node, K k7) {
        if (node == null) {
            return null;
        }
        return node.get(k7, k7.hashCode(), 0);
    }

    static <K, V> Node<K, V> put(Node<K, V> node, K k7, V v6) {
        return node == null ? new Leaf(k7, v6) : node.put(k7, v6, k7.hashCode(), 0);
    }
}
