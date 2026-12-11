package com.zen.music.zenmusic.innertube;

import androidx.media3.extractor.p003ts.TsExtractor;
import androidx.media3.extractor.text.ttml.TtmlNode;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2657pe;
import p000.C2692q7;
import p000.C2700qe;
import p000.C2732r7;
import p000.C2790se;
import p000.C2831te;
import p000.C3012xq;
import p000.be4;
import p000.c93;
import p000.f44;
import p000.h10;
import p000.hy4;
import p000.j10;
import p000.jd3;
import p000.jh2;
import p000.kd3;
import p000.kh0;
import p000.ky4;
import p000.ld3;
import p000.lp4;
import p000.mr0;
import p000.n32;
import p000.nr0;
import p000.nz1;
import p000.od3;
import p000.qd3;
import p000.ty4;
import p000.v74;
import p000.vy4;
import p000.vz1;
import p000.xu3;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class YtBrowseBridge {
    public static final YtBrowseBridge INSTANCE = new YtBrowseBridge();

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.YtBrowseBridge$videoDetails$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.YtBrowseBridge", m6770f = "YtBrowseBridge.kt", m6771l = {102}, m6772m = "videoDetails", m6773v = 2)
    public static final class C12631 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C12631(Continuation<? super C12631> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YtBrowseBridge.this.videoDetails(null, this);
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.YtBrowseBridge$ytArtist$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.YtBrowseBridge", m6770f = "YtBrowseBridge.kt", m6771l = {52}, m6772m = "ytArtist", m6773v = 2)
    public static final class C12641 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C12641(Continuation<? super C12641> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YtBrowseBridge.this.ytArtist(null, this);
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.YtBrowseBridge$ytPlaylist$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.YtBrowseBridge", m6770f = "YtBrowseBridge.kt", m6771l = {73}, m6772m = "ytPlaylist", m6773v = 2)
    public static final class C12651 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C12651(Continuation<? super C12651> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YtBrowseBridge.this.ytPlaylist(null, this);
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.YtBrowseBridge$ytPlaylistMore$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.YtBrowseBridge", m6770f = "YtBrowseBridge.kt", m6771l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m6772m = "ytPlaylistMore", m6773v = 2)
    public static final class C12661 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C12661(Continuation<? super C12661> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YtBrowseBridge.this.ytPlaylistMore(null, this);
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.YtBrowseBridge$ytSearch$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.YtBrowseBridge", m6770f = "YtBrowseBridge.kt", m6771l = {34}, m6772m = "ytSearch", m6773v = 2)
    public static final class C12671 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C12671(Continuation<? super C12671> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YtBrowseBridge.this.ytSearch(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.zen.music.zenmusic.innertube.YtBrowseBridge$ytSearchMore$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.zen.music.zenmusic.innertube.YtBrowseBridge", m6770f = "YtBrowseBridge.kt", m6771l = {43}, m6772m = "ytSearchMore", m6773v = 2)
    public static final class C12681 extends z80 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C12681(Continuation<? super C12681> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return YtBrowseBridge.this.ytSearchMore(null, this);
        }
    }

    private YtBrowseBridge() {
    }

    private final Map<String, Object> itemToMap(hy4 hy4Var) {
        String str;
        if (hy4Var instanceof f44) {
            c93 c93Var = new c93("type", "song");
            f44 f44Var = (f44) hy4Var;
            List list = f44Var.f4803c;
            c93 c93Var2 = new c93(TtmlNode.ATTR_ID, f44Var.f4801a);
            c93 c93Var3 = new c93(LinkHeader.Parameters.Title, f44Var.f4802b);
            c93 c93Var4 = new c93("artist", h10.m4367I0(list, ", ", null, null, new lp4(6), 30));
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = ((C2657pe) it.next()).f13375b;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            c93 c93Var5 = new c93("artistIds", arrayList);
            C2692q7 c2692q7 = f44Var.f4804d;
            return jh2.m6506L(c93Var, c93Var2, c93Var3, c93Var4, c93Var5, new c93("album", c2692q7 != null ? c2692q7.f13910a : null), new c93("albumId", c2692q7 != null ? c2692q7.f13911b : null), new c93("duration", f44Var.f4805e), new c93("thumbnail", f44Var.f4807g));
        }
        String str3 = "";
        if (hy4Var instanceof C2732r7) {
            c93 c93Var6 = new c93("type", "album");
            C2732r7 c2732r7 = (C2732r7) hy4Var;
            c93 c93Var7 = new c93(TtmlNode.ATTR_ID, c2732r7.f14623a);
            c93 c93Var8 = new c93("playlistId", c2732r7.f14624b);
            c93 c93Var9 = new c93(LinkHeader.Parameters.Title, c2732r7.f14626d);
            List list2 = c2732r7.f14627e;
            return jh2.m6506L(c93Var6, c93Var7, c93Var8, c93Var9, new c93("artist", list2 != null ? h10.m4367I0(list2, ", ", null, null, new lp4(7), 30) : ""), new c93("year", c2732r7.f14628f), new c93("thumbnail", c2732r7.f14629g));
        }
        if (!(hy4Var instanceof od3)) {
            if (!(hy4Var instanceof C2700qe)) {
                return nr0.f11321a;
            }
            C2700qe c2700qe = (C2700qe) hy4Var;
            return jh2.m6506L(new c93("type", "artist"), new c93(TtmlNode.ATTR_ID, c2700qe.f14106a), new c93(LinkHeader.Parameters.Title, c2700qe.f14107b), new c93("thumbnail", c2700qe.f14108c));
        }
        c93 c93Var10 = new c93("type", "playlist");
        od3 od3Var = (od3) hy4Var;
        c93 c93Var11 = new c93(TtmlNode.ATTR_ID, od3Var.f11748a);
        c93 c93Var12 = new c93(LinkHeader.Parameters.Title, od3Var.f11749b);
        C2657pe c2657pe = od3Var.f11750c;
        if (c2657pe != null && (str = c2657pe.f13374a) != null) {
            str3 = str;
        }
        return jh2.m6506L(c93Var10, c93Var11, c93Var12, new c93("author", str3), new c93("songCount", od3Var.f11751d), new c93("thumbnail", od3Var.f11752e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence itemToMap$lambda$0(C2657pe c2657pe) {
        c2657pe.getClass();
        return c2657pe.f13374a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence itemToMap$lambda$2(C2657pe c2657pe) {
        c2657pe.getClass();
        return c2657pe.f13374a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object videoDetails(String str, Continuation<? super Map<String, ? extends Object>> continuation) {
        C12631 c12631;
        Object objM10204e;
        jd3 jd3Var;
        Object next;
        if (continuation instanceof C12631) {
            c12631 = (C12631) continuation;
            int i = c12631.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12631.label = i - Integer.MIN_VALUE;
            } else {
                c12631 = new C12631(continuation);
            }
        } else {
            c12631 = new C12631(continuation);
        }
        Object obj = c12631.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c12631.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ty4 ty4Var = ty4.f16606a;
            vy4.Companion.getClass();
            vy4 vy4Var = vy4.f17967t;
            c12631.L$0 = str;
            c12631.label = 1;
            objM10204e = ty4Var.m10204e(str, vy4Var, null, c12631);
            if (objM10204e == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) c12631.L$0;
            AbstractC2425a.m6890b(obj);
            objM10204e = ((Result) obj).m12282unboximpl();
        }
        if (Result.m12279isFailureimpl(objM10204e)) {
            objM10204e = null;
        }
        kd3 kd3Var = (kd3) objM10204e;
        if (kd3Var == null || !nz1.m7903b(kd3Var.f9113b.f13330a, "OK") || (jd3Var = kd3Var.f9116e) == null) {
            return null;
        }
        Iterator it = jd3Var.f8362h.f8379a.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Integer num = ((be4) next).f1489b;
                int iIntValue = num != null ? num.intValue() : 0;
                do {
                    Object next2 = it.next();
                    Integer num2 = ((be4) next2).f1489b;
                    int iIntValue2 = num2 != null ? num2.intValue() : 0;
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        be4 be4Var = (be4) next;
        String strM7633i = be4Var != null ? be4Var.f1488a : null;
        String str2 = jd3Var.f8356b;
        if (str2 == null) {
            str2 = "";
        }
        c93 c93Var = new c93(LinkHeader.Parameters.Title, str2);
        String str3 = jd3Var.f8357c;
        c93 c93Var2 = new c93("author", str3 != null ? str3 : "");
        Long lM10607U0 = v74.m10607U0(jd3Var.f8359e);
        c93 c93Var3 = new c93("durationMs", new Long((lM10607U0 != null ? lM10607U0.longValue() : 0L) * 1000));
        if (strM7633i == null) {
            strM7633i = n32.m7633i("https://i.ytimg.com/vi/", str, "/hqdefault.jpg");
        }
        return jh2.m6506L(c93Var, c93Var2, c93Var3, new c93("thumbnail", strM7633i));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ytArtist(String str, Continuation<? super Map<String, ? extends Object>> continuation) {
        C12641 c12641;
        Object objM10202a;
        if (continuation instanceof C12641) {
            c12641 = (C12641) continuation;
            int i = c12641.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12641.label = i - Integer.MIN_VALUE;
            } else {
                c12641 = new C12641(continuation);
            }
        } else {
            c12641 = new C12641(continuation);
        }
        Object obj = c12641.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c12641.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ty4 ty4Var = ty4.f16606a;
            c12641.L$0 = null;
            c12641.label = 1;
            objM10202a = ty4Var.m10202a(str, c12641);
            if (objM10202a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            objM10202a = ((Result) obj).m12282unboximpl();
        }
        if (Result.m12279isFailureimpl(objM10202a)) {
            objM10202a = null;
        }
        C2790se c2790se = (C2790se) objM10202a;
        if (c2790se == null) {
            return null;
        }
        ArrayList<C2831te> arrayList = c2790se.f15388b;
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
        for (C2831te c2831te : arrayList) {
            c93 c93Var = new c93(LinkHeader.Parameters.Title, c2831te.f16050a);
            ArrayList arrayList3 = c2831te.f16051b;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                hy4 hy4Var = (hy4) obj2;
                if (!(hy4Var instanceof f44) || !((f44) hy4Var).m3536a()) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = new ArrayList(j10.m6215t0(arrayList4, 10));
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                arrayList5.add(INSTANCE.itemToMap((hy4) it.next()));
            }
            c93 c93Var2 = new c93("items", arrayList5);
            C3012xq c3012xq = c2831te.f16052c;
            arrayList2.add(jh2.m6506L(c93Var, c93Var2, new c93("browseId", c3012xq != null ? c3012xq.f19115b : null), new c93("params", c3012xq != null ? c3012xq.f19116c : null)));
        }
        C2700qe c2700qe = c2790se.f15387a;
        return jh2.m6506L(new c93(TtmlNode.ATTR_ID, c2700qe.f14106a), new c93(LinkHeader.Parameters.Title, c2700qe.f14107b), new c93("thumbnail", c2700qe.f14108c), new c93("subscriberCount", c2790se.f15390d), new c93("sections", arrayList2));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ytPlaylist(String str, Continuation<? super Map<String, ? extends Object>> continuation) {
        C12651 c12651;
        Object objM10205f;
        String str2;
        String str3;
        String str4;
        if (continuation instanceof C12651) {
            c12651 = (C12651) continuation;
            int i = c12651.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12651.label = i - Integer.MIN_VALUE;
            } else {
                c12651 = new C12651(continuation);
            }
        } else {
            c12651 = new C12651(continuation);
        }
        Object obj = c12651.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c12651.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ty4 ty4Var = ty4.f16606a;
            c12651.L$0 = null;
            c12651.label = 1;
            objM10205f = ty4Var.m10205f(str, c12651);
            if (objM10205f == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            objM10205f = ((Result) obj).m12282unboximpl();
        }
        if (Result.m12279isFailureimpl(objM10205f)) {
            objM10205f = null;
        }
        qd3 qd3Var = (qd3) objM10205f;
        if (qd3Var == null) {
            return null;
        }
        od3 od3Var = qd3Var.f14094a;
        c93 c93Var = new c93(TtmlNode.ATTR_ID, od3Var.f11748a);
        c93 c93Var2 = new c93(LinkHeader.Parameters.Title, od3Var.f11749b);
        C2657pe c2657pe = od3Var.f11750c;
        if (c2657pe == null || (str2 = c2657pe.f13374a) == null) {
            str2 = "";
            str3 = str2;
        } else {
            str3 = "";
        }
        c93 c93Var3 = new c93("author", str2);
        if (c2657pe == null || (str4 = c2657pe.f13375b) == null) {
            str4 = str3;
        }
        c93 c93Var4 = new c93("authorId", str4);
        c93 c93Var5 = new c93("thumb", od3Var.f11752e);
        c93 c93Var6 = new c93("songCount", od3Var.f11751d);
        List list = qd3Var.f14095b;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!((f44) obj2).m3536a()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(INSTANCE.itemToMap((f44) it.next()));
        }
        return jh2.m6506L(c93Var, c93Var2, c93Var3, c93Var4, c93Var5, c93Var6, new c93("songs", arrayList2), new c93("continuation", qd3Var.f14096c));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ytPlaylistMore(String str, Continuation<? super Map<String, ? extends Object>> continuation) {
        C12661 c12661;
        Object objM10206g;
        if (continuation instanceof C12661) {
            c12661 = (C12661) continuation;
            int i = c12661.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12661.label = i - Integer.MIN_VALUE;
            } else {
                c12661 = new C12661(continuation);
            }
        } else {
            c12661 = new C12661(continuation);
        }
        Object obj = c12661.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c12661.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ty4 ty4Var = ty4.f16606a;
            c12661.L$0 = null;
            c12661.label = 1;
            objM10206g = ty4Var.m10206g(str, c12661);
            if (objM10206g == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            objM10206g = ((Result) obj).m12282unboximpl();
        }
        if (Result.m12279isFailureimpl(objM10206g)) {
            objM10206g = null;
        }
        ld3 ld3Var = (ld3) objM10206g;
        if (ld3Var == null) {
            return jh2.m6506L(new c93("songs", mr0.f10746a), new c93("continuation", null));
        }
        ArrayList arrayList = ld3Var.f9837a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!((f44) obj2).m3536a()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(j10.m6215t0(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(INSTANCE.itemToMap((f44) it.next()));
        }
        return jh2.m6506L(new c93("songs", arrayList3), new c93("continuation", ld3Var.f9838b));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ytSearch(String str, String str2, Continuation<? super Map<String, ? extends Object>> continuation) {
        C12671 c12671;
        String str3;
        Object objM10207h;
        if (continuation instanceof C12671) {
            c12671 = (C12671) continuation;
            int i = c12671.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12671.label = i - Integer.MIN_VALUE;
            } else {
                c12671 = new C12671(continuation);
            }
        } else {
            c12671 = new C12671(continuation);
        }
        Object obj = c12671.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c12671.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            switch (str2) {
                case "playlists":
                    ky4.Companion.getClass();
                    str3 = "EgeKAQQoAEABagoQAxAEEAoQCRAF";
                    break;
                case "albums":
                    ky4.Companion.getClass();
                    str3 = "EgWKAQIYAWoKEAkQChAFEAMQBA%3D%3D";
                    break;
                case "videos":
                    ky4.Companion.getClass();
                    str3 = "EgWKAQIQAWoKEAkQChAFEAMQBA%3D%3D";
                    break;
                case "artists":
                    ky4.Companion.getClass();
                    str3 = "EgWKAQIgAWoKEAkQChAFEAMQBA%3D%3D";
                    break;
                default:
                    ky4.Companion.getClass();
                    str3 = "EgWKAQIIAWoKEAkQBRAKEAMQBA%3D%3D";
                    break;
            }
            ty4 ty4Var = ty4.f16606a;
            c12671.L$0 = null;
            c12671.L$1 = null;
            c12671.L$2 = null;
            c12671.label = 1;
            objM10207h = ty4Var.m10207h(str, str3, c12671);
            if (objM10207h == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            objM10207h = ((Result) obj).m12282unboximpl();
        }
        if (Result.m12279isFailureimpl(objM10207h)) {
            objM10207h = null;
        }
        xu3 xu3Var = (xu3) objM10207h;
        if (xu3Var == null) {
            return jh2.m6506L(new c93("items", mr0.f10746a), new c93("continuation", null));
        }
        List list = xu3Var.f19197a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            hy4 hy4Var = (hy4) obj2;
            if (!(hy4Var instanceof f44) || !((f44) hy4Var).m3536a()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(INSTANCE.itemToMap((hy4) it.next()));
        }
        return jh2.m6506L(new c93("items", arrayList2), new c93("continuation", xu3Var.f19198b));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ytSearchMore(String str, Continuation<? super Map<String, ? extends Object>> continuation) {
        C12681 c12681;
        Object objM10208i;
        if (continuation instanceof C12681) {
            c12681 = (C12681) continuation;
            int i = c12681.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12681.label = i - Integer.MIN_VALUE;
            } else {
                c12681 = new C12681(continuation);
            }
        } else {
            c12681 = new C12681(continuation);
        }
        Object obj = c12681.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c12681.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ty4 ty4Var = ty4.f16606a;
            c12681.L$0 = null;
            c12681.label = 1;
            objM10208i = ty4Var.m10208i(str, c12681);
            if (objM10208i == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            objM10208i = ((Result) obj).m12282unboximpl();
        }
        if (Result.m12279isFailureimpl(objM10208i)) {
            objM10208i = null;
        }
        xu3 xu3Var = (xu3) objM10208i;
        if (xu3Var == null) {
            return jh2.m6506L(new c93("items", mr0.f10746a), new c93("continuation", null));
        }
        List list = xu3Var.f19197a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            hy4 hy4Var = (hy4) obj2;
            if (!(hy4Var instanceof f44) || !((f44) hy4Var).m3536a()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(INSTANCE.itemToMap((hy4) it.next()));
        }
        return jh2.m6506L(new c93("items", arrayList2), new c93("continuation", xu3Var.f19198b));
    }
}
