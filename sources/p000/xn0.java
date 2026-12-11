package p000;

import android.app.Activity;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.core.AsyncEventListener;
import com.google.firebase.firestore.core.EventManager;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.core.Query;
import com.google.firebase.firestore.util.Function;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xn0 implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19072a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EventManager.ListenOptions f19073b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AsyncEventListener f19074c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Activity f19075d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f19076e;

    public /* synthetic */ xn0(Object obj, EventManager.ListenOptions listenOptions, AsyncEventListener asyncEventListener, Activity activity, int i) {
        this.f19072a = i;
        this.f19076e = obj;
        this.f19073b = listenOptions;
        this.f19074c = asyncEventListener;
        this.f19075d = activity;
    }

    @Override // com.google.firebase.firestore.util.Function
    public final Object apply(Object obj) {
        int i = this.f19072a;
        Activity activity = this.f19075d;
        AsyncEventListener asyncEventListener = this.f19074c;
        EventManager.ListenOptions listenOptions = this.f19073b;
        Object obj2 = this.f19076e;
        switch (i) {
            case 0:
                return DocumentReference.lambda$addSnapshotListenerInternal$8((Query) obj2, listenOptions, asyncEventListener, activity, (FirestoreClient) obj);
            default:
                return ((com.google.firebase.firestore.Query) obj2).lambda$addSnapshotListenerInternal$5(listenOptions, asyncEventListener, activity, (FirestoreClient) obj);
        }
    }
}
