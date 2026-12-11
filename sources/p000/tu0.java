package p000;

import android.app.job.JobParameters;
import android.content.Intent;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.net.Uri;
import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.LoadBundleTask;
import com.google.firebase.firestore.OnProgressListener;
import com.google.firebase.firestore.auth.User;
import com.google.firebase.firestore.bundle.BundleMetadata;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.local.LocalStore;
import com.google.firebase.firestore.util.ExponentialBackoff;
import com.google.protobuf.ByteString;
import com.zen.music.zenmusic.MainActivity;
import com.zen.music.zenmusic.innertube.ZenInnertubeResolver;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.auth.FlutterFirebaseAuthPlugin;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tu0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16496a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16497b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f16498c;

    public /* synthetic */ tu0(int i, Object obj, Object obj2) {
        this.f16496a = i;
        this.f16497b = obj;
        this.f16498c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws zm0 {
        int i = this.f16496a;
        Object obj = this.f16498c;
        Object obj2 = this.f16497b;
        switch (i) {
            case 0:
                ((ExponentialBackoff) obj2).lambda$backoffAndRun$0((Runnable) obj);
                break;
            case 1:
                ((rw0) obj2).m9680a((Intent) obj);
                break;
            case 2:
                ((uy0) obj2).m10534c(((Uri) obj).getPath());
                break;
            case 3:
                ((uy0) obj2).m10533b("Error while saving file", ((Exception) obj).getMessage());
                break;
            case 4:
                ((FirebaseFirestore) obj2).lambda$clearPersistence$5((TaskCompletionSource) obj);
                break;
            case 5:
                ((FirestoreClient) obj2).lambda$waitForPendingWrites$18((TaskCompletionSource) obj);
                break;
            case 6:
                ((FirestoreClient) obj2).lambda$new$1((User) obj);
                break;
            case 7:
                ((FirestoreClient) obj2).lambda$configureFieldIndexes$22((List) obj);
                break;
            case 8:
                FlutterFirebaseAuthPlugin.didReinitializeFirebaseCore$lambda$0((FlutterFirebaseAuthPlugin) obj2, (TaskCompletionSource) obj);
                break;
            case 9:
                FlutterFirebaseCorePlugin.delete$lambda$0((String) obj2, (TaskCompletionSource) obj);
                break;
            case 10:
                ((EventChannel.EventSink) obj2).success((String) obj);
                break;
            case 11:
                ((FlutterFirebaseFirestorePlugin) obj2).lambda$didReinitializeFirebaseCore$1((TaskCompletionSource) obj);
                break;
            case 12:
                FlutterFirebaseFirestorePlugin.lambda$setLoggingEnabled$10((Boolean) obj2, (GeneratedAndroidFirebaseFirestore.VoidResult) obj);
                break;
            case 13:
                ((C2891uv) obj2).m10470A((pf1) obj, Unit.INSTANCE);
                break;
            case 14:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                try {
                    taskCompletionSource.setResult(((tq1) obj2).m10104b());
                } catch (Exception e) {
                    taskCompletionSource.setException(e);
                    return;
                }
                break;
            case 15:
                ((JobInfoSchedulerService) obj2).lambda$onStartJob$0((JobParameters) obj);
                break;
            case 16:
                ((LoadBundleTask) obj2).lambda$addOnProgressListener$0((OnProgressListener) obj);
                break;
            case 17:
                ((LocalStore) obj2).lambda$saveBundle$10((BundleMetadata) obj);
                break;
            case 18:
                ((LocalStore) obj2).lambda$setLastStreamToken$5((ByteString) obj);
                break;
            case 19:
                MainActivity.registerInnertubexChannel$lambda$0$7((MainActivity) obj2, (MethodChannel.Result) obj);
                break;
            case 20:
                MainActivity.registerInnertubexChannel$lambda$0$0$0((ZenInnertubeResolver.Extracted) obj2, (MethodChannel.Result) obj);
                break;
            case 21:
                MainActivity.registerInnertubexChannel$lambda$0$0$1((MethodChannel.Result) obj2, (Throwable) obj);
                break;
            case 22:
                ((MethodChannel.Result) obj2).success((ArrayList) obj);
                break;
            case 23:
                ((MediaCodecRenderer) obj2).lambda$feedInputBuffer$0((FormatHolder) obj);
                break;
            case 24:
                ((MediaMetricsListener) obj2).lambda$reportTrackChangeEvent$3((TrackChangeEvent) obj);
                break;
            case 25:
                ((MediaMetricsListener) obj2).lambda$maybeReportNetworkChange$1((NetworkEvent) obj);
                break;
            case 26:
                ((MediaMetricsListener) obj2).lambda$maybeReportPlaybackError$0((PlaybackErrorEvent) obj);
                break;
            case 27:
                ((MediaMetricsListener) obj2).lambda$finishCurrentSession$4((PlaybackMetrics) obj);
                break;
            case 28:
                ((MediaMetricsListener) obj2).lambda$maybeReportPlaybackStateChange$2((PlaybackStateEvent) obj);
                break;
            default:
                ((Consumer) obj2).accept((MediaSourceEventListener) obj);
                break;
        }
    }
}
