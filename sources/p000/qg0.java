package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qg0 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14133a = 0;

    /* JADX INFO: renamed from: b */
    public int f14134b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14135c;

    /* JADX INFO: renamed from: d */
    public Object f14136d;

    /* JADX INFO: renamed from: e */
    public Object f14137e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f14138f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg0(cx1 cx1Var, vy4 vy4Var, String str, Integer num, Continuation continuation) {
        super(1, continuation);
        this.f14136d = cx1Var;
        this.f14137e = vy4Var;
        this.f14135c = str;
        this.f14138f = num;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        int i = this.f14133a;
        Object obj = this.f14138f;
        Object obj2 = this.f14135c;
        switch (i) {
            case 0:
                return new qg0((bm3) this.f14137e, (tg0) obj2, (zl3) obj, continuation);
            case 1:
                return new qg0((tg0) obj2, (fa0) this.f14137e, (ba1) obj, continuation);
            case 2:
                return new qg0((rz0) obj2, obj, continuation);
            default:
                return new qg0((cx1) this.f14136d, (vy4) this.f14137e, (String) obj2, (Integer) obj, continuation);
        }
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f14133a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((qg0) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0172  */
    /* JADX WARN: Code duplicated, block: B:73:0x0177  */
    /* JADX WARN: Code duplicated, block: B:76:0x017c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0184  */
    /* JADX WARN: Code duplicated, block: B:82:0x0192  */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0205, code lost:
    
        if (r14 == r8) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x018c, code lost:
    
        if (r4.m10023j(r14, true, r13) == r0) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.qg0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg0(rz0 rz0Var, Object obj, Continuation continuation) {
        super(1, continuation);
        this.f14135c = rz0Var;
        this.f14138f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg0(tg0 tg0Var, fa0 fa0Var, ba1 ba1Var, Continuation continuation) {
        super(1, continuation);
        this.f14135c = tg0Var;
        this.f14137e = fa0Var;
        this.f14138f = ba1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg0(bm3 bm3Var, tg0 tg0Var, zl3 zl3Var, Continuation continuation) {
        super(1, continuation);
        this.f14137e = bm3Var;
        this.f14135c = tg0Var;
        this.f14138f = zl3Var;
    }
}
