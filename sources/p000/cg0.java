package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class cg0 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2235a;

    /* JADX INFO: renamed from: b */
    public int f2236b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ tg0 f2237c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cg0(tg0 tg0Var, Continuation continuation, int i) {
        super(2, continuation);
        this.f2235a = i;
        this.f2237c = tg0Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        int i = this.f2235a;
        tg0 tg0Var = this.f2237c;
        switch (i) {
            case 0:
                return new cg0(tg0Var, continuation, 0);
            case 1:
                return new cg0(tg0Var, continuation, 1);
            default:
                return new cg0(tg0Var, continuation, 2);
        }
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2235a) {
            case 0:
                return ((cg0) create((y21) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((cg0) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((cg0) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r10 == r7) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a1, code lost:
    
        if (r10.collect(r1, r9) == r0) goto L41;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.cg0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
