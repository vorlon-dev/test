package p000;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sn3 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public int f15599a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ tn3 f15600b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f15601c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2131iv f15602d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ dg0 f15603e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn3(tn3 tn3Var, Map map, C2131iv c2131iv, dg0 dg0Var, Continuation continuation) {
        super(2, continuation);
        this.f15600b = tn3Var;
        this.f15601c = map;
        this.f15602d = c2131iv;
        this.f15603e = dg0Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new sn3(this.f15600b, this.f15601c, this.f15602d, this.f15603e, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((sn3) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c1, code lost:
    
        if (r2.invoke(r9, r8) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d4, code lost:
    
        if (r2.invoke(r1, r8) == r0) goto L36;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.sn3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
