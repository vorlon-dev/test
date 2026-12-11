package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.firebase.auth.Constants;
import io.ktor.http.auth.AuthScheme;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import kotlin.Unit;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jf4 implements fw0, OnCompleteListener, ic5, Continuation, gn3, ey5 {

    /* JADX INFO: renamed from: e */
    public static jf4 f8400e;

    /* JADX INFO: renamed from: f */
    public static jf4 f8401f;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8402a;

    /* JADX INFO: renamed from: b */
    public Object f8403b;

    /* JADX INFO: renamed from: c */
    public Object f8404c;

    /* JADX INFO: renamed from: d */
    public Object f8405d;

    public jf4(by3 by3Var, zw4 zw4Var) {
        this.f8402a = 4;
        by3Var.getClass();
        g70 g70Var = (g70) by3Var.f1863a;
        g70Var.getClass();
        C2479lo c2479lo = new C2479lo(g70Var, 0);
        C2531mo c2531mo = (C2531mo) by3Var.f1864b;
        c2531mo.getClass();
        C2479lo c2479lo2 = new C2479lo(c2531mo, 1);
        g70 g70Var2 = (g70) by3Var.f1866d;
        g70Var2.getClass();
        C2479lo c2479lo3 = new C2479lo(g70Var2, 4);
        g70 g70Var3 = (g70) by3Var.f1865c;
        g70Var3.getClass();
        f70[] f70VarArr = {c2479lo, c2479lo2, c2479lo3, new C2479lo(g70Var3, 2), new C2479lo(g70Var3, 3), new os2(g70Var3), new ms2(g70Var3)};
        this.f8403b = zw4Var;
        this.f8404c = f70VarArr;
        this.f8405d = new Object();
    }

    /* JADX INFO: renamed from: c */
    public static Object m6473c(Task task) throws IOException {
        try {
            return Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static jf4 m6474i(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new jf4(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    /* JADX INFO: renamed from: o */
    public static jf4 m6475o(String str, xm5 xm5Var, xg5 xg5Var) {
        Charset charset = m56.f10359a;
        byte[] bArr = new byte[str.length()];
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new GeneralSecurityException("Not a printable ASCII character: " + cCharAt);
            }
            bArr[i] = (byte) cCharAt;
        }
        e75.m3328a(bArr);
        return new jf4(xg5Var, str, xm5Var, 20);
    }

    /* JADX INFO: renamed from: a */
    public boolean m6476a(String str) {
        f70 f70Var;
        boolean z;
        str.getClass();
        synchronized (this.f8405d) {
            try {
                f70[] f70VarArr = (f70[]) this.f8404c;
                int length = f70VarArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        f70Var = null;
                        break;
                    }
                    f70Var = f70VarArr[i];
                    f70Var.getClass();
                    Object obj = f70Var.f4863d;
                    if (obj != null && f70Var.mo3564b(obj) && f70Var.f4862c.contains(str)) {
                        break;
                    }
                    i++;
                }
                if (f70Var != null) {
                    xc2.m11246h().m11249c(ax4.f1186a, "Work " + str + " constrained by " + f70Var.getClass().getSimpleName());
                }
                z = f70Var == null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p000.gn3
    public void accept(Object obj, Object obj2) {
        fx5 fx5Var = (fx5) ((gx5) obj).m11717m();
        kw5 kw5Var = new kw5((tw5) this.f8403b, (x82) this.f8405d);
        String str = (String) this.f8404c;
        Parcel parcelM7045S = fx5Var.m7045S();
        parcelM7045S.writeString(str);
        zk5.m12013c(parcelM7045S, kw5Var);
        fx5Var.m7046T(parcelM7045S, 28);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:11:0x0033 A[PHI: r10
  0x0033: PHI (r10v8 int) = (r10v1 int), (r10v0 int) binds: [B:9:0x0018, B:7:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x006a  */
    /* JADX WARN: Code duplicated, block: B:14:0x006d  */
    @Override // p000.ey5
    /* JADX INFO: renamed from: b */
    public void mo3483b(String str, int i, Throwable th, byte[] bArr, Map map) {
        my5 my5Var;
        zx5 zx5Var = (zx5) this.f8403b;
        zx5Var.mo1242N();
        x26 x26Var = (x26) this.f8405d;
        if (i == 200 || i == 204) {
            if (th == null) {
                cs5 cs5Var = ((gu5) zx5Var.f19021a).f6170f;
                gu5.m4323m(cs5Var);
                cs5Var.f3244C.m12036b(Long.valueOf(x26Var.f18681a), "[sgtm] Upload succeeded for row_id");
                my5Var = my5.SUCCESS;
            } else {
                cs5 cs5Var2 = ((gu5) zx5Var.f19021a).f6170f;
                gu5.m4323m(cs5Var2);
                cs5Var2.f3251x.m12038d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(x26Var.f18681a), Integer.valueOf(i), th);
                if (Arrays.asList(((String) tq5.f16439u.m9898a(null)).split(",")).contains(String.valueOf(i))) {
                    my5Var = my5.BACKOFF;
                } else {
                    my5Var = my5.FAILURE;
                }
            }
        } else if (i == 304) {
            i = 304;
            if (th == null) {
                cs5 cs5Var3 = ((gu5) zx5Var.f19021a).f6170f;
                gu5.m4323m(cs5Var3);
                cs5Var3.f3244C.m12036b(Long.valueOf(x26Var.f18681a), "[sgtm] Upload succeeded for row_id");
                my5Var = my5.SUCCESS;
            } else {
                cs5 cs5Var4 = ((gu5) zx5Var.f19021a).f6170f;
                gu5.m4323m(cs5Var4);
                cs5Var4.f3251x.m12038d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(x26Var.f18681a), Integer.valueOf(i), th);
                if (Arrays.asList(((String) tq5.f16439u.m9898a(null)).split(",")).contains(String.valueOf(i))) {
                    my5Var = my5.BACKOFF;
                } else {
                    my5Var = my5.FAILURE;
                }
            }
        } else {
            cs5 cs5Var5 = ((gu5) zx5Var.f19021a).f6170f;
            gu5.m4323m(cs5Var5);
            cs5Var5.f3251x.m12038d("[sgtm] Upload failed for row_id. response, exception", Long.valueOf(x26Var.f18681a), Integer.valueOf(i), th);
            if (Arrays.asList(((String) tq5.f16439u.m9898a(null)).split(",")).contains(String.valueOf(i))) {
                my5Var = my5.BACKOFF;
            } else {
                my5Var = my5.FAILURE;
            }
        }
        AtomicReference atomicReference = (AtomicReference) this.f8404c;
        a16 a16VarM4331p = ((gu5) zx5Var.f19021a).m4331p();
        long j = x26Var.f18681a;
        gb5 gb5Var = new gb5(j, my5Var.f10889a, x26Var.f18686f);
        a16VarM4331p.mo1242N();
        a16VarM4331p.m11056P();
        a16VarM4331p.m104c0(new uk0(a16VarM4331p, a16VarM4331p.m106e0(true), gb5Var, 21, false));
        cs5 cs5Var6 = ((gu5) zx5Var.f19021a).f6170f;
        gu5.m4323m(cs5Var6);
        cs5Var6.f3244C.m12037c(Long.valueOf(j), my5Var, "[sgtm] Updated status for row_id");
        synchronized (atomicReference) {
            atomicReference.set(my5Var);
            atomicReference.notifyAll();
        }
    }

    public /* bridge */ /* synthetic */ Object clone() {
        switch (this.f8402a) {
            case 7:
                jf4 jf4Var = new jf4(((i65) this.f8403b).clone());
                Iterator it = ((ArrayList) this.f8405d).iterator();
                while (it.hasNext()) {
                    ((ArrayList) jf4Var.f8405d).add(((i65) it.next()).clone());
                }
                return jf4Var;
            default:
                return super.clone();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m6477d(Runnable runnable) {
        ((ExecutorC2514ma) this.f8403b).execute(runnable);
    }

    /* JADX INFO: renamed from: e */
    public ColorStateList m6478e(int i) {
        int resourceId;
        ColorStateList colorStateListM10764c;
        TypedArray typedArray = (TypedArray) this.f8404c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListM10764c = vx5.m10764c((Context) this.f8403b, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListM10764c;
    }

    /* JADX INFO: renamed from: f */
    public Drawable m6479f(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.f8404c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : vx5.m10766e((Context) this.f8403b, resourceId);
    }

    /* JADX INFO: renamed from: g */
    public Drawable m6480g(int i) {
        int resourceId;
        Drawable drawableM11729e;
        if (!((TypedArray) this.f8404c).hasValue(i) || (resourceId = ((TypedArray) this.f8404c).getResourceId(i, 0)) == 0) {
            return null;
        }
        C0471bb c0471bbM1388a = C0471bb.m1388a();
        Context context = (Context) this.f8403b;
        synchronized (c0471bbM1388a) {
            drawableM11729e = c0471bbM1388a.f1417a.m11729e(context, resourceId, true);
        }
        return drawableM11729e;
    }

    @Override // p000.th3
    public Object get() {
        return new bl4(new dl4(2), new dl4(1), (lj0) ((w92) this.f8403b).get(), (C2527ml) ((kz0) this.f8404c).get(), (by3) ((lb4) this.f8405d).get());
    }

    /* JADX INFO: renamed from: h */
    public Typeface m6481h(int i, int i2, C0472bc c0472bc) {
        C0472bc c0472bc2;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.f8404c).getResourceId(i, 0);
        if (resourceId != 0) {
            if (((TypedValue) this.f8405d) == null) {
                this.f8405d = new TypedValue();
            }
            Context context = (Context) this.f8403b;
            TypedValue typedValue = (TypedValue) this.f8405d;
            ThreadLocal threadLocal = bp3.f1658a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
                String string = charSequence.toString();
                if (!string.startsWith("res/")) {
                    c0472bc.m1398a();
                    return null;
                }
                int i3 = typedValue.assetCookie;
                af2 af2Var = nm4.f11271b;
                Typeface typeface = (Typeface) af2Var.m346b(nm4.m7803b(resources, resourceId, string, i3, i2));
                int i4 = 8;
                if (typeface != null) {
                    new Handler(Looper.getMainLooper()).post(new ul2(i4, c0472bc, typeface));
                    return typeface;
                }
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        m51 m51VarM10954p = w95.m10954p(resources.getXml(resourceId), resources);
                        if (m51VarM10954p == null) {
                            try {
                                Log.e("ResourcesCompat", "Failed to find font-family tag");
                                c0472bc.m1398a();
                                return null;
                            } catch (IOException e) {
                                iOException = e;
                                c0472bc2 = c0472bc;
                            } catch (XmlPullParserException e2) {
                                xmlPullParserException = e2;
                                c0472bc2 = c0472bc;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                                c0472bc2.m1398a();
                                return null;
                            }
                        } else {
                            try {
                                return nm4.m7802a(context, m51VarM10954p, resources, resourceId, string, typedValue.assetCookie, i2, c0472bc);
                            } catch (IOException e3) {
                                e = e3;
                                c0472bc2 = c0472bc;
                            } catch (XmlPullParserException e4) {
                                e = e4;
                                c0472bc2 = c0472bc;
                                xmlPullParserException = e;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                                c0472bc2.m1398a();
                                return null;
                            }
                        }
                        iOException = e;
                        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), iOException);
                    } else {
                        c0472bc2 = c0472bc;
                        try {
                            int i5 = typedValue.assetCookie;
                            Typeface typefaceMo9299u = nm4.f11270a.mo9299u(context, resources, resourceId, string, i2);
                            if (typefaceMo9299u != null) {
                                af2Var.m347c(nm4.m7803b(resources, resourceId, string, i5, i2), typefaceMo9299u);
                            }
                            if (typefaceMo9299u != null) {
                                new Handler(Looper.getMainLooper()).post(new ul2(i4, c0472bc2, typefaceMo9299u));
                            } else {
                                c0472bc2.m1398a();
                            }
                            return typefaceMo9299u;
                        } catch (IOException e5) {
                            e = e5;
                        } catch (XmlPullParserException e6) {
                            e = e6;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), xmlPullParserException);
                            c0472bc2.m1398a();
                            return null;
                        }
                    }
                } catch (IOException e7) {
                    e = e7;
                    c0472bc2 = c0472bc;
                } catch (XmlPullParserException e8) {
                    e = e8;
                    c0472bc2 = c0472bc;
                }
                c0472bc2.m1398a();
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00e8 */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m6482j(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.jf4.m6482j(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX INFO: renamed from: k */
    public void m6483k() {
        ((TypedArray) this.f8404c).recycle();
    }

    /* JADX INFO: renamed from: l */
    public void m6484l(Collection collection) {
        collection.getClass();
        synchronized (this.f8405d) {
            try {
                for (f70 f70Var : (f70[]) this.f8404c) {
                    if (f70Var.f4864e != null) {
                        f70Var.f4864e = null;
                        f70Var.m3566d(null, f70Var.f4863d);
                    }
                }
                for (f70 f70Var2 : (f70[]) this.f8404c) {
                    f70Var2.m3565c(collection);
                }
                for (f70 f70Var3 : (f70[]) this.f8404c) {
                    if (f70Var3.f4864e != this) {
                        f70Var3.f4864e = this;
                        f70Var3.m3566d(this, f70Var3.f4863d);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public void mo224m(pb5 pb5Var) {
        boolean z = false;
        switch (this.f8402a) {
            case 9:
                rf5 rf5Var = (rf5) pb5Var;
                ((m75) this.f8405d).m7412w(new ue5(rf5Var.f14732b, rf5Var.f14731a, Long.valueOf(rf5Var.f14733c), AuthScheme.Bearer), null, "password", Boolean.FALSE, null, (va5) this.f8403b, this);
                break;
            case 10:
                va5 va5Var = (va5) this.f8403b;
                pg5 pg5Var = (pg5) pb5Var;
                if (!TextUtils.isEmpty(pg5Var.f13431e)) {
                    va5Var.mo7400h(new Status(17025, null, null, null), new wa3(null, null, pg5Var.f13432f, pg5Var.f13431e, true));
                } else {
                    ((m75) ((jf4) this.f8405d).f8405d).m7412w(new ue5(pg5Var.f13428b, pg5Var.f13427a, Long.valueOf(pg5Var.f13429c), AuthScheme.Bearer), null, Constants.SIGN_IN_METHOD_PHONE, Boolean.valueOf(pg5Var.f13430d), null, va5Var, (jf4) this.f8404c);
                }
                break;
            case 11:
                qg5 qg5Var = (qg5) this.f8403b;
                qg5Var.f14146f = ((ue5) pb5Var).f16940b;
                sb5 sb5Var = (sb5) ((m75) this.f8405d).f10401b;
                jf4 jf4Var = new jf4(this, (va5) this.f8404c, this, 10, false);
                sb5Var.getClass();
                jb5 jb5Var = sb5Var.f15332a;
                AbstractC3062yw.m11769E(jb5Var.m1192e("/verifyPhoneNumber", sb5Var.f15337f), qg5Var, jf4Var, new pg5(), (w92) jb5Var.f1023b);
                break;
            case 12:
                m75.m7393s((m75) ((jf4) this.f8405d).f8405d, (mg5) pb5Var, (va5) this.f8403b, this);
                break;
            case 13:
                lg5 lg5Var = (lg5) this.f8403b;
                lg5Var.f9912D = true;
                String str = ((ue5) pb5Var).f16940b;
                lh0.m7225h(str);
                lg5Var.f9915b = str;
                sb5 sb5Var2 = (sb5) ((m75) this.f8405d).f10401b;
                jf4 jf4Var2 = new jf4(this, (va5) this.f8404c, this, 12, false);
                sb5Var2.getClass();
                jb5 jb5Var2 = sb5Var2.f15332a;
                AbstractC3062yw.m11769E(jb5Var2.m1192e("/verifyAssertion", sb5Var2.f15337f), lg5Var, jf4Var2, new mg5(), (w92) jb5Var2.f1023b);
                break;
            case 14:
                zd5 zd5Var = (zd5) this.f8403b;
                String str2 = ((ue5) pb5Var).f16940b;
                switch (zd5Var.f20449a) {
                    case 0:
                        zd5Var.f20450b = str2;
                        break;
                    default:
                        zd5Var.f20450b = str2;
                        break;
                }
                sb5 sb5Var3 = (sb5) ((m75) this.f8405d).f10401b;
                se3 se3Var = new se3(this, (va5) this.f8404c, 18, z);
                sb5Var3.getClass();
                jb5 jb5Var3 = sb5Var3.f15333b;
                AbstractC3062yw.m11769E(jb5Var3.m1192e("/accounts/mfaEnrollment:finalize", sb5Var3.f15337f), zd5Var, se3Var, new yd5(), (w92) jb5Var3.f1023b);
                break;
            case 15:
                List list = ((he5) pb5Var).f6579a.f8380a;
                if (list == null || list.isEmpty()) {
                    ((b85) this.f8403b).mo12158zza("No users");
                } else {
                    ((va5) this.f8404c).mo7398f((ue5) this.f8405d, (le5) list.get(0));
                }
                break;
            default:
                ue5 ue5Var = (ue5) pb5Var;
                C2527ml c2527ml = new C2527ml();
                String str3 = ue5Var.f16940b;
                lh0.m7225h(str3);
                c2527ml.f10671b = str3;
                vp4 vp4Var = (vp4) this.f8403b;
                boolean z2 = vp4Var.f17814c;
                String str4 = vp4Var.f17812a;
                if (z2 || str4 != null) {
                    if (str4 == null) {
                        ((List) ((v45) c2527ml.f10677w).f17465b).add("DISPLAY_NAME");
                    } else {
                        c2527ml.f10673d = str4;
                    }
                }
                if (vp4Var.f17815d || vp4Var.f17816e != null) {
                    String str5 = vp4Var.f17813b;
                    if (str5 == null) {
                        ((List) ((v45) c2527ml.f10677w).f17465b).add("PHOTO_URL");
                    } else {
                        c2527ml.f10676v = str5;
                    }
                }
                m75.m7392q(c2527ml, (m75) this.f8405d, (va5) this.f8404c, this, ue5Var);
                break;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m6485n() {
        synchronized (this.f8405d) {
            try {
                for (f70 f70Var : (f70[]) this.f8404c) {
                    ArrayList arrayList = f70Var.f4861b;
                    if (!arrayList.isEmpty()) {
                        arrayList.clear();
                        f70Var.f4860a.m4060b(f70Var);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public /* synthetic */ void onComplete(Task task) {
        qr3 qr3Var = (qr3) this.f8403b;
        String str = (String) this.f8404c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.f8405d;
        w24 w24Var = qr3Var.f14353a;
        synchronized (w24Var) {
            w24Var.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    /* JADX INFO: renamed from: p */
    public File m6486p() {
        String str = (String) ((x94) this.f8404c).get();
        String str2 = (String) ((x94) this.f8405d).get();
        return new File(ba0.m1380s(new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length() + 3), str, "/", str2, ".pb"));
    }

    /* JADX INFO: renamed from: q */
    public so5 m6487q() throws GeneralSecurityException {
        v45 v45Var;
        e75 e75VarM1836b;
        yo5 yo5Var = (yo5) this.f8403b;
        if (yo5Var == null || (v45Var = (v45) this.f8404c) == null) {
            nl5.m7797e("Cannot build without parameters and/or key material");
            return null;
        }
        if (yo5Var.f19896a != ((e75) v45Var.f17465b).f4142a.length) {
            nl5.m7797e("Key size mismatch");
            return null;
        }
        if (yo5Var.mo2830a() && ((Integer) this.f8405d) == null) {
            nl5.m7797e("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((yo5) this.f8403b).mo2830a() && ((Integer) this.f8405d) != null) {
            nl5.m7797e("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        ll5 ll5Var = ((yo5) this.f8403b).f19899d;
        if (ll5Var == ll5.f10060w) {
            e75VarM1836b = c46.f2050a;
        } else if (ll5Var == ll5.f10059v) {
            e75VarM1836b = c46.m1835a(((Integer) this.f8405d).intValue());
        } else {
            if (ll5Var != ll5.f10058f) {
                C0522cg.m1953m("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(ll5Var)));
                return null;
            }
            e75VarM1836b = c46.m1836b(((Integer) this.f8405d).intValue());
        }
        return new so5((yo5) this.f8403b, (v45) this.f8404c, e75VarM1836b, (Integer) this.f8405d);
    }

    /* JADX INFO: renamed from: r */
    public zo5 m6488r() throws GeneralSecurityException {
        v45 v45Var;
        e75 e75VarM1836b;
        gp5 gp5Var = (gp5) this.f8403b;
        if (gp5Var == null || (v45Var = (v45) this.f8404c) == null) {
            nl5.m7797e("Cannot build without parameters and/or key material");
            return null;
        }
        if (gp5Var.f6063a != ((e75) v45Var.f17465b).f4142a.length) {
            nl5.m7797e("Key size mismatch");
            return null;
        }
        if (gp5Var.mo2830a() && ((Integer) this.f8405d) == null) {
            nl5.m7797e("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((gp5) this.f8403b).mo2830a() && ((Integer) this.f8405d) != null) {
            nl5.m7797e("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        zm5 zm5Var = ((gp5) this.f8403b).f6066d;
        if (zm5Var == zm5.f20641y) {
            e75VarM1836b = c46.f2050a;
        } else if (zm5Var == zm5.f20640x) {
            e75VarM1836b = c46.m1835a(((Integer) this.f8405d).intValue());
        } else {
            if (zm5Var != zm5.f20639w) {
                C0522cg.m1953m("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(zm5Var)));
                return null;
            }
            e75VarM1836b = c46.m1836b(((Integer) this.f8405d).intValue());
        }
        return new zo5((gp5) this.f8403b, (v45) this.f8404c, e75VarM1836b, (Integer) this.f8405d);
    }

    /* JADX INFO: renamed from: s */
    public hp5 m6489s() throws GeneralSecurityException {
        v45 v45Var;
        e75 e75VarM1836b;
        mp5 mp5Var = (mp5) this.f8403b;
        if (mp5Var == null || (v45Var = (v45) this.f8404c) == null) {
            nl5.m7797e("Cannot build without parameters and/or key material");
            return null;
        }
        if (mp5Var.f10731a != ((e75) v45Var.f17465b).f4142a.length) {
            nl5.m7797e("Key size mismatch");
            return null;
        }
        if (mp5Var.mo2830a() && ((Integer) this.f8405d) == null) {
            nl5.m7797e("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((mp5) this.f8403b).mo2830a() && ((Integer) this.f8405d) != null) {
            nl5.m7797e("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        po5 po5Var = ((mp5) this.f8403b).f10732b;
        if (po5Var == po5.f13575w) {
            e75VarM1836b = c46.f2050a;
        } else if (po5Var == po5.f13574v) {
            e75VarM1836b = c46.m1835a(((Integer) this.f8405d).intValue());
        } else {
            if (po5Var != po5.f13573f) {
                C0522cg.m1953m("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(po5Var)));
                return null;
            }
            e75VarM1836b = c46.m1836b(((Integer) this.f8405d).intValue());
        }
        return new hp5((mp5) this.f8403b, (v45) this.f8404c, e75VarM1836b, (Integer) this.f8405d);
    }

    /* JADX INFO: renamed from: t */
    public qv5 m6490t() throws GeneralSecurityException {
        v45 v45Var;
        e75 e75VarM1836b;
        yv5 yv5Var = (yv5) this.f8403b;
        if (yv5Var == null || (v45Var = (v45) this.f8404c) == null) {
            C0522cg.m1952l("Cannot build without parameters and/or key material");
            return null;
        }
        if (yv5Var.f20049a != ((e75) v45Var.f17465b).f4142a.length) {
            nl5.m7797e("Key size mismatch");
            return null;
        }
        if (yv5Var.mo2830a() && ((Integer) this.f8405d) == null) {
            nl5.m7797e("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((yv5) this.f8403b).mo2830a() && ((Integer) this.f8405d) != null) {
            nl5.m7797e("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        zm5 zm5Var = ((yv5) this.f8403b).f20050b;
        if (zm5Var == zm5.f20633H) {
            e75VarM1836b = c46.f2050a;
        } else if (zm5Var == zm5.f20632G) {
            e75VarM1836b = c46.m1835a(((Integer) this.f8405d).intValue());
        } else {
            if (zm5Var != zm5.f20631F) {
                C0522cg.m1953m("Unknown AesSivParameters.Variant: ".concat(String.valueOf(zm5Var)));
                return null;
            }
            e75VarM1836b = c46.m1836b(((Integer) this.f8405d).intValue());
        }
        return new qv5((yv5) this.f8403b, (v45) this.f8404c, e75VarM1836b, (Integer) this.f8405d);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        hc1 hc1Var = (hc1) task.getResult();
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(C0618a.m2197f(((i95) ((m21) this.f8405d)).f7080c));
        String str = hc1Var.f6497a;
        lh0.m7228k(str);
        String str2 = (String) this.f8403b;
        C1508h5 c1508h5 = (C1508h5) this.f8404c;
        firebaseAuth.getClass();
        lh0.m7225h(str);
        lh0.m7225h(str2);
        if (c1508h5 == null) {
            c1508h5 = new C1508h5(new C1466g5());
        }
        String str3 = firebaseAuth.f2663i;
        if (str3 != null) {
            c1508h5.f6361w = str3;
        }
        kx4 kx4Var = firebaseAuth.f2659e;
        kx4Var.getClass();
        c1508h5.f6362x = 7;
        return kx4Var.m6982B(new da5(str, str2, c1508h5));
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x004d A[EDGE_INSN: B:57:0x004d->B:55:0x004d BREAK  A[LOOP:1: B:25:0x006f->B:60:?], SYNTHETIC] */
    /* JADX INFO: renamed from: u */
    public void m6491u(v85 v85Var, Set set, String str) {
        s26[] s26VarArr;
        int i = 0;
        if (!set.isEmpty() && !((AtomicBoolean) this.f8403b).getAndSet(true)) {
            if (kl5.f9337c == null) {
                synchronized (kl5.class) {
                    try {
                        if (kl5.f9337c == null) {
                            kl5.f9337c = new kl5(0);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ((CopyOnWriteArrayList) kl5.f9337c.f9339b).add(0, new q26(i));
        }
        final byte[] bArrM10622j = v85Var.m10622j();
        ((ConcurrentHashMap) this.f8404c).compute(str, new BiFunction() { // from class: p26
            @Override // java.util.function.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                byte[] bArr = (byte[]) obj2;
                byte[] bArr2 = bArrM10622j;
                return Arrays.equals(bArr, bArr2) ? bArr : bArr2;
            }
        });
        Iterator it = set.iterator();
        while (it.hasNext()) {
            AtomicReference atomicReference = (AtomicReference) ((ConcurrentHashMap) this.f8405d).putIfAbsent((String) it.next(), new AtomicReference(new s26(str, bArrM10622j)));
            if (atomicReference != null) {
                while (true) {
                    Object obj = atomicReference.get();
                    if (obj instanceof s26) {
                        s26 s26Var = (s26) obj;
                        if (str.equals(s26Var.f15150a)) {
                            s26Var.m9730a(bArrM10622j);
                            break;
                        }
                        s26 s26Var2 = new s26(str, bArrM10622j);
                        s26VarArr = str.compareTo(s26Var.f15150a) < 0 ? new s26[]{s26Var2, s26Var} : new s26[]{s26Var, s26Var2};
                        do {
                            if (atomicReference.compareAndSet(obj, s26VarArr)) {
                                break;
                            }
                        } while (atomicReference.get() == obj);
                    } else {
                        s26[] s26VarArr2 = (s26[]) obj;
                        int iBinarySearch = Arrays.binarySearch(s26VarArr2, str);
                        if (iBinarySearch >= 0) {
                            s26VarArr2[iBinarySearch].m9730a(bArrM10622j);
                            break;
                        }
                        int i2 = ~iBinarySearch;
                        int length = s26VarArr2.length;
                        int i3 = length + 1;
                        int i4 = length - i2;
                        if (i4 == 0) {
                            s26VarArr = (s26[]) Arrays.copyOf(s26VarArr2, i3);
                        } else {
                            s26[] s26VarArr3 = new s26[i3];
                            System.arraycopy(s26VarArr2, 0, s26VarArr3, 0, i2);
                            System.arraycopy(s26VarArr2, i2, s26VarArr3, i2 + 1, i4);
                            s26VarArr = s26VarArr3;
                        }
                        s26VarArr[i2] = new s26(str, bArrM10622j);
                        do {
                            if (atomicReference.compareAndSet(obj, s26VarArr)) {
                                break;
                                break;
                            }
                        } while (atomicReference.get() == obj);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public synchronized void m6492v(long j, int i, int i2, long j2) {
        ((gu5) this.f8403b).f6175z.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AtomicLong atomicLong = (AtomicLong) this.f8405d;
        if (atomicLong.get() != -1 && jElapsedRealtime - atomicLong.get() <= 1800000) {
            return;
        }
        ((by0) this.f8404c).m1678c(new tc4(0, Arrays.asList(new tl2(36301, i, 0, j, j2, null, null, 0, i2)))).addOnFailureListener(new C2562nf(this, jElapsedRealtime));
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public void mo12158zza(String str) {
        switch (this.f8402a) {
            case 9:
                ((C0017ab) this.f8404c).mo12158zza(str);
                break;
            case 10:
                ((jf4) this.f8404c).mo12158zza(str);
                break;
            case 11:
                ((va5) this.f8404c).mo7394a(g36.m4036w(str));
                break;
            case 12:
                ((jf4) this.f8404c).mo12158zza(str);
                break;
            case 13:
                ((va5) this.f8404c).mo7394a(g36.m4036w(str));
                break;
            case 14:
                ((va5) this.f8404c).mo7394a(g36.m4036w(str));
                break;
            case 15:
                ((b85) this.f8403b).mo12158zza(str);
                break;
            default:
                ((va5) this.f8404c).mo7394a(g36.m4036w(str));
                break;
        }
    }

    public /* synthetic */ jf4(Object obj, Object obj2, Object obj3, int i) {
        this.f8402a = i;
        this.f8403b = obj;
        this.f8404c = obj2;
        this.f8405d = obj3;
    }

    public /* synthetic */ jf4(Object obj, Object obj2, Object obj3, int i, boolean z) {
        this.f8402a = i;
        this.f8403b = obj2;
        this.f8404c = obj3;
        this.f8405d = obj;
    }

    public jf4(int i) {
        this.f8402a = i;
        switch (i) {
            case 29:
                this.f8403b = new AtomicBoolean(false);
                new ConcurrentHashMap();
                this.f8404c = new ConcurrentHashMap();
                new ConcurrentHashMap();
                this.f8405d = new ConcurrentHashMap();
                break;
            default:
                this.f8403b = new i65("", 0L, null);
                this.f8404c = new i65("", 0L, null);
                this.f8405d = new ArrayList();
                break;
        }
    }

    public jf4(Context context, gu5 gu5Var) {
        this.f8402a = 24;
        this.f8405d = new AtomicLong(-1L);
        this.f8404c = new by0(context, null, by0.f1854n, new uc4("measurement:api"), ae1.f230c);
        this.f8403b = gu5Var;
    }

    public jf4(m75 m75Var, vp4 vp4Var, va5 va5Var) {
        this.f8402a = 16;
        this.f8403b = vp4Var;
        this.f8404c = va5Var;
        Objects.requireNonNull(m75Var);
        this.f8405d = m75Var;
    }

    public jf4(m75 m75Var, va5 va5Var, C0017ab c0017ab) {
        this.f8402a = 9;
        this.f8403b = va5Var;
        this.f8404c = c0017ab;
        Objects.requireNonNull(m75Var);
        this.f8405d = m75Var;
    }

    public jf4(m75 m75Var, zd5 zd5Var, va5 va5Var) {
        this.f8402a = 14;
        this.f8403b = zd5Var;
        this.f8404c = va5Var;
        Objects.requireNonNull(m75Var);
        this.f8405d = m75Var;
    }

    public jf4(m75 m75Var, lg5 lg5Var, va5 va5Var) {
        this.f8402a = 13;
        this.f8403b = lg5Var;
        this.f8404c = va5Var;
        Objects.requireNonNull(m75Var);
        this.f8405d = m75Var;
    }

    public jf4(m75 m75Var, qg5 qg5Var, va5 va5Var) {
        this.f8402a = 11;
        this.f8403b = qg5Var;
        this.f8404c = va5Var;
        Objects.requireNonNull(m75Var);
        this.f8405d = m75Var;
    }

    public jf4(b85 b85Var, b85 b85Var2, va5 va5Var, ue5 ue5Var) {
        this.f8402a = 15;
        this.f8403b = b85Var2;
        this.f8404c = va5Var;
        this.f8405d = ue5Var;
    }

    public jf4(final v85 v85Var, final String str) {
        this.f8402a = 28;
        this.f8403b = C2840tn.f16286f;
        final int i = 1;
        this.f8404c = jd1.m6414T(new x94(this) { // from class: d06

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ jf4 f3358b;

            {
                this.f3358b = this;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // p000.x94
            public final Object get() {
                long j;
                long j2;
                long j3;
                long j4;
                long j5;
                long j6;
                long j7;
                int i2 = i;
                Serializable serializable = v85Var;
                jf4 jf4Var = this.f3358b;
                switch (i2) {
                    case 0:
                        int i3 = cg1.f2238a;
                        int i4 = yn2.f19883A;
                        xn2 xn2VarM11353c = new xn2().m11353c(((String) serializable).getBytes());
                        ByteBuffer byteBuffer = xn2VarM11353c.f19077a;
                        byteBuffer.put((byte) 0);
                        char c = '\b';
                        if (byteBuffer.remaining() < 8) {
                            xn2VarM11353c.m11351a();
                        }
                        xn2 xn2VarM11353c2 = xn2VarM11353c.m11353c("".getBytes());
                        xn2VarM11353c2.m11351a();
                        ByteBuffer byteBuffer2 = xn2VarM11353c2.f19077a;
                        byteBuffer2.flip();
                        if (byteBuffer2.remaining() > 0) {
                            xn2VarM11353c2.f19082f = byteBuffer2.remaining() + xn2VarM11353c2.f19082f;
                            long j8 = 0;
                            switch (byteBuffer2.remaining()) {
                                case 1:
                                    j = 0;
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 2:
                                    c = '\b';
                                    j2 = 0;
                                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << c);
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 3:
                                    c = '\b';
                                    j3 = 0;
                                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << c);
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 4:
                                    c = '\b';
                                    j4 = 0;
                                    j3 = j4 ^ (((long) (byteBuffer2.get(3) & 255)) << 24);
                                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << c);
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 5:
                                    j5 = 0;
                                    j4 = j5 ^ (((long) (byteBuffer2.get(4) & 255)) << 32);
                                    j3 = j4 ^ (((long) (byteBuffer2.get(3) & 255)) << 24);
                                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << c);
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 6:
                                    j6 = 0;
                                    j5 = (((long) (byteBuffer2.get(5) & 255)) << 40) ^ j6;
                                    j4 = j5 ^ (((long) (byteBuffer2.get(4) & 255)) << 32);
                                    j3 = j4 ^ (((long) (byteBuffer2.get(3) & 255)) << 24);
                                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << c);
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 7:
                                    j6 = ((long) (byteBuffer2.get(6) & 255)) << 48;
                                    j5 = (((long) (byteBuffer2.get(5) & 255)) << 40) ^ j6;
                                    j4 = j5 ^ (((long) (byteBuffer2.get(4) & 255)) << 32);
                                    j3 = j4 ^ (((long) (byteBuffer2.get(3) & 255)) << 24);
                                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << c);
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 8:
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 9:
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 10:
                                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 11:
                                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 12:
                                    j8 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 13:
                                    j8 ^= ((long) (byteBuffer2.get(12) & 255)) << 32;
                                    j8 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 14:
                                    j8 ^= ((long) (byteBuffer2.get(13) & 255)) << 40;
                                    j8 ^= ((long) (byteBuffer2.get(12) & 255)) << 32;
                                    j8 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 15:
                                    j8 = ((long) (byteBuffer2.get(14) & 255)) << 48;
                                    j8 ^= ((long) (byteBuffer2.get(13) & 255)) << 40;
                                    j8 ^= ((long) (byteBuffer2.get(12) & 255)) << 32;
                                    j8 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                default:
                                    C0522cg.m1948h("Should never get here.");
                                    return null;
                            }
                        }
                        long j9 = xn2VarM11353c2.f19080d;
                        long j10 = xn2VarM11353c2.f19082f;
                        long j11 = j9 ^ j10;
                        long j12 = j10 ^ xn2VarM11353c2.f19081e;
                        long j13 = j11 + j12;
                        long j14 = j12 + j13;
                        long j15 = (j13 ^ (j13 >>> 33)) * (-49064778989728563L);
                        long j16 = (j15 ^ (j15 >>> 33)) * (-4265267296055464877L);
                        long j17 = (j14 ^ (j14 >>> 33)) * (-49064778989728563L);
                        long j18 = (j17 ^ (j17 >>> 33)) * (-4265267296055464877L);
                        long j19 = j18 ^ (j18 >>> 33);
                        long j20 = (j16 ^ (j16 >>> 33)) + j19;
                        xn2VarM11353c2.f19080d = j20;
                        xn2VarM11353c2.f19081e = j19 + j20;
                        byte[] bArrArray = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(xn2VarM11353c2.f19080d).putLong(xn2VarM11353c2.f19081e).array();
                        char[] cArr = zf1.f20480a;
                        new yf1(bArrArray);
                        return ((C2752rn) jf4Var.f8403b).m10072c((byte[]) bArrArray.clone());
                    default:
                        return ((C2752rn) jf4Var.f8403b).m10072c(((v85) serializable).m10622j());
                }
            }
        });
        final int i2 = 0;
        this.f8405d = jd1.m6414T(new x94(this) { // from class: d06

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ jf4 f3358b;

            {
                this.f3358b = this;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // p000.x94
            public final Object get() {
                long j;
                long j2;
                long j3;
                long j4;
                long j5;
                long j6;
                long j7;
                int i3 = i2;
                Serializable serializable = str;
                jf4 jf4Var = this.f3358b;
                switch (i3) {
                    case 0:
                        int i4 = cg1.f2238a;
                        int i5 = yn2.f19883A;
                        xn2 xn2VarM11353c = new xn2().m11353c(((String) serializable).getBytes());
                        ByteBuffer byteBuffer = xn2VarM11353c.f19077a;
                        byteBuffer.put((byte) 0);
                        char c = '\b';
                        if (byteBuffer.remaining() < 8) {
                            xn2VarM11353c.m11351a();
                        }
                        xn2 xn2VarM11353c2 = xn2VarM11353c.m11353c("".getBytes());
                        xn2VarM11353c2.m11351a();
                        ByteBuffer byteBuffer2 = xn2VarM11353c2.f19077a;
                        byteBuffer2.flip();
                        if (byteBuffer2.remaining() > 0) {
                            xn2VarM11353c2.f19082f = byteBuffer2.remaining() + xn2VarM11353c2.f19082f;
                            long j8 = 0;
                            switch (byteBuffer2.remaining()) {
                                case 1:
                                    j = 0;
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 2:
                                    c = '\b';
                                    j2 = 0;
                                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << c);
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 3:
                                    c = '\b';
                                    j3 = 0;
                                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << c);
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 4:
                                    c = '\b';
                                    j4 = 0;
                                    j3 = j4 ^ (((long) (byteBuffer2.get(3) & 255)) << 24);
                                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << c);
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 5:
                                    j5 = 0;
                                    j4 = j5 ^ (((long) (byteBuffer2.get(4) & 255)) << 32);
                                    j3 = j4 ^ (((long) (byteBuffer2.get(3) & 255)) << 24);
                                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << c);
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 6:
                                    j6 = 0;
                                    j5 = (((long) (byteBuffer2.get(5) & 255)) << 40) ^ j6;
                                    j4 = j5 ^ (((long) (byteBuffer2.get(4) & 255)) << 32);
                                    j3 = j4 ^ (((long) (byteBuffer2.get(3) & 255)) << 24);
                                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << c);
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 7:
                                    j6 = ((long) (byteBuffer2.get(6) & 255)) << 48;
                                    j5 = (((long) (byteBuffer2.get(5) & 255)) << 40) ^ j6;
                                    j4 = j5 ^ (((long) (byteBuffer2.get(4) & 255)) << 32);
                                    j3 = j4 ^ (((long) (byteBuffer2.get(3) & 255)) << 24);
                                    j2 = j3 ^ (((long) (byteBuffer2.get(2) & 255)) << 16);
                                    j = j2 ^ (((long) (byteBuffer2.get(1) & 255)) << c);
                                    j7 = j ^ ((long) (byteBuffer2.get(0) & 255));
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 8:
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 9:
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 10:
                                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 11:
                                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 12:
                                    j8 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 13:
                                    j8 ^= ((long) (byteBuffer2.get(12) & 255)) << 32;
                                    j8 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 14:
                                    j8 ^= ((long) (byteBuffer2.get(13) & 255)) << 40;
                                    j8 ^= ((long) (byteBuffer2.get(12) & 255)) << 32;
                                    j8 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                case 15:
                                    j8 = ((long) (byteBuffer2.get(14) & 255)) << 48;
                                    j8 ^= ((long) (byteBuffer2.get(13) & 255)) << 40;
                                    j8 ^= ((long) (byteBuffer2.get(12) & 255)) << 32;
                                    j8 ^= ((long) (byteBuffer2.get(11) & 255)) << 24;
                                    j8 ^= ((long) (byteBuffer2.get(10) & 255)) << 16;
                                    j8 ^= ((long) (byteBuffer2.get(9) & 255)) << 8;
                                    j8 ^= (long) (byteBuffer2.get(8) & 255);
                                    j7 = byteBuffer2.getLong();
                                    xn2VarM11353c2.f19080d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ xn2VarM11353c2.f19080d;
                                    xn2VarM11353c2.f19081e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                                    byteBuffer2.position(byteBuffer2.limit());
                                    break;
                                default:
                                    C0522cg.m1948h("Should never get here.");
                                    return null;
                            }
                        }
                        long j9 = xn2VarM11353c2.f19080d;
                        long j10 = xn2VarM11353c2.f19082f;
                        long j11 = j9 ^ j10;
                        long j12 = j10 ^ xn2VarM11353c2.f19081e;
                        long j13 = j11 + j12;
                        long j14 = j12 + j13;
                        long j15 = (j13 ^ (j13 >>> 33)) * (-49064778989728563L);
                        long j16 = (j15 ^ (j15 >>> 33)) * (-4265267296055464877L);
                        long j17 = (j14 ^ (j14 >>> 33)) * (-49064778989728563L);
                        long j18 = (j17 ^ (j17 >>> 33)) * (-4265267296055464877L);
                        long j19 = j18 ^ (j18 >>> 33);
                        long j20 = (j16 ^ (j16 >>> 33)) + j19;
                        xn2VarM11353c2.f19080d = j20;
                        xn2VarM11353c2.f19081e = j19 + j20;
                        byte[] bArrArray = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(xn2VarM11353c2.f19080d).putLong(xn2VarM11353c2.f19081e).array();
                        char[] cArr = zf1.f20480a;
                        new yf1(bArrArray);
                        return ((C2752rn) jf4Var.f8403b).m10072c((byte[]) bArrArray.clone());
                    default:
                        return ((C2752rn) jf4Var.f8403b).m10072c(((v85) serializable).m10622j());
                }
            }
        });
    }

    public jf4(i65 i65Var) {
        this.f8402a = 7;
        this.f8403b = i65Var;
        this.f8404c = i65Var.clone();
        this.f8405d = new ArrayList();
    }

    public jf4(ExecutorService executorService) {
        this.f8402a = 5;
        this.f8404c = new Handler(Looper.getMainLooper());
        this.f8405d = new rf1(this, 2);
        this.f8403b = new ExecutorC2514ma(executorService);
    }

    public jf4(Context context, TypedArray typedArray) {
        this.f8402a = 0;
        this.f8403b = context;
        this.f8404c = typedArray;
    }

    public jf4(Context context, LocationManager locationManager) {
        this.f8402a = 3;
        this.f8405d = new eq3();
        this.f8403b = context;
        this.f8404c = locationManager;
    }

    public /* synthetic */ jf4(int i, boolean z) {
        this.f8402a = i;
    }

    public jf4(C0618a c0618a, FirebaseMessaging firebaseMessaging, m11 m11Var) {
        this.f8402a = 1;
        this.f8403b = m11Var;
        this.f8404c = c0618a;
        this.f8405d = firebaseMessaging;
    }
}
