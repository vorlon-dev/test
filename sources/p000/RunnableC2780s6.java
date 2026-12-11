package p000;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import androidx.media3.common.Timeline;
import androidx.media3.common.audio.AudioManagerCompat;
import androidx.media3.common.util.BackgroundThreadStateHandler;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.exoplayer.CodecParameters;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.offline.DownloadHelper;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.firestore.core.ActivityScope;
import com.google.firebase.firestore.util.AsyncQueue;
import com.zen.music.zenmusic.DiagnosticsLogCapture;
import dev.fluttercommunity.plus.connectivity.ConnectivityBroadcastReceiver;
import io.flutter.plugin.common.EventChannel;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import kotlin.Unit;

/* JADX INFO: renamed from: s6 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2780s6 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15207a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15208b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15209c;

    public /* synthetic */ RunnableC2780s6(k81 k81Var, View view, Rect rect) {
        this.f15207a = 24;
        this.f15209c = view;
        this.f15208b = rect;
    }

    /* JADX INFO: renamed from: a */
    private final void m9749a() {
        kl5 kl5Var;
        gh0 gh0Var = (gh0) this.f15209c;
        eh0 eh0Var = (eh0) this.f15208b;
        synchronized (gh0Var) {
            try {
                if (gh0Var.f5914h) {
                    return;
                }
                HashSet hashSet = new HashSet(gh0Var.f5911e);
                gh0Var.f5912f.remove(eh0Var);
                gh0Var.f5911e.add(eh0Var);
                dh0 dh0Var = eh0Var.f4404f;
                if (dh0Var == null || (kl5Var = dh0Var.f3678a) == null || !((zg0) kl5Var.f9339b).m11989m()) {
                    dh0 dh0Var2 = eh0Var.f4404f;
                    if ((dh0Var2 != null ? dh0Var2.m3089a() : null) != null) {
                        HashMap map = gh0Var.f5913g;
                        dh0 dh0Var3 = eh0Var.f4404f;
                        map.remove(dh0Var3 != null ? dh0Var3.m3089a() : null);
                    }
                }
                gh0Var.m4175e(eh0Var);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    gh0Var.m4175e((eh0) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        kk0 kk0Var;
        switch (this.f15207a) {
            case 0:
                ActivityScope.lambda$onFragmentActivityStopCallOnce$1((y61) this.f15209c, (Runnable) this.f15208b);
                return;
            case 1:
                ActivityScope.lambda$onActivityStopCallOnce$0((Activity) this.f15209c, (Runnable) this.f15208b);
                return;
            case 2:
                ((AdsMediaSource) this.f15209c).lambda$onChildSourceInfoRefreshed$2((Timeline) this.f15208b);
                return;
            case 3:
                ((q10) this.f15209c).m9024t((ListenableFuture) this.f15208b);
                return;
            case 4:
                ((q10) this.f15209c).m9021q((br1) this.f15208b);
                return;
            case 5:
                ExecutorC2514ma executorC2514ma = (ExecutorC2514ma) this.f15209c;
                try {
                    ((Runnable) this.f15208b).run();
                    return;
                } finally {
                    executorC2514ma.m7434a();
                }
            case 6:
                ((AsyncQueue) this.f15209c).lambda$runDelayedTasksUntil$6((AsyncQueue.TimerId) this.f15208b);
                return;
            case 7:
                AudioManagerCompat.lambda$getAudioManager$0((Context) this.f15209c, (ConditionVariable) this.f15208b);
                return;
            case 8:
                ((AudioRendererEventListener.EventDispatcher) this.f15209c).lambda$audioCodecParametersChanged$13((CodecParameters) this.f15208b);
                return;
            case 9:
                ((AudioRendererEventListener.EventDispatcher) this.f15209c).lambda$decoderReleased$5((String) this.f15208b);
                return;
            case 10:
                ((BackgroundThreadStateHandler) this.f15209c).lambda$updateStateAsync$1((x91) this.f15208b);
                return;
            case 11:
                d50 d50Var = (d50) this.f15209c;
                d50Var.getLifecycle().mo4828a(new s40(0, (c33) this.f15208b, d50Var));
                return;
            case 12:
                v63 v63Var = (v63) this.f15209c;
                uh3 uh3Var = (uh3) this.f15208b;
                if (v63Var.f17498b != v63.f17496d) {
                    C0522cg.m1953m("provide() can be called only once.");
                    return;
                }
                synchronized (v63Var) {
                    kk0Var = v63Var.f17497a;
                    v63Var.f17497a = null;
                    v63Var.f17498b = uh3Var;
                    break;
                }
                kk0Var.mo209b(uh3Var);
                return;
            case 13:
                g62 g62Var = (g62) this.f15209c;
                uh3 uh3Var2 = (uh3) this.f15208b;
                synchronized (g62Var) {
                    try {
                        if (g62Var.f5653b == null) {
                            g62Var.f5652a.add(uh3Var2);
                        } else {
                            g62Var.f5653b.add(uh3Var2.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 14:
                ((ConnectivityBroadcastReceiver) this.f15209c).lambda$sendEvent$0((List) this.f15208b);
                return;
            case 15:
                List<f70> list = (List) this.f15209c;
                g70 g70Var = (g70) this.f15208b;
                for (f70 f70Var : list) {
                    Object obj = g70Var.f5671e;
                    f70Var.f4863d = obj;
                    f70Var.m3566d(f70Var.f4864e, obj);
                }
                return;
            case 16:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.f15209c;
                ListenableFuture listenableFuture = (ListenableFuture) this.f15208b;
                synchronized (constraintTrackingWorker.f1018f) {
                    try {
                        boolean z = constraintTrackingWorker.f1019v;
                        b04 b04Var = constraintTrackingWorker.f1020w;
                        if (z) {
                            b04Var.getClass();
                            String str = i70.f7020a;
                            b04Var.m1304i(new s82());
                        } else {
                            b04Var.m1306k(listenableFuture);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            case 17:
                ((mb0) this.f15209c).m7439d((String) this.f15208b, Boolean.FALSE);
                return;
            case 18:
                tb0 tb0Var = (tb0) this.f15209c;
                String str2 = (String) this.f15208b;
                mj4 mj4Var = tb0Var.f16007h.f10442d;
                mj4Var.getClass();
                String strM3545a = f52.m3545a(1024, str2);
                synchronized (((AtomicMarkableReference) mj4Var.f10657v)) {
                    try {
                        String str3 = (String) ((AtomicMarkableReference) mj4Var.f10657v).getReference();
                        if (strM3545a == null ? str3 == null : strM3545a.equals(str3)) {
                            return;
                        }
                        ((AtomicMarkableReference) mj4Var.f10657v).set(strM3545a, true);
                        ((gd0) mj4Var.f10652b).f5783b.m3047d(new vl2(mj4Var, 18));
                        return;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 19:
                ve0 ve0Var = (ve0) this.f15209c;
                Runnable runnable = (Runnable) this.f15208b;
                Process.setThreadPriority(ve0Var.f17615c);
                StrictMode.ThreadPolicy threadPolicy = ve0Var.f17616d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 20:
                eh0 eh0Var = (eh0) this.f15209c;
                dh0 dh0Var = (dh0) this.f15208b;
                eh0Var.getClass();
                dh0Var.f3679b.run();
                eh0Var.f4404f = dh0Var;
                eh0Var.f4403e.run();
                return;
            case 21:
                m9749a();
                return;
            case 22:
                ((ck0) this.f15209c).m10563a((t44) this.f15208b);
                return;
            case 23:
                t44 t44Var = (t44) this.f15209c;
                zj0 zj0Var = (zj0) this.f15208b;
                if (q71.m9101J(2)) {
                    Log.v("FragmentManager", "Transition for operation " + t44Var + " has completed");
                }
                t44Var.m9942c(zj0Var);
                return;
            case 24:
                k81.m6696g((View) this.f15209c, (Rect) this.f15208b);
                return;
            case 25:
                Callable callable = (Callable) this.f15209c;
                rl0 rl0Var = (rl0) ((r55) this.f15208b).f14600b;
                try {
                    rl0Var.m4406j(callable.call());
                    return;
                } catch (Exception e) {
                    rl0Var.mo4407k(e);
                    return;
                }
            case 26:
                DiagnosticsLogCapture.C12581.onListen$lambda$0$0((EventChannel.EventSink) this.f15209c, (nl4) this.f15208b);
                return;
            case 27:
                ((DownloadHelper) this.f15209c).lambda$onMediaPreparationFailed$3((IOException) this.f15208b);
                return;
            case 28:
                ((DownloadHelper) this.f15209c).lambda$prepare$1((DownloadHelper.Callback) this.f15208b);
                return;
            default:
                ((gt0) ((Map.Entry) this.f15209c).getKey()).mo1851a((bt0) this.f15208b);
                return;
        }
    }

    public /* synthetic */ RunnableC2780s6(q10 q10Var, int i, ListenableFuture listenableFuture) {
        this.f15207a = 3;
        this.f15209c = q10Var;
        this.f15208b = listenableFuture;
    }

    public /* synthetic */ RunnableC2780s6(int i, Object obj, Object obj2) {
        this.f15207a = i;
        this.f15209c = obj;
        this.f15208b = obj2;
    }
}
