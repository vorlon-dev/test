package p000;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p11 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13060a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FirebaseMessaging f13061b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ TaskCompletionSource f13062c;

    public /* synthetic */ p11(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource, int i) {
        this.f13060a = i;
        this.f13061b = firebaseMessaging;
        this.f13062c = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f13060a;
        TaskCompletionSource taskCompletionSource = this.f13062c;
        FirebaseMessaging firebaseMessaging = this.f13061b;
        switch (i) {
            case 0:
                try {
                    firebaseMessaging.m2563a(true);
                    taskCompletionSource.setResult(null);
                } catch (IOException e) {
                    taskCompletionSource.setException(e);
                    return;
                }
                break;
            default:
                try {
                    taskCompletionSource.setResult(firebaseMessaging.m2563a(false));
                } catch (Exception e2) {
                    taskCompletionSource.setException(e2);
                }
                break;
        }
    }
}
