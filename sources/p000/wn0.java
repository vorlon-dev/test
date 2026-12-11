package p000;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.core.ViewSnapshot;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.firestore.streamhandler.DocumentSnapshotsStreamHandler;
import io.flutter.plugins.firebase.firestore.streamhandler.QuerySnapshotsStreamHandler;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wn0 implements EventListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18469a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18470b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18471c;

    public /* synthetic */ wn0(int i, Object obj, Object obj2) {
        this.f18469a = i;
        this.f18470b = obj;
        this.f18471c = obj2;
    }

    @Override // com.google.firebase.firestore.EventListener
    public final void onEvent(Object obj, FirebaseFirestoreException firebaseFirestoreException) {
        int i = this.f18469a;
        Object obj2 = this.f18471c;
        Object obj3 = this.f18470b;
        switch (i) {
            case 0:
                ((DocumentReference) obj3).lambda$addSnapshotListenerInternal$6((EventListener) obj2, (ViewSnapshot) obj, firebaseFirestoreException);
                break;
            case 1:
                ((DocumentSnapshotsStreamHandler) obj3).lambda$onListen$0((EventChannel.EventSink) obj2, (DocumentSnapshot) obj, firebaseFirestoreException);
                break;
            case 2:
                ((Query) obj3).lambda$addSnapshotListenerInternal$3((EventListener) obj2, (ViewSnapshot) obj, firebaseFirestoreException);
                break;
            default:
                ((QuerySnapshotsStreamHandler) obj3).lambda$onListen$2((EventChannel.EventSink) obj2, (QuerySnapshot) obj, firebaseFirestoreException);
                break;
        }
    }
}
