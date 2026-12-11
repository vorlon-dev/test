package p000;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class va3 {

    /* JADX INFO: renamed from: a */
    public CharSequence f17559a;

    /* JADX INFO: renamed from: b */
    public IconCompat f17560b;

    /* JADX INFO: renamed from: c */
    public String f17561c;

    /* JADX INFO: renamed from: d */
    public String f17562d;

    /* JADX INFO: renamed from: e */
    public boolean f17563e;

    /* JADX INFO: renamed from: f */
    public boolean f17564f;

    /* JADX INFO: renamed from: a */
    public static va3 m10630a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("icon");
        CharSequence charSequence = bundle.getCharSequence("name");
        IconCompat iconCompatM499a = bundle2 != null ? IconCompat.m499a(bundle2) : null;
        String string = bundle.getString("uri");
        String string2 = bundle.getString(Constants.KEY);
        boolean z = bundle.getBoolean("isBot");
        boolean z2 = bundle.getBoolean("isImportant");
        va3 va3Var = new va3();
        va3Var.f17559a = charSequence;
        va3Var.f17560b = iconCompatM499a;
        va3Var.f17561c = string;
        va3Var.f17562d = string2;
        va3Var.f17563e = z;
        va3Var.f17564f = z2;
        return va3Var;
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m10631b() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f17559a);
        IconCompat iconCompat = this.f17560b;
        Bundle bundle2 = null;
        if (iconCompat != null) {
            iconCompat.getClass();
            Bundle bundle3 = new Bundle();
            switch (iconCompat.f630a) {
                case -1:
                    bundle3.putParcelable("obj", (Parcelable) iconCompat.f631b);
                    break;
                case 0:
                default:
                    C0522cg.m1952l("Invalid icon");
                    return null;
                case 1:
                case 5:
                    bundle3.putParcelable("obj", (Bitmap) iconCompat.f631b);
                    break;
                case 2:
                case 4:
                case 6:
                    bundle3.putString("obj", (String) iconCompat.f631b);
                    break;
                case 3:
                    bundle3.putByteArray("obj", (byte[]) iconCompat.f631b);
                    break;
            }
            bundle3.putInt("type", iconCompat.f630a);
            bundle3.putInt("int1", iconCompat.f634e);
            bundle3.putInt("int2", iconCompat.f635f);
            bundle3.putString("string1", iconCompat.f639j);
            ColorStateList colorStateList = iconCompat.f636g;
            if (colorStateList != null) {
                bundle3.putParcelable("tint_list", colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f637h;
            if (mode != IconCompat.f629k) {
                bundle3.putString("tint_mode", mode.name());
            }
            bundle2 = bundle3;
        }
        bundle.putBundle("icon", bundle2);
        bundle.putString("uri", this.f17561c);
        bundle.putString(Constants.KEY, this.f17562d);
        bundle.putBoolean("isBot", this.f17563e);
        bundle.putBoolean("isImportant", this.f17564f);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof va3)) {
            return false;
        }
        va3 va3Var = (va3) obj;
        String str = this.f17562d;
        String str2 = va3Var.f17562d;
        if (str == null && str2 == null) {
            return Objects.equals(Objects.toString(this.f17559a), Objects.toString(va3Var.f17559a)) && Objects.equals(this.f17561c, va3Var.f17561c) && Boolean.valueOf(this.f17563e).equals(Boolean.valueOf(va3Var.f17563e)) && Boolean.valueOf(this.f17564f).equals(Boolean.valueOf(va3Var.f17564f));
        }
        return Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.f17562d;
        return str != null ? str.hashCode() : Objects.hash(this.f17559a, this.f17561c, Boolean.valueOf(this.f17563e), Boolean.valueOf(this.f17564f));
    }
}
