package io.ktor.http.cio;

import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2561ne;
import p000.ba1;
import p000.kh0;
import p000.mp3;
import p000.or0;
import p000.qw3;
import p000.sw3;
import p000.tw3;
import p000.vc4;
import p000.xo0;
import p000.yo0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class HttpHeadersMap {
    private final CharArrayBuilder builder;
    private int headerCapacity;
    private HeadersData headersData;
    private int size;

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpHeadersMap$getAll$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.cio.HttpHeadersMap$getAll$1", m6770f = "HttpHeadersMap.kt", m6771l = {90}, m6772m = "invokeSuspend")
    public static final class C19681 extends mp3 implements ba1 {
        final /* synthetic */ String $name;
        int I$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19681(String str, Continuation<? super C19681> continuation) {
            super(2, continuation);
            this.$name = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19681 c19681 = HttpHeadersMap.this.new C19681(this.$name, continuation);
            c19681.L$0 = obj;
            return c19681;
        }

        @Override // p000.ba1
        public final Object invoke(sw3 sw3Var, Continuation<? super Unit> continuation) {
            return ((C19681) create(sw3Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0051  */
        /* JADX WARN: Code duplicated, block: B:19:0x006d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x007f A[LOOP:0: B:13:0x0043->B:23:0x007f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:26:0x005d A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006b -> B:20:0x006e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p000.AbstractC2620on
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 0
                r3 = -1
                r4 = 1
                if (r1 == 0) goto L1d
                if (r1 != r4) goto L17
                int r1 = r7.I$0
                java.lang.Object r2 = r7.L$0
                sw3 r2 = (p000.sw3) r2
                kotlin.AbstractC2425a.m6890b(r8)
                goto L6e
            L17:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r7)
                return r2
            L1d:
                kotlin.AbstractC2425a.m6890b(r8)
                java.lang.Object r8 = r7.L$0
                sw3 r8 = (p000.sw3) r8
                io.ktor.http.cio.HttpHeadersMap r1 = io.ktor.http.cio.HttpHeadersMap.this
                int r1 = r1.getSize()
                if (r1 != 0) goto L2f
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L2f:
                java.lang.String r1 = r7.$name
                r5 = 3
                r6 = 0
                int r1 = io.ktor.http.cio.internals.CharsKt.hashCodeLowerCase$default(r1, r6, r6, r5, r2)
                int r1 = java.lang.Math.abs(r1)
                io.ktor.http.cio.HttpHeadersMap r2 = io.ktor.http.cio.HttpHeadersMap.this
                int r2 = io.ktor.http.cio.HttpHeadersMap.access$getHeaderCapacity$p(r2)
                int r1 = r1 % r2
                r2 = r8
            L43:
                io.ktor.http.cio.HttpHeadersMap r8 = io.ktor.http.cio.HttpHeadersMap.this
                io.ktor.http.cio.HeadersData r8 = io.ktor.http.cio.HttpHeadersMap.access$getHeadersData$p(r8)
                int r5 = r1 * 6
                int r8 = r8.m5645at(r5)
                if (r8 == r3) goto L87
                io.ktor.http.cio.HttpHeadersMap r8 = io.ktor.http.cio.HttpHeadersMap.this
                java.lang.String r6 = r7.$name
                boolean r8 = io.ktor.http.cio.HttpHeadersMap.access$headerHasName(r8, r6, r5)
                io.ktor.http.cio.HttpHeadersMap r6 = io.ktor.http.cio.HttpHeadersMap.this
                if (r8 == 0) goto L7f
                java.lang.CharSequence r8 = r6.valueAtOffset(r5)
                r7.L$0 = r2
                r7.I$0 = r1
                r7.label = r4
                java.lang.Object r8 = r2.mo9686b(r8, r7)
                if (r8 != r0) goto L6e
                return r0
            L6e:
                io.ktor.http.cio.HttpHeadersMap r8 = io.ktor.http.cio.HttpHeadersMap.this
                io.ktor.http.cio.HeadersData r8 = io.ktor.http.cio.HttpHeadersMap.access$getHeadersData$p(r8)
                int r1 = r1 * 6
                int r1 = r1 + 5
                int r1 = r8.m5645at(r1)
                if (r1 == r3) goto L87
                goto L43
            L7f:
                int r1 = r1 + 1
                int r8 = io.ktor.http.cio.HttpHeadersMap.access$getHeaderCapacity$p(r6)
                int r1 = r1 % r8
                goto L43
            L87:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HttpHeadersMap.C19681.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public HttpHeadersMap(CharArrayBuilder charArrayBuilder) {
        charArrayBuilder.getClass();
        this.builder = charArrayBuilder;
        this.headersData = (HeadersData) HttpHeadersMapKt.HeadersDataPool.borrow();
    }

    public static /* synthetic */ int find$default(HttpHeadersMap httpHeadersMap, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return httpHeadersMap.find(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean headerHasName(CharSequence charSequence, int i) {
        return CharsKt.equalsLowerCase(this.builder, this.headersData.m5645at(i + 1), this.headersData.m5645at(i + 2), charSequence);
    }

    private final int idxToOffset(int i) {
        qw3 qw3VarMo3572b;
        if (i < 0) {
            C0522cg.m1952l("Failed requirement.");
            return 0;
        }
        if (i >= this.size) {
            C0522cg.m1952l("Failed requirement.");
            return 0;
        }
        qw3 qw3VarOffsets = offsets();
        int i2 = i + 1;
        qw3VarOffsets.getClass();
        if (i2 < 0) {
            C0522cg.m1951k(vc4.m10662o(i2, "Requested element count ", " is less than zero."));
            return 0;
        }
        if (i2 == 0) {
            qw3VarMo3572b = or0.f12860a;
        } else {
            qw3VarMo3572b = qw3VarOffsets instanceof yo0 ? ((yo0) qw3VarOffsets).mo3572b(i2) : new xo0(qw3VarOffsets, i2, 1);
        }
        return ((Number) tw3.m10160S(qw3VarMo3572b)).intValue();
    }

    private final void resize() {
        int i = this.size;
        HeadersData headersData = this.headersData;
        this.size = 0;
        this.headerCapacity = (this.headerCapacity * 2) | 128;
        HeadersData headersData2 = (HeadersData) HttpHeadersMapKt.HeadersDataPool.borrow();
        headersData2.prepare((headersData.arraysCount() * 2) | 1);
        this.headersData = headersData2;
        Iterator it = headersData.headersStarts().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            put(headersData.m5645at(iIntValue + 1), headersData.m5645at(iIntValue + 2), headersData.m5645at(iIntValue + 3), headersData.m5645at(iIntValue + 4));
        }
        HttpHeadersMapKt.HeadersDataPool.recycle(headersData);
        if (i == this.size) {
            return;
        }
        C0522cg.m1952l("Failed requirement.");
    }

    private final boolean thresholdReached() {
        return ((double) this.size) >= ((double) this.headerCapacity) * 0.75d;
    }

    public final int find(String str, int i) {
        str.getClass();
        if (this.size == 0) {
            return -1;
        }
        int iIdxToOffset = idxToOffset(i);
        while (this.headersData.m5645at(iIdxToOffset) != -1) {
            if (headerHasName(str, iIdxToOffset)) {
                return i;
            }
            i++;
            iIdxToOffset = (iIdxToOffset / 6) % this.headerCapacity;
        }
        return -1;
    }

    public final CharSequence get(String str) {
        str.getClass();
        if (this.size == 0) {
            return null;
        }
        int iAbs = Math.abs(CharsKt.hashCodeLowerCase$default(str, 0, 0, 3, null));
        int i = this.headerCapacity;
        while (true) {
            int i2 = iAbs % i;
            int i3 = i2 * 6;
            if (this.headersData.m5645at(i3) == -1) {
                return null;
            }
            if (headerHasName(str, i3)) {
                return valueAtOffset(i3);
            }
            iAbs = i2 + 1;
            i = this.headerCapacity;
        }
    }

    public final qw3 getAll(String str) {
        str.getClass();
        return new C2561ne(new C19681(str, null), 2);
    }

    public final int getSize() {
        return this.size;
    }

    public final CharSequence nameAt(int i) {
        return nameAtOffset(idxToOffset(i));
    }

    public final CharSequence nameAtOffset(int i) {
        return this.builder.subSequence(this.headersData.m5645at(i + 1), this.headersData.m5645at(i + 2));
    }

    public final qw3 offsets() {
        return this.headersData.headersStarts();
    }

    public final void put(int i, int i2, int i3, int i4) {
        int i5;
        if (thresholdReached()) {
            resize();
        }
        int iAbs = Math.abs(CharsKt.hashCodeLowerCase(this.builder, i, i2));
        CharSequence charSequenceSubSequence = this.builder.subSequence(i, i2);
        int i6 = iAbs % this.headerCapacity;
        int i7 = -1;
        while (true) {
            i5 = i6 * 6;
            if (this.headersData.m5645at(i5) == -1) {
                break;
            }
            if (headerHasName(charSequenceSubSequence, i5)) {
                i7 = i6;
            }
            i6 = (i6 + 1) % this.headerCapacity;
        }
        this.headersData.set(i5, iAbs);
        this.headersData.set(i5 + 1, i);
        this.headersData.set(i5 + 2, i2);
        this.headersData.set(i5 + 3, i3);
        this.headersData.set(i5 + 4, i4);
        this.headersData.set(i5 + 5, -1);
        if (i7 != -1) {
            this.headersData.set((i7 * 6) + 5, i6);
        }
        this.size++;
    }

    public final void release() {
        this.size = 0;
        this.headerCapacity = 0;
        HttpHeadersMapKt.HeadersDataPool.recycle(this.headersData);
        this.headersData = (HeadersData) HttpHeadersMapKt.HeadersDataPool.borrow();
    }

    public String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        HttpHeadersMapKt.dumpTo(this, "", sb);
        return sb.toString();
    }

    public final CharSequence valueAt(int i) {
        return valueAtOffset(idxToOffset(i));
    }

    public final CharSequence valueAtOffset(int i) {
        return this.builder.subSequence(this.headersData.m5645at(i + 3), this.headersData.m5645at(i + 4));
    }

    public final void put(int i, int i2, int i3, int i4, int i5, int i6) {
        put(i3, i4, i5, i6);
    }
}
