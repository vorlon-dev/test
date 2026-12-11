package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.MetadataRetrieverInternal;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.audio.AudioTrackAudioOutput;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.hls.HlsSampleStreamWrapper;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.source.preload.DefaultPreloadManager;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.local.IndexBackfiller;
import com.google.firebase.firestore.local.LruGarbageCollector;
import com.google.firebase.firestore.util.AsyncQueue;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.ryanheise.audioservice.AudioService;
import com.ryanheise.just_audio.AudioPlayer;
import dev.fluttercommunity.plus.connectivity.ConnectivityBroadcastReceiver;
import io.flutter.plugins.videoplayer.ExoPlayerEventListener;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k61 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8970a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8971b;

    public /* synthetic */ k61(Object obj, int i) {
        this.f8970a = i;
        this.f8971b = obj;
    }

    /* JADX INFO: renamed from: a */
    private final void m6692a() {
        g51 g51Var = (g51) this.f8971b;
        synchronized (g51Var.f5625d) {
            try {
                if (g51Var.f5629h == null) {
                    return;
                }
                try {
                    q51 q51VarM4049c = g51Var.m4049c();
                    int i = q51VarM4049c.f13856f;
                    if (i == 2) {
                        synchronized (g51Var.f5625d) {
                        }
                    }
                    if (i != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                    }
                    try {
                        int i2 = uj4.f17046a;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        jc4 jc4Var = g51Var.f5624c;
                        Context context = g51Var.f5622a;
                        jc4Var.getClass();
                        q51[] q51VarArr = {q51VarM4049c};
                        u30 u30Var = nm4.f11270a;
                        Trace.beginSection(gk5.m4194H("TypefaceCompat.createFromFontInfo"));
                        try {
                            Typeface typefaceMo8549s = nm4.f11270a.mo8549s(context, q51VarArr, 0);
                            Trace.endSection();
                            MappedByteBuffer mappedByteBufferM8061P = AbstractC2606oe.m8061P(g51Var.f5622a, q51VarM4049c.f13851a);
                            if (mappedByteBufferM8061P == null || typefaceMo8549s == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                lb4 lb4Var = new lb4(typefaceMo8549s, w95.m10956r(mappedByteBufferM8061P));
                                Trace.endSection();
                                Trace.endSection();
                                synchronized (g51Var.f5625d) {
                                    try {
                                        vx5 vx5Var = g51Var.f5629h;
                                        if (vx5Var != null) {
                                            vx5Var.mo7811k(lb4Var);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                g51Var.m4048b();
                            } catch (Throwable th2) {
                                int i3 = uj4.f17046a;
                                Trace.endSection();
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        int i4 = uj4.f17046a;
                        Trace.endSection();
                        throw th4;
                    }
                } catch (Throwable th5) {
                    synchronized (g51Var.f5625d) {
                        try {
                            vx5 vx5Var2 = g51Var.f5629h;
                            if (vx5Var2 != null) {
                                vx5Var2.mo7810j(th5);
                            }
                            g51Var.m4048b();
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                }
            } catch (Throwable th7) {
                throw th7;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // java.lang.Runnable
    public final void run() throws Exception {
        Object obj;
        ?? r6;
        ?? r5;
        int i = 3;
        boolean z = false;
        switch (this.f8970a) {
            case 0:
                t61 t61Var = (t61) this.f8971b;
                t61Var.mViewLifecycleOwner.f13966e.m7559a(t61Var.mSavedViewRegistryState);
                t61Var.mSavedViewRegistryState = null;
                return;
            case 1:
                Activity activity = (Activity) this.f8971b;
                if (activity.isFinishing()) {
                    return;
                }
                Handler handler = AbstractC3028y5.f19404g;
                Method method = AbstractC3028y5.f19403f;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 28) {
                    activity.recreate();
                    return;
                }
                C2988x5 c2988x5 = 27;
                if (((i2 != 26 && i2 != 27) || method != null) && (AbstractC3028y5.f19402e != null || AbstractC3028y5.f19401d != null)) {
                    try {
                        Object obj2 = AbstractC3028y5.f19400c.get(activity);
                        if (obj2 != null && (obj = AbstractC3028y5.f19399b.get(activity)) != null) {
                            Application application = activity.getApplication();
                            c2988x5 = new C2988x5(activity);
                            application.registerActivityLifecycleCallbacks(c2988x5);
                            handler.post(new t45(c2988x5, obj2, 2, z));
                            application = (i2 == 26 || i2 == 27) ? 1 : 0;
                            try {
                                if (application != 0) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th) {
                                        th = th;
                                        r5 = application;
                                        r6 = c2988x5;
                                        handler.post(new t45(r5, r6, i, z));
                                        throw th;
                                    }
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new t45(application, c2988x5, i, z));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                r5 = application;
                                r6 = c2988x5;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 2:
                ((ListenerRegistration) this.f8971b).remove();
                return;
            case 3:
                ((AdsMediaSource) this.f8971b).maybeUpdateSourceInfo();
                return;
            case 4:
                nt4 nt4Var = (nt4) this.f8971b;
                ViewTreeObserverOnGlobalLayoutListenerC1093a.a aVar = ViewTreeObserverOnGlobalLayoutListenerC1093a.Companion;
                nt4Var.m7827a();
                return;
            case 5:
                AsyncQueue.lambda$panic$3((Throwable) this.f8971b);
                return;
            case 6:
                ((AsyncQueue.DelayedTask) this.f8971b).handleDelayElapsed();
                return;
            case 7:
                ((AudioPlayer.ObserverRenderer) this.f8971b).lambda$render$0();
                return;
            case 8:
                ((AudioService) this.f8971b).updateNotification();
                return;
            case 9:
                AudioTrackAudioOutput.lambda$releaseAudioTrackAsync$0((ListenerSet) this.f8971b);
                return;
            case 10:
                C1489gn c1489gn = (C1489gn) this.f8971b;
                wx4 wx4Var = c1489gn.f6035d;
                if (wx4Var != null) {
                    ya4 ya4Var = (ya4) wx4Var.f18595b;
                    if (!ya4Var.f19559c && !ya4Var.f19558b) {
                        wx4Var.m11116b();
                    }
                }
                c1489gn.f6034c = null;
                return;
            case 11:
                C1282cq c1282cq = (C1282cq) this.f8971b;
                AtomicBoolean atomicBoolean = c1282cq.f3206b;
                ConcurrentLinkedQueue concurrentLinkedQueue = c1282cq.f3205a;
                while (true) {
                    try {
                        bb1 bb1Var = (bb1) concurrentLinkedQueue.poll();
                        if (bb1Var == null) {
                            atomicBoolean.set(false);
                            if (concurrentLinkedQueue.isEmpty()) {
                                return;
                            }
                            c1282cq.m2759a();
                            return;
                        }
                        try {
                            bb1Var.m1395U();
                        } catch (Throwable th3) {
                            b43.f1297a.getClass();
                            b43.m1327d("bootstrap lane failed", th3);
                            bb1Var.m1394T("OneSignal dispatcher bootstrap thread failed to start");
                        }
                    } catch (Throwable th4) {
                        atomicBoolean.set(false);
                        if (!concurrentLinkedQueue.isEmpty()) {
                            c1282cq.m2759a();
                        }
                        throw th4;
                    }
                }
                break;
            case 12:
                C2378jq c2378jq = (C2378jq) this.f8971b;
                C2378jq.a aVar2 = C2378jq.Companion;
                c2378jq.m6561a("deadline");
                return;
            case 13:
                y40 y40Var = (y40) this.f8971b;
                Runnable runnable = y40Var.f19371b;
                if (runnable != null) {
                    runnable.run();
                    y40Var.f19371b = null;
                    return;
                }
                return;
            case 14:
                f50.m3543a((f50) this.f8971b);
                return;
            case 15:
                ((ConnectivityBroadcastReceiver) this.f8971b).lambda$sendCurrentStatusWithDelay$1();
                return;
            case 16:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.f8971b;
                if (constraintTrackingWorker.f1020w.f17384a instanceof C3068z) {
                    return;
                }
                String strM4508b = constraintTrackingWorker.f17530b.f992b.m4508b("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                xc2 xc2VarM11246h = xc2.m11246h();
                xc2VarM11246h.getClass();
                if (strM4508b == null || strM4508b.length() == 0) {
                    xc2VarM11246h.m11250d(i70.f7020a, "No worker to delegate to.");
                    b04 b04Var = constraintTrackingWorker.f1020w;
                    b04Var.getClass();
                    b04Var.m1304i(new r82());
                    return;
                }
                zx4 zx4Var = constraintTrackingWorker.f17530b.f996f;
                Context context = constraintTrackingWorker.f17529a;
                WorkerParameters workerParameters = constraintTrackingWorker.f1017e;
                zx4Var.getClass();
                v82 v82VarM12094a = zx4.m12094a(context, strM4508b, workerParameters);
                constraintTrackingWorker.f1021x = v82VarM12094a;
                if (v82VarM12094a == null) {
                    xc2VarM11246h.m11249c(i70.f7020a, "No worker to delegate to.");
                    b04 b04Var2 = constraintTrackingWorker.f1020w;
                    b04Var2.getClass();
                    b04Var2.m1304i(new r82());
                    return;
                }
                ix4 ix4VarM5792b = ix4.m5792b(constraintTrackingWorker.f17529a);
                ux4 ux4VarMo1177t = ix4VarM5792b.f7591c.mo1177t();
                String string = constraintTrackingWorker.f17530b.f991a.toString();
                string.getClass();
                tx4 tx4VarM10526h = ux4VarMo1177t.m10526h(string);
                if (tx4VarM10526h == null) {
                    b04 b04Var3 = constraintTrackingWorker.f1020w;
                    b04Var3.getClass();
                    String str = i70.f7020a;
                    b04Var3.m1304i(new r82());
                    return;
                }
                by3 by3Var = ix4VarM5792b.f7598j;
                by3Var.getClass();
                jf4 jf4Var = new jf4(by3Var, constraintTrackingWorker);
                jf4Var.m6484l(jd1.m6413S(tx4VarM10526h));
                String string2 = constraintTrackingWorker.f17530b.f991a.toString();
                string2.getClass();
                if (!jf4Var.m6476a(string2)) {
                    xc2VarM11246h.m11249c(i70.f7020a, "Constraints not met for delegate " + strM4508b + ". Requesting retry.");
                    b04 b04Var4 = constraintTrackingWorker.f1020w;
                    b04Var4.getClass();
                    b04Var4.m1304i(new s82());
                    return;
                }
                xc2VarM11246h.m11249c(i70.f7020a, "Constraints met for delegate ".concat(strM4508b));
                try {
                    v82 v82Var = constraintTrackingWorker.f1021x;
                    v82Var.getClass();
                    b04 b04VarMo1169d = v82Var.mo1169d();
                    b04VarMo1169d.getClass();
                    b04VarMo1169d.mo2193a(new RunnableC2780s6(16, constraintTrackingWorker, b04VarMo1169d), constraintTrackingWorker.f17530b.f994d);
                    return;
                } catch (Throwable th5) {
                    String str2 = i70.f7020a;
                    String strM7633i = n32.m7633i("Delegated worker ", strM4508b, " threw exception in startWork.");
                    if (xc2VarM11246h.f18893b <= 3) {
                        Log.d(str2, strM7633i, th5);
                    }
                    synchronized (constraintTrackingWorker.f1018f) {
                        try {
                            if (!constraintTrackingWorker.f1019v) {
                                b04 b04Var5 = constraintTrackingWorker.f1020w;
                                b04Var5.getClass();
                                b04Var5.m1304i(new r82());
                                return;
                            } else {
                                xc2VarM11246h.m11249c(str2, "Constraints were unmet, Retrying.");
                                b04 b04Var6 = constraintTrackingWorker.f1020w;
                                b04Var6.getClass();
                                b04Var6.m1304i(new s82());
                                return;
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                }
            case 17:
                CoroutineWorker coroutineWorker = (CoroutineWorker) this.f8971b;
                if (coroutineWorker.f987f.f17384a instanceof C3068z) {
                    coroutineWorker.f986e.cancel(null);
                    return;
                }
                return;
            case 18:
                zg0 zg0Var = (zg0) this.f8971b;
                ArrayList arrayList = zg0Var.f20499f;
                while (!arrayList.isEmpty() && zg0Var.f20505l == null) {
                    ((yj3) arrayList.get(0)).f19799a.run();
                    arrayList.remove(0);
                }
                return;
            case 19:
                ((DefaultAnalyticsCollector) this.f8971b).releaseInternal();
                return;
            case 20:
                ((DefaultAudioSink) this.f8971b).maybeReportSkippedSilence();
                return;
            case 21:
                ((DefaultPreloadManager) this.f8971b).lambda$releasePreloadUtils$2();
                return;
            case 22:
                d81.m2927a(4, (ArrayList) this.f8971b);
                return;
            case 23:
                ExoPlayerEventListener.initializationFallback$lambda$0((ExoPlayerEventListener) this.f8971b);
                return;
            case 24:
                m6692a();
                return;
            case 25:
                ((HlsSampleStreamWrapper.Callback) this.f8971b).onPrepared();
                return;
            case 26:
                ((IndexBackfiller.Scheduler) this.f8971b).lambda$scheduleBackfill$0();
                return;
            case 27:
                y52 y52Var = (y52) this.f8971b;
                int i3 = y52.f19407l;
                q52 q52Var = q52.IO;
                y52Var.m11489h(new a62(y52Var));
                y52Var.m11489h(new b62(y52Var));
                y52Var.m11489h(new c62(y52Var));
                y52Var.m11489h(new d62(y52Var));
                return;
            case 28:
                ((LruGarbageCollector.GCScheduler) this.f8971b).lambda$scheduleGC$0();
                return;
            default:
                ((MetadataRetrieverInternal) this.f8971b).lambda$close$0();
                return;
        }
    }
}
