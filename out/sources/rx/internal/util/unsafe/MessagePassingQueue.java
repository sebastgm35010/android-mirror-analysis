package rx.internal.util.unsafe;

/* JADX INFO: loaded from: classes8.dex */
public interface MessagePassingQueue<M> {
    boolean isEmpty();

    boolean offer(M m6);

    M peek();

    M poll();

    int size();
}
