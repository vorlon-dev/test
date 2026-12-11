package p000;

import android.content.Context;
import android.util.TypedValue;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kq0 {

    /* JADX INFO: renamed from: f */
    public static final int f9400f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a */
    public final boolean f9401a;

    /* JADX INFO: renamed from: b */
    public final int f9402b;

    /* JADX INFO: renamed from: c */
    public final int f9403c;

    /* JADX INFO: renamed from: d */
    public final int f9404d;

    /* JADX INFO: renamed from: e */
    public final float f9405e;

    public kq0(Context context) {
        int color;
        int color2;
        int color3 = 0;
        boolean zM11652o = yk3.m11652o(context, C1261R.attr.elevationOverlayEnabled, false);
        TypedValue typedValueM11651n = yk3.m11651n(context, C1261R.attr.elevationOverlayColor);
        if (typedValueM11651n != null) {
            int i = typedValueM11651n.resourceId;
            color = i != 0 ? context.getColor(i) : typedValueM11651n.data;
        } else {
            color = 0;
        }
        TypedValue typedValueM11651n2 = yk3.m11651n(context, C1261R.attr.elevationOverlayAccentColor);
        if (typedValueM11651n2 != null) {
            int i2 = typedValueM11651n2.resourceId;
            color2 = i2 != 0 ? context.getColor(i2) : typedValueM11651n2.data;
        } else {
            color2 = 0;
        }
        TypedValue typedValueM11651n3 = yk3.m11651n(context, C1261R.attr.colorSurface);
        if (typedValueM11651n3 != null) {
            int i3 = typedValueM11651n3.resourceId;
            color3 = i3 != 0 ? context.getColor(i3) : typedValueM11651n3.data;
        }
        float f = context.getResources().getDisplayMetrics().density;
        this.f9401a = zM11652o;
        this.f9402b = color;
        this.f9403c = color2;
        this.f9404d = color3;
        this.f9405e = f;
    }
}
