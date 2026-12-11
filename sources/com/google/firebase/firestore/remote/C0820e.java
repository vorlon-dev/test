package com.google.firebase.firestore.remote;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import p000.AbstractC2634oz;
import p000.AbstractC2847tu;

/* JADX INFO: renamed from: com.google.firebase.firestore.remote.e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0820e implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2876a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2877b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2878c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f2879d;

    public /* synthetic */ C0820e(Task task, AbstractC2847tu abstractC2847tu, Task task2) {
        this.f2877b = task;
        this.f2879d = abstractC2847tu;
        this.f2878c = task2;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i = this.f2876a;
        Object obj = this.f2879d;
        Object obj2 = this.f2878c;
        Object obj3 = this.f2877b;
        switch (i) {
            case 0:
                FirestoreCallCredentials.lambda$applyRequestMetadata$0((Task) obj3, (AbstractC2847tu) obj, (Task) obj2, task);
                break;
            default:
                ((FirestoreChannel) obj3).lambda$runBidiStreamingRpc$0((AbstractC2634oz[]) obj2, (IncomingStreamObserver) obj, task);
                break;
        }
    }

    public /* synthetic */ C0820e(FirestoreChannel firestoreChannel, IncomingStreamObserver incomingStreamObserver, AbstractC2634oz[] abstractC2634ozArr) {
        this.f2877b = firestoreChannel;
        this.f2878c = abstractC2634ozArr;
        this.f2879d = incomingStreamObserver;
    }
}
