package p000;

import android.content.Context;
import android.net.Uri;
import com.onesignal.common.AndroidUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class f13 {

    /* JADX INFO: renamed from: a */
    public final Context f4732a;

    /* JADX INFO: renamed from: b */
    public final JSONObject f4733b;

    public f13(Context context, JSONObject jSONObject) {
        context.getClass();
        jSONObject.getClass();
        this.f4732a = context;
        this.f4733b = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final Uri m3510a() {
        e13.f4021a.getClass();
        Context context = this.f4732a;
        if (!e13.m3268a(context)) {
            return null;
        }
        AndroidUtils.f3031a.getClass();
        if (AndroidUtils.m2592b(context, "com.onesignal.suppressLaunchURLs")) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(this.f4733b.optString("custom"));
        if (!jSONObject.has("u")) {
            return null;
        }
        String strOptString = jSONObject.optString("u");
        if (nz1.m7903b(strOptString, "")) {
            return null;
        }
        strOptString.getClass();
        int length = strOptString.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = nz1.m7911j(strOptString.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return Uri.parse(strOptString.subSequence(i, length + 1).toString());
    }
}
