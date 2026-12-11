package p000;

import android.app.Activity;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gy2 extends z80 {

    /* JADX INFO: renamed from: a */
    public hy2 f6235a;

    /* JADX INFO: renamed from: b */
    public Activity f6236b;

    /* JADX INFO: renamed from: c */
    public JSONObject f6237c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f6238d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ hy2 f6239e;

    /* JADX INFO: renamed from: f */
    public int f6240f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy2(hy2 hy2Var, Continuation<? super gy2> continuation) {
        super(continuation);
        this.f6239e = hy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f6238d = obj;
        this.f6240f |= Integer.MIN_VALUE;
        return this.f6239e.m4747b(null, null, this);
    }
}
