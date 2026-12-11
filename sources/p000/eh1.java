package p000;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.ReorderingBufferQueue;
import androidx.media3.datasource.cache.CacheWriter;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.offline.ProgressiveDownloader;
import androidx.media3.exoplayer.source.ProgressiveMediaExtractor;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.RandomTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelectionUtil;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.p003ts.SeiReader;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleExtractor;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewStartUpResult;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.LoadBundleTaskProgress;
import com.google.firebase.firestore.OnProgressListener;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.core.Transaction;
import com.google.firebase.firestore.local.IndexBackfiller;
import com.google.firebase.firestore.local.LocalStore;
import com.google.firebase.firestore.util.Supplier;
import io.flutter.embedding.android.KeyboardManager;
import io.flutter.embedding.engine.systemchannels.KeyEventChannel;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.platform.PlatformViewGestureTracker;
import io.flutter.plugin.platform.PlatformViewWrapper;
import io.flutter.plugins.firebase.auth.MultiFactoResolverHostApi;
import io.flutter.util.ViewUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eh1 implements InterfaceC0460b6, Supplier, KeyEventChannel.EventResponseHandler, BasicMessageChannel.Reply, OnProgressListener, BasicMessageChannel.MessageHandler, hh2, PlatformViewGestureTracker.UnbufferedRequester, CacheWriter.ProgressListener, ProgressiveMediaExtractor.Factory, Continuation, TrackSelectionUtil.AdaptiveTrackSelectionFactory, ReorderingBufferQueue.OutputConsumer, ListenerSet.IterationFinishedEvent, Consumer, ab4, ViewUtils.ViewVisitor, OnCompleteListener, WebViewCompat.WebViewStartUpCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4405a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4406b;

    public /* synthetic */ eh1(Object obj, int i) {
        this.f4405a = i;
        this.f4406b = obj;
    }

    @Override // p000.ab4
    /* JADX INFO: renamed from: a */
    public Object mo311a() {
        int i = this.f4405a;
        Object obj = this.f4406b;
        switch (i) {
            case 20:
                gs3 gs3Var = (gs3) ((C2527ml) obj).f10679y;
                SQLiteDatabase sQLiteDatabaseM4304b = gs3Var.m4304b();
                sQLiteDatabaseM4304b.beginTransaction();
                try {
                    sQLiteDatabaseM4304b.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseM4304b.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + gs3Var.f6112b.m3129a()).execute();
                    sQLiteDatabaseM4304b.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseM4304b.endTransaction();
                }
            default:
                by3 by3Var = (by3) obj;
                Iterator it = ((Iterable) ((gs3) by3Var.f1864b).m4305o(new a73(26))).iterator();
                while (it.hasNext()) {
                    ((lx4) by3Var.f1865c).m7334M((C1393em) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        int i = this.f4405a;
        Object obj2 = this.f4406b;
        switch (i) {
            case 16:
                ((SubtitleExtractor) obj2).lambda$parseAndWriteToOutput$0((CuesWithTiming) obj);
                break;
            default:
                ((er1) obj2).m12027c((CuesWithTiming) obj);
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m3406b(gr3 gr3Var, int i, Bundle bundle) {
        w70 v70Var;
        C1308db c1308db = (C1308db) this.f4406b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((gx1) gr3Var.f6099b).mo3974e();
                Parcelable parcelable = (Parcelable) ((gx1) gr3Var.f6099b).mo3972b();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        gx1 gx1Var = (gx1) gr3Var.f6099b;
        ClipData clipData = new ClipData(gx1Var.getDescription(), new ClipData.Item(gx1Var.mo3973d()));
        if (i2 >= 31) {
            v70Var = new v70(clipData, 2);
        } else {
            x70 x70Var = new x70();
            x70Var.f18757b = clipData;
            x70Var.f18758c = 2;
            v70Var = x70Var;
        }
        v70Var.mo10591a(gx1Var.mo3975f());
        v70Var.setExtras(bundle);
        return cs4.m2774g(c1308db, v70Var.build()) == null;
    }

    @Override // androidx.media3.container.ReorderingBufferQueue.OutputConsumer
    public void consume(long j, ParsableByteArray parsableByteArray) {
        ((SeiReader) this.f4406b).lambda$new$0(j, parsableByteArray);
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
    public ExoTrackSelection createAdaptiveTrackSelection(ExoTrackSelection.Definition definition) {
        return ((RandomTrackSelection.Factory) this.f4406b).lambda$createTrackSelections$0(definition);
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor.Factory
    public ProgressiveMediaExtractor createProgressiveMediaExtractor(PlayerId playerId) {
        return ProgressiveMediaSource.Factory.lambda$new$0((ExtractorsFactory) this.f4406b, playerId);
    }

    @Override // p000.InterfaceC0460b6
    /* JADX INFO: renamed from: d */
    public void mo1332d(Object obj) {
        fh1 fh1Var = (fh1) this.f4406b;
        Boolean bool = (Boolean) obj;
        int i = fh1.f5043j;
        bool.getClass();
        boolean zBooleanValue = bool.booleanValue();
        C2644p6 c2644p6 = fh1Var.f5050g;
        if (c2644p6 != null) {
            c2644p6.m8755b();
        }
        fh1Var.f5050g = null;
        String str = "Host prompt for " + fh1Var.f5044a + " returned granted=" + zBooleanValue + '.';
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, str, null);
        ba1 ba1Var = fh1Var.f5047d;
        Activity activity = (Activity) fh1Var.f5045b.invoke();
        if (activity == null) {
            activity = fh1Var.f5048e;
        }
        ba1Var.invoke(bool, fh1Var.m3618b(activity));
    }

    @Override // p000.hh2
    /* JADX INFO: renamed from: e */
    public Object mo3407e(Object obj, Object obj2) {
        return w95.m10963y((List) ((Collection) obj2), new dh2(((wn2) this.f4406b).f18473f, obj));
    }

    @Override // com.google.firebase.firestore.util.Supplier
    public Object get() {
        int i = this.f4405a;
        Object obj = this.f4406b;
        switch (i) {
            case 1:
                return ((IndexBackfiller) obj).lambda$backfill$0();
            default:
                return ((LocalStore) obj).lambda$getFieldIndexes$14();
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        ((SimpleBasePlayer) this.f4406b).lambda$new$0((Player.Listener) obj, flagSet);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i = this.f4405a;
        Object obj = this.f4406b;
        switch (i) {
            case 23:
                jd1.m6402B((Intent) obj);
                break;
            case 24:
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 25:
                ((xw4) obj).f19249b.trySetResult(null);
                break;
        }
    }

    @Override // io.flutter.embedding.engine.systemchannels.KeyEventChannel.EventResponseHandler
    public void onFrameworkResponse(boolean z) {
        ((KeyboardManager.Responder.OnKeyEventHandledCallback) this.f4406b).onKeyEventHandled(z);
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        MultiFactoResolverHostApi.Companion.setUp$lambda$0$0((MultiFactoResolverHostApi) this.f4406b, obj, reply);
    }

    @Override // androidx.media3.datasource.cache.CacheWriter.ProgressListener
    public void onProgress(long j, long j2, long j3) {
        ((ProgressiveDownloader) this.f4406b).onProgress(j, j2, j3);
    }

    @Override // androidx.webkit.WebViewCompat.WebViewStartUpCallback
    public void onSuccess(WebViewStartUpResult webViewStartUpResult) {
        WebViewCompat.lambda$startUpWebView$1((WebViewCompat.WebViewStartUpCallback) this.f4406b, webViewStartUpResult);
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.Reply
    public void reply(Object obj) {
        KeyEventChannel.lambda$createReplyHandler$0((KeyEventChannel.EventResponseHandler) this.f4406b, obj);
    }

    @Override // io.flutter.plugin.platform.PlatformViewGestureTracker.UnbufferedRequester
    public void requestUnbuffered(MotionEvent motionEvent) {
        ((PlatformViewWrapper) this.f4406b).requestUnbuffered(motionEvent);
    }

    @Override // io.flutter.util.ViewUtils.ViewVisitor
    public boolean run(View view) {
        return ViewUtils.lambda$hasChildViewOfType$0((Class[]) this.f4406b, view);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        int i = this.f4405a;
        Object obj = this.f4406b;
        switch (i) {
            case 12:
                return ((Query) obj).lambda$get$1(task);
            case 18:
                return ((Transaction) obj).lambda$lookup$0(task);
            case 19:
                return ((com.google.firebase.firestore.Transaction) obj).lambda$getAsync$0(task);
            default:
                ((CountDownLatch) obj).countDown();
                return null;
        }
    }

    @Override // com.google.firebase.firestore.OnProgressListener
    public void onProgress(Object obj) {
        ((EventChannel.EventSink) this.f4406b).success((LoadBundleTaskProgress) obj);
    }
}
