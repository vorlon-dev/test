package com.google.firebase.firestore;

import p000.l91;

/* JADX INFO: renamed from: com.google.firebase.firestore.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0642c implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2707a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ListenerRegistration f2708b;

    public /* synthetic */ C0642c(ListenerRegistration listenerRegistration, int i) {
        this.f2707a = i;
        this.f2708b = listenerRegistration;
    }

    @Override // p000.l91
    public final Object invoke() {
        int i = this.f2707a;
        ListenerRegistration listenerRegistration = this.f2708b;
        switch (i) {
            case 0:
                return FirestoreKt.C06271.invokeSuspend$lambda$1(listenerRegistration);
            case 1:
                return FirestoreKt.C06282.invokeSuspend$lambda$1(listenerRegistration);
            default:
                return RealtimePipeline.C06361.invokeSuspend$lambda$1(listenerRegistration);
        }
    }
}
