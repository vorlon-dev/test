package com.google.firebase.firestore;

import p000.pg3;

/* JADX INFO: renamed from: com.google.firebase.firestore.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0641b implements EventListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2705a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ pg3 f2706b;

    public /* synthetic */ C0641b(pg3 pg3Var, int i) {
        this.f2705a = i;
        this.f2706b = pg3Var;
    }

    @Override // com.google.firebase.firestore.EventListener
    public final void onEvent(Object obj, FirebaseFirestoreException firebaseFirestoreException) {
        int i = this.f2705a;
        pg3 pg3Var = this.f2706b;
        switch (i) {
            case 0:
                FirestoreKt.C06271.invokeSuspend$lambda$0(pg3Var, (DocumentSnapshot) obj, firebaseFirestoreException);
                break;
            case 1:
                FirestoreKt.C06282.invokeSuspend$lambda$0(pg3Var, (QuerySnapshot) obj, firebaseFirestoreException);
                break;
            default:
                RealtimePipeline.C06361.invokeSuspend$lambda$0(pg3Var, (RealtimePipeline.Snapshot) obj, firebaseFirestoreException);
                break;
        }
    }
}
