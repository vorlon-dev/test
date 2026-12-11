package p000;

import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bp4 extends z80 {

    /* JADX INFO: renamed from: a */
    public zo4 f1661a;

    /* JADX INFO: renamed from: b */
    public List f1662b;

    /* JADX INFO: renamed from: c */
    public String f1663c;

    /* JADX INFO: renamed from: d */
    public String f1664d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f1665e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ zo4 f1666f;

    /* JADX INFO: renamed from: v */
    public int f1667v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp4(zo4 zo4Var, Continuation<? super bp4> continuation) {
        super(continuation);
        this.f1666f = zo4Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f1665e = obj;
        this.f1667v |= Integer.MIN_VALUE;
        return this.f1666f.mo1429a(null, this);
    }
}
