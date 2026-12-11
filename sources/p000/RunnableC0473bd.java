package p000;

import android.content.Intent;
import android.media.AudioTrack;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioTrackAudioOutput;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.KeyRequestInfo;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource;
import androidx.media3.exoplayer.source.preload.BasePreloadManager;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.C0618a;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.LoadBundleTask;
import com.google.firebase.firestore.PipelineResultObserver;
import com.google.firebase.firestore.bundle.BundleReader;
import com.google.firebase.firestore.core.AsyncEventListener;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firebase.messaging.EnhancedIntentService;
import com.google.firestore.p005v1.ExecutePipelineRequest;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.zen.music.zenmusic.MainActivity;
import com.zen.music.zenmusic.dsp.core.models.ParametricEQ;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import io.flutter.plugins.firebase.firestore.streamhandler.QuerySnapshotsStreamHandler;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: bd */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0473bd implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1445a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1446b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1447c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1448d;

    public /* synthetic */ RunnableC0473bd(Runnable runnable, Throwable[] thArr, Semaphore semaphore) {
        this.f1445a = 2;
        this.f1448d = runnable;
        this.f1446b = thArr;
        this.f1447c = semaphore;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1445a) {
            case 0:
                ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f1446b;
                Runnable runnable = (Runnable) this.f1448d;
                ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a2 = (ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f1447c;
                ViewTreeObserverOnGlobalLayoutListenerC1093a.a aVar = ViewTreeObserverOnGlobalLayoutListenerC1093a.Companion;
                runnable.getClass();
                viewTreeObserverOnGlobalLayoutListenerC1093a.m2604a(new C1310dd(viewTreeObserverOnGlobalLayoutListenerC1093a, runnable, viewTreeObserverOnGlobalLayoutListenerC1093a2));
                return;
            case 1:
                ((AsyncEventListener) this.f1446b).lambda$onEvent$0(this.f1447c, (FirebaseFirestoreException) this.f1448d);
                return;
            case 2:
                AsyncQueue.lambda$runSync$4((Runnable) this.f1448d, (Throwable[]) this.f1446b, (Semaphore) this.f1447c);
                return;
            case 3:
                AsyncQueue.lambda$callTask$1((Callable) this.f1446b, (Executor) this.f1447c, (TaskCompletionSource) this.f1448d);
                return;
            case 4:
                ((AudioRendererEventListener.EventDispatcher) this.f1446b).lambda$inputFormatChanged$2((Format) this.f1447c, (DecoderReuseEvaluation) this.f1448d);
                return;
            case 5:
                AudioTrackAudioOutput.lambda$releaseAudioTrackAsync$1((AudioTrack) this.f1446b, (Handler) this.f1447c, (ListenerSet) this.f1448d);
                return;
            case 6:
                ((BasePreloadManager) this.f1446b).lambda$onMediaSourceUpdated$9((MediaItem) this.f1447c, (MediaSource) this.f1448d);
                return;
            case 7:
                ((BasePreloadManager) this.f1446b).lambda$onCompleted$3((MediaItem) this.f1447c, (je3) this.f1448d);
                return;
            case 8:
                ViewGroup viewGroup = (ViewGroup) this.f1446b;
                View view = (View) this.f1447c;
                rj0 rj0Var = (rj0) this.f1448d;
                viewGroup.getClass();
                viewGroup.endViewTransition(view);
                ((t44) rj0Var.f14793c.f19021a).m9942c(rj0Var);
                return;
            case 9:
                t44 t44Var = (t44) this.f1446b;
                t44 t44Var2 = (t44) this.f1447c;
                zj0 zj0Var = (zj0) this.f1448d;
                t61 t61Var = t44Var.f15853c;
                t61 t61Var2 = t44Var2.f15853c;
                boolean z = zj0Var.f20582o;
                i81 i81Var = d81.f3503a;
                t61Var.getClass();
                t61Var2.getClass();
                if (z) {
                    t61Var2.getEnterTransitionCallback();
                    return;
                } else {
                    t61Var.getEnterTransitionCallback();
                    return;
                }
            case 10:
                ((DrmSessionEventListener.EventDispatcher) this.f1446b).lambda$drmSessionManagerError$2((DrmSessionEventListener) this.f1447c, (Exception) this.f1448d);
                return;
            case 11:
                ((DrmSessionEventListener.EventDispatcher) this.f1446b).lambda$drmKeysLoaded$1((DrmSessionEventListener) this.f1447c, (KeyRequestInfo) this.f1448d);
                return;
            case 12:
                tq0 tq0Var = (tq0) this.f1446b;
                vx5 vx5Var = (vx5) this.f1447c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f1448d;
                try {
                    h51 h51VarM7913l = nz1.m7913l(tq0Var.f16331a);
                    if (h51VarM7913l == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    g51 g51Var = (g51) h51VarM7913l.f6366a;
                    synchronized (g51Var.f5625d) {
                        g51Var.f5627f = threadPoolExecutor;
                        break;
                    }
                    h51VarM7913l.f6366a.mo4047a(new sq0(vx5Var, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    vx5Var.mo7810j(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 13:
                ((EnhancedIntentService) this.f1446b).lambda$processIntent$0((Intent) this.f1447c, (TaskCompletionSource) this.f1448d);
                return;
            case 14:
                ((FirestoreClient) this.f1446b).lambda$write$12((List) this.f1447c, (TaskCompletionSource) this.f1448d);
                return;
            case 15:
                ((FirestoreClient) this.f1446b).lambda$loadBundle$20((BundleReader) this.f1447c, (LoadBundleTask) this.f1448d);
                return;
            case 16:
                ((FirestoreClient) this.f1446b).lambda$executePipeline$17((ExecutePipelineRequest) this.f1447c, (PipelineResultObserver) this.f1448d);
                return;
            case 17:
                ((FirestoreClient) this.f1446b).lambda$getNamedQuery$21((String) this.f1447c, (TaskCompletionSource) this.f1448d);
                return;
            case 18:
                FlutterFirebaseAnalyticsPlugin.handleSetUserId$lambda$0((FlutterFirebaseAnalyticsPlugin) this.f1446b, (String) this.f1447c, (TaskCompletionSource) this.f1448d);
                return;
            case 19:
                FlutterFirebaseCorePlugin.firebaseAppToPigeon$lambda$0((C0618a) this.f1446b, (TaskCompletionSource) this.f1447c, (FlutterFirebaseCorePlugin) this.f1448d);
                return;
            case 20:
                FlutterFirebaseCrashlyticsPlugin.getPluginConstantsForFirebaseApp$lambda$0((C0618a) this.f1446b, (FlutterFirebaseCrashlyticsPlugin) this.f1447c, (TaskCompletionSource) this.f1448d);
                return;
            case 21:
                FlutterFirebaseFirestorePlugin.lambda$setIndexConfiguration$8((GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp) this.f1446b, (String) this.f1447c, (GeneratedAndroidFirebaseFirestore.VoidResult) this.f1448d);
                return;
            case 22:
                FlutterFirebaseFirestorePlugin.lambda$documentReferenceGet$15((GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest) this.f1446b, (GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp) this.f1447c, (GeneratedAndroidFirebaseFirestore.Result) this.f1448d);
                return;
            case 23:
                FlutterFirebaseFirestorePlugin.lambda$persistenceCacheIndexManagerRequest$9((GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp) this.f1446b, (GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest) this.f1447c, (GeneratedAndroidFirebaseFirestore.VoidResult) this.f1448d);
                return;
            case 24:
                FlutterFirebaseFirestorePlugin.lambda$writeBatchCommit$19((GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp) this.f1446b, (List) this.f1447c, (GeneratedAndroidFirebaseFirestore.VoidResult) this.f1448d);
                return;
            case 25:
                MainActivity.registerDspChannel$lambda$0$0$0((MethodChannel.Result) this.f1446b, (ParametricEQ) this.f1447c, (MainActivity) this.f1448d);
                return;
            case 26:
                QuerySnapshotsStreamHandler.lambda$onListen$0((EventChannel.EventSink) this.f1446b, (FirebaseFirestoreException) this.f1447c, (Map) this.f1448d);
                return;
            case 27:
                ((ServerSideAdInsertionMediaSource) this.f1446b).lambda$setAdPlaybackStates$0((nr1) this.f1447c, (Timeline) this.f1448d);
                return;
            case 28:
                Util.lambda$transformFutureAsync$2((ListenableFuture) this.f1446b, (a04) this.f1447c, (InterfaceC2915ve) this.f1448d);
                return;
            default:
                Util.lambda$postOrRunWithCompletion$0((a04) this.f1446b, (Runnable) this.f1448d, this.f1447c);
                return;
        }
    }

    public /* synthetic */ RunnableC0473bd(Object obj, Runnable runnable, Object obj2, int i) {
        this.f1445a = i;
        this.f1446b = obj;
        this.f1448d = runnable;
        this.f1447c = obj2;
    }

    public /* synthetic */ RunnableC0473bd(Object obj, Object obj2, Object obj3, int i) {
        this.f1445a = i;
        this.f1446b = obj;
        this.f1447c = obj2;
        this.f1448d = obj3;
    }
}
