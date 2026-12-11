package p000;

import android.os.Handler;
import android.util.Log;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.preload.BasePreloadManager;
import androidx.media3.exoplayer.source.preload.PreloadException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.AggregateQuery;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.core.Query;
import com.zen.music.zenmusic.MainActivity;
import com.zen.music.zenmusic.dsp.core.models.ParametricEQ;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import io.flutter.plugins.firebase.crashlytics.generated.RecordErrorRequest;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.logging.Logger;

/* JADX INFO: renamed from: eo */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1395eo implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4488a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4489b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4490c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f4491d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f4492e;

    public /* synthetic */ RunnableC1395eo(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f4488a = i;
        this.f4489b = obj;
        this.f4492e = obj2;
        this.f4490c = obj3;
        this.f4491d = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        BufferedWriter bufferedWriter;
        Exception e;
        int i = this.f4488a;
        ?? r1 = 0;
        Object obj = this.f4491d;
        Object obj2 = this.f4490c;
        Object obj3 = this.f4492e;
        Object obj4 = this.f4489b;
        switch (i) {
            case 0:
                ((BasePreloadManager) obj4).lambda$onError$7((MediaItem) obj3, (je3) obj2, (PreloadException) obj);
                return;
            case 1:
                ((BasePreloadManager) obj4).lambda$onError$5((MediaSource) obj3, (je3) obj2, (PreloadException) obj);
                return;
            case 2:
                lj0 lj0Var = (lj0) obj4;
                C1393em c1393em = (C1393em) obj3;
                String str = c1393em.f4464a;
                cl4 cl4Var = (cl4) obj2;
                C0527cl c0527cl = (C0527cl) obj;
                lj0Var.getClass();
                Logger logger = lj0.f9974f;
                try {
                    xk4 xk4VarM4526a = lj0Var.f9977c.m4526a(str);
                    if (xk4VarM4526a == null) {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        cl4Var.mo145a(new IllegalArgumentException(str2));
                    } else {
                        lj0Var.f9979e.m4303L(new bd0(lj0Var, c1393em, ((C1288cw) xk4VarM4526a).m2800a(c0527cl), 1));
                        cl4Var.mo145a(null);
                    }
                    return;
                } catch (Exception e2) {
                    logger.warning("Error scheduling event " + e2.getMessage());
                    cl4Var.mo145a(e2);
                    return;
                }
            case 3:
                ((FirestoreClient) obj4).lambda$runAggregateQuery$16((Query) obj3, (List) obj2, (TaskCompletionSource) obj);
                return;
            case 4:
                FlutterFirebaseAnalyticsPlugin.handleSetUserProperty$lambda$0((FlutterFirebaseAnalyticsPlugin) obj4, (String) obj3, (String) obj2, (TaskCompletionSource) obj);
                return;
            case 5:
                FlutterFirebaseCrashlyticsPlugin.setCustomKey$lambda$0((String) obj4, (String) obj3, (n91) obj2, (FlutterFirebaseCrashlyticsPlugin) obj);
                return;
            case 6:
                FlutterFirebaseCrashlyticsPlugin.recordError$lambda$0((RecordErrorRequest) obj4, (FlutterFirebaseCrashlyticsPlugin) obj3, (n91) obj2, (Handler) obj);
                return;
            case 7:
                FlutterFirebaseFirestorePlugin.lambda$executePipeline$20((GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp) obj4, (List) obj3, (Map) obj2, (GeneratedAndroidFirebaseFirestore.Result) obj);
                return;
            case 8:
                FlutterFirebaseFirestorePlugin.lambda$namedQueryGet$2((GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp) obj4, (String) obj3, (GeneratedAndroidFirebaseFirestore.Result) obj2, (GeneratedAndroidFirebaseFirestore.InternalGetOptions) obj);
                return;
            case 9:
                FlutterFirebaseFirestorePlugin.lambda$aggregateQuery$18((AggregateQuery) obj4, (GeneratedAndroidFirebaseFirestore.AggregateSource) obj3, (List) obj2, (GeneratedAndroidFirebaseFirestore.Result) obj);
                return;
            case 10:
                MainActivity.registerInnertubexChannel$lambda$0$1((MainActivity) obj4, (String) obj3, (String) obj2, (MethodChannel.Result) obj);
                return;
            case 11:
                MainActivity.registerDspChannel$lambda$0$3((MainActivity) obj4, (ParametricEQ) obj3, (ArrayList) obj2, (MethodChannel.Result) obj);
                return;
            case 12:
                ((wl2) obj4).f18438a.error((String) obj3, (String) obj2, obj);
                return;
            default:
                mj4 mj4Var = (mj4) obj4;
                String str3 = (String) obj3;
                Map map = (Map) obj2;
                List list = (List) obj;
                zk2 zk2Var = (zk2) mj4Var.f10651a;
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) mj4Var.f10657v;
                if (((String) atomicMarkableReference.getReference()) != null) {
                    zk2Var.m12009i(str3, (String) atomicMarkableReference.getReference());
                }
                if (!map.isEmpty()) {
                    zk2Var.m12008h(str3, map, false);
                }
                if (list.isEmpty()) {
                    return;
                }
                File fileM7010d = zk2Var.f20597a.m7010d(str3, "rollouts-state");
                ?? IsEmpty = list.isEmpty();
                try {
                    if (IsEmpty != 0) {
                        zk2.m12005g(fileM7010d, "Rollout state is empty for session: " + str3);
                        return;
                    }
                    try {
                        String strM12003e = zk2.m12003e(list);
                        bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM7010d), zk2.f20596b));
                        try {
                            bufferedWriter.write(strM12003e);
                            bufferedWriter.flush();
                            IsEmpty = bufferedWriter;
                        } catch (Exception e3) {
                            e = e3;
                            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
                            zk2.m12004f(fileM7010d);
                            IsEmpty = bufferedWriter;
                        }
                        break;
                    } catch (Exception e4) {
                        bufferedWriter = null;
                        e = e4;
                    } catch (Throwable th) {
                        th = th;
                    }
                    u30.m10294o(IsEmpty, "Failed to close rollouts state file.");
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    r1 = IsEmpty;
                }
                u30.m10294o(r1, "Failed to close rollouts state file.");
                throw th;
        }
    }
}
