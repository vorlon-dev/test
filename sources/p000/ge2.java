package p000;

import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ge2 extends z80 {

    /* JADX INFO: renamed from: a */
    public ce2 f5822a;

    /* JADX INFO: renamed from: b */
    public be2 f5823b;

    /* JADX INFO: renamed from: c */
    public List f5824c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f5825d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ce2 f5826e;

    /* JADX INFO: renamed from: f */
    public int f5827f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge2(ce2 ce2Var, Continuation<? super ge2> continuation) {
        super(continuation);
        this.f5826e = ce2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f5825d = obj;
        this.f5827f |= Integer.MIN_VALUE;
        ce2.C0520a c0520a = ce2.Companion;
        return this.f5826e.m1935e(null, null, this);
    }
}
