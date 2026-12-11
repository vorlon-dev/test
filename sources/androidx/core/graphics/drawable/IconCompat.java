package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p000.AbstractC2942w2;
import p000.C0522cg;
import p000.a73;
import p000.rx1;
import p000.t93;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k */
    public static final PorterDuff.Mode f629k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a */
    public int f630a;

    /* JADX INFO: renamed from: b */
    public Object f631b;

    /* JADX INFO: renamed from: c */
    public byte[] f632c = null;

    /* JADX INFO: renamed from: d */
    public Parcelable f633d = null;

    /* JADX INFO: renamed from: e */
    public int f634e = 0;

    /* JADX INFO: renamed from: f */
    public int f635f = 0;

    /* JADX INFO: renamed from: g */
    public ColorStateList f636g = null;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f637h = f629k;

    /* JADX INFO: renamed from: i */
    public String f638i = null;

    /* JADX INFO: renamed from: j */
    public String f639j;

    public IconCompat(int i) {
        this.f630a = i;
    }

    /* JADX INFO: renamed from: a */
    public static IconCompat m499a(Bundle bundle) {
        int i = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i);
        iconCompat.f634e = bundle.getInt("int1");
        iconCompat.f635f = bundle.getInt("int2");
        iconCompat.f639j = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.f636g = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.f637h = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i) {
            case -1:
            case 1:
            case 5:
                iconCompat.f631b = bundle.getParcelable("obj");
                return iconCompat;
            case 0:
            default:
                Log.w("IconCompat", "Unknown type " + i);
                return null;
            case 2:
            case 4:
            case 6:
                iconCompat.f631b = bundle.getString("obj");
                return iconCompat;
            case 3:
                iconCompat.f631b = bundle.getByteArray("obj");
                return iconCompat;
        }
    }

    /* JADX INFO: renamed from: b */
    public static IconCompat m500b(Icon icon) {
        icon.getClass();
        int iM9982q = t93.m9982q(icon);
        if (iM9982q == 2) {
            return m502d(null, t93.m9981p(icon), t93.m9980o(icon));
        }
        if (iM9982q == 4) {
            Uri uriM9983r = t93.m9983r(icon);
            uriM9983r.getClass();
            String string = uriM9983r.toString();
            string.getClass();
            IconCompat iconCompat = new IconCompat(4);
            iconCompat.f631b = string;
            return iconCompat;
        }
        if (iM9982q != 6) {
            IconCompat iconCompat2 = new IconCompat(-1);
            iconCompat2.f631b = icon;
            return iconCompat2;
        }
        Uri uriM9983r2 = t93.m9983r(icon);
        uriM9983r2.getClass();
        String string2 = uriM9983r2.toString();
        string2.getClass();
        IconCompat iconCompat3 = new IconCompat(6);
        iconCompat3.f631b = string2;
        return iconCompat3;
    }

    /* JADX INFO: renamed from: c */
    public static Bitmap m501c(boolean z, Bitmap bitmap) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f = iMin;
        float f2 = 0.5f * f;
        float f3 = 0.9166667f * f2;
        if (z) {
            float f4 = 0.010416667f * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: d */
    public static IconCompat m502d(Resources resources, String str, int i) {
        str.getClass();
        if (i == 0) {
            C0522cg.m1952l("Drawable resource ID must not be 0");
            return null;
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f634e = i;
        if (resources != null) {
            try {
                iconCompat.f631b = resources.getResourceName(i);
            } catch (Resources.NotFoundException unused) {
                C0522cg.m1952l("Icon resource cannot be found");
                return null;
            }
        } else {
            iconCompat.f631b = str;
        }
        iconCompat.f639j = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: e */
    public final int m503e() {
        int i = this.f630a;
        if (i == -1) {
            return t93.m9980o(this.f631b);
        }
        if (i == 2) {
            return this.f634e;
        }
        a73.m202m(this, "called getResId() on ");
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public final String m504f() {
        int i = this.f630a;
        if (i == -1) {
            return t93.m9981p(this.f631b);
        }
        if (i == 2) {
            String str = this.f639j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f631b).split(ServerSentEventKt.COLON, -1)[0] : this.f639j;
        }
        a73.m202m(this, "called getResPackage() on ");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Uri m505g() {
        int i = this.f630a;
        if (i == -1) {
            return t93.m9983r(this.f631b);
        }
        if (i == 4 || i == 6) {
            return Uri.parse((String) this.f631b);
        }
        a73.m202m(this, "called getUri() on ");
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final Icon m506h(Context context) {
        Icon iconCreateWithBitmap;
        InputStream inputStreamOpenInputStream;
        switch (this.f630a) {
            case -1:
                return (Icon) this.f631b;
            case 0:
            default:
                C0522cg.m1952l("Unknown type");
                return null;
            case 1:
                iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) this.f631b);
                break;
            case 2:
                iconCreateWithBitmap = Icon.createWithResource(m504f(), this.f634e);
                break;
            case 3:
                iconCreateWithBitmap = Icon.createWithData((byte[]) this.f631b, this.f634e, this.f635f);
                break;
            case 4:
                iconCreateWithBitmap = Icon.createWithContentUri((String) this.f631b);
                break;
            case 5:
                int i = Build.VERSION.SDK_INT;
                Object obj = this.f631b;
                iconCreateWithBitmap = i < 26 ? Icon.createWithBitmap(m501c(false, (Bitmap) obj)) : rx1.m9690c((Bitmap) obj);
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    iconCreateWithBitmap = AbstractC2942w2.m10819b(m505g());
                } else {
                    if (context == null) {
                        a73.m205p(m505g(), "Context is required to resolve the file uri of the icon: ");
                        return null;
                    }
                    Uri uriM505g = m505g();
                    String scheme = uriM505g.getScheme();
                    if ("content".equals(scheme) || Constants.FILE.equals(scheme)) {
                        try {
                            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriM505g);
                        } catch (Exception e) {
                            Log.w("IconCompat", "Unable to load image from URI: " + uriM505g, e);
                            inputStreamOpenInputStream = null;
                        }
                    } else {
                        try {
                            inputStreamOpenInputStream = new FileInputStream(new File((String) this.f631b));
                        } catch (FileNotFoundException e2) {
                            Log.w("IconCompat", "Unable to load image from path: " + uriM505g, e2);
                            inputStreamOpenInputStream = null;
                        }
                    }
                    if (inputStreamOpenInputStream == null) {
                        a73.m196g(m505g(), "Cannot load adaptive icon from uri: ");
                        return null;
                    }
                    if (Build.VERSION.SDK_INT < 26) {
                        iconCreateWithBitmap = Icon.createWithBitmap(m501c(false, BitmapFactory.decodeStream(inputStreamOpenInputStream)));
                    } else {
                        iconCreateWithBitmap = rx1.m9690c(BitmapFactory.decodeStream(inputStreamOpenInputStream));
                    }
                }
                break;
        }
        ColorStateList colorStateList = this.f636g;
        if (colorStateList != null) {
            iconCreateWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = this.f637h;
        if (mode != f629k) {
            iconCreateWithBitmap.setTintMode(mode);
        }
        return iconCreateWithBitmap;
    }

    public final String toString() {
        String str;
        if (this.f630a == -1) {
            return String.valueOf(this.f631b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f630a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f630a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f631b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f631b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f639j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m503e())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f634e);
                if (this.f635f != 0) {
                    sb.append(" off=");
                    sb.append(this.f635f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f631b);
                break;
        }
        if (this.f636g != null) {
            sb.append(" tint=");
            sb.append(this.f636g);
        }
        if (this.f637h != f629k) {
            sb.append(" mode=");
            sb.append(this.f637h);
        }
        sb.append(")");
        return sb.toString();
    }
}
