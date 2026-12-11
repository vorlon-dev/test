package p000;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ku1 extends z80 {

    /* JADX INFO: renamed from: a */
    public uu1 f9463a;

    /* JADX INFO: renamed from: b */
    public Iterator f9464b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f9465c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ uu1 f9466d;

    /* JADX INFO: renamed from: e */
    public int f9467e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku1(uu1 uu1Var, Continuation<? super ku1> continuation) {
        super(continuation);
        this.f9466d = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f9465c = obj;
        this.f9467e |= Integer.MIN_VALUE;
        return this.f9466d.m10448C(this);
    }
}
