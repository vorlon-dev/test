package p000;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tm4 extends sm4 {
    @Override // p000.sm4
    /* JADX INFO: renamed from: C0 */
    public final Font mo9880C0(q51 q51Var) {
        Font fontM7805d;
        Uri uri = q51Var.f13851a;
        boolean zEquals = Objects.equals(uri.getScheme(), "systemfont");
        String str = q51Var.f13855e;
        String authority = zEquals ? uri.getAuthority() : null;
        if (authority != null) {
            Typeface typefaceCreate = Typeface.create(authority, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                typefaceCreate = null;
            }
            if (typefaceCreate != null && (fontM7805d = nm4.m7805d(typefaceCreate)) != null) {
                if (TextUtils.isEmpty(str)) {
                    return fontM7805d;
                }
                try {
                    return new Font.Builder(fontM7805d).setFontVariationSettings(str).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            }
        }
        return null;
    }
}
