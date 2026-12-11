package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.WorkerParameters;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p000.b04;
import p000.i70;
import p000.k61;
import p000.v82;
import p000.xc2;
import p000.zw4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ConstraintTrackingWorker extends v82 implements zw4 {

    /* JADX INFO: renamed from: e */
    public final WorkerParameters f1017e;

    /* JADX INFO: renamed from: f */
    public final Object f1018f;

    /* JADX INFO: renamed from: v */
    public volatile boolean f1019v;

    /* JADX INFO: renamed from: w */
    public final b04 f1020w;

    /* JADX INFO: renamed from: x */
    public v82 f1021x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f1017e = workerParameters;
        this.f1018f = new Object();
        this.f1020w = new b04();
    }

    @Override // p000.zw4
    /* JADX INFO: renamed from: b */
    public final void mo1187b(ArrayList arrayList) {
        arrayList.getClass();
        xc2.m11246h().m11249c(i70.f7020a, "Constraints changed for " + arrayList);
        synchronized (this.f1018f) {
            this.f1019v = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // p000.v82
    /* JADX INFO: renamed from: c */
    public final void mo1168c() {
        v82 v82Var = this.f1021x;
        if (v82Var == null || v82Var.f17531c) {
            return;
        }
        v82Var.m10617f();
    }

    @Override // p000.v82
    /* JADX INFO: renamed from: d */
    public final b04 mo1169d() {
        this.f17530b.f994d.execute(new k61(this, 16));
        b04 b04Var = this.f1020w;
        b04Var.getClass();
        return b04Var;
    }

    @Override // p000.zw4
    /* JADX INFO: renamed from: e */
    public final void mo1188e(List list) {
    }
}
