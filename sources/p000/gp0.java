package p000;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gp0 implements hp0 {

    /* JADX INFO: renamed from: a */
    public Long f6056a;

    @Override // p000.hp0
    public final boolean isSupported() {
        if (this.f6056a == null) {
            try {
                Method declaredMethod = Build.class.getDeclaredMethod("getLong", String.class);
                declaredMethod.setAccessible(true);
                Long l = (Long) declaredMethod.invoke(null, "ro.build.version.oneui");
                l.longValue();
                this.f6056a = l;
            } catch (Exception unused) {
                this.f6056a = -1L;
            }
        }
        return this.f6056a.longValue() >= 40100;
    }
}
