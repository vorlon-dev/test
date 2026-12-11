package com.google.firebase.firestore.remote;

import p000.fl2;
import p000.j64;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
interface IncomingStreamObserver<RespT> {
    void onClose(j64 j64Var);

    void onHeaders(fl2 fl2Var);

    void onNext(RespT respt);

    void onOpen();
}
