package p000;

import com.google.firebase.firestore.core.DocumentViewChange;
import com.google.firebase.firestore.core.View;
import com.google.firebase.firestore.model.Document;
import com.google.firebase.firestore.model.DocumentSet;
import com.google.firebase.firestore.util.Util;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ao0 implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1024a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Comparator f1025b;

    public /* synthetic */ ao0(Comparator comparator, int i) {
        this.f1024a = i;
        this.f1025b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1024a) {
            case 0:
                return DocumentSet.lambda$emptySet$0(this.f1025b, (Document) obj, (Document) obj2);
            case 1:
                return Util.lambda$firstNEntries$4(this.f1025b, (Map.Entry) obj, (Map.Entry) obj2);
            default:
                return View.lambda$applyChanges$0(this.f1025b, (DocumentViewChange) obj, (DocumentViewChange) obj2);
        }
    }
}
