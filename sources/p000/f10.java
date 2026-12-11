package p000;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f10 implements Continuation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4726a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DocumentReference f4727b;

    public /* synthetic */ f10(DocumentReference documentReference, int i) {
        this.f4726a = i;
        this.f4727b = documentReference;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        int i = this.f4726a;
        DocumentReference documentReference = this.f4727b;
        switch (i) {
            case 0:
                return CollectionReference.lambda$add$0(documentReference, task);
            default:
                return documentReference.lambda$get$4(task);
        }
    }
}
