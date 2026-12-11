package p000;

import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qc2 extends z80 {

    /* JADX INFO: renamed from: a */
    public oc2 f14068a;

    /* JADX INFO: renamed from: b */
    public List f14069b;

    /* JADX INFO: renamed from: c */
    public d73 f14070c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f14071d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ oc2 f14072e;

    /* JADX INFO: renamed from: f */
    public int f14073f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc2(oc2 oc2Var, Continuation<? super qc2> continuation) {
        super(continuation);
        this.f14072e = oc2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f14071d = obj;
        this.f14073f |= Integer.MIN_VALUE;
        return oc2.m8029c(this.f14072e, null, this);
    }
}
