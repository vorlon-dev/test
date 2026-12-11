package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import androidx.credentials.playservices.HiddenActivity;
import androidx.media3.common.MediaItem;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.ReorderingBufferQueue;
import androidx.media3.datasource.ByteArrayDataSource;
import androidx.media3.exoplayer.audio.AudioCapabilities;
import androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver;
import androidx.media3.exoplayer.audio.AudioTrackAudioOutputProvider;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.offline.DownloadHelper;
import androidx.media3.exoplayer.offline.DownloadManager;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.media3.exoplayer.scheduler.RequirementsWatcher;
import androidx.media3.exoplayer.source.preload.BasePreloadManager;
import androidx.media3.exoplayer.source.preload.RankingDataComparator;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.extractor.BinarySearchSeeker;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.auth.FirebaseAppCheckTokenProvider;
import com.google.firebase.firestore.auth.FirebaseAuthCredentialsProvider;
import com.google.firebase.firestore.remote.Datastore;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorView;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.platform.PlatformViewGestureTracker;
import io.flutter.plugins.firebase.auth.GenerateInterfaces;
import io.flutter.plugins.firebase.crashlytics.ElfBuildIdReader;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.streamhandler.TransactionStreamHandler;
import io.ktor.client.engine.okhttp.OkHttpSSESession;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;

