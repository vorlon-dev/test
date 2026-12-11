package p000;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.auth.FirebaseAuthCredentialsProvider;
import com.google.firebase.firestore.local.LocalStore;
import com.google.firebase.firestore.util.Supplier;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m01 implements Continuation, Supplier, ListenerSet.Event {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10286a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f10287b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f10288c;

    public /* synthetic */ m01(Object obj, int i, int i2) {
        this.f10286a = i2;
        this.f10288c = obj;
        this.f10287b = i;
    }

    @Override // com.google.firebase.firestore.util.Supplier
    public Object get() {
        return ((LocalStore) this.f10288c).lambda$rejectBatch$4(this.f10287b);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        int i = this.f10286a;
        int i2 = this.f10287b;
        Object obj2 = this.f10288c;
        switch (i) {
            case 2:
                ((Player.Listener) obj).onMediaItemTransition((MediaItem) obj2, i2);
                break;
            default:
                SimpleBasePlayer.lambda$updateStateAndInformListeners$34((SimpleBasePlayer.State) obj2, i2, (Player.Listener) obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return ((FirebaseAuthCredentialsProvider) this.f10288c).lambda$getToken$2(this.f10287b, task);
    }
}
