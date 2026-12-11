package p000;

import android.content.Context;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y92 implements i04 {
    private static final x92 Companion = new x92();

    /* JADX INFO: renamed from: a */
    public final Bundle f19483a;

    public y92(Context context) {
        context.getClass();
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.f19483a = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override // p000.i04
    /* JADX INFO: renamed from: a */
    public final Boolean mo4757a() {
        Bundle bundle = this.f19483a;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override // p000.i04
    /* JADX INFO: renamed from: b */
    public final ap0 mo4758b() {
        Bundle bundle = this.f19483a;
        if (bundle.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return new ap0(q65.m9061A(bundle.getInt("firebase_sessions_sessions_restart_timeout"), dp0.SECONDS));
        }
        return null;
    }

    @Override // p000.i04
    /* JADX INFO: renamed from: c */
    public final Double mo4759c() {
        Bundle bundle = this.f19483a;
        if (bundle.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }

    @Override // p000.i04
    /* JADX INFO: renamed from: d */
    public final Object mo4760d(Continuation continuation) {
        return Unit.INSTANCE;
    }
}
