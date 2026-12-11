package p000;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.onesignal.common.AndroidUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class eb1 {

    /* JADX INFO: renamed from: a */
    public static final eb1 f4217a = new eb1();

    private eb1() {
    }

    /* JADX INFO: renamed from: a */
    public static db1 m3350a(Activity activity, JSONObject jSONObject) {
        Intent intentM2599i;
        activity.getClass();
        f13 f13Var = new f13(activity, jSONObject);
        Uri uriM3510a = f13Var.m3510a();
        if (uriM3510a == null) {
            intentM2599i = null;
        } else {
            AndroidUtils.f3031a.getClass();
            intentM2599i = AndroidUtils.m2599i(uriM3510a);
        }
        e13.f4021a.getClass();
        return new db1(activity, intentM2599i, e13.m3268a(f13Var.f4732a) && f13Var.m3510a() == null);
    }
}
