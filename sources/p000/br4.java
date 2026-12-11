package p000;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class br4 extends sq4 {

    /* JADX INFO: renamed from: y */
    public static final PorterDuff.Mode f1698y = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b */
    public zq4 f1699b;

    /* JADX INFO: renamed from: c */
    public PorterDuffColorFilter f1700c;

    /* JADX INFO: renamed from: d */
    public ColorFilter f1701d;

    /* JADX INFO: renamed from: e */
    public boolean f1702e;

    /* JADX INFO: renamed from: f */
    public boolean f1703f;

    /* JADX INFO: renamed from: v */
    public final float[] f1704v;

    /* JADX INFO: renamed from: w */
    public final Matrix f1705w;

    /* JADX INFO: renamed from: x */
    public final Rect f1706x;

    public br4() {
        this.f1703f = true;
        this.f1704v = new float[9];
        this.f1705w = new Matrix();
        this.f1706x = new Rect();
        zq4 zq4Var = new zq4();
        zq4Var.f20698c = null;
        zq4Var.f20699d = f1698y;
        zq4Var.f20697b = new yq4();
        this.f1699b = zq4Var;
    }

    /* JADX INFO: renamed from: a */
    public final PorterDuffColorFilter m1622a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f15646a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f1706x;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f1701d;
        if (colorFilter == null) {
            colorFilter = this.f1700c;
        }
        Matrix matrix = this.f1705w;
        canvas.getMatrix(matrix);
        float[] fArr = this.f1704v;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        zq4 zq4Var = this.f1699b;
        Bitmap bitmap = zq4Var.f20701f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != zq4Var.f20701f.getHeight()) {
            zq4Var.f20701f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            zq4Var.f20706k = true;
        }
        boolean z = this.f1703f;
        zq4 zq4Var2 = this.f1699b;
        if (!z) {
            zq4Var2.f20701f.eraseColor(0);
            Canvas canvas2 = new Canvas(zq4Var2.f20701f);
            yq4 yq4Var = zq4Var2.f20697b;
            yq4Var.m11736a(yq4Var.f19938g, yq4.f19931p, canvas2, iMin, iMin2);
        } else if (zq4Var2.f20706k || zq4Var2.f20702g != zq4Var2.f20698c || zq4Var2.f20703h != zq4Var2.f20699d || zq4Var2.f20705j != zq4Var2.f20700e || zq4Var2.f20704i != zq4Var2.f20697b.getRootAlpha()) {
            zq4 zq4Var3 = this.f1699b;
            zq4Var3.f20701f.eraseColor(0);
            Canvas canvas3 = new Canvas(zq4Var3.f20701f);
            yq4 yq4Var2 = zq4Var3.f20697b;
            yq4Var2.m11736a(yq4Var2.f19938g, yq4.f19931p, canvas3, iMin, iMin2);
            zq4 zq4Var4 = this.f1699b;
            zq4Var4.f20702g = zq4Var4.f20698c;
            zq4Var4.f20703h = zq4Var4.f20699d;
            zq4Var4.f20704i = zq4Var4.f20697b.getRootAlpha();
            zq4Var4.f20705j = zq4Var4.f20700e;
            zq4Var4.f20706k = false;
        }
        zq4 zq4Var5 = this.f1699b;
        if (zq4Var5.f20697b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (zq4Var5.f20707l == null) {
                Paint paint2 = new Paint();
                zq4Var5.f20707l = paint2;
                paint2.setFilterBitmap(true);
            }
            zq4Var5.f20707l.setAlpha(zq4Var5.f20697b.getRootAlpha());
            zq4Var5.f20707l.setColorFilter(colorFilter);
            paint = zq4Var5.f20707l;
        }
        canvas.drawBitmap(zq4Var5.f20701f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.getAlpha() : this.f1699b.f20697b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.f1699b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.getColorFilter() : this.f1701d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f15646a != null) {
            return new ar4(this.f15646a.getConstantState());
        }
        this.f1699b.f20696a = getChangingConfigurations();
        return this.f1699b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f1699b.f20697b.f19940i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f1699b.f20697b.f19939h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        char c;
        int i2;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        zq4 zq4Var = this.f1699b;
        zq4Var.f20697b = new yq4();
        TypedArray typedArrayM8836C = pd6.m8836C(resources, theme, attributeSet, AbstractC3062yw.f20051a);
        zq4 zq4Var2 = this.f1699b;
        yq4 yq4Var = zq4Var2.f20697b;
        int i3 = !pd6.m8886z(xmlPullParser, "tintMode") ? -1 : typedArrayM8836C.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        zq4Var2.f20699d = mode;
        ColorStateList colorStateListM7363a = null;
        int i4 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayM8836C.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i5 < 28 || i5 > 31) {
                Resources resources2 = typedArrayM8836C.getResources();
                int resourceId = typedArrayM8836C.getResourceId(1, 0);
                ThreadLocal threadLocal = m10.f10306a;
                try {
                    colorStateListM7363a = m10.m7363a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateListM7363a = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList = colorStateListM7363a;
        if (colorStateList != null) {
            zq4Var2.f20698c = colorStateList;
        }
        boolean z = zq4Var2.f20700e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayM8836C.getBoolean(5, z);
        }
        zq4Var2.f20700e = z;
        float f = yq4Var.f19941j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayM8836C.getFloat(7, f);
        }
        yq4Var.f19941j = f;
        float f2 = yq4Var.f19942k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayM8836C.getFloat(8, f2);
        }
        yq4Var.f19942k = f2;
        if (yq4Var.f19941j <= 0.0f) {
            throw new XmlPullParserException(typedArrayM8836C.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayM8836C.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        yq4Var.f19939h = typedArrayM8836C.getDimension(3, yq4Var.f19939h);
        float dimension = typedArrayM8836C.getDimension(2, yq4Var.f19940i);
        yq4Var.f19940i = dimension;
        if (yq4Var.f19939h <= 0.0f) {
            throw new XmlPullParserException(typedArrayM8836C.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayM8836C.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = yq4Var.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayM8836C.getFloat(4, alpha);
        }
        yq4Var.setAlpha(alpha);
        String string = typedArrayM8836C.getString(0);
        if (string != null) {
            yq4Var.f19944m = string;
            yq4Var.f19946o.put(string, yq4Var);
        }
        typedArrayM8836C.recycle();
        zq4Var.f20696a = getChangingConfigurations();
        zq4Var.f20706k = true;
        zq4 zq4Var3 = this.f1699b;
        yq4 yq4Var2 = zq4Var3.f20697b;
        ArrayDeque arrayDeque = new ArrayDeque();
        vq4 vq4Var = yq4Var2.f19938g;
        C1478ge c1478ge = yq4Var2.f19946o;
        arrayDeque.push(vq4Var);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                vq4 vq4Var2 = (vq4) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    uq4 uq4Var = new uq4();
                    uq4Var.f17132e = 0.0f;
                    uq4Var.f17134g = 1.0f;
                    uq4Var.f17135h = 1.0f;
                    uq4Var.f17136i = 0.0f;
                    uq4Var.f17137j = 1.0f;
                    uq4Var.f17138k = 0.0f;
                    Paint.Cap cap2 = Paint.Cap.BUTT;
                    uq4Var.f17139l = cap2;
                    Paint.Join join2 = Paint.Join.MITER;
                    uq4Var.f17140m = join2;
                    uq4Var.f17141n = 4.0f;
                    TypedArray typedArrayM8836C2 = pd6.m8836C(resources, theme, attributeSet, AbstractC3062yw.f20053c);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = typedArrayM8836C2.getString(0);
                        if (string2 != null) {
                            uq4Var.f19125b = string2;
                        }
                        String string3 = typedArrayM8836C2.getString(2);
                        if (string3 != null) {
                            uq4Var.f19124a = gk5.m4208f(string3);
                        }
                        uq4Var.f17133f = pd6.m8884x(typedArrayM8836C2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = uq4Var.f17135h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = typedArrayM8836C2.getFloat(12, f3);
                        }
                        uq4Var.f17135h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayM8836C2.getInt(8, -1) : -1;
                        Paint.Cap cap3 = uq4Var.f17139l;
                        if (i6 == 0) {
                            cap = cap2;
                        } else if (i6 != 1) {
                            cap = i6 != 2 ? cap3 : Paint.Cap.SQUARE;
                        } else {
                            cap = Paint.Cap.ROUND;
                        }
                        uq4Var.f17139l = cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayM8836C2.getInt(9, -1) : -1;
                        Paint.Join join3 = uq4Var.f17140m;
                        if (i7 == 0) {
                            join = join2;
                        } else if (i7 != 1) {
                            join = i7 != 2 ? join3 : Paint.Join.BEVEL;
                        } else {
                            join = Paint.Join.ROUND;
                        }
                        uq4Var.f17140m = join;
                        float f4 = uq4Var.f17141n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = typedArrayM8836C2.getFloat(10, f4);
                        }
                        uq4Var.f17141n = f4;
                        uq4Var.f17131d = pd6.m8884x(typedArrayM8836C2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = uq4Var.f17134g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = typedArrayM8836C2.getFloat(11, f5);
                        }
                        uq4Var.f17134g = f5;
                        float f6 = uq4Var.f17132e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = typedArrayM8836C2.getFloat(4, f6);
                        }
                        uq4Var.f17132e = f6;
                        float f7 = uq4Var.f17137j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = typedArrayM8836C2.getFloat(6, f7);
                        }
                        uq4Var.f17137j = f7;
                        float f8 = uq4Var.f17138k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = typedArrayM8836C2.getFloat(7, f8);
                        }
                        uq4Var.f17138k = f8;
                        float f9 = uq4Var.f17136i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = typedArrayM8836C2.getFloat(5, f9);
                        }
                        uq4Var.f17136i = f9;
                        int i8 = uq4Var.f19126c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = typedArrayM8836C2.getInt(13, i8);
                        }
                        uq4Var.f19126c = i8;
                    }
                    typedArrayM8836C2.recycle();
                    vq4Var2.f17825b.add(uq4Var);
                    if (uq4Var.getPathName() != null) {
                        c1478ge.put(uq4Var.getPathName(), uq4Var);
                    }
                    zq4Var3.f20696a = zq4Var3.f20696a;
                    z2 = false;
                    c = '\b';
                } else {
                    c = '\b';
                    if ("clip-path".equals(name)) {
                        tq4 tq4Var = new tq4();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            TypedArray typedArrayM8836C3 = pd6.m8836C(resources, theme, attributeSet, AbstractC3062yw.f20054d);
                            String string4 = typedArrayM8836C3.getString(0);
                            if (string4 != null) {
                                tq4Var.f19125b = string4;
                            }
                            String string5 = typedArrayM8836C3.getString(1);
                            if (string5 != null) {
                                tq4Var.f19124a = gk5.m4208f(string5);
                            }
                            tq4Var.f19126c = !pd6.m8886z(xmlPullParser, "fillType") ? 0 : typedArrayM8836C3.getInt(2, 0);
                            typedArrayM8836C3.recycle();
                        }
                        vq4Var2.f17825b.add(tq4Var);
                        if (tq4Var.getPathName() != null) {
                            c1478ge.put(tq4Var.getPathName(), tq4Var);
                        }
                        zq4Var3.f20696a = zq4Var3.f20696a;
                    } else if ("group".equals(name)) {
                        vq4 vq4Var3 = new vq4();
                        TypedArray typedArrayM8836C4 = pd6.m8836C(resources, theme, attributeSet, AbstractC3062yw.f20052b);
                        float f10 = vq4Var3.f17826c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                            f10 = typedArrayM8836C4.getFloat(5, f10);
                        }
                        vq4Var3.f17826c = f10;
                        vq4Var3.f17827d = typedArrayM8836C4.getFloat(1, vq4Var3.f17827d);
                        vq4Var3.f17828e = typedArrayM8836C4.getFloat(2, vq4Var3.f17828e);
                        float f11 = vq4Var3.f17829f;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                            f11 = typedArrayM8836C4.getFloat(3, f11);
                        }
                        vq4Var3.f17829f = f11;
                        float f12 = vq4Var3.f17830g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                            f12 = typedArrayM8836C4.getFloat(4, f12);
                        }
                        vq4Var3.f17830g = f12;
                        float f13 = vq4Var3.f17831h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                            f13 = typedArrayM8836C4.getFloat(6, f13);
                        }
                        vq4Var3.f17831h = f13;
                        float f14 = vq4Var3.f17832i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                            f14 = typedArrayM8836C4.getFloat(7, f14);
                        }
                        vq4Var3.f17832i = f14;
                        String string6 = typedArrayM8836C4.getString(0);
                        if (string6 != null) {
                            vq4Var3.f17834k = string6;
                        }
                        vq4Var3.m10712c();
                        typedArrayM8836C4.recycle();
                        vq4Var2.f17825b.add(vq4Var3);
                        arrayDeque.push(vq4Var3);
                        if (vq4Var3.getGroupName() != null) {
                            c1478ge.put(vq4Var3.getGroupName(), vq4Var3);
                        }
                        zq4Var3.f20696a = zq4Var3.f20696a;
                    }
                }
                i2 = 1;
            } else {
                i = depth;
                c = '\b';
                i2 = 1;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i4 = i2;
            depth = i;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.f1700c = m1622a(zq4Var.f20698c, zq4Var.f20699d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.isAutoMirrored() : this.f1699b.f20700e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        zq4 zq4Var = this.f1699b;
        if (zq4Var == null) {
            return false;
        }
        yq4 yq4Var = zq4Var.f20697b;
        if (yq4Var.f19945n == null) {
            yq4Var.f19945n = Boolean.valueOf(yq4Var.f19938g.mo10419a());
        }
        if (yq4Var.f19945n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f1699b.f20698c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f1702e && super.mutate() == this) {
            zq4 zq4Var = this.f1699b;
            zq4 zq4Var2 = new zq4();
            zq4Var2.f20698c = null;
            zq4Var2.f20699d = f1698y;
            if (zq4Var != null) {
                zq4Var2.f20696a = zq4Var.f20696a;
                yq4 yq4Var = new yq4(zq4Var.f20697b);
                zq4Var2.f20697b = yq4Var;
                if (zq4Var.f20697b.f19936e != null) {
                    yq4Var.f19936e = new Paint(zq4Var.f20697b.f19936e);
                }
                if (zq4Var.f20697b.f19935d != null) {
                    zq4Var2.f20697b.f19935d = new Paint(zq4Var.f20697b.f19935d);
                }
                zq4Var2.f20698c = zq4Var.f20698c;
                zq4Var2.f20699d = zq4Var.f20699d;
                zq4Var2.f20700e = zq4Var.f20700e;
            }
            this.f1699b = zq4Var2;
            this.f1702e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        zq4 zq4Var = this.f1699b;
        ColorStateList colorStateList = zq4Var.f20698c;
        if (colorStateList == null || (mode = zq4Var.f20699d) == null) {
            z = false;
        } else {
            this.f1700c = m1622a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        yq4 yq4Var = zq4Var.f20697b;
        if (yq4Var.f19945n == null) {
            yq4Var.f19945n = Boolean.valueOf(yq4Var.f19938g.mo10419a());
        }
        if (yq4Var.f19945n.booleanValue()) {
            boolean zMo10420b = zq4Var.f20697b.f19938g.mo10420b(iArr);
            zq4Var.f20706k |= zMo10420b;
            if (zMo10420b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f1699b.f20697b.getRootAlpha() != i) {
            this.f1699b.f20697b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.f1699b.f20700e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f1701d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        zq4 zq4Var = this.f1699b;
        if (zq4Var.f20698c != colorStateList) {
            zq4Var.f20698c = colorStateList;
            this.f1700c = m1622a(colorStateList, zq4Var.f20699d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        zq4 zq4Var = this.f1699b;
        if (zq4Var.f20699d != mode) {
            zq4Var.f20699d = mode;
            this.f1700c = m1622a(zq4Var.f20698c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f15646a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public br4(zq4 zq4Var) {
        this.f1703f = true;
        this.f1704v = new float[9];
        this.f1705w = new Matrix();
        this.f1706x = new Rect();
        this.f1699b = zq4Var;
        this.f1700c = m1622a(zq4Var.f20698c, zq4Var.f20699d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f15646a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
