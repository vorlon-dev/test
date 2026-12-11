package p000;

import android.graphics.Point;
import androidx.media3.common.TrackGroup;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.auth.User;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.local.LocalStore;
import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firebase.firestore.util.Listener;
import com.google.firebase.firestore.util.Supplier;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hk0 implements DefaultTrackSelector.TrackInfo.Factory, Listener, Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f6654a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Serializable f6655b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f6656c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f6657d;

    public /* synthetic */ hk0(Object obj, Serializable serializable, Object obj2, Object obj3) {
        this.f6654a = obj;
        this.f6655b = serializable;
        this.f6656c = obj2;
        this.f6657d = obj3;
    }

    @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public List create(int i, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.lambda$selectVideoTrack$1((DefaultTrackSelector.Parameters) this.f6654a, (String) this.f6655b, (int[]) this.f6656c, (Point) this.f6657d, i, trackGroup, iArr);
    }

    @Override // com.google.firebase.firestore.util.Supplier
    public Object get() {
        return ((LocalStore) this.f6654a).lambda$writeLocally$2((HashSet) this.f6655b, (List) this.f6656c, (gf4) this.f6657d);
    }

    @Override // com.google.firebase.firestore.util.Listener
    public void onValue(Object obj) {
        ((FirestoreClient) this.f6654a).lambda$new$2((AtomicBoolean) this.f6655b, (TaskCompletionSource) this.f6656c, (AsyncQueue) this.f6657d, (User) obj);
    }
}
