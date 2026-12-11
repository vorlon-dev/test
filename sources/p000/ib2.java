package p000;

import java.util.ArrayList;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ib2 {

    /* JADX INFO: renamed from: a */
    public final qa0 f7109a;

    /* JADX INFO: renamed from: b */
    public final int f7110b;

    /* JADX INFO: renamed from: c */
    public final int f7111c;

    /* JADX INFO: renamed from: d */
    public final long f7112d;

    /* JADX INFO: renamed from: e */
    public final ba1 f7113e;

    /* JADX INFO: renamed from: f */
    public final fr2 f7114f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f7115g;

    /* JADX INFO: renamed from: h */
    public final fr2 f7116h;

    /* JADX INFO: renamed from: i */
    public final C2972ws f7117i;

    /* JADX INFO: renamed from: ib2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1564a extends pa4 implements ba1 {

        /* JADX INFO: renamed from: a */
        public int f7118a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f7119b;

        public C1564a(Continuation<? super C1564a> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Object obj, Continuation continuation) {
            C1564a c1564a = ib2.this.new C1564a(continuation);
            c1564a.f7119b = obj;
            return c1564a;
        }

        @Override // p000.ba1
        public final Object invoke(Object obj, Object obj2) {
            return ((C1564a) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0035  */
        /* JADX WARN: Code duplicated, block: B:18:0x0047  */
        /* JADX WARN: Code duplicated, block: B:24:0x0055  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0050 -> B:8:0x0018). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:26:0x0018
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        @Override // p000.AbstractC2620on
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r1 = r8.f7118a
                r2 = 0
                ib2 r3 = p000.ib2.this
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L28
                if (r1 == r5) goto L20
                if (r1 != r4) goto L1a
                java.lang.Object r1 = r8.f7119b
                qa0 r1 = (p000.qa0) r1
                kotlin.AbstractC2425a.m6890b(r9)     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L53
            L18:
                r9 = r1
                goto L2f
            L1a:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r8)
                return r2
            L20:
                java.lang.Object r1 = r8.f7119b
                qa0 r1 = (p000.qa0) r1
                kotlin.AbstractC2425a.m6890b(r9)
                goto L48
            L28:
                kotlin.AbstractC2425a.m6890b(r9)
                java.lang.Object r9 = r8.f7119b
                qa0 r9 = (p000.qa0) r9
            L2f:
                boolean r1 = p000.u30.m10249G(r9)
                if (r1 == 0) goto L55
                long r6 = r3.f7112d
                hb2 r1 = new hb2
                r1.<init>(r3, r2)
                r8.f7119b = r9
                r8.f7118a = r5
                java.lang.Object r1 = p000.q65.m9064D(r6, r1, r8)
                if (r1 != r0) goto L47
                goto L52
            L47:
                r1 = r9
            L48:
                r8.f7119b = r1     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L53
                r8.f7118a = r4     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L53
                java.lang.Object r9 = r3.m4895a(r8)     // Catch: java.lang.Exception -> L18 java.util.concurrent.CancellationException -> L53
                if (r9 != r0) goto L18
            L52:
                return r0
            L53:
                r8 = move-exception
                throw r8
            L55:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.ib2.C1564a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ib2(qa0 qa0Var, int i, int i2, long j, ba1 ba1Var) {
        qa0Var.getClass();
        ba1Var.getClass();
        this.f7109a = qa0Var;
        this.f7110b = i;
        this.f7111c = i2;
        this.f7112d = j;
        this.f7113e = ba1Var;
        this.f7114f = new fr2();
        this.f7115g = new ArrayList();
        this.f7116h = new fr2();
        this.f7117i = pd6.m8854a(-1, null, 6);
        ym4.m11704s(qa0Var, null, new C1564a(null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[Catch: all -> 0x008b, TryCatch #1 {all -> 0x008b, blocks: (B:33:0x0080, B:35:0x0088, B:38:0x008d), top: B:57:0x0080, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x008d A[Catch: all -> 0x008b, TRY_LEAVE, TryCatch #1 {all -> 0x008b, blocks: (B:33:0x0080, B:35:0x0088, B:38:0x008d), top: B:57:0x0080, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009e A[Catch: all -> 0x00af, TRY_LEAVE, TryCatch #3 {all -> 0x00af, blocks: (B:40:0x0095, B:42:0x009e, B:51:0x00bf, B:52:0x00c2, B:29:0x006d, B:33:0x0080, B:35:0x0088, B:38:0x008d), top: B:60:0x006d, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ac, code lost:
    
        if (r8.invoke(r2, r0) == r1) goto L44;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4895a(p000.z80 r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ib2.m4895a(z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m4896b(rr0 rr0Var, z80 z80Var) {
        kb2 kb2Var;
        fr2 fr2Var;
        Object obj;
        if (z80Var instanceof kb2) {
            kb2Var = (kb2) z80Var;
            int i = kb2Var.f9079f;
            if ((i & Integer.MIN_VALUE) != 0) {
                kb2Var.f9079f = i - Integer.MIN_VALUE;
            } else {
                kb2Var = new kb2(this, z80Var);
            }
        } else {
            kb2Var = new kb2(this, z80Var);
        }
        Object obj2 = kb2Var.f9077d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = kb2Var.f9079f;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj2);
            kb2Var.f9074a = this;
            kb2Var.f9075b = rr0Var;
            fr2Var = this.f7114f;
            kb2Var.f9076c = fr2Var;
            kb2Var.f9079f = 1;
            if (fr2Var.m3855d(kb2Var) == coroutine_suspended) {
                obj = rr0Var;
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fr2 fr2Var2 = kb2Var.f9076c;
            Object obj3 = kb2Var.f9075b;
            ib2 ib2Var = kb2Var.f9074a;
            AbstractC2425a.m6890b(obj2);
            fr2Var = fr2Var2;
            this = ib2Var;
            obj = obj3;
        }
        try {
            obj = rr0Var;
            ArrayList arrayList = this.f7115g;
            if (arrayList.size() >= this.f7110b) {
                Unit unit = Unit.INSTANCE;
                fr2Var.m3857f(null);
                return unit;
            }
            arrayList.add(obj);
            boolean z = arrayList.size() >= this.f7111c;
            fr2Var.m3857f(null);
            if (z) {
                this.f7117i.mo12216trySendJP2dKIU(Unit.INSTANCE);
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            fr2Var.m3857f(null);
            throw th;
        }
    }
}
