package io.ktor.http.cio;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C2561ne;
import p000.ba1;
import p000.kh0;
import p000.mp3;
import p000.qw3;
import p000.sw3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
final class HeadersData {
    private List<int[]> arrays = new ArrayList();

    /* JADX INFO: renamed from: io.ktor.http.cio.HeadersData$headersStarts$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.HeadersData$headersStarts$1", m6770f = "HttpHeadersMap.kt", m6771l = {264}, m6772m = "invokeSuspend")
    public static final class C19671 extends mp3 implements ba1 {
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public C19671(Continuation<? super C19671> continuation) {
            super(2, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19671 c19671 = HeadersData.this.new C19671(continuation);
            c19671.L$0 = obj;
            return c19671;
        }

        @Override // p000.ba1
        public final Object invoke(sw3 sw3Var, Continuation<? super Unit> continuation) {
            return ((C19671) create(sw3Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x003f  */
        /* JADX WARN: Code duplicated, block: B:22:0x007c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003f -> B:12:0x0049). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0053 -> B:21:0x0077). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006d -> B:20:0x0072). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p000.AbstractC2620on
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L27
                if (r1 != r3) goto L20
                int r1 = r9.I$1
                int r4 = r9.I$0
                java.lang.Object r5 = r9.L$2
                int[] r5 = (int[]) r5
                java.lang.Object r6 = r9.L$1
                java.util.Iterator r6 = (java.util.Iterator) r6
                java.lang.Object r7 = r9.L$0
                sw3 r7 = (p000.sw3) r7
                kotlin.AbstractC2425a.m6890b(r10)
                goto L72
            L20:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r9)
                r9 = 0
                return r9
            L27:
                kotlin.AbstractC2425a.m6890b(r10)
                java.lang.Object r10 = r9.L$0
                sw3 r10 = (p000.sw3) r10
                io.ktor.http.cio.HeadersData r1 = io.ktor.http.cio.HeadersData.this
                java.util.List r1 = io.ktor.http.cio.HeadersData.access$getArrays$p(r1)
                java.util.Iterator r1 = r1.iterator()
                r4 = r2
            L39:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L7f
                java.lang.Object r5 = r1.next()
                int[] r5 = (int[]) r5
                r6 = r5
                r5 = r4
                r4 = r1
                r1 = r2
            L49:
                int r7 = r6.length
                if (r1 >= r7) goto L7c
                io.ktor.http.cio.HeadersData r7 = io.ktor.http.cio.HeadersData.this
                int r7 = r7.m5645at(r5)
                r8 = -1
                if (r7 == r8) goto L77
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r5)
                r9.L$0 = r10
                r9.L$1 = r4
                r9.L$2 = r6
                r9.I$0 = r5
                r9.I$1 = r1
                r9.label = r3
                java.lang.Object r7 = r10.mo9686b(r7, r9)
                if (r7 != r0) goto L6d
                return r0
            L6d:
                r7 = r6
                r6 = r4
                r4 = r5
                r5 = r7
                r7 = r10
            L72:
                r10 = r5
                r5 = r4
                r4 = r6
                r6 = r10
                r10 = r7
            L77:
                int r1 = r1 + 6
                int r5 = r5 + 6
                goto L49
            L7c:
                r1 = r4
                r4 = r5
                goto L39
            L7f:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HeadersData.C19671.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final int arraysCount() {
        return this.arrays.size();
    }

    /* JADX INFO: renamed from: at */
    public final int m5645at(int i) {
        return this.arrays.get(i / 768)[i % 768];
    }

    public final qw3 headersStarts() {
        return new C2561ne(new C19671(null), 2);
    }

    public final void prepare(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.arrays.add((int[]) HttpHeadersMapKt.IntArrayPool.borrow());
        }
    }

    public final void release() {
        Iterator<int[]> it = this.arrays.iterator();
        while (it.hasNext()) {
            HttpHeadersMapKt.IntArrayPool.recycle(it.next());
        }
        this.arrays.clear();
    }

    public final void set(int i, int i2) {
        this.arrays.get(i / 768)[i % 768] = i2;
    }
}
