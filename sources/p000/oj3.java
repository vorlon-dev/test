package p000;

import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.RealtimePipeline;
import com.google.firebase.firestore.model.Document;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oj3 implements ea1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11872a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11873b;

    public /* synthetic */ oj3(Object obj, int i) {
        this.f11872a = i;
        this.f11873b = obj;
    }

    @Override // p000.ea1
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.f11872a;
        Object obj5 = this.f11873b;
        switch (i) {
            case 0:
                return ((QuerySnapshot) obj5).lambda$getDocumentChanges$0((Document) obj, (DocumentChange.Type) obj2, (Integer) obj3, (Integer) obj4);
            default:
                return RealtimePipeline.Snapshot.getChanges$lambda$1((RealtimePipeline.Snapshot) obj5, (Document) obj, (DocumentChange.Type) obj2, ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
        }
    }
}
