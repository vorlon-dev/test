package p000;

import com.google.android.gms.location.LocationListener;
import com.huawei.hms.location.LocationCallback;
import com.onesignal.common.AndroidUtils;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ab2 {

    /* JADX INFO: renamed from: a */
    public static final ab2 f188a = new ab2();

    private ab2() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m309a() {
        try {
            return AndroidUtils.f3031a.opaqueHasClass(LocationListener.class);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m310b() {
        try {
            return AndroidUtils.f3031a.opaqueHasClass(LocationCallback.class);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }
}
