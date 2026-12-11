package p000;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class o73 extends z80 {

    /* JADX INFO: renamed from: a */
    public r73 f11646a;

    /* JADX INFO: renamed from: b */
    public Iterator f11647b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f11648c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ r73 f11649d;

    /* JADX INFO: renamed from: e */
    public int f11650e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o73(r73 r73Var, Continuation<? super o73> continuation) {
        super(continuation);
        this.f11649d = r73Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11648c = obj;
        this.f11650e |= Integer.MIN_VALUE;
        return r73.m9471a(this.f11649d, this);
    }
}
