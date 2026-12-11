package p000;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ka2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public yl3 f9043a;

    /* JADX INFO: renamed from: b */
    public int f9044b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ na2 f9045c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ yl3 f9046d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka2(na2 na2Var, yl3 yl3Var, Continuation<? super ka2> continuation) {
        super(2, continuation);
        this.f9045c = na2Var;
        this.f9046d = yl3Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new ka2(this.f9045c, this.f9046d, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((ka2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0090, code lost:
    
        if (p000.na2.m7708d(r2, r17) == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0128, code lost:
    
        if (r0 == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0155, code lost:
    
        if (r0 == r1) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x016b, code lost:
    
        if (p000.na2.m7708d(r2, r17) == r1) goto L73;
     */
    @Override // p000.AbstractC2620on
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ka2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
