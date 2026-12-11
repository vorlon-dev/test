package io.ktor.http.content;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.hg0;
import p000.kh0;
import p000.pa4;
import p000.vz1;
import p000.x21;
import p000.y21;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MultipartKt {

    /* JADX INFO: renamed from: io.ktor.http.content.MultipartKt$asFlow$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.content.MultipartKt$asFlow$1", m6770f = "Multipart.kt", m6771l = {144, 145}, m6772m = "invokeSuspend")
    public static final class C19811 extends pa4 implements ba1 {
        final /* synthetic */ MultiPartData $this_asFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19811(MultiPartData multiPartData, Continuation<? super C19811> continuation) {
            super(2, continuation);
            this.$this_asFlow = multiPartData;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19811 c19811 = new C19811(this.$this_asFlow, continuation);
            c19811.L$0 = obj;
            return c19811;
        }

        @Override // p000.ba1
        public final Object invoke(y21 y21Var, Continuation<? super Unit> continuation) {
            return ((C19811) create(y21Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003a  */
        /* JADX WARN: Code duplicated, block: B:18:0x0041  */
        /* JADX WARN: Code duplicated, block: B:20:0x0044  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L22;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x004c -> B:7:0x0015). Please report as a decompilation issue!!! */
        @Override // p000.AbstractC2620on
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L17
                java.lang.Object r1 = r5.L$0
                y21 r1 = (p000.y21) r1
                kotlin.AbstractC2425a.m6890b(r6)
            L15:
                r6 = r1
                goto L2d
            L17:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r5)
                r5 = 0
                return r5
            L1e:
                java.lang.Object r1 = r5.L$0
                y21 r1 = (p000.y21) r1
                kotlin.AbstractC2425a.m6890b(r6)
                goto L3d
            L26:
                kotlin.AbstractC2425a.m6890b(r6)
                java.lang.Object r6 = r5.L$0
                y21 r6 = (p000.y21) r6
            L2d:
                io.ktor.http.content.MultiPartData r1 = r5.$this_asFlow
                r5.L$0 = r6
                r5.label = r3
                java.lang.Object r1 = r1.readPart(r5)
                if (r1 != r0) goto L3a
                goto L4e
            L3a:
                r4 = r1
                r1 = r6
                r6 = r4
            L3d:
                io.ktor.http.content.PartData r6 = (io.ktor.http.content.PartData) r6
                if (r6 != 0) goto L44
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L44:
                r5.L$0 = r1
                r5.label = r2
                java.lang.Object r6 = r1.emit(r6, r5)
                if (r6 != r0) goto L15
            L4e:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.content.MultipartKt.C19811.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.content.MultipartKt$readAllParts$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.ktor.http.content.MultipartKt", m6770f = "Multipart.kt", m6771l = {168, 173}, m6772m = "readAllParts")
    public static final class C19821 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C19821(Continuation<? super C19821> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultipartKt.readAllParts(null, this);
        }
    }

    public static final x21 asFlow(MultiPartData multiPartData) {
        multiPartData.getClass();
        return new hg0(new C19811(multiPartData, null), 2);
    }

    public static final Object forEachPart(MultiPartData multiPartData, ba1 ba1Var, Continuation<? super Unit> continuation) {
        Object objCollect = asFlow(multiPartData).collect(new MultipartKt$sam$kotlinx_coroutines_flow_FlowCollector$0(ba1Var), continuation);
        return objCollect == vz1.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (r7 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        if (r7 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006d -> B:27:0x0070). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object readAllParts(io.ktor.http.content.MultiPartData r6, kotlin.coroutines.Continuation<? super java.util.List<? extends io.ktor.http.content.PartData>> r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.http.content.MultipartKt.C19821
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.http.content.MultipartKt$readAllParts$1 r0 = (io.ktor.http.content.MultipartKt.C19821) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.http.content.MultipartKt$readAllParts$1 r0 = new io.ktor.http.content.MultipartKt$readAllParts$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$1
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.Object r2 = r0.L$0
            io.ktor.http.content.MultiPartData r2 = (io.ktor.http.content.MultiPartData) r2
            kotlin.AbstractC2425a.m6890b(r7)
            goto L70
        L34:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            r6 = 0
            return r6
        L3b:
            java.lang.Object r6 = r0.L$0
            io.ktor.http.content.MultiPartData r6 = (io.ktor.http.content.MultiPartData) r6
            kotlin.AbstractC2425a.m6890b(r7)
            goto L51
        L43:
            kotlin.AbstractC2425a.m6890b(r7)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r6.readPart(r0)
            if (r7 != r1) goto L51
            goto L6f
        L51:
            io.ktor.http.content.PartData r7 = (io.ktor.http.content.PartData) r7
            if (r7 != 0) goto L58
            mr0 r6 = p000.mr0.f10746a
            return r6
        L58:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.add(r7)
            r5 = r2
            r2 = r6
            r6 = r5
        L63:
            r0.L$0 = r2
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r7 = r2.readPart(r0)
            if (r7 != r1) goto L70
        L6f:
            return r1
        L70:
            io.ktor.http.content.PartData r7 = (io.ktor.http.content.PartData) r7
            if (r7 != 0) goto L75
            return r6
        L75:
            r6.add(r7)
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.content.MultipartKt.readAllParts(io.ktor.http.content.MultiPartData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
