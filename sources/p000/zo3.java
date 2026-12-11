package p000;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zo3 {

    /* JADX INFO: renamed from: a */
    public final ColorStateList f20654a;

    /* JADX INFO: renamed from: b */
    public final Configuration f20655b;

    /* JADX INFO: renamed from: c */
    public final int f20656c;

    public zo3(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f20654a = colorStateList;
        this.f20655b = configuration;
        this.f20656c = theme == null ? 0 : theme.hashCode();
    }
}
