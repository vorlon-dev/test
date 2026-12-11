package p000;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fa4 extends MenuInflater {

    /* JADX INFO: renamed from: e */
    public static final Class[] f4911e;

    /* JADX INFO: renamed from: f */
    public static final Class[] f4912f;

    /* JADX INFO: renamed from: a */
    public final Object[] f4913a;

    /* JADX INFO: renamed from: b */
    public final Object[] f4914b;

    /* JADX INFO: renamed from: c */
    public final Context f4915c;

    /* JADX INFO: renamed from: d */
    public Object f4916d;

    static {
        Class[] clsArr = {Context.class};
        f4911e = clsArr;
        f4912f = clsArr;
    }

    public fa4(Context context) {
        super(context);
        this.f4915c = context;
        Object[] objArr = {context};
        this.f4913a = objArr;
        this.f4914b = objArr;
    }

    /* JADX INFO: renamed from: a */
    public static Object m3586a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m3586a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX INFO: renamed from: b */
    public final void m3587b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        ColorStateList colorStateList;
        int resourceId;
        ea4 ea4Var = new ea4(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                } else {
                    gu0.m4315f("Expecting menu, got ".concat(name));
                    return;
                }
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                gu0.m4315f("Unexpected end of document");
                return;
            }
            Menu menu2 = ea4Var.f4184a;
            if (eventType == i) {
                if (!z2) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.f4915c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hk3.f6673p);
                        ea4Var.f4185b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        ea4Var.f4186c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        ea4Var.f4187d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        ea4Var.f4188e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        ea4Var.f4189f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        ea4Var.f4190g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, hk3.f6674q);
                        ea4Var.f4192i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                        ea4Var.f4193j = (typedArrayObtainStyledAttributes2.getInt(5, ea4Var.f4186c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, ea4Var.f4187d) & 65535);
                        ea4Var.f4194k = typedArrayObtainStyledAttributes2.getText(7);
                        ea4Var.f4195l = typedArrayObtainStyledAttributes2.getText(8);
                        ea4Var.f4196m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        ea4Var.f4197n = string == null ? (char) 0 : string.charAt(0);
                        ea4Var.f4198o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        ea4Var.f4199p = string2 == null ? (char) 0 : string2.charAt(0);
                        ea4Var.f4200q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            ea4Var.f4201r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            ea4Var.f4201r = ea4Var.f4188e;
                        }
                        ea4Var.f4202s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        ea4Var.f4203t = typedArrayObtainStyledAttributes2.getBoolean(4, ea4Var.f4189f);
                        ea4Var.f4204u = typedArrayObtainStyledAttributes2.getBoolean(1, ea4Var.f4190g);
                        ea4Var.f4205v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                        ea4Var.f4208y = typedArrayObtainStyledAttributes2.getString(12);
                        ea4Var.f4206w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        ea4Var.f4207x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        boolean z3 = string3 != null;
                        if (z3 && ea4Var.f4206w == 0 && ea4Var.f4207x == null) {
                            ea4Var.f4209z = (sj2) ea4Var.m3345a(string3, f4912f, this.f4914b);
                        } else {
                            if (z3) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            ea4Var.f4209z = null;
                        }
                        ea4Var.f4179A = typedArrayObtainStyledAttributes2.getText(17);
                        ea4Var.f4180B = typedArrayObtainStyledAttributes2.getText(22);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            ea4Var.f4182D = oo0.m8553b(typedArrayObtainStyledAttributes2.getInt(19, -1), ea4Var.f4182D);
                        } else {
                            ea4Var.f4182D = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = vx5.m10764c(context, resourceId)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            }
                            ea4Var.f4181C = colorStateList;
                        } else {
                            ea4Var.f4181C = null;
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                        ea4Var.f4191h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        ea4Var.f4191h = true;
                        SubMenu subMenuAddSubMenu = menu2.addSubMenu(ea4Var.f4185b, ea4Var.f4192i, ea4Var.f4193j, ea4Var.f4194k);
                        ea4Var.m3346b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        m3587b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z2 = true;
                    }
                }
                z = z;
            } else if (eventType != 3) {
                z = z;
            } else {
                String name3 = xmlPullParser.getName();
                if (z2 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z2 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        ea4Var.f4185b = 0;
                        ea4Var.f4186c = 0;
                        ea4Var.f4187d = 0;
                        ea4Var.f4188e = 0;
                        ea4Var.f4189f = true;
                        ea4Var.f4190g = true;
                    } else if (name3.equals("item")) {
                        if (!ea4Var.f4191h) {
                            sj2 sj2Var = ea4Var.f4209z;
                            if (sj2Var == null || !sj2Var.f15483b.hasSubMenu()) {
                                ea4Var.f4191h = true;
                                ea4Var.m3346b(menu2.add(ea4Var.f4185b, ea4Var.f4192i, ea4Var.f4193j, ea4Var.f4194k));
                            } else {
                                ea4Var.f4191h = true;
                                ea4Var.m3346b(menu2.addSubMenu(ea4Var.f4185b, ea4Var.f4192i, ea4Var.f4193j, ea4Var.f4194k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z = true;
                    }
                    z = z;
                }
            }
            eventType = xmlPullParser.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof kj2)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.f4915c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof kj2) {
                    kj2 kj2Var = (kj2) menu;
                    if (!kj2Var.f9284p) {
                        kj2Var.m6843w();
                        z = true;
                    }
                }
                m3587b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((kj2) menu).m6842v();
                }
                layout.close();
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } catch (Throwable th) {
            if (z) {
                ((kj2) menu).m6842v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
