package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.zen.music.zenmusic.C1261R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yo3 {

    /* JADX INFO: renamed from: g */
    public static yo3 f19888g;

    /* JADX INFO: renamed from: a */
    public WeakHashMap f19890a;

    /* JADX INFO: renamed from: b */
    public final WeakHashMap f19891b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c */
    public TypedValue f19892c;

    /* JADX INFO: renamed from: d */
    public boolean f19893d;

    /* JADX INFO: renamed from: e */
    public C0017ab f19894e;

    /* JADX INFO: renamed from: f */
    public static final PorterDuff.Mode f19887f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h */
    public static final xo3 f19889h = new xo3(6);

    /* JADX INFO: renamed from: c */
    public static synchronized yo3 m11724c() {
        try {
            if (f19888g == null) {
                f19888g = new yo3();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f19888g;
    }

    /* JADX INFO: renamed from: f */
    public static synchronized PorterDuffColorFilter m11725f(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        xo3 xo3Var = f19889h;
        xo3Var.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) xo3Var.m346b(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    /* JADX INFO: renamed from: a */
    public final void m11726a(Context context, int i, ColorStateList colorStateList) {
        if (this.f19890a == null) {
            this.f19890a = new WeakHashMap();
        }
        n44 n44Var = (n44) this.f19890a.get(context);
        if (n44Var == null) {
            n44Var = new n44();
            this.f19890a.put(context, n44Var);
        }
        int i2 = n44Var.f10970c;
        if (i2 != 0 && i <= n44Var.f10968a[i2 - 1]) {
            n44Var.m7650a(i, colorStateList);
            return;
        }
        if (i2 >= n44Var.f10968a.length) {
            int i3 = (i2 + 1) * 4;
            for (int i4 = 4; i4 < 32; i4++) {
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
            }
            int i6 = i3 / 4;
            n44Var.f10968a = Arrays.copyOf(n44Var.f10968a, i6);
            n44Var.f10969b = Arrays.copyOf(n44Var.f10969b, i6);
        }
        n44Var.f10968a[i2] = i;
        n44Var.f10969b[i2] = colorStateList;
        n44Var.f10970c = i2 + 1;
    }

    /* JADX INFO: renamed from: b */
    public final Drawable m11727b(Context context, int i) {
        LayerDrawable layerDrawableM288c;
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        if (this.f19892c == null) {
            this.f19892c = new TypedValue();
        }
        TypedValue typedValue = this.f19892c;
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            we2 we2Var = (we2) this.f19891b.get(context);
            layerDrawableM288c = null;
            if (we2Var != null && (weakReference = (WeakReference) we2Var.m11001c(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    int iM4990i = im4.m4990i(we2Var.f18272b, we2Var.f18274d, j);
                    if (iM4990i >= 0) {
                        Object[] objArr = we2Var.f18273c;
                        Object obj = objArr[iM4990i];
                        Object obj2 = lh0.f9938e;
                        if (obj != obj2) {
                            objArr[iM4990i] = obj2;
                            we2Var.f18271a = true;
                        }
                    }
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.f19894e != null) {
            if (i == C1261R.drawable.abc_cab_background_top_material) {
                layerDrawableM288c = new LayerDrawable(new Drawable[]{m11728d(context, C1261R.drawable.abc_cab_background_internal_bg), m11728d(context, 2131165235)});
            } else if (i == C1261R.drawable.abc_ratingbar_material) {
                layerDrawableM288c = C0017ab.m288c(this, context, C1261R.dimen.abc_star_big);
            } else if (i == C1261R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableM288c = C0017ab.m288c(this, context, C1261R.dimen.abc_star_medium);
            } else if (i == C1261R.drawable.abc_ratingbar_small_material) {
                layerDrawableM288c = C0017ab.m288c(this, context, C1261R.dimen.abc_star_small);
            }
        }
        if (layerDrawableM288c == null) {
            return layerDrawableM288c;
        }
        layerDrawableM288c.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableM288c.getConstantState();
                if (constantState2 == null) {
                    return layerDrawableM288c;
                }
                we2 we2Var2 = (we2) this.f19891b.get(context);
                if (we2Var2 == null) {
                    we2Var2 = new we2();
                    this.f19891b.put(context, we2Var2);
                }
                we2Var2.m11003e(j, new WeakReference(constantState2));
                return layerDrawableM288c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Drawable m11728d(Context context, int i) {
        return m11729e(context, i, false);
    }

    /* JADX INFO: renamed from: e */
    public final synchronized Drawable m11729e(Context context, int i, boolean z) {
        Drawable drawableM11727b;
        try {
            if (!this.f19893d) {
                this.f19893d = true;
                Drawable drawableM11728d = m11728d(context, C1261R.drawable.abc_vector_test);
                if (drawableM11728d == null || (!(drawableM11728d instanceof br4) && !"android.graphics.drawable.VectorDrawable".equals(drawableM11728d.getClass().getName()))) {
                    this.f19893d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableM11727b = m11727b(context, i);
            if (drawableM11727b == null) {
                drawableM11727b = context.getDrawable(i);
            }
            if (drawableM11727b != null) {
                drawableM11727b = m11731h(context, i, z, drawableM11727b);
            }
            if (drawableM11727b != null) {
                oo0.m8552a(drawableM11727b);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableM11727b;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized ColorStateList m11730g(Context context, int i) {
        ColorStateList colorStateList;
        n44 n44Var;
        Object obj;
        WeakHashMap weakHashMap = this.f19890a;
        ColorStateList colorStateListM290d = null;
        if (weakHashMap == null || (n44Var = (n44) weakHashMap.get(context)) == null) {
            colorStateList = null;
        } else {
            int iM4989h = im4.m4989h(n44Var.f10970c, i, n44Var.f10968a);
            if (iM4989h < 0 || (obj = n44Var.f10969b[iM4989h]) == g36.f5583c) {
                obj = null;
            }
            colorStateList = (ColorStateList) obj;
        }
        if (colorStateList == null) {
            C0017ab c0017ab = this.f19894e;
            if (c0017ab != null) {
                colorStateListM290d = c0017ab.m290d(context, i);
            }
            if (colorStateListM290d != null) {
                m11726a(context, i, colorStateListM290d);
            }
            colorStateList = colorStateListM290d;
        }
        return colorStateList;
    }

    /* JADX INFO: renamed from: h */
    public final Drawable m11731h(Context context, int i, boolean z, Drawable drawable) {
        boolean z2;
        int iRound;
        PorterDuffColorFilter porterDuffColorFilterM11725f;
        ColorStateList colorStateListM11730g = m11730g(context, i);
        PorterDuff.Mode mode = null;
        if (colorStateListM11730g != null) {
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setTintList(colorStateListM11730g);
            if (this.f19894e != null && i == C1261R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate.setTintMode(mode);
            }
            return drawableMutate;
        }
        C0017ab c0017ab = this.f19894e;
        int i2 = C1261R.attr.colorControlNormal;
        if (c0017ab != null) {
            if (i == C1261R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int iM11957c = zc4.m11957c(context, C1261R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C0471bb.f1415b;
                C0017ab.m289f(drawableFindDrawableByLayerId, iM11957c, mode2);
                C0017ab.m289f(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), zc4.m11957c(context, C1261R.attr.colorControlNormal), mode2);
                C0017ab.m289f(layerDrawable.findDrawableByLayerId(R.id.progress), zc4.m11957c(context, C1261R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == C1261R.drawable.abc_ratingbar_material || i == C1261R.drawable.abc_ratingbar_indicator_material || i == C1261R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.background);
                int iM11956b = zc4.m11956b(context, C1261R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C0471bb.f1415b;
                C0017ab.m289f(drawableFindDrawableByLayerId2, iM11956b, mode3);
                C0017ab.m289f(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), zc4.m11957c(context, C1261R.attr.colorControlActivated), mode3);
                C0017ab.m289f(layerDrawable2.findDrawableByLayerId(R.id.progress), zc4.m11957c(context, C1261R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        C0017ab c0017ab2 = this.f19894e;
        boolean z3 = false;
        if (c0017ab2 != null) {
            PorterDuff.Mode mode4 = C0471bb.f1415b;
            if (C0017ab.m286a(i, (int[]) c0017ab2.f179a)) {
                z2 = true;
                iRound = -1;
            } else {
                if (C0017ab.m286a(i, (int[]) c0017ab2.f181c)) {
                    i2 = C1261R.attr.colorControlActivated;
                } else {
                    boolean zM286a = C0017ab.m286a(i, (int[]) c0017ab2.f182d);
                    i2 = R.attr.colorBackground;
                    if (zM286a) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == 2131165255) {
                        iRound = Math.round(40.8f);
                        i2 = R.attr.colorForeground;
                        z2 = true;
                    } else {
                        if (i != C1261R.drawable.abc_dialog_material_background) {
                            z2 = false;
                            i2 = 0;
                        }
                        iRound = -1;
                    }
                }
                z2 = true;
                iRound = -1;
            }
            if (z2) {
                Drawable drawableMutate2 = drawable.mutate();
                int iM11957c2 = zc4.m11957c(context, i2);
                synchronized (C0471bb.class) {
                    porterDuffColorFilterM11725f = m11725f(iM11957c2, mode4);
                }
                drawableMutate2.setColorFilter(porterDuffColorFilterM11725f);
                if (iRound != -1) {
                    drawableMutate2.setAlpha(iRound);
                }
                z3 = true;
            }
        }
        if (z3 || !z) {
            return drawable;
        }
        return null;
    }
}
