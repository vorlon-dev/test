package p000;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q51 {

    /* JADX INFO: renamed from: a */
    public final Uri f13851a;

    /* JADX INFO: renamed from: b */
    public final int f13852b;

    /* JADX INFO: renamed from: c */
    public final int f13853c;

    /* JADX INFO: renamed from: d */
    public final boolean f13854d;

    /* JADX INFO: renamed from: e */
    public final String f13855e;

    /* JADX INFO: renamed from: f */
    public final int f13856f;

    public q51(String str, String str2) {
        this.f13851a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f13852b = 0;
        this.f13853c = 400;
        this.f13854d = false;
        this.f13855e = str2;
        this.f13856f = 0;
    }

    public q51(Uri uri, int i, int i2, boolean z, String str, int i3) {
        uri.getClass();
        this.f13851a = uri;
        this.f13852b = i;
        this.f13853c = i2;
        this.f13854d = z;
        this.f13855e = str;
        this.f13856f = i3;
    }
}
