package kotlin.coroutines;

import p000.fa0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface Continuation<T> {
    fa0 getContext();

    void resumeWith(Object obj);
}
