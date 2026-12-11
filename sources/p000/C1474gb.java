package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Xml;
import android.widget.ImageView;
import androidx.webkit.ProxyConfig;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: gb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1474gb implements fh0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5729a;

    /* JADX INFO: renamed from: b */
    public int f5730b;

    /* JADX INFO: renamed from: c */
    public Object f5731c;

    /* JADX INFO: renamed from: d */
    public Object f5732d;

    public C1474gb() {
        this.f5729a = 6;
        this.f5731c = Collections.synchronizedMap(new C1478ge(0));
        this.f5730b = 0;
    }

    /* JADX INFO: renamed from: e */
    public static C1474gb m4098e(Resources resources, int i, Resources.Theme theme) {
        int next;
        float f;
        float f2;
        Shader.TileMode tileMode;
        Shader radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListM7364b = m10.m7364b(resources, xml, attributeSetAsAttributeSet, theme);
                return new C1474gb((Shader) null, colorStateListM7364b, colorStateListM7364b.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayM8836C = pd6.m8836C(resources, theme, attributeSetAsAttributeSet, bk3.f1603e);
        float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayM8836C.getFloat(8, 0.0f) : 0.0f;
        float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayM8836C.getFloat(9, 0.0f) : 0.0f;
        float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayM8836C.getFloat(10, 0.0f) : 0.0f;
        float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayM8836C.getFloat(11, 0.0f) : 0.0f;
        float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayM8836C.getFloat(3, 0.0f) : 0.0f;
        float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayM8836C.getFloat(4, 0.0f) : 0.0f;
        int i2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayM8836C.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayM8836C.getColor(0, 0) : 0;
        boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayM8836C.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayM8836C.getColor(1, 0) : 0;
        int i3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayM8836C.getInt(6, 0) : 0;
        float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayM8836C.getFloat(5, 0.0f) : 0.0f;
        typedArrayM8836C.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f10 = f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f5;
            if (next2 == 1) {
                f2 = f6;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f6;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayM8836C2 = pd6.m8836C(resources, theme, attributeSetAsAttributeSet, bk3.f1604f);
                boolean zHasValue = typedArrayM8836C2.hasValue(0);
                boolean zHasValue2 = typedArrayM8836C2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayM8836C2.getColor(0, 0);
                float f11 = typedArrayM8836C2.getFloat(1, 0.0f);
                typedArrayM8836C2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f11));
            }
            f5 = f;
            f6 = f2;
        }
        se3 se3Var = arrayList2.size() > 0 ? new se3(arrayList2, arrayList) : null;
        if (se3Var == null) {
            se3Var = z ? new se3(color, color2, color3) : new se3(color, color3);
        }
        if (i2 != 1) {
            if (i2 != 2) {
                int[] iArr = (int[]) se3Var.f15404b;
                float[] fArr = (float[]) se3Var.f15405c;
                if (i3 != 1) {
                    tileMode2 = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f3, f4, f, f2, iArr, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(f7, f8, (int[]) se3Var.f15404b, (float[]) se3Var.f15405c);
            }
        } else {
            if (f10 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr2 = (int[]) se3Var.f15404b;
            float[] fArr2 = (float[]) se3Var.f15405c;
            if (i3 != 1) {
                tileMode = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f7, f8, f10, iArr2, fArr2, tileMode);
        }
        return new C1474gb(radialGradient, (ColorStateList) null, 0);
    }

    /* JADX INFO: renamed from: i */
    public static C1474gb m4099i(String str) throws ProtocolException {
        int i;
        String strSubstring;
        boolean zStartsWith = str.startsWith("HTTP/1.");
        rh3 rh3Var = rh3.HTTP_1_0;
        if (zStartsWith) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                rh3Var = rh3.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i + 4);
            }
            return new C1474gb(rh3Var, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    @Override // p000.fh0
    /* JADX INFO: renamed from: a */
    public void mo3614a(dh0 dh0Var) {
        ((Handler) this.f5732d).post(dh0Var.f3679b);
    }

    @Override // p000.fh0
    /* JADX INFO: renamed from: c */
    public void mo3616c() {
        HandlerThread handlerThread = (HandlerThread) this.f5731c;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f5731c = null;
            this.f5732d = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m4100d() {
        o60 o60Var;
        ImageView imageView = (ImageView) this.f5731c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            oo0.m8552a(drawable);
        }
        if (drawable == null || (o60Var = (o60) this.f5732d) == null) {
            return;
        }
        C0471bb.m1390d(drawable, o60Var, imageView.getDrawableState());
    }

    /* JADX INFO: renamed from: f */
    public String m4101f() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.f5730b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.f5731c)[i2];
            if (obj instanceof ww3) {
                ww3 ww3Var = (ww3) obj;
                boolean zM7903b = nz1.m7903b(ww3Var.getKind(), d84.f3510p);
                int[] iArr = (int[]) this.f5732d;
                if (!zM7903b) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(ww3Var.mo353e(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.f5732d)[i2]);
                    sb.append("]");
                }
            } else if (obj != jg1.f8425d) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    public boolean m4102g() {
        ColorStateList colorStateList;
        return ((Shader) this.f5731c) == null && (colorStateList = (ColorStateList) this.f5732d) != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: h */
    public void m4103h(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.f5731c;
        Context context = imageView.getContext();
        int[] iArr = hk3.f6663f;
        jf4 jf4VarM6474i = jf4.m6474i(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) jf4VarM6474i.f8404c;
        cs4.m2775h(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) jf4VarM6474i.f8404c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = vx5.m10766e(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                oo0.m8552a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(jf4VarM6474i.m6478e(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(oo0.m8553b(typedArray.getInt(3, -1), null));
            }
        } finally {
            jf4VarM6474i.m6483k();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m4104j() {
        int i = this.f5730b * 2;
        this.f5731c = Arrays.copyOf((Object[]) this.f5731c, i);
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = -1;
        }
        AbstractC2606oe.m8094l(0, 14, (int[]) this.f5732d, iArr);
        this.f5732d = iArr;
    }

    /* JADX INFO: renamed from: k */
    public void m4105k(String str, y62 y62Var) {
        Map map = (Map) this.f5731c;
        if (map.containsKey(str)) {
            C0522cg.m1952l(n32.m7636l(new StringBuilder(str.length() + 59), "LifecycleCallback with tag ", str, " already added to this fragment."));
            return;
        }
        map.put(str, y62Var);
        if (this.f5730b > 0) {
            new pm2(Looper.getMainLooper(), 4).post(new uk0(this, y62Var, str, 12));
        }
    }

    /* JADX INFO: renamed from: l */
    public void m4106l(Bundle bundle) {
        this.f5730b = 1;
        this.f5732d = bundle;
        for (Map.Entry entry : ((Map) this.f5731c).entrySet()) {
            ((y62) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m4107m(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : ((Map) this.f5731c).entrySet()) {
            Bundle bundle2 = new Bundle();
            ((y62) entry.getValue()).onSaveInstanceState(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // p000.fh0
    public void start() {
        HandlerThread handlerThread = new HandlerThread("Sqflite", this.f5730b);
        this.f5731c = handlerThread;
        handlerThread.start();
        this.f5732d = new Handler(((HandlerThread) this.f5731c).getLooper());
    }

    public String toString() {
        switch (this.f5729a) {
            case 2:
                StringBuilder sb = new StringBuilder();
                sb.append((String) this.f5731c);
                sb.append("://");
                int i = -1;
                if (((String) this.f5732d).indexOf(58) != -1) {
                    sb.append('[');
                    sb.append((String) this.f5732d);
                    sb.append(']');
                } else {
                    sb.append((String) this.f5732d);
                }
                int i2 = this.f5730b;
                if (i2 == -1) {
                    String str = (String) this.f5731c;
                    if (str.equals(ProxyConfig.MATCH_HTTP)) {
                        i2 = 80;
                    } else {
                        i2 = str.equals(ProxyConfig.MATCH_HTTPS) ? 443 : -1;
                    }
                }
                String str2 = (String) this.f5731c;
                if (str2.equals(ProxyConfig.MATCH_HTTP)) {
                    i = 80;
                } else if (str2.equals(ProxyConfig.MATCH_HTTPS)) {
                    i = 443;
                }
                if (i2 != i) {
                    sb.append(':');
                    sb.append(i2);
                }
                return sb.toString();
            case 3:
                return m4101f();
            case 4:
            default:
                return super.toString();
            case 5:
                String str3 = (String) this.f5732d;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(((rh3) this.f5731c) == rh3.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
                sb2.append(' ');
                sb2.append(this.f5730b);
                sb2.append(' ');
                sb2.append(str3);
                return sb2.toString();
        }
    }

    public /* synthetic */ C1474gb(int i, byte b) {
        this.f5729a = i;
    }

    public C1474gb(rh3 rh3Var, int i, String str) {
        this.f5729a = 5;
        this.f5731c = rh3Var;
        this.f5730b = i;
        this.f5732d = str;
    }

    public C1474gb(ImageView imageView) {
        this.f5729a = 0;
        this.f5730b = 0;
        this.f5731c = imageView;
    }

    public C1474gb(Shader shader, ColorStateList colorStateList, int i) {
        this.f5729a = 1;
        this.f5731c = shader;
        this.f5732d = colorStateList;
        this.f5730b = i;
    }

    public C1474gb(int i) {
        this.f5729a = 4;
        this.f5730b = i;
    }
}
