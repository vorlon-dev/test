package p000;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class e03 extends z80 {

    /* JADX INFO: renamed from: a */
    public d03 f4010a;

    /* JADX INFO: renamed from: b */
    public Iterator f4011b;

    /* JADX INFO: renamed from: c */
    public int f4012c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f4013d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ d03 f4014e;

    /* JADX INFO: renamed from: f */
    public int f4015f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e03(d03 d03Var, Continuation<? super e03> continuation) {
        super(continuation);
        this.f4014e = d03Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f4013d = obj;
        this.f4015f |= Integer.MIN_VALUE;
        return this.f4014e.m2841b(this);
    }
}
