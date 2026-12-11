package p000;

import android.content.SharedPreferences;
import androidx.media3.common.TrackGroup;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ik0 implements DefaultTrackSelector.TrackInfo.Factory, SuccessContinuation, cl4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f7272a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7273b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7274c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f7275d;

    public /* synthetic */ ik0(Object obj, Object obj2, boolean z, Object obj3) {
        this.f7273b = obj;
        this.f7274c = obj2;
        this.f7272a = z;
        this.f7275d = obj3;
    }

    @Override // p000.cl4
    /* JADX INFO: renamed from: a */
    public void mo145a(Exception exc) throws Throwable {
        ao3 ao3Var = (ao3) this.f7273b;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f7274c;
        C2566nj c2566nj = (C2566nj) this.f7275d;
        if (exc != null) {
            taskCompletionSource.trySetException(exc);
            return;
        }
        if (this.f7272a) {
            boolean z = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new ul2(7, ao3Var, countDownLatch)).start();
            ExecutorService executorService = hq4.f6749a;
            boolean z2 = false;
            try {
                long jNanoTime = 2000000000;
                long jNanoTime2 = System.nanoTime() + 2000000000;
                while (true) {
                    try {
                        try {
                            countDownLatch.await(jNanoTime, TimeUnit.NANOSECONDS);
                            break;
                        } catch (Throwable th) {
                            th = th;
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    } catch (InterruptedException unused) {
                        jNanoTime = jNanoTime2 - System.nanoTime();
                        z2 = true;
                    }
                }
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable th2) {
                th = th2;
                z = z2;
            }
        }
        taskCompletionSource.trySetResult(c2566nj);
    }

    @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public List create(int i, TrackGroup trackGroup, int[] iArr) {
        return ((DefaultTrackSelector) this.f7273b).lambda$selectAudioTrack$3((DefaultTrackSelector.Parameters) this.f7274c, this.f7272a, (int[]) this.f7275d, i, trackGroup, iArr);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f7273b;
        String str = (String) this.f7274c;
        boolean z = this.f7272a;
        t64 t64Var = (t64) this.f7275d;
        String str2 = (String) obj;
        kd1 kd1VarM2562c = FirebaseMessaging.m2562c(firebaseMessaging.f2892b);
        C0618a c0618a = firebaseMessaging.f2891a;
        String strM2203g = "[DEFAULT]".equals(c0618a.getName()) ? "" : c0618a.m2203g();
        String strM11179d = firebaseMessaging.f2899i.m11179d();
        synchronized (kd1VarM2562c) {
            String strM9950a = t64.m9950a(System.currentTimeMillis(), str2, strM11179d);
            if (strM9950a != null) {
                SharedPreferences.Editor editorEdit = ((SharedPreferences) kd1VarM2562c.f9110b).edit();
                editorEdit.putString(strM2203g + "|T|" + str + "|*", strM9950a);
                editorEdit.commit();
            }
        }
        if (firebaseMessaging.f2894d.m10900d() || z || t64Var == null || !str2.equals(t64Var.f15908a)) {
            firebaseMessaging.m2567g(str2);
        }
        return Tasks.forResult(str2);
    }
}
