package p000;

import android.content.ComponentName;
import android.content.Context;
import android.util.Log;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x83 {

    /* JADX INFO: renamed from: a */
    public static final String f18792a = xc2.m11247j("PackageManagerHelper");

    /* JADX INFO: renamed from: a */
    public static void m11186a(Context context, Class cls, boolean z) {
        String str = f18792a;
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z ? 1 : 2, 1);
            xc2 xc2VarM11246h = xc2.m11246h();
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getName());
            sb.append(ServerSentEventKt.SPACE);
            sb.append(z ? "enabled" : "disabled");
            xc2VarM11246h.m11249c(str, sb.toString());
        } catch (Exception e) {
            xc2 xc2VarM11246h2 = xc2.m11246h();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append("could not be ");
            sb2.append(z ? "enabled" : "disabled");
            String string = sb2.toString();
            if (xc2VarM11246h2.f18893b <= 3) {
                Log.d(str, string, e);
            }
        }
    }
}
