package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yu1 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f20022a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ dt1 f20023b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ at1 f20024c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ uu1 f20025d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu1(dt1 dt1Var, at1 at1Var, uu1 uu1Var, Continuation<? super yu1> continuation) {
        super(1, continuation);
        this.f20023b = dt1Var;
        this.f20024c = at1Var;
        this.f20025d = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new yu1(this.f20023b, this.f20024c, this.f20025d, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((yu1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092 A[Catch: all -> 0x007e, TryCatch #0 {all -> 0x007e, blocks: (B:35:0x008a, B:37:0x0092, B:40:0x0097, B:43:0x009f, B:46:0x00a6, B:47:0x00ae, B:48:0x00b2), top: B:60:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ee, code lost:
    
        if (p000.uu1.m10444w(r7, r14, r1, r13) == r0) goto L56;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.yu1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