/* JADX INFO: renamed from: og */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2608og implements AudioCapabilitiesReceiver.Listener, RankingDataComparator.InvalidationListener, ByteArrayDataSource.UriResolver, bl1, kk0, h50, Continuation, DefaultTrackSelector.TrackInfo.Factory, DrmSessionManagerProvider, RequirementsWatcher.Listener, fu2, ElfBuildIdReader.StreamSource, EventSource.Factory, BinarySearchSeeker.SeekTimestampConverter, TransactionStreamHandler.OnTransactionCancelledListener, PlatformViewGestureTracker.UnbufferedRequester, ReorderingBufferQueue.OutputConsumer, BasicMessageChannel.MessageHandler, OnSuccessListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11797a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11798b;

    public /* synthetic */ C2608og(Object obj, int i) {
        this.f11797a = i;
        this.f11798b = obj;
    }

    @Override // okhttp3.sse.EventSource.Factory
    /* JADX INFO: renamed from: a */
    public RealEventSource mo8122a(Request request, OkHttpSSESession okHttpSSESession) {
        OkHttpClient okHttpClient = (OkHttpClient) this.f11798b;
        request.getClass();
        if (request.f12122c.m8203a(RtspHeaders.ACCEPT) == null) {
            Request.Builder builderM8233a = request.m8233a();
            Headers.Builder builder = builderM8233a.f12128c;
            builder.getClass();
            _HeadersCommonKt.m8252b(RtspHeaders.ACCEPT);
            _HeadersCommonKt.m8253c("text/event-stream", RtspHeaders.ACCEPT);
            _HeadersCommonKt.m8251a(builder, RtspHeaders.ACCEPT, "text/event-stream");
            request = new Request(builderM8233a);
        }
        RealEventSource realEventSource = new RealEventSource(request, okHttpSSESession);
        OkHttpClient.Builder builderM8230b = okHttpClient.m8230b();
        TimeZone timeZone = _UtilJvmKt.f12194a;
        builderM8230b.f12089e = new a34(26);
        RealCall realCall = new RealCall(new OkHttpClient(builderM8230b), request, false);
        realEventSource.f12669b = realCall;
        realCall.m8379d(realEventSource);
        return realEventSource;
    }

    @Override // p000.kk0
    /* JADX INFO: renamed from: b */
    public void mo209b(uh3 uh3Var) {
        int i = this.f11797a;
        Object obj = this.f11798b;
        switch (i) {
            case 5:
                vb0 vb0Var = (vb0) obj;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
                }
                vb0Var.f17572b.set((vb0) uh3Var.get());
                break;
            case 16:
                ((FirebaseAppCheckTokenProvider) obj).lambda$new$1(uh3Var);
                break;
            default:
                ((FirebaseAuthCredentialsProvider) obj).lambda$new$1(uh3Var);
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public C0496bw m8123c(lx4 lx4Var) throws IOException {
        C1288cw c1288cw = (C1288cw) this.f11798b;
        URL url = (URL) lx4Var.f10255b;
        String strM10245C = u30.m10245C("CctTransportBackend");
        if (Log.isLoggable(strM10245C, 4)) {
            Log.i(strM10245C, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(c1288cw.f3279g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod(HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST);
        httpURLConnection.setRequestProperty(RtspHeaders.USER_AGENT, "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty(RtspHeaders.CONTENT_ENCODING, "gzip");
        httpURLConnection.setRequestProperty(RtspHeaders.CONTENT_TYPE, "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) lx4Var.f10257d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    kl5 kl5Var = c1288cw.f3273a;
                    C1572ij c1572ij = (C1572ij) lx4Var.f10256c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    o22 o22Var = (o22) kl5Var.f9339b;
                    t32 t32Var = new t32(bufferedWriter, o22Var.f11551a, o22Var.f11552b, o22Var.f11553c, o22Var.f11554d);
                    t32Var.m9934h(c1572ij);
                    t32Var.m9936j();
                    t32Var.f15830b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strM10245C2 = u30.m10245C("CctTransportBackend");
                    if (Log.isLoggable(strM10245C2, 4)) {
                        Log.i(strM10245C2, String.format("Status Code: %d", numValueOf));
                    }
                    u30.m10304v("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField(RtspHeaders.CONTENT_TYPE));
                    u30.m10304v("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField(RtspHeaders.CONTENT_ENCODING));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new C0496bw(responseCode, new URL(httpURLConnection.getHeaderField(RtspHeaders.LOCATION)), 0L);
                    }
                    if (responseCode != 200) {
                        return new C0496bw(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField(RtspHeaders.CONTENT_ENCODING)) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            C0496bw c0496bw = new C0496bw(responseCode, null, C2664pl.m8915a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f13518a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c0496bw;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (ConnectException e) {
            e = e;
            u30.m10306w(e, "CctTransportBackend", "Couldn't open connection, returning with 500");
            return new C0496bw(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            u30.m10306w(e, "CctTransportBackend", "Couldn't open connection, returning with 500");
            return new C0496bw(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            u30.m10306w(e, "CctTransportBackend", "Couldn't encode request, returning with 400");
            return new C0496bw(400, null, 0L);
        } catch (xr0 e4) {
            e = e4;
            u30.m10306w(e, "CctTransportBackend", "Couldn't encode request, returning with 400");
            return new C0496bw(400, null, 0L);
        }
    }

    @Override // androidx.media3.container.ReorderingBufferQueue.OutputConsumer
    public void consume(long j, ParsableByteArray parsableByteArray) {
        ((FragmentedMp4Extractor) this.f11798b).lambda$new$2(j, parsableByteArray);
    }

    @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public List create(int i, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.lambda$selectImageTrack$5((DefaultTrackSelector.Parameters) this.f11798b, i, trackGroup, iArr);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSessionManagerProvider
    public DrmSessionManager get(MediaItem mediaItem) {
        return DownloadHelper.lambda$createMediaSourceInternal$4((DrmSessionManager) this.f11798b, mediaItem);
    }

    @Override // p000.fu2
    /* JADX INFO: renamed from: i */
    public void mo3897i(yt2 yt2Var, int i) {
        StringBuilder sb = (StringBuilder) this.f11798b;
        if (yt2Var instanceof sf0) {
            sb.append(((sf0) yt2Var).m6322D());
        } else if (yt2Var instanceof v10) {
            sb.append(((v10) yt2Var).m6322D());
        } else if (yt2Var instanceof C2435ku) {
            sb.append(((C2435ku) yt2Var).m6322D());
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver.Listener
    public void onAudioCapabilitiesChanged(AudioCapabilities audioCapabilities) {
        ((AudioTrackAudioOutputProvider) this.f11798b).onAudioCapabilitiesChanged(audioCapabilities);
    }

    @Override // io.flutter.plugins.firebase.firestore.streamhandler.TransactionStreamHandler.OnTransactionCancelledListener
    public void onCancelled(String str) {
        ((FlutterFirebaseFirestorePlugin) this.f11798b).removeTransaction(str);
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        GenerateInterfaces.Companion.setUp$lambda$0$0((GenerateInterfaces) this.f11798b, obj, reply);
    }

    @Override // androidx.media3.exoplayer.source.preload.RankingDataComparator.InvalidationListener
    public void onRankingDataComparatorInvalidated() {
        ((BasePreloadManager) this.f11798b).invalidate();
    }

    @Override // androidx.media3.exoplayer.scheduler.RequirementsWatcher.Listener
    public void onRequirementsStateChanged(RequirementsWatcher requirementsWatcher, int i) {
        ((DownloadManager) this.f11798b).onRequirementsStateChanged(requirementsWatcher, i);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        int i = this.f11797a;
        ug1 ug1Var = (ug1) this.f11798b;
        switch (i) {
            case 26:
                tg1 tg1Var = HiddenActivity.Companion;
                ug1Var.invoke(obj);
                break;
            case 27:
                tg1 tg1Var2 = HiddenActivity.Companion;
                ug1Var.invoke(obj);
                break;
            case 28:
                tg1 tg1Var3 = HiddenActivity.Companion;
                ug1Var.invoke(obj);
                break;
            default:
                tg1 tg1Var4 = HiddenActivity.Companion;
                ug1Var.invoke(obj);
                break;
        }
    }

    @Override // io.flutter.plugins.firebase.crashlytics.ElfBuildIdReader.StreamSource
    public InputStream open() {
        return ElfBuildIdReader.Companion.readBuildIdFromFile$lambda$0((File) this.f11798b);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x051b A[Catch: Exception -> 0x0521, TryCatch #3 {Exception -> 0x0521, blocks: (B:96:0x0403, B:98:0x04e0, B:100:0x04ec, B:102:0x051b, B:106:0x0525, B:108:0x052d, B:110:0x053b, B:112:0x0541, B:114:0x054a, B:115:0x054e, B:99:0x04e9, B:97:0x04d6), top: B:142:0x0403, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0552  */
    /* JADX WARN: Code duplicated, block: B:119:0x055b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0579  */
    /* JADX WARN: Code duplicated, block: B:132:0x05df  */
    /* JADX WARN: Code duplicated, block: B:134:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:138:0x03aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x021e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x01f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x02f6 A[EDGE_INSN: B:150:0x02f6->B:63:0x02f6 BREAK  A[LOOP:2: B:57:0x02d9->B:62:0x02f1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x02f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:42:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x0250  */
    /* JADX WARN: Code duplicated, block: B:52:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:55:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:61:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:66:0x0308 A[LOOP:3: B:64:0x0302->B:66:0x0308, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x031c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0323  */
    /* JADX WARN: Code duplicated, block: B:74:0x0329  */
    /* JADX WARN: Code duplicated, block: B:80:0x0388  */
    /* JADX WARN: Code duplicated, block: B:82:0x038f  */
    /* JADX WARN: Code duplicated, block: B:90:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:92:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:93:0x03f6  */
    @Override // p000.h50
    /* JADX INFO: renamed from: p */
    public Object mo146p(mj4 mj4Var) throws Throwable {
        gd0 gd0Var;
        String str;
        int i;
        Throwable th;
        String strM7632h;
        w01 w01Var;
        long jCurrentTimeMillis;
        String strM7631g;
        String str2;
        int iM10244A;
        String string;
        String[] strArr;
        ArrayList arrayList;
        int i2;
        StringBuilder sb;
        Iterator it;
        String string2;
        String strM10257P;
        C2527ml c2527ml;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        d04 d04VarM7522a;
        C1466g5 c1466g5;
        Task taskOnSuccessTask;
        boolean zM10310y;
        String str3;
        String str4;
        gd0 gd0Var2;
        boolean zExists;
        NetworkInfo activeNetworkInfo;
        d04 d04VarM7522a2;
        String str5;
        String string3;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.f11798b;
        int i3 = CrashlyticsRegistrar.f2696d;
        gd0.Companion.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C0618a c0618a = (C0618a) mj4Var.get(C0618a.class);
        m11 m11Var = (m11) mj4Var.get(m11.class);
        mk0 mk0VarMo3314g = mj4Var.mo3314g(vb0.class);
        mk0 mk0VarMo3314g2 = mj4Var.mo3314g(InterfaceC1430f8.class);
        mk0 mk0VarMo3314g3 = mj4Var.mo3314g(y11.class);
        ExecutorService executorService = (ExecutorService) mj4Var.mo3310c(crashlyticsRegistrar.f2697a);
        ExecutorService executorService2 = (ExecutorService) mj4Var.mo3310c(crashlyticsRegistrar.f2698b);
        ExecutorService executorService3 = (ExecutorService) mj4Var.mo3310c(crashlyticsRegistrar.f2699c);
        c0618a.m2200a();
        Context context = c0618a.f2641a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        gd0 gd0Var3 = new gd0(executorService, executorService2);
        kz0 kz0Var = new kz0(context);
        C1466g5 c1466g6 = new C1466g5(c0618a);
        fq1 fq1Var = new fq1(context, packageName, m11Var, c1466g6);
        vb0 vb0Var = new vb0(mk0VarMo3314g);
        C1560i8 c1560i8 = new C1560i8(mk0VarMo3314g2);
        gb0 gb0Var = new gb0(c1466g6, kz0Var);
        j21 j21Var = j21.f8122a;
        lz3 lz3Var = lz3.f10277a;
        j21 j21Var2 = j21.f8122a;
        h21 h21VarM6228a = j21.m6228a(lz3Var);
        if (h21VarM6228a.f6298b != null) {
            Log.d("FirebaseSessions", "Subscriber " + lz3Var + " already registered.");
        } else {
            h21VarM6228a.f6298b = gb0Var;
            Log.d("FirebaseSessions", "Subscriber " + lz3Var + " registered.");
            h21VarM6228a.f6297a.countDown();
        }
        tb0 tb0Var = new tb0(c0618a, fq1Var, vb0Var, c1466g6, new C1512h8(c1560i8), new C1512h8(c1560i8), kz0Var, gb0Var, new r55(mk0VarMo3314g3, 22), gd0Var3);
        gd0 gd0Var4 = tb0Var.f16015p;
        c0618a.m2200a();
        String str6 = c0618a.f2643c.f18661b;
        int iM10244A2 = u30.m10244A(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iM10244A2 == 0) {
            iM10244A2 = u30.m10244A(context, "com.crashlytics.android.build_id", "string");
        }
        String string4 = iM10244A2 != 0 ? context.getResources().getString(iM10244A2) : null;
        ArrayList<C1329dt> arrayList2 = new ArrayList();
        int iM10244A3 = u30.m10244A(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iM10244A4 = u30.m10244A(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iM10244A5 = u30.m10244A(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        try {
            try {
                try {
                    if (iM10244A3 == 0 || iM10244A4 == 0 || iM10244A5 == 0) {
                        gd0Var = gd0Var4;
                        str = str6;
                        String str7 = String.format("Could not find resources: %d %d %d", Integer.valueOf(iM10244A3), Integer.valueOf(iM10244A4), Integer.valueOf(iM10244A5));
                        i = 3;
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            th = null;
                            Log.d("FirebaseCrashlytics", str7, null);
                        }
                        strM7632h = n32.m7632h("Mapping file ID is: ", string4);
                        if (Log.isLoggable("FirebaseCrashlytics", i)) {
                            Log.d("FirebaseCrashlytics", strM7632h, th);
                        }
                        for (C1329dt c1329dt : arrayList2) {
                            String str8 = c1329dt.f3888a;
                            String str9 = c1329dt.f3889b;
                            String str10 = c1329dt.f3890c;
                            StringBuilder sbM10666s = vc4.m10666s("Build id for ", str8, " on ", str9, ": ");
                            sbM10666s.append(str10);
                            string3 = sbM10666s.toString();
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", string3, null);
                            }
                        }
                        String str11 = str;
                        C2868uc c2868ucM10359a = C2868uc.m10359a(context, fq1Var, str11, string4, arrayList2, new bm0(context, 7));
                        str2 = "Installer package name is: " + c2868ucM10359a.f16885d;
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", str2, null);
                        }
                        jc4 jc4Var = new jc4(18);
                        String str12 = c2868ucM10359a.f16887f;
                        String str13 = c2868ucM10359a.f16888g;
                        String strM3840d = fq1Var.m3840d();
                        sn5 sn5Var = new sn5(29);
                        gr3 gr3Var = new gr3(sn5Var, 21);
                        kl5 kl5Var = new kl5(kz0Var);
                        Locale locale = Locale.US;
                        ll5 ll5Var = new ll5(n32.m7633i("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str11, "/settings"), jc4Var);
                        String str14 = Build.MANUFACTURER;
                        String str15 = fq1.f5324h;
                        String strM1375n = ba0.m1375n(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
                        String strReplaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
                        String strReplaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
                        iM10244A = u30.m10244A(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
                        if (iM10244A == 0) {
                            iM10244A = u30.m10244A(context, "com.crashlytics.android.build_id", "string");
                        }
                        if (iM10244A != 0) {
                            string = context.getResources().getString(iM10244A);
                        } else {
                            string = null;
                        }
                        strArr = new String[]{string, str11, str13, str12};
                        arrayList = new ArrayList();
                        i2 = 0;
                        while (true) {
                            if (i2 < 4) {
                                break;
                            }
                            str5 = strArr[i2];
                            String[] strArr2 = strArr;
                            if (str5 != null) {
                                arrayList.add(str5.replace("-", "").toLowerCase(Locale.US));
                            }
                            i2++;
                            strArr = strArr2;
                        }
                        Collections.sort(arrayList);
                        sb = new StringBuilder();
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                        }
                        string2 = sb.toString();
                        if (string2.length() > 0) {
                            strM10257P = u30.m10257P(string2);
                        } else {
                            strM10257P = null;
                        }
                        c2527ml = new C2527ml(context, new j04(str11, strM1375n, strReplaceAll, strReplaceAll2, fq1Var, strM10257P, str13, str12, ba0.m1365d(strM3840d == null ? 1 : 4)), sn5Var, gr3Var, kl5Var, ll5Var, c1466g6);
                        atomicReference = (AtomicReference) c2527ml.f10679y;
                        atomicReference2 = (AtomicReference) c2527ml.f10678x;
                        if (((Context) c2527ml.f10673d).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((j04) c2527ml.f10674e).f8094f) || (d04VarM7522a2 = c2527ml.m7522a(1)) == null) {
                            d04VarM7522a = c2527ml.m7522a(3);
                            if (d04VarM7522a != null) {
                                atomicReference2.set(d04VarM7522a);
                                ((TaskCompletionSource) atomicReference.get()).trySetResult(d04VarM7522a);
                            }
                            c1466g5 = (C1466g5) c2527ml.f10671b;
                            Task task = ((TaskCompletionSource) c1466g5.f5619i).getTask();
                            synchronized (c1466g5.f5616f) {
                                Task task2 = ((TaskCompletionSource) c1466g5.f5617g).getTask();
                            }
                            taskOnSuccessTask = ym4.m11710y(task, task2).onSuccessTask(gd0Var3.f5782a, new bm0(16, c2527ml, gd0Var3));
                        } else {
                            atomicReference2.set(d04VarM7522a2);
                            ((TaskCompletionSource) atomicReference.get()).trySetResult(d04VarM7522a2);
                            taskOnSuccessTask = Tasks.forResult(null);
                        }
                        taskOnSuccessTask.addOnFailureListener(executorService3, new gu0(11));
                        kz0 kz0Var2 = tb0Var.f16009j;
                        Context context2 = tb0Var.f16000a;
                        zM10310y = u30.m10310y(context2, "com.google.firebase.crashlytics.RequireBuildId", u30.m10310y(context2, "com.crashlytics.RequireBuildId", true));
                        str3 = c2868ucM10359a.f16883b;
                        if (zM10310y) {
                            if (TextUtils.isEmpty(str3)) {
                                Log.e("FirebaseCrashlytics", ".");
                                Log.e("FirebaseCrashlytics", ".     |  | ");
                                Log.e("FirebaseCrashlytics", ".     |  |");
                                Log.e("FirebaseCrashlytics", ".     |  |");
                                Log.e("FirebaseCrashlytics", ".   \\ |  | /");
                                Log.e("FirebaseCrashlytics", ".    \\    /");
                                Log.e("FirebaseCrashlytics", ".     \\  /");
                                Log.e("FirebaseCrashlytics", ".      \\/");
                                Log.e("FirebaseCrashlytics", ".");
                                Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                                Log.e("FirebaseCrashlytics", ".");
                                Log.e("FirebaseCrashlytics", ".      /\\");
                                Log.e("FirebaseCrashlytics", ".     /  \\");
                                Log.e("FirebaseCrashlytics", ".    /    \\");
                                Log.e("FirebaseCrashlytics", ".   / |  | \\");
                                Log.e("FirebaseCrashlytics", ".     |  |");
                                Log.e("FirebaseCrashlytics", ".     |  |");
                                Log.e("FirebaseCrashlytics", ".     |  |");
                                Log.e("FirebaseCrashlytics", ".");
                                C0522cg.m1953m("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                                return null;
                            }
                        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", "Configured not to require a build ID.", null);
                        }
                        str4 = new C2538mu().f10798a;
                        int i4 = 6;
                        tb0Var.f16005f = new se3(i4, "crash_marker", kz0Var2);
                        tb0Var.f16004e = new se3(i4, "initialization_marker", kz0Var2);
                        gd0Var2 = gd0Var;
                        mj4 mj4Var2 = new mj4(str4, kz0Var2, gd0Var2);
                        kx4 kx4Var = new kx4(kz0Var2);
                        k54[] k54VarArr = {new jc4(25)};
                        kx4 kx4Var2 = new kx4();
                        kx4Var2.f9527a = k54VarArr;
                        kx4Var2.f9528b = new jc4(21);
                        ((v63) ((mk0) tb0Var.f16014o.f14600b)).m10588a(new a73(24));
                        tb0Var.f16007h = new mb0(tb0Var.f16000a, tb0Var.f16008i, tb0Var.f16001b, tb0Var.f16009j, tb0Var.f16005f, c2868ucM10359a, mj4Var2, kx4Var, ez3.m3489d(tb0Var.f16000a, tb0Var.f16008i, tb0Var.f16009j, c2868ucM10359a, kx4Var, mj4Var2, kx4Var2, c2527ml, tb0Var.f16002c, tb0Var.f16012m, tb0Var.f16015p), tb0Var.f16013n, tb0Var.f16011l, tb0Var.f16012m, tb0Var.f16015p);
                        se3 se3Var = tb0Var.f16004e;
                        kz0 kz0Var3 = (kz0) se3Var.f15405c;
                        String str16 = (String) se3Var.f15404b;
                        kz0Var3.getClass();
                        zExists = new File((File) kz0Var3.f9546c, str16).exists();
                        tb0Var.f16006g = Boolean.TRUE.equals((Boolean) ((ExecutorService) gd0Var2.f5782a.f3595b).submit(new CallableC3044ye(tb0Var, 1)).get(3L, TimeUnit.SECONDS));
                        mb0 mb0Var = tb0Var.f16007h;
                        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                        mb0Var.f10453o = c2527ml;
                        mb0Var.f10443e.f5782a.m3047d(new RunnableC2780s6(17, mb0Var, str4));
                        cd0 cd0Var = new cd0(new gr3(mb0Var, 8), c2527ml, defaultUncaughtExceptionHandler, mb0Var.f10448j);
                        mb0Var.f10452n = cd0Var;
                        Thread.setDefaultUncaughtExceptionHandler(cd0Var);
                        if (Build.VERSION.SDK_INT >= 37) {
                            tb0Var.f16007h.m7440e(str4);
                        }
                        if (zExists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", "Successfully configured exception handler.", null);
                            }
                            gd0Var2.f5782a.m3047d(new nb0(tb0Var, c2527ml, 0));
                        } else {
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                            }
                            tb0Var.m10006b(c2527ml);
                        }
                        w01Var = new w01(tb0Var);
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        if (jCurrentTimeMillis > 16) {
                            strM7631g = n32.m7631g(jCurrentTimeMillis, "Initializing Crashlytics blocked main for ", " ms");
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", strM7631g, null);
                            }
                        }
                        return w01Var;
                    }
                    String[] stringArray = context.getResources().getStringArray(iM10244A3);
                    String[] stringArray2 = context.getResources().getStringArray(iM10244A4);
                    String[] stringArray3 = context.getResources().getStringArray(iM10244A5);
                    if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                        int i5 = 0;
                        while (i5 < stringArray3.length) {
                            int i6 = i5;
                            arrayList2.add(new C1329dt(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                            i5 = i6 + 1;
                            str6 = str6;
                            gd0Var4 = gd0Var4;
                        }
                        gd0Var = gd0Var4;
                        str = str6;
                    } else {
                        gd0Var = gd0Var4;
                        str = str6;
                        String str17 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", str17, null);
                        }
                    }
                    i = 3;
                    tb0Var.f16006g = Boolean.TRUE.equals((Boolean) ((ExecutorService) gd0Var2.f5782a.f3595b).submit(new CallableC3044ye(tb0Var, 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                    tb0Var.f16006g = false;
                }
                int i7 = 6;
                tb0Var.f16005f = new se3(i7, "crash_marker", kz0Var2);
                tb0Var.f16004e = new se3(i7, "initialization_marker", kz0Var2);
                gd0Var2 = gd0Var;
                mj4 mj4Var3 = new mj4(str4, kz0Var2, gd0Var2);
                kx4 kx4Var3 = new kx4(kz0Var2);
                k54[] k54VarArr2 = {new jc4(25)};
                kx4 kx4Var4 = new kx4();
                kx4Var4.f9527a = k54VarArr2;
                kx4Var4.f9528b = new jc4(21);
                ((v63) ((mk0) tb0Var.f16014o.f14600b)).m10588a(new a73(24));
                tb0Var.f16007h = new mb0(tb0Var.f16000a, tb0Var.f16008i, tb0Var.f16001b, tb0Var.f16009j, tb0Var.f16005f, c2868ucM10359a, mj4Var3, kx4Var3, ez3.m3489d(tb0Var.f16000a, tb0Var.f16008i, tb0Var.f16009j, c2868ucM10359a, kx4Var3, mj4Var3, kx4Var4, c2527ml, tb0Var.f16002c, tb0Var.f16012m, tb0Var.f16015p), tb0Var.f16013n, tb0Var.f16011l, tb0Var.f16012m, tb0Var.f16015p);
                se3 se3Var2 = tb0Var.f16004e;
                kz0 kz0Var4 = (kz0) se3Var2.f15405c;
                String str18 = (String) se3Var2.f15404b;
                kz0Var4.getClass();
                zExists = new File((File) kz0Var4.f9546c, str18).exists();
                mb0 mb0Var2 = tb0Var.f16007h;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler2 = Thread.getDefaultUncaughtExceptionHandler();
                mb0Var2.f10453o = c2527ml;
                mb0Var2.f10443e.f5782a.m3047d(new RunnableC2780s6(17, mb0Var2, str4));
                cd0 cd0Var2 = new cd0(new gr3(mb0Var2, 8), c2527ml, defaultUncaughtExceptionHandler2, mb0Var2.f10448j);
                mb0Var2.f10452n = cd0Var2;
                Thread.setDefaultUncaughtExceptionHandler(cd0Var2);
                if (Build.VERSION.SDK_INT >= 37) {
                    tb0Var.f16007h.m7440e(str4);
                }
                if (zExists) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Successfully configured exception handler.", null);
                    }
                    gd0Var2.f5782a.m3047d(new nb0(tb0Var, c2527ml, 0));
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Successfully configured exception handler.", null);
                    }
                    gd0Var2.f5782a.m3047d(new nb0(tb0Var, c2527ml, 0));
                }
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics was not started due to an exception during initialization", e);
                tb0Var.f16007h = null;
            }
            C2868uc c2868ucM10359a2 = C2868uc.m10359a(context, fq1Var, str11, string4, arrayList2, new bm0(context, 7));
            str2 = "Installer package name is: " + c2868ucM10359a2.f16885d;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", str2, null);
            }
            jc4 jc4Var2 = new jc4(18);
            String str19 = c2868ucM10359a2.f16887f;
            String str110 = c2868ucM10359a2.f16888g;
            String strM3840d2 = fq1Var.m3840d();
            sn5 sn5Var2 = new sn5(29);
            gr3 gr3Var2 = new gr3(sn5Var2, 21);
            kl5 kl5Var2 = new kl5(kz0Var);
            Locale locale2 = Locale.US;
            ll5 ll5Var2 = new ll5(n32.m7633i("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str11, "/settings"), jc4Var2);
            String str111 = Build.MANUFACTURER;
            String str112 = fq1.f5324h;
            String strM1375n2 = ba0.m1375n(str111.replaceAll(str112, ""), "/", Build.MODEL.replaceAll(str112, ""));
            String strReplaceAll3 = Build.VERSION.INCREMENTAL.replaceAll(str112, "");
            String strReplaceAll4 = Build.VERSION.RELEASE.replaceAll(str112, "");
            iM10244A = u30.m10244A(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (iM10244A == 0) {
                iM10244A = u30.m10244A(context, "com.crashlytics.android.build_id", "string");
            }
            if (iM10244A != 0) {
                string = context.getResources().getString(iM10244A);
            } else {
                string = null;
            }
            strArr = new String[]{string, str11, str110, str19};
            arrayList = new ArrayList();
            i2 = 0;
            while (true) {
                if (i2 < 4) {
                    break;
                    break;
                }
                str5 = strArr[i2];
                String[] strArr3 = strArr;
                if (str5 != null) {
                    arrayList.add(str5.replace("-", "").toLowerCase(Locale.US));
                }
                i2++;
                strArr = strArr3;
            }
            Collections.sort(arrayList);
            sb = new StringBuilder();
            it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            string2 = sb.toString();
            if (string2.length() > 0) {
                strM10257P = u30.m10257P(string2);
            } else {
                strM10257P = null;
            }
            c2527ml = new C2527ml(context, new j04(str11, strM1375n2, strReplaceAll3, strReplaceAll4, fq1Var, strM10257P, str110, str19, ba0.m1365d(strM3840d2 == null ? 1 : 4)), sn5Var2, gr3Var2, kl5Var2, ll5Var2, c1466g6);
            atomicReference = (AtomicReference) c2527ml.f10679y;
            atomicReference2 = (AtomicReference) c2527ml.f10678x;
            if (((Context) c2527ml.f10673d).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((j04) c2527ml.f10674e).f8094f)) {
                d04VarM7522a = c2527ml.m7522a(3);
                if (d04VarM7522a != null) {
                    atomicReference2.set(d04VarM7522a);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(d04VarM7522a);
                }
                c1466g5 = (C1466g5) c2527ml.f10671b;
                Task task3 = ((TaskCompletionSource) c1466g5.f5619i).getTask();
                synchronized (c1466g5.f5616f) {
                    Task task4 = ((TaskCompletionSource) c1466g5.f5617g).getTask();
                    taskOnSuccessTask = ym4.m11710y(task3, task4).onSuccessTask(gd0Var3.f5782a, new bm0(16, c2527ml, gd0Var3));
                }
            } else {
                d04VarM7522a = c2527ml.m7522a(3);
                if (d04VarM7522a != null) {
                    atomicReference2.set(d04VarM7522a);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(d04VarM7522a);
                }
                c1466g5 = (C1466g5) c2527ml.f10671b;
                Task task5 = ((TaskCompletionSource) c1466g5.f5619i).getTask();
                synchronized (c1466g5.f5616f) {
                    Task task6 = ((TaskCompletionSource) c1466g5.f5617g).getTask();
                    taskOnSuccessTask = ym4.m11710y(task5, task6).onSuccessTask(gd0Var3.f5782a, new bm0(16, c2527ml, gd0Var3));
                }
            }
            taskOnSuccessTask.addOnFailureListener(executorService3, new gu0(11));
            kz0 kz0Var5 = tb0Var.f16009j;
            Context context3 = tb0Var.f16000a;
            zM10310y = u30.m10310y(context3, "com.google.firebase.crashlytics.RequireBuildId", u30.m10310y(context3, "com.crashlytics.RequireBuildId", true));
            str3 = c2868ucM10359a2.f16883b;
            if (zM10310y) {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Configured not to require a build ID.", null);
                }
            } else if (TextUtils.isEmpty(str3)) {
                Log.e("FirebaseCrashlytics", ".");
                Log.e("FirebaseCrashlytics", ".     |  | ");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".   \\ |  | /");
                Log.e("FirebaseCrashlytics", ".    \\    /");
                Log.e("FirebaseCrashlytics", ".     \\  /");
                Log.e("FirebaseCrashlytics", ".      \\/");
                Log.e("FirebaseCrashlytics", ".");
                Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                Log.e("FirebaseCrashlytics", ".");
                Log.e("FirebaseCrashlytics", ".      /\\");
                Log.e("FirebaseCrashlytics", ".     /  \\");
                Log.e("FirebaseCrashlytics", ".    /    \\");
                Log.e("FirebaseCrashlytics", ".   / |  | \\");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".");
                C0522cg.m1953m("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                return null;
            }
            str4 = new C2538mu().f10798a;
            w01Var = new w01(tb0Var);
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("FirebaseCrashlytics", "Error retrieving app package info.", e2);
            w01Var = null;
        }
        th = null;
        strM7632h = n32.m7632h("Mapping file ID is: ", string4);
        if (Log.isLoggable("FirebaseCrashlytics", i)) {
            Log.d("FirebaseCrashlytics", strM7632h, th);
        }
        while (r2.hasNext()) {
            String str20 = c1329dt.f3888a;
            String str21 = c1329dt.f3889b;
            String str113 = c1329dt.f3890c;
            StringBuilder sbM10666s2 = vc4.m10666s("Build id for ", str20, " on ", str21, ": ");
            sbM10666s2.append(str113);
            string3 = sbM10666s2.toString();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", string3, null);
            }
        }
        String str114 = str;
        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        if (jCurrentTimeMillis > 16) {
            strM7631g = n32.m7631g(jCurrentTimeMillis, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", strM7631g, null);
            }
        }
        return w01Var;
    }

    @Override // io.flutter.plugin.platform.PlatformViewGestureTracker.UnbufferedRequester
    public void requestUnbuffered(MotionEvent motionEvent) {
        ((FlutterMutatorView) this.f11798b).requestUnbuffered(motionEvent);
    }

    @Override // androidx.media3.datasource.ByteArrayDataSource.UriResolver
    public byte[] resolve(Uri uri) {
        return ByteArrayDataSource.lambda$new$0((byte[]) this.f11798b, uri);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) throws IOException {
        Exception exception;
        int i = this.f11797a;
        Object obj = this.f11798b;
        switch (i) {
            case 7:
                return (Task) ((Callable) obj).call();
            case 8:
                ((Runnable) obj).run();
                return Tasks.forResult(null);
            case 9:
                return ((Datastore) obj).lambda$commit$0(task);
            case 18:
                return ((FirebaseFirestore) obj).lambda$getNamedQuery$8(task);
            case 24:
                w92 w92Var = (w92) obj;
                w92Var.getClass();
                if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
                    return task;
                }
                Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
                ((l11) ((m11) w92Var.f18167d)).f9593c.m1557l().delete();
                return w92Var.m10901e();
            default:
                ((C0017ab) obj).getClass();
                Bundle bundle = (Bundle) task.getResult(IOException.class);
                if (bundle == null) {
                    gu0.m4318i("SERVICE_NOT_AVAILABLE");
                    return null;
                }
                String string = bundle.getString("registration_id");
                if (string != null || (string = bundle.getString("unregistered")) != null) {
                    return string;
                }
                String string2 = bundle.getString("error");
                if ("RST".equals(string2)) {
                    gu0.m4318i("INSTANCE_ID_RESET");
                    return null;
                }
                if (string2 != null) {
                    gu0.m4318i(string2);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                gu0.m4318i("SERVICE_NOT_AVAILABLE");
                return null;
        }
    }

    @Override // androidx.media3.extractor.BinarySearchSeeker.SeekTimestampConverter
    public long timeUsToTargetTime(long j) {
        return ((FlacStreamMetadata) this.f11798b).getSampleNumber(j);
    }
}
