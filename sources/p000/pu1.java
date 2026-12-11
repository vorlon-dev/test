package p000;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pu1 extends z80 {

    /* JADX INFO: renamed from: a */
    public uu1 f13685a;

    /* JADX INFO: renamed from: b */
    public Iterator f13686b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f13687c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ uu1 f13688d;

    /* JADX INFO: renamed from: e */
    public int f13689e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu1(uu1 uu1Var, Continuation<? super pu1> continuation) {
        super(continuation);
        this.f13688d = uu1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f13687c = obj;
        this.f13689e |= Integer.MIN_VALUE;
        return uu1.m10444w(this.f13688d, null, null, this);
    }
}
