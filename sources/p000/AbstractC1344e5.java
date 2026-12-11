package p000;

import android.util.Log;
import java.util.logging.Level;

/* JADX INFO: renamed from: e5 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1344e5 {

    /* JADX INFO: renamed from: a */
    public String f4074a;

    public AbstractC1344e5(String str) {
        this.f4074a = str;
    }

    /* JADX INFO: renamed from: a */
    public String mo3306a() {
        return this.f4074a;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo210b(Level level);

    /* JADX INFO: renamed from: c */
    public abstract void mo211c(yd6 yd6Var);

    /* JADX INFO: renamed from: d */
    public void mo3307d(RuntimeException runtimeException, yd6 yd6Var) {
        Log.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }
}
