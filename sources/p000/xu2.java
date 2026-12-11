package p000;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xu2 {

    /* JADX INFO: renamed from: a */
    public final Bundle f19189a;

    /* JADX INFO: renamed from: b */
    public IconCompat f19190b;

    /* JADX INFO: renamed from: c */
    public final kn3[] f19191c;

    /* JADX INFO: renamed from: d */
    public final boolean f19192d;

    /* JADX INFO: renamed from: e */
    public final boolean f19193e;

    /* JADX INFO: renamed from: f */
    public final int f19194f;

    /* JADX INFO: renamed from: g */
    public final CharSequence f19195g;

    /* JADX INFO: renamed from: h */
    public final PendingIntent f19196h;

    public xu2(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, kn3[] kn3VarArr) {
        this.f19193e = true;
        this.f19190b = iconCompat;
        if (iconCompat != null) {
            int i = iconCompat.f630a;
            if ((i == -1 ? t93.m9982q(iconCompat.f631b) : i) == 2) {
                this.f19194f = iconCompat.m503e();
            }
        }
        this.f19195g = bv2.m1652b(charSequence);
        this.f19196h = pendingIntent;
        this.f19189a = bundle;
        this.f19191c = kn3VarArr;
        this.f19192d = true;
        this.f19193e = true;
    }

    public xu2(CharSequence charSequence, int i, PendingIntent pendingIntent) {
        this(i != 0 ? IconCompat.m502d(null, "", i) : null, charSequence, pendingIntent, new Bundle(), null);
    }
}
