package p000;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class li2 extends gi2 {

    /* JADX INFO: renamed from: a */
    public final MeasurementManager f9958a;

    public li2(MeasurementManager measurementManager) {
        this.f9958a = measurementManager;
    }

    /* JADX INFO: renamed from: c */
    public static Object m7243c(li2 li2Var, Continuation<? super Integer> continuation) {
        C2891uv c2891uv = new C2891uv(1, uz1.intercepted(continuation));
        c2891uv.m10478r();
        li2Var.f9958a.getMeasurementApiStatus(new ExecutorC2605od(1), new m90(c2891uv));
        Object objM10477q = c2891uv.m10477q();
        if (objM10477q == vz1.getCOROUTINE_SUSPENDED()) {
            continuation.getClass();
        }
        return objM10477q;
    }

    /* JADX INFO: renamed from: d */
    public static Object m7244d(li2 li2Var, Uri uri, Continuation<? super Unit> continuation) {
        C2891uv c2891uv = new C2891uv(1, uz1.intercepted(continuation));
        c2891uv.m10478r();
        li2Var.f9958a.registerTrigger(uri, new ExecutorC2605od(1), new m90(c2891uv));
        Object objM10477q = c2891uv.m10477q();
        if (objM10477q == vz1.getCOROUTINE_SUSPENDED()) {
            continuation.getClass();
        }
        return objM10477q == vz1.getCOROUTINE_SUSPENDED() ? objM10477q : Unit.INSTANCE;
    }

    @Override // p000.gi2
    /* JADX INFO: renamed from: a */
    public Object mo4185a(Continuation<? super Integer> continuation) {
        return m7243c(this, continuation);
    }

    @Override // p000.gi2
    /* JADX INFO: renamed from: b */
    public Object mo4186b(Uri uri, Continuation<? super Unit> continuation) {
        return m7244d(this, uri, continuation);
    }
}
