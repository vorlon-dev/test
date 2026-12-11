package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class sm4 extends u30 {
    /* JADX INFO: renamed from: A0 */
    public static Font m9877A0(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM9878D0 = m9878D0(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int iM9878D1 = m9878D0(fontStyle, font2.getStyle());
            if (iM9878D1 < iM9878D0) {
                font = font2;
                iM9878D0 = iM9878D1;
            }
        }
        return font;
    }

    /* JADX INFO: renamed from: D0 */
    public static int m9878D0(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    /* JADX INFO: renamed from: B0 */
    public final FontFamily m9879B0(q51[] q51VarArr, ContentResolver contentResolver) {
        Font fontBuild;
        FontFamily.Builder builder = null;
        for (q51 q51Var : q51VarArr) {
            if (Objects.equals(q51Var.f13851a.getScheme(), "systemfont")) {
                fontBuild = mo9880C0(q51Var);
            } else {
                try {
                    Uri uri = q51Var.f13851a;
                    String str = q51Var.f13855e;
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        }
                        fontBuild = null;
                    } else {
                        try {
                            Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(q51Var.f13853c).setSlant(q51Var.f13854d ? 1 : 0).setTtcIndex(q51Var.f13852b);
                            if (!TextUtils.isEmpty(str)) {
                                ttcIndex.setFontVariationSettings(str);
                            }
                            fontBuild = ttcIndex.build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException e) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                    fontBuild = null;
                }
            }
            if (fontBuild != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontBuild);
                } else {
                    builder.addFont(fontBuild);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: C0 */
    public Font mo9880C0(q51 q51Var) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: r */
    public final Typeface mo8548r(Context context, n51 n51Var, Resources resources, int i) {
        try {
            FontFamily.Builder builder = null;
            for (o51 o51Var : n51Var.f10976a) {
                try {
                    Font fontBuild = new Font.Builder(resources, o51Var.f11606f).setWeight(o51Var.f11602b).setSlant(o51Var.f11603c ? 1 : 0).setTtcIndex(o51Var.f11605e).setFontVariationSettings(o51Var.f11604d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m9877A0(fontFamilyBuild, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: s */
    public final Typeface mo8549s(Context context, q51[] q51VarArr, int i) {
        try {
            FontFamily fontFamilyM9879B0 = m9879B0(q51VarArr, context.getContentResolver());
            if (fontFamilyM9879B0 == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyM9879B0).setStyle(m9877A0(fontFamilyM9879B0, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: t */
    public final Typeface mo9881t(Context context, List list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyM9879B0 = m9879B0((q51[]) list.get(0), contentResolver);
            if (fontFamilyM9879B0 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyM9879B0);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily fontFamilyM9879B1 = m9879B0((q51[]) list.get(i2), contentResolver);
                if (fontFamilyM9879B1 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyM9879B1);
                }
            }
            return customFallbackBuilder.setStyle(m9877A0(fontFamilyM9879B0, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // p000.u30
    /* JADX INFO: renamed from: u */
    public final Typeface mo9299u(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font fontBuild = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }
}
