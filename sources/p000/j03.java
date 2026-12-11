package p000;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class j03 extends z80 {

    /* JADX INFO: renamed from: a */
    public l03 f8084a;

    /* JADX INFO: renamed from: b */
    public Iterator f8085b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f8086c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ l03 f8087d;

    /* JADX INFO: renamed from: e */
    public int f8088e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j03(l03 l03Var, Continuation<? super j03> continuation) {
        super(continuation);
        this.f8087d = l03Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f8086c = obj;
        this.f8088e |= Integer.MIN_VALUE;
        return this.f8087d.m7016c(null, this);
    }
}
