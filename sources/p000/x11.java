package p000;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.zen.music.zenmusic.C1261R;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x11 {

    /* JADX INFO: renamed from: a */
    public final String f18660a;

    /* JADX INFO: renamed from: b */
    public final String f18661b;

    /* JADX INFO: renamed from: c */
    public final String f18662c;

    /* JADX INFO: renamed from: d */
    public final String f18663d;

    /* JADX INFO: renamed from: e */
    public final String f18664e;

    /* JADX INFO: renamed from: f */
    public final String f18665f;

    /* JADX INFO: renamed from: g */
    public final String f18666g;

    /* JADX INFO: renamed from: h */
    public final String f18667h;

    public x11(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = n74.f11013a;
        lh0.m7231n(true ^ (str == null || str.trim().isEmpty()), "ApplicationId must be set.");
        this.f18661b = str;
        this.f18660a = str2;
        this.f18662c = str3;
        this.f18663d = str4;
        this.f18664e = str5;
        this.f18665f = str6;
        this.f18666g = str7;
        this.f18667h = str8;
    }

    /* JADX INFO: renamed from: a */
    public static x11 m11153a(Context context) {
        kx4 kx4Var = new kx4();
        lh0.m7228k(context);
        Resources resources = context.getResources();
        kx4Var.f9527a = resources;
        kx4Var.f9528b = resources.getResourcePackageName(C1261R.string.common_google_play_services_unknown_issue);
        String strM6991j = kx4Var.m6991j("google_app_id");
        if (TextUtils.isEmpty(strM6991j)) {
            return null;
        }
        return new x11(strM6991j, kx4Var.m6991j("google_api_key"), kx4Var.m6991j("firebase_database_url"), kx4Var.m6991j("ga_trackingId"), kx4Var.m6991j("gcm_defaultSenderId"), kx4Var.m6991j("google_storage_bucket"), kx4Var.m6991j("recaptcha_site_key"), kx4Var.m6991j("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x11)) {
            return false;
        }
        x11 x11Var = (x11) obj;
        return Objects.equals(this.f18661b, x11Var.f18661b) && Objects.equals(this.f18660a, x11Var.f18660a) && Objects.equals(this.f18662c, x11Var.f18662c) && Objects.equals(this.f18663d, x11Var.f18663d) && Objects.equals(this.f18664e, x11Var.f18664e) && Objects.equals(this.f18665f, x11Var.f18665f) && Objects.equals(this.f18666g, x11Var.f18666g) && Objects.equals(this.f18667h, x11Var.f18667h);
    }

    public final int hashCode() {
        return Objects.hash(this.f18661b, this.f18660a, this.f18662c, this.f18663d, this.f18664e, this.f18665f, this.f18666g, this.f18667h);
    }

    public final String toString() {
        se3 se3Var = new se3(this);
        se3Var.m9815d(this.f18661b, "applicationId");
        se3Var.m9815d(this.f18660a, "apiKey");
        se3Var.m9815d(this.f18662c, "databaseUrl");
        se3Var.m9815d(this.f18664e, "gcmSenderId");
        se3Var.m9815d(this.f18665f, "storageBucket");
        se3Var.m9815d(this.f18666g, "recaptchaSiteKey");
        se3Var.m9815d(this.f18667h, "projectId");
        return se3Var.toString();
    }
}
