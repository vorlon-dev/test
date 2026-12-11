package p000;

import android.R;
import android.accounts.Account;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import com.zen.music.zenmusic.C1261R;
import io.flutter.embedding.android.KeyboardMap;
import io.ktor.sse.ServerSentEventKt;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: ab */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0017ab implements ic5 {

    /* JADX INFO: renamed from: a */
    public Object f179a;

    /* JADX INFO: renamed from: b */
    public Object f180b;

    /* JADX INFO: renamed from: c */
    public Object f181c;

    /* JADX INFO: renamed from: d */
    public Object f182d;

    /* JADX INFO: renamed from: e */
    public Object f183e;

    /* JADX INFO: renamed from: f */
    public Object f184f;

    public C0017ab(InterfaceC2870ue interfaceC2870ue) {
        this.f180b = new AtomicLong(-9223372034707292160L);
        this.f181c = new AtomicReference(null);
        this.f182d = new AtomicReference(null);
        vm0 vm0Var = vm0.f17763a;
        this.f183e = new vw3(vm0Var);
        a04 a04Var = new a04();
        this.f184f = a04Var;
        xx5 xx5Var = new xx5();
        xx5Var.f19272b = interfaceC2870ue;
        xx5Var.f19273c = vm0Var;
        this.f179a = xx5Var;
        a04Var.mo2193a(xx5Var, vm0Var);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m286a(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m287b(Context context, int i) {
        int iM11957c = zc4.m11957c(context, C1261R.attr.colorControlHighlight);
        int iM11956b = zc4.m11956b(context, C1261R.attr.colorButtonNormal);
        int[] iArr = zc4.f20433b;
        int[] iArr2 = zc4.f20435d;
        int iM7609b = n10.m7609b(iM11957c, i);
        return new ColorStateList(new int[][]{iArr, iArr2, zc4.f20434c, zc4.f20437f}, new int[]{iM11956b, iM7609b, n10.m7609b(iM11957c, i), i});
    }

    /* JADX INFO: renamed from: c */
    public static LayerDrawable m288c(yo3 yo3Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableM11728d = yo3Var.m11728d(context, C1261R.drawable.abc_star_black_48dp);
        Drawable drawableM11728d2 = yo3Var.m11728d(context, C1261R.drawable.abc_star_half_black_48dp);
        if ((drawableM11728d instanceof BitmapDrawable) && drawableM11728d.getIntrinsicWidth() == dimensionPixelSize && drawableM11728d.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableM11728d;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableM11728d.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableM11728d.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableM11728d2 instanceof BitmapDrawable) && drawableM11728d2.getIntrinsicWidth() == dimensionPixelSize && drawableM11728d2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableM11728d2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableM11728d2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableM11728d2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    /* JADX INFO: renamed from: f */
    public static void m289f(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM11725f;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = C0471bb.f1415b;
        }
        PorterDuff.Mode mode2 = C0471bb.f1415b;
        synchronized (C0471bb.class) {
            porterDuffColorFilterM11725f = yo3.m11725f(i, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterM11725f);
    }

    /* JADX INFO: renamed from: d */
    public ColorStateList m290d(Context context, int i) {
        if (i == C1261R.drawable.abc_edit_text_material) {
            return vx5.m10764c(context, C1261R.color.abc_tint_edittext);
        }
        if (i == 2131165284) {
            return vx5.m10764c(context, C1261R.color.abc_tint_switch_track);
        }
        if (i != C1261R.drawable.abc_switch_thumb_material) {
            if (i == C1261R.drawable.abc_btn_default_mtrl_shape) {
                return m287b(context, zc4.m11957c(context, C1261R.attr.colorButtonNormal));
            }
            if (i == C1261R.drawable.abc_btn_borderless_material) {
                return m287b(context, 0);
            }
            if (i == C1261R.drawable.abc_btn_colored_material) {
                return m287b(context, zc4.m11957c(context, C1261R.attr.colorAccent));
            }
            if (i == 2131165279 || i == C1261R.drawable.abc_spinner_textfield_background_material) {
                return vx5.m10764c(context, C1261R.color.abc_tint_spinner);
            }
            if (m286a(i, (int[]) this.f180b)) {
                return zc4.m11958d(context, C1261R.attr.colorControlNormal);
            }
            if (m286a(i, (int[]) this.f183e)) {
                return vx5.m10764c(context, C1261R.color.abc_tint_default);
            }
            if (m286a(i, (int[]) this.f184f)) {
                return vx5.m10764c(context, C1261R.color.abc_tint_btn_checkable);
            }
            if (i == C1261R.drawable.abc_seekbar_thumb_material) {
                return vx5.m10764c(context, C1261R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListM11958d = zc4.m11958d(context, C1261R.attr.colorSwitchThumbNormal);
        if (colorStateListM11958d == null || !colorStateListM11958d.isStateful()) {
            iArr[0] = zc4.f20433b;
            iArr2[0] = zc4.m11956b(context, C1261R.attr.colorSwitchThumbNormal);
            iArr[1] = zc4.f20436e;
            iArr2[1] = zc4.m11957c(context, C1261R.attr.colorControlActivated);
            iArr[2] = zc4.f20437f;
            iArr2[2] = zc4.m11957c(context, C1261R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = zc4.f20433b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListM11958d.getColorForState(iArr3, 0);
            iArr[1] = zc4.f20436e;
            iArr2[1] = zc4.m11957c(context, C1261R.attr.colorControlActivated);
            iArr[2] = zc4.f20437f;
            iArr2[2] = colorStateListM11958d.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* JADX INFO: renamed from: e */
    public void m291e(Bundle bundle, String str, boolean z) {
        String str2;
        String strEncodeToString;
        int iM387a;
        bundle.putString("scope", ProxyConfig.MATCH_ALL_SCHEMES);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        C0618a c0618a = (C0618a) this.f179a;
        c0618a.m2200a();
        bundle.putString("gmp_app_id", c0618a.f2643c.f18661b);
        bundle.putString("gmsv", Integer.toString(((x70) this.f180b).m11180f()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((x70) this.f180b).m11179d());
        x70 x70Var = (x70) this.f180b;
        synchronized (x70Var) {
            try {
                if (((String) x70Var.f18761f) == null) {
                    x70Var.m11183i();
                }
                str2 = (String) x70Var.f18761f;
            } catch (Throwable th) {
                throw th;
            }
        }
        bundle.putString("app_ver_name", str2);
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(((C0618a) this.f179a).getName().getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        if (z) {
            C0618a c0618a2 = (C0618a) this.f179a;
            c0618a2.m2200a();
            bundle.putString("Goog-Api-Key", c0618a2.f2643c.f18660a);
        }
        try {
            String str3 = ((C2419kl) Tasks.await(((l11) ((m11) this.f184f)).m7029e())).f9322a;
            if (TextUtils.isEmpty(str3)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str3);
            }
        } catch (InterruptedException e) {
            e = e;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        } catch (ExecutionException e2) {
            e = e2;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((l11) ((m11) this.f184f)).m7028c()));
        bundle.putString("cliv", "fcm-25.1.3");
        lg1 lg1Var = (lg1) ((uh3) this.f183e).get();
        jk0 jk0Var = (jk0) ((uh3) this.f182d).get();
        if (lg1Var == null || jk0Var == null || (iM387a = ((aj0) lg1Var).m387a()) == 1) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(ba0.m1357C(iM387a)));
        bundle.putString("Firebase-Client", jk0Var.m6526a());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: g */
    public AbstractC2856u0 m292g() {
        AtomicLong atomicLong;
        long j;
        final int i;
        ListenableFuture listenableFutureM10623a;
        vm0 vm0Var = vm0.f17763a;
        a04 a04Var = (a04) this.f184f;
        if (a04Var.isDone()) {
            return a04Var;
        }
        do {
            atomicLong = (AtomicLong) this.f180b;
            j = atomicLong.get();
            i = (int) (j >>> 32);
        } while (!atomicLong.compareAndSet(j, (((long) (((int) j) + 1)) & KeyboardMap.kValueMask) | (((long) i) << 32)));
        AtomicReference atomicReference = (AtomicReference) this.f182d;
        a04 a04Var2 = new a04();
        ListenableFuture listenableFuture = (ListenableFuture) atomicReference.getAndSet(a04Var2);
        if (listenableFuture == null) {
            wx4 wx4VarM333a = ad6.m333a(new C2990x7(this, i, 8));
            ql4 ql4Var = new ql4();
            ql4Var.f14238x = new pl4(ql4Var, wx4VarM333a);
            vm0Var.execute(ql4Var);
            listenableFutureM10623a = ql4Var;
        } else {
            InterfaceC2915ve interfaceC2915ve = new InterfaceC2915ve() { // from class: fa6
                @Override // p000.InterfaceC2915ve
                public final /* synthetic */ ListenableFuture apply(Object obj) {
                    return this.f4920a.m308x(i);
                }
            };
            int i2 = ad6.f221a;
            listenableFutureM10623a = va1.m10623a(listenableFuture, Throwable.class, new u46(4, fb6.m3591a(), interfaceC2915ve), (vw3) this.f183e);
        }
        a04Var2.m10225n(listenableFutureM10623a);
        ja6 ja6Var = new ja6(this, i);
        a04Var2.mo2193a(new uk0(this, a04Var2, ja6Var, 23, false), vm0Var);
        return ja6Var;
    }

    /* JADX INFO: renamed from: h */
    public Task m293h(String str, Boolean bool) {
        Task taskM303s;
        if (lh0.m7219T(str)) {
            str = ProxyConfig.MATCH_ALL_SCHEMES;
        }
        if (!bool.booleanValue() && (taskM303s = m303s(str)) != null) {
            return taskM303s;
        }
        FirebaseAuth firebaseAuth = (FirebaseAuth) this.f183e;
        kx4 kx4Var = firebaseAuth.f2659e;
        String str2 = firebaseAuth.f2665k;
        kx4Var.getClass();
        return kx4Var.m6982B(new k95(str2)).continueWithTask(new se3(this, str, 21, false));
    }

    /* JADX INFO: renamed from: i */
    public Task m294i(String str, Boolean bool, RecaptchaAction recaptchaAction) {
        if (lh0.m7219T(str)) {
            str = ProxyConfig.MATCH_ALL_SCHEMES;
        }
        Task taskM303s = m303s(str);
        if (bool.booleanValue() || taskM303s == null) {
            taskM303s = m293h(str, bool);
        }
        return taskM303s.continueWithTask(new m75(this, recaptchaAction));
    }

    /* JADX INFO: renamed from: j */
    public ro5 m295j() throws GeneralSecurityException {
        if (((Integer) this.f179a) == null) {
            nl5.m7797e("AES key size is not set");
            return null;
        }
        if (((Integer) this.f180b) == null) {
            nl5.m7797e("HMAC key size is not set");
            return null;
        }
        if (((Integer) this.f181c) == null) {
            nl5.m7797e("iv size is not set");
            return null;
        }
        Integer num = (Integer) this.f182d;
        if (num == null) {
            nl5.m7797e("tag size is not set");
            return null;
        }
        if (((qo5) this.f183e) == null) {
            nl5.m7797e("hash type is not set");
            return null;
        }
        if (((po5) this.f184f) == null) {
            nl5.m7797e("variant is not set");
            return null;
        }
        int iIntValue = num.intValue();
        qo5 qo5Var = (qo5) this.f183e;
        if (qo5Var == qo5.f14290c) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (qo5Var == qo5.f14291d) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (qo5Var == qo5.f14292e) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (qo5Var == qo5.f14293f) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (qo5Var != qo5.f14294v) {
                nl5.m7797e("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new ro5(((Integer) this.f179a).intValue(), ((Integer) this.f180b).intValue(), ((Integer) this.f181c).intValue(), ((Integer) this.f182d).intValue(), (po5) this.f184f, (qo5) this.f183e);
    }

    /* JADX INFO: renamed from: k */
    public xw5 m296k() throws GeneralSecurityException {
        vw5 vw5Var = (vw5) this.f179a;
        if (vw5Var == null) {
            nl5.m7797e("Elliptic curve type is not set");
            return null;
        }
        if (((uw5) this.f180b) == null) {
            nl5.m7797e("Hash type is not set");
            return null;
        }
        if (((um5) this.f182d) == null) {
            nl5.m7797e("DEM parameters are not set");
            return null;
        }
        if (((po5) this.f183e) == null) {
            nl5.m7797e("Variant is not set");
            return null;
        }
        vw5 vw5Var2 = vw5.f17927e;
        if (vw5Var != vw5Var2 && ((ww5) this.f181c) == null) {
            nl5.m7797e("Point format is not set");
            return null;
        }
        if (vw5Var != vw5Var2 || ((ww5) this.f181c) == null) {
            return new xw5((vw5) this.f179a, (uw5) this.f180b, (ww5) this.f181c, (um5) this.f182d, (po5) this.f183e, (e75) this.f184f);
        }
        nl5.m7797e("For Curve25519 point format must not be set");
        return null;
    }

    /* JADX INFO: renamed from: l */
    public void m297l(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 24 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.f179a = Integer.valueOf(i);
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public void mo224m(pb5 pb5Var) {
        zd5 zd5Var = new zd5((String) this.f179a, (String) this.f180b, (String) this.f181c, (String) this.f182d, ((ue5) pb5Var).f16940b, 2);
        m75 m75Var = (m75) this.f184f;
        ((sb5) m75Var.f10401b).m9806b(zd5Var, new jf4(m75Var, (va5) this.f183e, this));
    }

    /* JADX INFO: renamed from: n */
    public void m298n(um5 um5Var) throws GeneralSecurityException {
        if (!xw5.f19250g.contains(um5Var)) {
            throw new GeneralSecurityException(n32.m7633i("Invalid DEM parameters ", String.valueOf(um5Var), "; only AES128_GCM_RAW, AES256_GCM_RAW, AES128_CTR_HMAC_SHA256_RAW, AES256_CTR_HMAC_SHA256_RAW XCHACHA20_POLY1305_RAW and AES256_SIV_RAW are currently supported."));
        }
        this.f182d = um5Var;
    }

    /* JADX INFO: renamed from: o */
    public boolean m299o() {
        String strM11006a;
        we5 we5Var = (we5) this.f181c;
        if (we5Var == null || (strM11006a = we5Var.m11006a("PHONE_PROVIDER")) == null) {
            return false;
        }
        return strM11006a.equals("AUDIT");
    }

    /* JADX INFO: renamed from: p */
    public void m300p(int i) throws InvalidAlgorithmParameterException {
        if (i < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i)));
        }
        this.f180b = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: q */
    public void m301q(String str) {
        im4.m4974D(r66.f14619a.matcher(str).matches(), "Module must match [a-z]+(_[a-z]+)*: %s", str);
        im4.m4974D(!r66.f14621c.contains(str), "Module name is reserved and cannot be used: %s", str);
        this.f181c = str;
    }

    /* JADX INFO: renamed from: r */
    public boolean m302r(String str) {
        boolean z;
        String strM11006a;
        synchronized (this.f179a) {
            we5 we5Var = (we5) this.f181c;
            z = (we5Var == null || (strM11006a = we5Var.m11006a(str)) == null || (!strM11006a.equals("ENFORCE") && !strM11006a.equals("AUDIT"))) ? false : true;
        }
        return z;
    }

    /* JADX INFO: renamed from: s */
    public Task m303s(String str) {
        Task task;
        synchronized (this.f179a) {
            task = (Task) ((HashMap) this.f180b).get(str);
        }
        return task;
    }

    /* JADX INFO: renamed from: t */
    public void m304t(int i) throws GeneralSecurityException {
        if (i < 12 || i > 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i)));
        }
        this.f181c = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: u */
    public void m305u(String str) {
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        Pattern pattern = r66.f14619a;
        this.f183e = str;
    }

    /* JADX INFO: renamed from: v */
    public Uri m306v() {
        String strM7636l;
        String str = (String) this.f180b;
        String str2 = (String) this.f181c;
        Account account = m66.f10381a;
        Account account2 = (Account) this.f182d;
        im4.m4974D(account2.type.indexOf(58) == -1, "Account type contains ':'.", new Object[0]);
        im4.m4974D(account2.type.indexOf(47) == -1, "Account type contains '/'.", new Object[0]);
        im4.m4974D(account2.name.indexOf(47) == -1, "Account name contains '/'.", new Object[0]);
        if (m66.f10381a.equals(account2)) {
            strM7636l = "shared";
        } else {
            String str3 = account2.type;
            String str4 = account2.name;
            strM7636l = n32.m7636l(new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str4).length()), str3, ServerSentEventKt.COLON, str4);
        }
        String str5 = (String) this.f183e;
        StringBuilder sb = new StringBuilder(strM7636l.length() + str2.length() + str.length() + 2 + 1 + 1 + String.valueOf(str5).length());
        ba0.m1356B(sb, "/", str, "/", str2);
        String strM1380s = ba0.m1380s(sb, "/", strM7636l, "/", str5);
        um3 um3VarM3438g = ((er1) this.f184f).m3438g();
        Pattern pattern = b76.f1375a;
        return new Uri.Builder().scheme("android").authority((String) this.f179a).path(strM1380s).encodedFragment(um3VarM3438g.isEmpty() ? null : "transform=".concat(new d22("+").m2861b(um3VarM3438g))).build();
    }

    /* JADX INFO: renamed from: w */
    public void m307w(int i) throws GeneralSecurityException {
        if (i < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i)));
        }
        this.f182d = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: x */
    public AbstractC2856u0 m308x(int i) {
        vm0 vm0Var;
        AtomicLong atomicLong = (AtomicLong) this.f180b;
        if (((int) (atomicLong.get() >>> 32)) > i) {
            wq1 wq1Var = wq1.f18506w;
            return wq1Var != null ? wq1Var : new wq1();
        }
        la6 la6Var = new la6(i);
        while (true) {
            AtomicReference atomicReference = (AtomicReference) this.f181c;
            la6 la6Var2 = (la6) atomicReference.get();
            if (la6Var2 != null && la6Var2.f9761w > i) {
                wq1 wq1Var2 = wq1.f18506w;
                return wq1Var2 != null ? wq1Var2 : new wq1();
            }
            do {
                if (atomicReference.compareAndSet(la6Var2, la6Var)) {
                    if (((int) (atomicLong.get() >>> 32)) > i) {
                        la6Var.cancel(true);
                        while (!atomicReference.compareAndSet(la6Var, null) && atomicReference.get() == la6Var) {
                        }
                        return la6Var;
                    }
                    xx5 xx5Var = (xx5) this.f179a;
                    InterfaceC2870ue interfaceC2870ue = (InterfaceC2870ue) xx5Var.f19272b;
                    if (interfaceC2870ue == null || (vm0Var = (vm0) xx5Var.f19273c) == null) {
                        la6Var.m10225n((a04) this.f184f);
                        return la6Var;
                    }
                    wx4 wx4VarM333a = ad6.m333a(interfaceC2870ue);
                    ql4 ql4Var = new ql4();
                    ql4Var.f14238x = new pl4(ql4Var, wx4VarM333a);
                    vm0Var.execute(ql4Var);
                    la6Var.m10225n(ql4Var);
                    return la6Var;
                }
            } while (atomicReference.get() == la6Var2);
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public void mo12158zza(String str) {
        ((va5) this.f183e).mo7394a(g36.m4036w(str));
    }

    public /* synthetic */ C0017ab(Context context) {
        this.f180b = "files";
        this.f181c = "common";
        this.f182d = r66.f14620b;
        this.f183e = "";
        this.f184f = ir1.m5732i();
        im4.m4974D(context != null, "Context cannot be null", new Object[0]);
        this.f179a = context.getPackageName();
    }

    public C0017ab(C0618a c0618a, FirebaseAuth firebaseAuth) {
        jk4 jk4Var = new jk4(11);
        this.f179a = new Object();
        this.f180b = new HashMap();
        this.f182d = c0618a;
        this.f183e = firebaseAuth;
        this.f184f = jk4Var;
    }
}
