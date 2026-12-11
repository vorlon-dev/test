package p000;

import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wi1 extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f18363a;

    /* JADX INFO: renamed from: b */
    public String f18364b;

    /* JADX INFO: renamed from: c */
    public String f18365c;

    /* JADX INFO: renamed from: d */
    public JSONObject f18366d;

    /* JADX INFO: renamed from: e */
    public u63 f18367e;

    /* JADX INFO: renamed from: f */
    public int f18368f;

    /* JADX INFO: renamed from: v */
    public /* synthetic */ Object f18369v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ vi1 f18370w;

    /* JADX INFO: renamed from: x */
    public int f18371x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi1(vi1 vi1Var, Continuation<? super wi1> continuation) {
        super(continuation);
        this.f18370w = vi1Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f18369v = obj;
        this.f18371x |= Integer.MIN_VALUE;
        vi1.C2920a c2920a = vi1.Companion;
        return this.f18370w.m10689e(null, null, null, 0, null, this);
    }
}
