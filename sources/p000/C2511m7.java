package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Trace;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.drm.KeyRequestInfo;
import androidx.media3.exoplayer.hls.HlsInterstitialsAdsLoader;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.firestore.AggregateQuery;
import com.google.firebase.firestore.Transaction;
import com.google.firebase.firestore.bundle.BundleMetadata;
import com.google.firebase.firestore.local.LocalStore;
import com.google.firebase.firestore.local.LruGarbageCollector;
import com.google.firebase.firestore.model.mutation.MutationBatchResult;
import com.google.firebase.firestore.remote.Datastore;
import com.google.firebase.firestore.remote.GrpcCallProvider;
import com.google.firebase.firestore.util.Supplier;
import com.google.firebase.messaging.EnhancedIntentService;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.crashlytics.ElfBuildIdReader;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.streamhandler.LoadBundleStreamHandler;
import io.flutter.plugins.firebase.firestore.streamhandler.TransactionStreamHandler;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: m7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2511m7 implements Continuation, h50, ListenerSet.Event, ListenerSet.IterationFinishedEvent, ElfBuildIdReader.StreamSource, OnCompleteListener, TransactionStreamHandler.OnTransactionStartedListener, Consumer, OnFailureListener, Supplier, kk0, es3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10382a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f10383b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f10384c;

    public /* synthetic */ C2511m7(int i, Object obj, Object obj2) {
        this.f10382a = i;
        this.f10383b = obj;
        this.f10384c = obj2;
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        int i = this.f10382a;
        Object obj2 = this.f10384c;
        Object obj3 = this.f10383b;
        switch (i) {
            case 19:
                HlsInterstitialsAdsLoader.lambda$stop$4((AdsMediaSource) obj3, (AdPlaybackState) obj2, (HlsInterstitialsAdsLoader.Listener) obj);
                break;
            default:
                ((MediaSourceEventListener.EventDispatcher) obj3).lambda$downstreamFormatChanged$5((MediaLoadData) obj2, (MediaSourceEventListener) obj);
                break;
        }
    }

    @Override // p000.es3
    public Object apply(Object obj) {
        gs3 gs3Var = (gs3) this.f10383b;
        C1393em c1393em = (C1393em) this.f10384c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        C1319dl c1319dl = gs3Var.f6114d;
        ArrayList arrayListM4306p = gs3Var.m4306p(sQLiteDatabase, c1393em, c1319dl.f3770b);
        for (wf3 wf3Var : wf3.values()) {
            if (wf3Var != c1393em.f4466c) {
                int size = c1319dl.f3770b - arrayListM4306p.size();
                if (size <= 0) {
                    break;
                }
                arrayListM4306p.addAll(gs3Var.m4306p(sQLiteDatabase, c1393em.m3423b(wf3Var), size));
            }
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < arrayListM4306p.size(); i++) {
            sb.append(((C2750rl) arrayListM4306p.get(i)).f14858a);
            if (i < arrayListM4306p.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor cursorQuery = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (cursorQuery.moveToNext()) {
            try {
                long j = cursorQuery.getLong(0);
                Set hashSet = (Set) map.get(Long.valueOf(j));
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map.put(Long.valueOf(j), hashSet);
                }
                hashSet.add(new fs3(cursorQuery.getString(1), cursorQuery.getString(2)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        ListIterator listIterator = arrayListM4306p.listIterator();
        while (listIterator.hasNext()) {
            C2750rl c2750rl = (C2750rl) listIterator.next();
            long j2 = c2750rl.f14858a;
            if (map.containsKey(Long.valueOf(j2))) {
                C0483bl c0483blM1993c = c2750rl.f14860c.m1993c();
                for (fs3 fs3Var : (Set) map.get(Long.valueOf(j2))) {
                    c0483blM1993c.m1511a(fs3Var.f5362a, fs3Var.f5363b);
                }
                listIterator.set(new C2750rl(j2, c2750rl.f14859b, c0483blM1993c.m1512b()));
            }
        }
        return arrayListM4306p;
    }

    @Override // p000.kk0
    /* JADX INFO: renamed from: b */
    public void mo209b(uh3 uh3Var) {
        kk0 kk0Var = (kk0) this.f10383b;
        kk0 kk0Var2 = (kk0) this.f10384c;
        kk0Var.mo209b(uh3Var);
        kk0Var2.mo209b(uh3Var);
    }

    @Override // com.google.firebase.firestore.util.Supplier
    public Object get() {
        int i = this.f10382a;
        Object obj = this.f10384c;
        LocalStore localStore = (LocalStore) this.f10383b;
        switch (i) {
            case 22:
                return localStore.lambda$getNamedQuery$13((String) obj);
            case 23:
                return localStore.lambda$acknowledgeBatch$3((MutationBatchResult) obj);
            case 24:
                return localStore.lambda$collectGarbage$18((LruGarbageCollector) obj);
            default:
                return localStore.lambda$hasNewerBundle$9((BundleMetadata) obj);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f10382a) {
            case 3:
                ((AnalyticsListener) obj).onPlaybackParametersChanged((AnalyticsListener.EventTime) this.f10383b, (PlaybackParameters) this.f10384c);
                break;
            case 4:
                ((AnalyticsListener) obj).onTrackSelectionParametersChanged((AnalyticsListener.EventTime) this.f10383b, (TrackSelectionParameters) this.f10384c);
                break;
            case 5:
                ((AnalyticsListener) obj).onAvailableCommandsChanged((AnalyticsListener.EventTime) this.f10383b, (Player.Commands) this.f10384c);
                break;
            case 6:
            default:
                ((AnalyticsListener) obj).onCues((AnalyticsListener.EventTime) this.f10383b, (CueGroup) this.f10384c);
                break;
            case 7:
                ((AnalyticsListener) obj).onAudioAttributesChanged((AnalyticsListener.EventTime) this.f10383b, (AudioAttributes) this.f10384c);
                break;
            case 8:
                ((AnalyticsListener) obj).onMetadata((AnalyticsListener.EventTime) this.f10383b, (Metadata) this.f10384c);
                break;
            case 9:
                ((AnalyticsListener) obj).onTracksChanged((AnalyticsListener.EventTime) this.f10383b, (Tracks) this.f10384c);
                break;
            case 10:
                DefaultAnalyticsCollector.lambda$onDrmKeysLoaded$65((AnalyticsListener.EventTime) this.f10383b, (KeyRequestInfo) this.f10384c, (AnalyticsListener) obj);
                break;
            case 11:
                ((AnalyticsListener) obj).onCues((AnalyticsListener.EventTime) this.f10383b, (List<Cue>) this.f10384c);
                break;
            case 12:
                ((AnalyticsListener) obj).onDeviceInfoChanged((AnalyticsListener.EventTime) this.f10383b, (DeviceInfo) this.f10384c);
                break;
            case 13:
                DefaultAnalyticsCollector.lambda$onVideoSizeChanged$59((AnalyticsListener.EventTime) this.f10383b, (VideoSize) this.f10384c, (AnalyticsListener) obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((EnhancedIntentService) this.f10383b).lambda$onStartCommand$1((Intent) this.f10384c, task);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        ((LoadBundleStreamHandler) this.f10383b).lambda$onListen$0((EventChannel.EventSink) this.f10384c, exc);
    }

    @Override // io.flutter.plugins.firebase.firestore.streamhandler.TransactionStreamHandler.OnTransactionStartedListener
    public void onStarted(Transaction transaction) {
        ((FlutterFirebaseFirestorePlugin) this.f10383b).lambda$transactionCreate$11((String) this.f10384c, transaction);
    }

    @Override // io.flutter.plugins.firebase.crashlytics.ElfBuildIdReader.StreamSource
    public InputStream open() {
        return ElfBuildIdReader.Companion.readBuildIdFromZip$lambda$0$0((ZipFile) this.f10383b, (ZipEntry) this.f10384c);
    }

    @Override // p000.h50
    /* JADX INFO: renamed from: p */
    public Object mo146p(mj4 mj4Var) {
        int i = this.f10382a;
        Object obj = this.f10384c;
        String str = (String) this.f10383b;
        switch (i) {
            case 1:
                p40 p40Var = (p40) obj;
                try {
                    Trace.beginSection(str);
                    return p40Var.f13124f.mo146p(mj4Var);
                } finally {
                    Trace.endSection();
                }
            default:
                Context context = (Context) mj4Var.get(Context.class);
                int i2 = ((gu0) obj).f6136a;
                String strValueOf = "";
                switch (i2) {
                    case 7:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            strValueOf = String.valueOf(applicationInfo.targetSdkVersion);
                        }
                        break;
                    case 8:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            strValueOf = String.valueOf(applicationInfo2.minSdkVersion);
                        }
                        break;
                    case 9:
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            strValueOf = "tv";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            strValueOf = "watch";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            strValueOf = TtmlNode.TEXT_EMPHASIS_AUTO;
                        } else if (Build.VERSION.SDK_INT >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            strValueOf = "embedded";
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            strValueOf = FirebaseCommonRegistrar.m2194a(installerPackageName);
                        }
                        break;
                }
                return new C2473ll(str, strValueOf);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f10382a) {
            case 0:
                return ((AggregateQuery) this.f10383b).lambda$get$1((TaskCompletionSource) this.f10384c, task);
            case 2:
                return ((Datastore) this.f10383b).lambda$runAggregateQuery$1((HashMap) this.f10384c, task);
            case 18:
                return ((GrpcCallProvider) this.f10383b).lambda$createClientCall$0((sl2) this.f10384c, task);
            default:
                kx4 kx4Var = (kx4) this.f10383b;
                String str = (String) this.f10384c;
                synchronized (kx4Var) {
                    ((C1478ge) kx4Var.f9528b).remove(str);
                    break;
                }
                return task;
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        ((DefaultAnalyticsCollector) this.f10383b).lambda$setPlayer$0((Player) this.f10384c, (AnalyticsListener) obj, flagSet);
    }
}
