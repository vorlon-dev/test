package p000;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tz2 extends z80 {

    /* JADX INFO: renamed from: a */
    public ArrayList f16632a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f16633b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ yy2 f16634c;

    /* JADX INFO: renamed from: d */
    public int f16635d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz2(yy2 yy2Var, Continuation<? super tz2> continuation) {
        super(continuation);
        this.f16634c = yy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f16633b = obj;
        this.f16635d |= Integer.MIN_VALUE;
        return this.f16634c.m11813g(null, this);
    }
}
