package p000;

import android.os.Build;
import java.util.TimeZone;
import p008j$.time.ZoneId;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ve4 {

    /* JADX INFO: renamed from: a */
    public static final ve4 f17635a = new ve4();

    private ve4() {
    }

    /* JADX INFO: renamed from: a */
    public static String m10677a() {
        if (Build.VERSION.SDK_INT >= 26) {
            String id = ZoneId.systemDefault().getId();
            id.getClass();
            return id;
        }
        String id2 = TimeZone.getDefault().getID();
        id2.getClass();
        return id2;
    }
}
