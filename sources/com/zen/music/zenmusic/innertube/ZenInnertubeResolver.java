package com.zen.music.zenmusic.innertube;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.ryanheise.audioservice.AudioService;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.OkHttpClient;
import p000.C0522cg;
import p000.C2790se;
import p000.ba0;
import p000.ba1;
import p000.c93;
import p000.cj0;
import p000.dc0;
import p000.f12;
import p000.f44;
import p000.fd3;
import p000.fu4;
import p000.gd3;
import p000.h10;
import p000.i10;
import p000.in0;
import p000.j10;
import p000.jh2;
import p000.jr0;
import p000.kd3;
import p000.kh0;
import p000.kj0;
import p000.l91;
import p000.lh0;
import p000.mr0;
import p000.nz1;
import p000.o74;
import p000.pa4;
import p000.pc3;
import p000.pr0;
import p000.qa0;
import p000.rl5;
import p000.ty4;
import p000.u30;
import p000.ut2;
import p000.vy4;
import p000.vz1;
import p000.w94;
import p000.ym4;
import p000.z05;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ZenInnertubeResolver {
    private static final long EXCLUDE_MS = 600000;
    public static final ZenInnertubeResolver INSTANCE = new ZenInnertubeResolver();
    private static final int LOW_KBPS = 64;
    private static final int MAX_REMEMBERED = 64;
    private static final String TAG = "ZenTube";
    private static final String VISITOR_DATA_KEY = "innertubex_visitor_data";
    private static final long WARM_DELAY_MS = 2000;
    private static final List<Candidate> audioChain;
    private static final ConcurrentHashMap<String, String> channelIds;
    private static final ConcurrentHashMap<String, String> channelThumbs;
    private static volatile boolean debugLogs;
    private static final ConcurrentHashMap<String, ConcurrentHashMap<String, Long>> excluded;
    private static final Set<String> failedThumbs;
    private static final ConcurrentHashMap<String, Extracted> minted;
    private static final OkHttpClient pageClient;
    private static volatile SharedPreferences prefs;
    private static final qa0 scope;
    private static f12 warmup;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Candidate {
        private final vy4 client;

        /* JADX INFO: renamed from: id */
        private final String f3184id;

        public Candidate(String str, vy4 vy4Var) {
            str.getClass();
            vy4Var.getClass();
            this.f3184id = str;
            this.client = vy4Var;
        }

        public final vy4 getClient() {
            return this.client;
        }

        public final String getId() {
            return this.f3184id;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Extracted {
        private final String clientName;
        private final long contentLength;
        private final Map<String, String> headers;
        private final int kbps;
        private final Double loudnessDb;
        private final String mimeType;
        private final String profileId;
        private final String url;
        private final String videoId;

        public Extracted(String str, String str2, int i, String str3, Double d, String str4, String str5, Map<String, String> map, long j) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            str5.getClass();
            map.getClass();
            this.videoId = str;
            this.url = str2;
            this.kbps = i;
            this.mimeType = str3;
            this.loudnessDb = d;
            this.clientName = str4;
            this.profileId = str5;
            this.headers = map;
            this.contentLength = j;
        }

        public final String getClientName() {
            return this.clientName;
        }

        public final long getContentLength() {
            return this.contentLength;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final int getKbps() {
            return this.kbps;
        }

        public final Double getLoudnessDb() {
            return this.loudnessDb;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final String getProfileId() {
            return this.profileId;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getVideoId() {
            return this.videoId;
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.ZenInnertubeResolver$channelThumbBlocking$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.ZenInnertubeResolver$channelThumbBlocking$1", m6770f = "ZenInnertubeResolver.kt", m6771l = {250}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C12691 extends pa4 implements ba1 {
        final /* synthetic */ String $videoId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12691(String str, Continuation<? super C12691> continuation) {
            super(2, continuation);
            this.$videoId = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12691(this.$videoId, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super String> continuation) {
            return ((C12691) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object objM12282unboximpl;
            String str;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    AbstractC2425a.m6890b(obj);
                    String str2 = (String) ZenInnertubeResolver.channelIds.get(this.$videoId);
                    if (str2 != null) {
                        String str3 = (String) ZenInnertubeResolver.channelThumbs.get(str2);
                        if (str3 != null) {
                            return str3;
                        }
                        if (!ZenInnertubeResolver.failedThumbs.contains(str2)) {
                            ty4 ty4Var = ty4.f16606a;
                            this.L$0 = str2;
                            this.label = 1;
                            Object objM10202a = ty4Var.m10202a(str2, this);
                            if (objM10202a == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objM12282unboximpl = objM10202a;
                            str = str2;
                        }
                    }
                    return null;
                }
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = (String) this.L$0;
                AbstractC2425a.m6890b(obj);
                objM12282unboximpl = ((Result) obj).m12282unboximpl();
                if (Result.m12279isFailureimpl(objM12282unboximpl)) {
                    objM12282unboximpl = null;
                }
                C2790se c2790se = (C2790se) objM12282unboximpl;
                String str4 = c2790se != null ? c2790se.f15387a.f14108c : null;
                if (str4 != null && str4.length() != 0) {
                    ZenInnertubeResolver.channelThumbs.put(str, str4);
                    return str4;
                }
                ZenInnertubeResolver.failedThumbs.add(str);
                return null;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                Log.w(ZenInnertubeResolver.TAG, "channelThumb failed: " + e2.getMessage());
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.ZenInnertubeResolver$ensureVisitorData$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.ZenInnertubeResolver", m6770f = "ZenInnertubeResolver.kt", m6771l = {109, 119}, m6772m = "ensureVisitorData", m6773v = 2)
    public static final class C12701 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C12701(Continuation<? super C12701> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZenInnertubeResolver.this.ensureVisitorData(this);
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.ZenInnertubeResolver$extract$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.ZenInnertubeResolver", m6770f = "ZenInnertubeResolver.kt", m6771l = {154, 161}, m6772m = "extract", m6773v = 2)
    public static final class C12711 extends z80 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C12711(Continuation<? super C12711> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZenInnertubeResolver.this.extract(null, 0, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.ZenInnertubeResolver$extractBlocking$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.ZenInnertubeResolver$extractBlocking$1", m6770f = "ZenInnertubeResolver.kt", m6771l = {217}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C12721 extends pa4 implements ba1 {
        final /* synthetic */ int $maxKbps;
        final /* synthetic */ boolean $requireM4a;
        final /* synthetic */ Set<String> $skipClients;
        final /* synthetic */ String $videoId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12721(String str, int i, Set<String> set, boolean z, Continuation<? super C12721> continuation) {
            super(2, continuation);
            this.$videoId = str;
            this.$maxKbps = i;
            this.$skipClients = set;
            this.$requireM4a = z;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12721(this.$videoId, this.$maxKbps, this.$skipClients, this.$requireM4a, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Extracted> continuation) {
            return ((C12721) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    AbstractC2425a.m6890b(obj);
                    return obj;
                }
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            ZenInnertubeResolver zenInnertubeResolver = ZenInnertubeResolver.INSTANCE;
            String str = this.$videoId;
            int i2 = this.$maxKbps;
            Set<String> set = this.$skipClients;
            boolean z = this.$requireM4a;
            this.label = 1;
            Object objExtract = zenInnertubeResolver.extract(str, i2, set, z, this);
            return objExtract == coroutine_suspended ? coroutine_suspended : objExtract;
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.ZenInnertubeResolver$init$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.ZenInnertubeResolver$init$1", m6770f = "ZenInnertubeResolver.kt", m6771l = {90, AudioService.KEYCODE_BYPASS_PLAY}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C12731 extends pa4 implements ba1 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C12731(Continuation<? super C12731> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12731 c12731 = new C12731(continuation);
            c12731.L$0 = obj;
            return c12731;
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C12731) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
        
            if (r8.ensureVisitorData(r7) == r1) goto L17;
         */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                qa0 r0 = (p000.qa0) r0
                java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r2 = r7.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L25
                if (r2 == r5) goto L21
                if (r2 != r4) goto L1b
                java.lang.Object r7 = r7.L$1
                qa0 r7 = (p000.qa0) r7
                kotlin.AbstractC2425a.m6890b(r8)     // Catch: java.lang.Throwable -> L4b
                goto L44
            L1b:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r7)
                return r3
            L21:
                kotlin.AbstractC2425a.m6890b(r8)
                goto L35
            L25:
                kotlin.AbstractC2425a.m6890b(r8)
                r7.L$0 = r0
                r7.label = r5
                r5 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r8 = p000.t93.m9976k(r5, r7)
                if (r8 != r1) goto L35
                goto L43
            L35:
                com.zen.music.zenmusic.innertube.ZenInnertubeResolver r8 = com.zen.music.zenmusic.innertube.ZenInnertubeResolver.INSTANCE     // Catch: java.lang.Throwable -> L4b
                r7.L$0 = r3     // Catch: java.lang.Throwable -> L4b
                r7.L$1 = r3     // Catch: java.lang.Throwable -> L4b
                r7.label = r4     // Catch: java.lang.Throwable -> L4b
                java.lang.Object r7 = com.zen.music.zenmusic.innertube.ZenInnertubeResolver.access$ensureVisitorData(r8, r7)     // Catch: java.lang.Throwable -> L4b
                if (r7 != r1) goto L44
            L43:
                return r1
            L44:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4b
                java.lang.Object r7 = kotlin.Result.m12273constructorimpl(r7)     // Catch: java.lang.Throwable -> L4b
                goto L50
            L4b:
                r7 = move-exception
                java.lang.Object r7 = p000.ba0.m1370i(r7)
            L50:
                java.lang.Throwable r8 = kotlin.Result.m12276exceptionOrNullimpl(r7)
                if (r8 == 0) goto L5c
                boolean r0 = r8 instanceof java.util.concurrent.CancellationException
                if (r0 != 0) goto L5b
                goto L5c
            L5b:
                throw r8
            L5c:
                java.lang.Throwable r8 = kotlin.Result.m12276exceptionOrNullimpl(r7)
                java.lang.String r0 = "ZenTube"
                if (r8 == 0) goto L79
                java.lang.String r8 = r8.getMessage()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "warm-up failed: "
                r1.<init>(r2)
                r1.append(r8)
                java.lang.String r8 = r1.toString()
                android.util.Log.w(r0, r8)
            L79:
                boolean r8 = kotlin.Result.m12280isSuccessimpl(r7)
                if (r8 == 0) goto L86
                kotlin.Unit r7 = (kotlin.Unit) r7
                java.lang.String r7 = "warmed (visitorData ready)"
                android.util.Log.d(r0, r7)
            L86:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zen.music.zenmusic.innertube.ZenInnertubeResolver.C12731.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.ZenInnertubeResolver$onSessionChanged$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.ZenInnertubeResolver$onSessionChanged$1", m6770f = "ZenInnertubeResolver.kt", m6771l = {314}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C12741 extends pa4 implements ba1 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C12741(Continuation<? super C12741> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12741 c12741 = new C12741(continuation);
            c12741.L$0 = obj;
            return c12741;
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C12741) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    AbstractC2425a.m6890b(obj);
                    ZenInnertubeResolver zenInnertubeResolver = ZenInnertubeResolver.INSTANCE;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 1;
                    if (zenInnertubeResolver.ensureVisitorData(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC2425a.m6890b(obj);
                }
                Result.m12273constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.m12273constructorimpl(new Result.Failure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.ZenInnertubeResolver$relatedSongsBlocking$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.ZenInnertubeResolver$relatedSongsBlocking$1", m6770f = "ZenInnertubeResolver.kt", m6771l = {223}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C12751 extends pa4 implements ba1 {
        final /* synthetic */ String $videoId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12751(String str, Continuation<? super C12751> continuation) {
            super(2, continuation);
            this.$videoId = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12751(this.$videoId, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super List<? extends Map<String, ? extends Object>>> continuation) {
            return ((C12751) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object objM10203c;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Object obj2 = null;
            mr0 mr0Var = mr0.f10746a;
            try {
                if (i == 0) {
                    AbstractC2425a.m6890b(obj);
                    ty4 ty4Var = ty4.f16606a;
                    fu4 fu4Var = new fu4(this.$videoId);
                    this.label = 1;
                    objM10203c = ty4Var.m10203c(fu4Var, this);
                    if (objM10203c == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC2425a.m6890b(obj);
                    objM10203c = ((Result) obj).m12282unboximpl();
                }
                if (!Result.m12279isFailureimpl(objM10203c)) {
                    obj2 = objM10203c;
                }
                ut2 ut2Var = (ut2) obj2;
                if (ut2Var == null) {
                    return mr0Var;
                }
                List list = ut2Var.f17191b;
                String str = this.$videoId;
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    if (!nz1.m7903b(((f44) obj3).f4801a, str)) {
                        arrayList.add(obj3);
                    }
                }
                List<f44> listM4382X0 = h10.m4382X0(20, arrayList);
                ArrayList arrayList2 = new ArrayList(j10.m6215t0(listM4382X0, 10));
                for (f44 f44Var : listM4382X0) {
                    arrayList2.add(jh2.m6506L(new c93(TtmlNode.ATTR_ID, f44Var.f4801a), new c93(LinkHeader.Parameters.Title, f44Var.f4802b), new c93("artist", h10.m4367I0(f44Var.f4803c, ", ", null, null, new C1279c(), 30)), new c93("thumbnail", f44Var.f4807g)));
                }
                return arrayList2;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                Log.w(ZenInnertubeResolver.TAG, "relatedSongs failed: " + e2.getMessage());
                return mr0Var;
            }
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.ZenInnertubeResolver$visitorDataBlocking$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.ZenInnertubeResolver$visitorDataBlocking$1", m6770f = "ZenInnertubeResolver.kt", m6771l = {143}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C12761 extends pa4 implements ba1 {
        int label;

        public C12761(Continuation<? super C12761> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12761(continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super String> continuation) {
            return ((C12761) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                ZenInnertubeResolver zenInnertubeResolver = ZenInnertubeResolver.INSTANCE;
                this.label = 1;
                if (zenInnertubeResolver.ensureVisitorData(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            ty4 ty4Var = ty4.f16606a;
            return ty4.f16607b.f3307c;
        }
    }

    static {
        w94 w94VarM7221a = lh0.m7221a();
        kj0 kj0Var = in0.f7320a;
        scope = u30.m10266a(rl5.m9600t(w94VarM7221a, cj0.f2297b));
        minted = new ConcurrentHashMap<>();
        channelIds = new ConcurrentHashMap<>();
        channelThumbs = new ConcurrentHashMap<>();
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        keySetViewNewKeySet.getClass();
        failedThumbs = keySetViewNewKeySet;
        excluded = new ConcurrentHashMap<>();
        vy4.Companion.getClass();
        audioChain = i10.m4763p0(new Candidate("VR_1_65_10", vy4.f17967t), new Candidate("VISIONOS", vy4.f17968u), new Candidate("WEB_REMIX", vy4.f17966s));
        pageClient = new OkHttpClient(new OkHttpClient.Builder());
    }

    private ZenInnertubeResolver() {
    }

    private final void debug(l91 l91Var) {
        if (debugLogs) {
            Log.d(TAG, (String) l91Var.invoke());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c8, code lost:
    
        if (r9 == r10) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object ensureVisitorData(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zen.music.zenmusic.innertube.ZenInnertubeResolver.ensureVisitorData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Set<String> excludedFor(String str) {
        ConcurrentHashMap<String, Long> concurrentHashMap = excluded.get(str);
        if (concurrentHashMap == null) {
            return pr0.f13592a;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Set<Map.Entry<String, Long>> setEntrySet = concurrentHashMap.entrySet();
        setEntrySet.getClass();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (excludedFor$lambda$0(jElapsedRealtime, (Map.Entry) it.next())) {
                it.remove();
            }
        }
        Set<String> setKeySet = concurrentHashMap.keySet();
        setKeySet.getClass();
        return h10.m4391g1(setKeySet);
    }

    private static final boolean excludedFor$lambda$0(long j, Map.Entry entry) {
        entry.getClass();
        return ((Number) entry.getValue()).longValue() <= j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object extract$default(ZenInnertubeResolver zenInnertubeResolver, String str, int i, Set set, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            set = pr0.f13592a;
        }
        Set set2 = set;
        if ((i2 & 8) != 0) {
            z = false;
        }
        return zenInnertubeResolver.extract(str, i, set2, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String extract$lambda$0(Candidate candidate, kd3 kd3Var) {
        String id = candidate.getId();
        pc3 pc3Var = kd3Var.f9113b;
        return id + " playability " + pc3Var.f13330a + " (" + pc3Var.f13331b + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String extract$lambda$2(Candidate candidate, String str, Extracted extracted) {
        return candidate.getId() + ServerSentEventKt.SPACE + str + ServerSentEventKt.SPACE + extracted.getKbps() + "kbps";
    }

    private final gd3 pickAudio(List<gd3> list, int i, boolean z) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            gd3 gd3Var = (gd3) obj;
            if (gd3Var.f5791e == null && (gd3Var.f5788b != null || gd3Var.f5804r != null)) {
                arrayList.add(obj);
            }
        }
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                gd3 gd3Var2 = (gd3) obj2;
                if (o74.m7975V0(gd3Var2.f5789c, "mp4a", true) || o74.m7975V0(gd3Var2.f5789c, MimeTypes.AUDIO_MP4, true)) {
                    arrayList2.add(obj2);
                }
            }
            arrayList = arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            fd3 fd3Var = ((gd3) next2).f5806t;
            if ((fd3Var != null ? fd3Var.f4957c : null) == null) {
                arrayList3.add(next2);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList = arrayList3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (i <= 64) {
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int i2 = ((gd3) next).f5790d;
                    do {
                        Object next3 = it2.next();
                        int i3 = ((gd3) next3).f5790d;
                        if (i2 > i3) {
                            next = next3;
                            i2 = i3;
                        }
                    } while (it2.hasNext());
                }
            }
            return (gd3) next;
        }
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            next = it3.next();
            if (it3.hasNext()) {
                int i4 = ((gd3) next).f5790d;
                do {
                    Object next4 = it3.next();
                    int i5 = ((gd3) next4).f5790d;
                    if (i4 < i5) {
                        next = next4;
                        i4 = i5;
                    }
                } while (it3.hasNext());
            }
        }
        return (gd3) next;
    }

    private final Integer signatureTimestamp(String str) {
        Object objM1370i;
        Object objM12273constructorimpl;
        try {
            str.getClass();
            dc0.m2991g0();
            if (dc0.f3582h != null) {
                try {
                    objM12273constructorimpl = Result.m12273constructorimpl(z05.m11859b(str));
                } catch (Throwable th) {
                    objM12273constructorimpl = Result.m12273constructorimpl(new Result.Failure(th));
                }
            } else {
                objM12273constructorimpl = Result.m12273constructorimpl(new Result.Failure(new Exception("NewPipeUtils not initialized")));
            }
            if (Result.m12279isFailureimpl(objM12273constructorimpl)) {
                objM12273constructorimpl = null;
            }
            objM1370i = Result.m12273constructorimpl((Integer) objM12273constructorimpl);
        } catch (Throwable th2) {
            objM1370i = ba0.m1370i(th2);
        }
        return (Integer) (Result.m12279isFailureimpl(objM1370i) ? null : objM1370i);
    }

    public final String channelThumbBlocking(String str) {
        str.getClass();
        return (String) ym4.m11671D(jr0.f8629a, new C12691(str, null));
    }

    public final void exclude(String str, String str2) {
        ConcurrentHashMap<String, Long> concurrentHashMapPutIfAbsent;
        str.getClass();
        str2.getClass();
        Log.w(TAG, str2 + " refused " + str + "; excluding it for this track");
        ConcurrentHashMap<String, ConcurrentHashMap<String, Long>> concurrentHashMap = excluded;
        ConcurrentHashMap<String, Long> concurrentHashMap2 = concurrentHashMap.get(str);
        if (concurrentHashMap2 == null && (concurrentHashMapPutIfAbsent = concurrentHashMap.putIfAbsent(str, (concurrentHashMap2 = new ConcurrentHashMap<>()))) != null) {
            concurrentHashMap2 = concurrentHashMapPutIfAbsent;
        }
        concurrentHashMap2.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + EXCLUDE_MS));
    }

    /* JADX WARN: Code duplicated, block: B:110:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[LOOP:0: B:25:0x00b0->B:112:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d5 A[Catch: Exception -> 0x0051, CancellationException -> 0x01e2, TryCatch #0 {CancellationException -> 0x01e2, blocks: (B:13:0x0045, B:36:0x00f2, B:39:0x00f9, B:29:0x00c7, B:31:0x00d5, B:33:0x00db, B:42:0x00fe, B:44:0x010a, B:49:0x011b, B:51:0x011f, B:53:0x0123, B:54:0x0128, B:56:0x012c, B:59:0x0132, B:60:0x0134, B:63:0x013b, B:65:0x013f, B:69:0x0149, B:71:0x0155, B:75:0x0165, B:77:0x0176, B:82:0x0188, B:84:0x0195, B:85:0x0198), top: B:98:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00da  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v33, types: [mr0] */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.zen.music.zenmusic.innertube.ZenInnertubeResolver] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ef -> B:14:0x004e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object extract(java.lang.String r25, int r26, java.util.Set<java.lang.String> r27, boolean r28, kotlin.coroutines.Continuation<? super com.zen.music.zenmusic.innertube.ZenInnertubeResolver.Extracted> r29) {
        /*
            Method dump skipped, instruction units count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zen.music.zenmusic.innertube.ZenInnertubeResolver.extract(java.lang.String, int, java.util.Set, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Extracted extractBlocking(String str, int i, Set<String> set, boolean z) {
        str.getClass();
        set.getClass();
        return (Extracted) ym4.m11671D(jr0.f8629a, new C12721(str, i, set, z, null));
    }

    public final boolean getDebugLogs() {
        return debugLogs;
    }

    public final Map<String, String> headersFor(String str) {
        str.getClass();
        Extracted extracted = minted.get(str);
        if (extracted != null) {
            return extracted.getHeaders();
        }
        return null;
    }

    public final void init(Context context) {
        context.getClass();
        prefs = context.getApplicationContext().getSharedPreferences("innertubex_player_config", 0);
        f12 f12Var = warmup;
        if (f12Var != null) {
            f12Var.cancel(null);
        }
        warmup = ym4.m11704s(scope, null, new C12731(null), 3);
    }

    public final String onRefused(String str) {
        str.getClass();
        Extracted extractedRemove = minted.remove(str);
        if (extractedRemove == null) {
            return null;
        }
        exclude(extractedRemove.getVideoId(), extractedRemove.getProfileId());
        return extractedRemove.getVideoId();
    }

    public final void onSessionChanged() {
        excluded.clear();
        minted.clear();
        f12 f12Var = warmup;
        if (f12Var != null) {
            f12Var.cancel(null);
        }
        warmup = ym4.m11704s(scope, null, new C12741(null), 3);
    }

    public final List<Map<String, Object>> relatedSongsBlocking(String str) {
        str.getClass();
        return (List) ym4.m11671D(jr0.f8629a, new C12751(str, null));
    }

    public final void setDebugLogs(boolean z) {
        debugLogs = z;
    }

    public final String visitorDataBlocking() {
        return (String) ym4.m11671D(jr0.f8629a, new C12761(null));
    }
}
