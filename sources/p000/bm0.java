package p000;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.widget.AbsSeekBar;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.C0620b;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class bm0 implements ix3, SuccessContinuation, l00, w53, fw0, ic5, OnFailureListener, ok5, sa1, a56 {

    /* JADX INFO: renamed from: d */
    public static final int[] f1633d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: e */
    public static final Status f1634e = new Status(8, "The connection to Google Play services was lost", null, null);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1635a;

    /* JADX INFO: renamed from: b */
    public Object f1636b;

    /* JADX INFO: renamed from: c */
    public Object f1637c;

    public bm0(int i) {
        this.f1635a = i;
        switch (i) {
            case 4:
                this.f1636b = new ReentrantLock();
                this.f1637c = new LinkedHashMap();
                break;
            case 8:
                this.f1636b = new AtomicReference(yq1.f19927b);
                this.f1637c = new lx4(13);
                break;
            case 12:
                this.f1636b = new wq2();
                this.f1637c = new b04();
                m1563s(w53.f18067j);
                break;
            case 20:
                this.f1636b = new HashMap();
                this.f1637c = new kj5(6);
                kj5 kj5Var = new kj5(0);
                tk5 tk5Var = tk5.BITWISE_AND;
                ArrayList arrayList = kj5Var.f9298a;
                arrayList.add(tk5Var);
                arrayList.add(tk5.BITWISE_LEFT_SHIFT);
                arrayList.add(tk5.BITWISE_NOT);
                arrayList.add(tk5.BITWISE_OR);
                arrayList.add(tk5.BITWISE_RIGHT_SHIFT);
                arrayList.add(tk5.BITWISE_UNSIGNED_RIGHT_SHIFT);
                arrayList.add(tk5.BITWISE_XOR);
                m1540P(kj5Var);
                kj5 kj5Var2 = new kj5(1);
                tk5 tk5Var2 = tk5.EQUALS;
                ArrayList arrayList2 = kj5Var2.f9298a;
                arrayList2.add(tk5Var2);
                arrayList2.add(tk5.GREATER_THAN);
                arrayList2.add(tk5.GREATER_THAN_EQUALS);
                arrayList2.add(tk5.IDENTITY_EQUALS);
                arrayList2.add(tk5.IDENTITY_NOT_EQUALS);
                arrayList2.add(tk5.LESS_THAN);
                arrayList2.add(tk5.LESS_THAN_EQUALS);
                arrayList2.add(tk5.NOT_EQUALS);
                m1540P(kj5Var2);
                kj5 kj5Var3 = new kj5(2);
                tk5 tk5Var3 = tk5.APPLY;
                ArrayList arrayList3 = kj5Var3.f9298a;
                arrayList3.add(tk5Var3);
                arrayList3.add(tk5.BLOCK);
                arrayList3.add(tk5.BREAK);
                arrayList3.add(tk5.CASE);
                arrayList3.add(tk5.DEFAULT);
                arrayList3.add(tk5.CONTINUE);
                arrayList3.add(tk5.DEFINE_FUNCTION);
                arrayList3.add(tk5.FN);
                arrayList3.add(tk5.IF);
                arrayList3.add(tk5.QUOTE);
                arrayList3.add(tk5.RETURN);
                arrayList3.add(tk5.SWITCH);
                arrayList3.add(tk5.TERNARY);
                m1540P(kj5Var3);
                kj5 kj5Var4 = new kj5(3);
                tk5 tk5Var4 = tk5.AND;
                ArrayList arrayList4 = kj5Var4.f9298a;
                arrayList4.add(tk5Var4);
                arrayList4.add(tk5.NOT);
                arrayList4.add(tk5.OR);
                m1540P(kj5Var4);
                kj5 kj5Var5 = new kj5(4);
                tk5 tk5Var5 = tk5.FOR_IN;
                ArrayList arrayList5 = kj5Var5.f9298a;
                arrayList5.add(tk5Var5);
                arrayList5.add(tk5.FOR_IN_CONST);
                arrayList5.add(tk5.FOR_IN_LET);
                arrayList5.add(tk5.FOR_LET);
                arrayList5.add(tk5.FOR_OF);
                arrayList5.add(tk5.FOR_OF_CONST);
                arrayList5.add(tk5.FOR_OF_LET);
                arrayList5.add(tk5.WHILE);
                m1540P(kj5Var5);
                kj5 kj5Var6 = new kj5(5);
                tk5 tk5Var6 = tk5.ADD;
                ArrayList arrayList6 = kj5Var6.f9298a;
                arrayList6.add(tk5Var6);
                arrayList6.add(tk5.DIVIDE);
                arrayList6.add(tk5.MODULUS);
                arrayList6.add(tk5.MULTIPLY);
                arrayList6.add(tk5.NEGATE);
                arrayList6.add(tk5.POST_DECREMENT);
                arrayList6.add(tk5.POST_INCREMENT);
                arrayList6.add(tk5.PRE_DECREMENT);
                arrayList6.add(tk5.PRE_INCREMENT);
                arrayList6.add(tk5.SUBTRACT);
                m1540P(kj5Var6);
                kj5 kj5Var7 = new kj5(7);
                tk5 tk5Var7 = tk5.ASSIGN;
                ArrayList arrayList7 = kj5Var7.f9298a;
                arrayList7.add(tk5Var7);
                arrayList7.add(tk5.CONST);
                arrayList7.add(tk5.CREATE_ARRAY);
                arrayList7.add(tk5.CREATE_OBJECT);
                arrayList7.add(tk5.EXPRESSION_LIST);
                arrayList7.add(tk5.GET);
                arrayList7.add(tk5.GET_INDEX);
                arrayList7.add(tk5.GET_PROPERTY);
                arrayList7.add(tk5.NULL);
                arrayList7.add(tk5.SET_PROPERTY);
                arrayList7.add(tk5.TYPEOF);
                arrayList7.add(tk5.UNDEFINED);
                arrayList7.add(tk5.VAR);
                m1540P(kj5Var7);
                break;
            default:
                this.f1636b = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
                this.f1637c = new a45(this);
                break;
        }
    }

    /* JADX INFO: renamed from: A */
    public static final bm0 m1524A(v45 v45Var, g16 g16Var, byte[] bArr) throws GeneralSecurityException, IOException {
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) v45Var.f17465b;
        try {
            hh5 hh5Var = hh5.f6619a;
            rb6 rb6VarM9489t = rb6.m9489t(byteArrayInputStream, hh5Var);
            byteArrayInputStream.close();
            if (rb6VarM9489t.m9493x().mo372b() == 0) {
                nl5.m7797e("empty keyset");
                return null;
            }
            try {
                zd6 zd6VarM11961v = zd6.m11961v(g16Var.mo1339a(rb6VarM9489t.m9493x().m11296m(), bArr), hh5Var);
                if (zd6VarM11961v == null || zd6VarM11961v.m11966t() <= 0) {
                    throw new GeneralSecurityException("empty keyset");
                }
                return m1526C(zd6VarM11961v);
            } catch (th5 unused) {
                nl5.m7797e("invalid keyset, corrupted key material");
                return null;
            }
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: B */
    public static final bm0 m1525B(l95 l95Var) throws GeneralSecurityException {
        boolean z;
        int i;
        um5 um5VarM6432i0 = (um5) l95Var.f9750b;
        if (um5VarM6432i0 == null) {
            try {
                jf4 jf4VarM11480a = um5VarM6432i0 instanceof h36 ? ((h36) um5VarM6432i0).f6337a : y36.f19368b.m11480a(um5VarM6432i0);
                md6 md6VarM8036t = od6.m8036t();
                md6VarM8036t.m7469g((String) jf4VarM11480a.f8404c);
                md6VarM8036t.m7470h((xg5) jf4VarM11480a.f8403b);
                md6VarM8036t.m7471i(jd1.m6427e0((xm5) jf4VarM11480a.f8405d));
                um5VarM6432i0 = jd1.m6432i0(((od6) md6VarM8036t.m6825d()).m9843c());
            } catch (GeneralSecurityException e) {
                throw new j40("Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat(String.valueOf(um5VarM6432i0)), e, 13);
            }
        }
        pe6 pe6Var = new pe6();
        ArrayList<dm5> arrayList = (ArrayList) pe6Var.f13394b;
        dm5 dm5Var = new dm5(um5VarM6432i0);
        sn5 sn5Var = sn5.f15610v;
        dm5Var.f3815c = sn5Var;
        dm5Var.f3813a = true;
        Iterator it = arrayList.iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            ((dm5) it.next()).f3813a = false;
        }
        arrayList.add(dm5Var);
        if (pe6Var.f13393a) {
            nl5.m7797e("KeysetHandle.Builder#build must only be called once");
            return null;
        }
        pe6Var.f13393a = true;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size() - 1; i2++) {
            if (((dm5) arrayList.get(i2)).f3815c == sn5Var && ((dm5) arrayList.get(i2 + 1)).f3815c != sn5Var) {
                nl5.m7797e("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                return null;
            }
        }
        HashSet hashSet = new HashSet();
        Integer numValueOf = null;
        for (dm5 dm5Var2 : arrayList) {
            dm5Var2.getClass();
            um5 um5Var = dm5Var2.f3814b;
            sn5 sn5Var2 = dm5Var2.f3815c;
            if (sn5Var2 == null) {
                nl5.m7797e("No ID was set (with withFixedId or withRandomId)");
                return null;
            }
            if (sn5Var2 == sn5Var) {
                int i3 = 0;
                while (true) {
                    if (i3 != 0 && !hashSet.contains(Integer.valueOf(i3))) {
                        break;
                    }
                    Charset charset = m56.f10359a;
                    i3 = 0;
                    while (i3 == 0) {
                        byte[] bArrM4056a = g56.m4056a(4);
                        i3 = (bArrM4056a[3] & 255) | ((bArrM4056a[0] & 255) << 24) | ((bArrM4056a[1] & 255) << 16) | ((bArrM4056a[2] & 255) << 8);
                    }
                }
                i = i3;
            } else {
                i = 0;
            }
            if (hashSet.contains(Integer.valueOf(i))) {
                throw new GeneralSecurityException(vc4.m10662o(i, "Id ", " is used twice in the keyset"));
            }
            hashSet.add(Integer.valueOf(i));
            em5 em5Var = new em5(p36.f13117b.m8731a(um5Var, um5Var.mo2830a() ? Integer.valueOf(i) : null), 2, i, dm5Var2.f3813a, false);
            if (dm5Var2.f3813a) {
                if (numValueOf != null) {
                    nl5.m7797e("Two primaries were set");
                    return null;
                }
                numValueOf = Integer.valueOf(i);
            }
            arrayList2.add(em5Var);
        }
        if (numValueOf == null) {
            nl5.m7797e("No primary was set");
            return null;
        }
        bm0 bm0Var = new bm0(arrayList2, (HashMap) pe6Var.f13395c, 23, z);
        bm0Var.m1536L();
        return bm0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    public static final bm0 m1526C(zd6 zd6Var) throws GeneralSecurityException {
        dc0 a36Var;
        boolean z;
        rn5 rn5Var = gk5.f5981g;
        if (zd6Var.m11966t() <= 0) {
            nl5.m7797e("empty keyset");
            return null;
        }
        xp0 xp0Var = xp0.f19108v;
        ArrayList arrayList = new ArrayList(zd6Var.m11966t());
        Iterator it = zd6Var.m11965A().iterator();
        while (true) {
            int i = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            if (!it.hasNext()) {
                List<em5> listUnmodifiableList = Collections.unmodifiableList(arrayList);
                if ((sn5.class.equals(bn5.class) ? sn5.class.cast(rn5Var) : (!sn5.class.equals(sn5.class) || ((AtomicBoolean) cv5.f3272a.f17465b).get()) ? null : sn5.class.cast(new sn5(objArr == true ? 1 : 0))) == null) {
                    HashSet hashSet = new HashSet();
                    Object[] objArr5 = false;
                    for (em5 em5Var : listUnmodifiableList) {
                        int i2 = em5Var.f4476d;
                        if (hashSet.contains(Integer.valueOf(i2))) {
                            throw new GeneralSecurityException(vc4.m10662o(i2, "KeyID ", " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing."));
                        }
                        hashSet.add(Integer.valueOf(i2));
                        if (em5Var.f4477e) {
                            objArr5 = true;
                        }
                    }
                    if (objArr5 == false) {
                        nl5.m7797e("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
                        return null;
                    }
                }
                return new bm0(listUnmodifiableList, new HashMap(), 23, objArr2 == true ? 1 : 0);
            }
            wd6 wd6Var = (wd6) it.next();
            int iM10993u = wd6Var.m10993u();
            try {
                w92 w92VarM1527D = m1527D(wd6Var);
                bn5 bn5Var = (bn5) (bn5.class.equals(bn5.class) ? bn5.class.cast(rn5Var) : (!bn5.class.equals(sn5.class) || ((AtomicBoolean) cv5.f3272a.f17465b).get()) ? null : bn5.class.cast(new sn5(objArr4 == true ? 1 : 0)));
                if (bn5Var == null) {
                    throw new GeneralSecurityException("Passed in configuration cannot be used to serialize into proto keyset format.");
                }
                a36Var = bn5Var.mo1586d(w92VarM1527D);
                z = false;
            } catch (GeneralSecurityException e) {
                if ((sn5.class.equals(bn5.class) ? sn5.class.cast(rn5Var) : (!sn5.class.equals(sn5.class) || ((AtomicBoolean) cv5.f3272a.f17465b).get()) ? null : sn5.class.cast(new sn5(objArr3 == true ? 1 : 0))) == null) {
                    throw e;
                }
                a36Var = new a36(m1527D(wd6Var), xp0Var);
                z = true;
            }
            dc0 dc0Var = a36Var;
            if ((sn5.class.equals(bn5.class) ? sn5.class.cast(rn5Var) : (!sn5.class.equals(sn5.class) || ((AtomicBoolean) cv5.f3272a.f17465b).get()) ? null : sn5.class.cast(new sn5(i))) == null && !m1529Q(wd6Var.m10990A())) {
                nl5.m7797e("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
                return null;
            }
            arrayList.add(new em5(dc0Var, wd6Var.m10990A(), iM10993u, iM10993u == zd6Var.m11967y(), z));
        }
    }

    /* JADX INFO: renamed from: D */
    public static w92 m1527D(wd6 wd6Var) {
        return w92.m10899i(wd6Var.m10994z().m4910A(), wd6Var.m10994z().m4912z(), jd1.m6438l0(wd6Var.m10994z().m4911x()), jd1.m6434j0(wd6Var.m10991C()), wd6Var.m10991C() == 4 ? null : Integer.valueOf(wd6Var.m10993u()));
    }

    /* JADX INFO: renamed from: E */
    public static kx4 m1528E() {
        kx4 kx4Var = new kx4();
        kx4Var.f9527a = new HashMap();
        kx4Var.f9528b = new HashMap();
        return kx4Var;
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m1529Q(int i) {
        int i2 = pl5.f13525a[ba0.m1357C(i)];
        return i2 == 1 || i2 == 2 || i2 == 3;
    }

    /* JADX INFO: renamed from: F */
    public Enum m1530F(Object obj) throws GeneralSecurityException {
        Enum r1 = (Enum) ((Map) this.f1637c).get(obj);
        if (r1 != null) {
            return r1;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(obj)));
    }

    /* JADX INFO: renamed from: G */
    public Object m1531G(Enum r2) throws GeneralSecurityException {
        Object obj = ((Map) this.f1636b).get(r2);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(r2)));
    }

    /* JADX INFO: renamed from: H */
    public Object m1532H(dl5 dl5Var, Class cls) throws GeneralSecurityException {
        String str;
        List list = (List) this.f1636b;
        zd6 zd6VarM1546W = m1546W();
        int i = vn5.f17776a;
        int iM11967y = zd6VarM1546W.m11967y();
        int i2 = 0;
        boolean z = false;
        for (wd6 wd6Var : zd6VarM1546W.m11965A()) {
            if (wd6Var.m10990A() == 2) {
                if (!wd6Var.m10992t()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(wd6Var.m10993u())));
                }
                if (wd6Var.m10991C() == 1) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(wd6Var.m10993u())));
                }
                if (wd6Var.m10990A() == 1) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(wd6Var.m10993u())));
                }
                if (wd6Var.m10993u() == iM11967y) {
                    if (z) {
                        nl5.m7797e("keyset contains multiple primary keys");
                        return null;
                    }
                    z = true;
                }
                i2++;
            }
        }
        if (i2 == 0) {
            nl5.m7797e("keyset must contain at least one ENABLED key");
            return null;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((em5) list.get(i3)).f4478f || !m1529Q(((em5) list.get(i3)).f4474b)) {
                dc0 dc0Var = ((em5) list.get(i3)).f4473a;
                if (dc0Var instanceof a36) {
                    xp0 xp0Var = xp0.f19108v;
                    w92 w92Var = ((a36) dc0Var).f67j;
                    a36.m147D0(w92Var, xp0Var);
                    str = (String) w92Var.f18165b;
                } else {
                    str = "(unknown)";
                }
                throw new GeneralSecurityException("Key parsing of key with index " + i3 + " and type_url " + str + " failed, unable to get primitive");
            }
        }
        return dl5Var.mo3130a(this, cls);
    }

    /* JADX INFO: renamed from: I */
    public em5 m1533I(int i) {
        List list = (List) this.f1636b;
        if (i < 0 || i >= list.size()) {
            C0522cg.m1949i(n32.m7628d(i, list.size(), "Invalid index ", " for keyset of size "));
            return null;
        }
        em5 em5Var = (em5) list.get(i);
        if (!m1529Q(em5Var.f4474b)) {
            C0522cg.m1953m(vc4.m10662o(i, "Keyset-Entry at position ", " has wrong status"));
            return null;
        }
        if (!em5Var.f4478f) {
            return (em5) list.get(i);
        }
        C0522cg.m1953m(vc4.m10662o(i, "Keyset-Entry at position ", " didn't parse correctly"));
        return null;
    }

    /* JADX INFO: renamed from: J */
    public mp5 m1534J() throws GeneralSecurityException {
        Integer num = (Integer) this.f1636b;
        if (num == null) {
            nl5.m7797e("Key size is not set");
            return null;
        }
        if (((po5) this.f1637c) != null) {
            return new mp5(num.intValue(), (po5) this.f1637c);
        }
        nl5.m7797e("Variant is not set");
        return null;
    }

    /* JADX INFO: renamed from: K */
    public k26 m1535K(int i, String str, boolean z) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.f1636b;
        k26 k26Var = (k26) atomicReferenceArray.get(i);
        if (k26Var != null) {
            return k26Var;
        }
        t16 t16VarM3554g = ((f55) this.f1637c).m3554g(str, z);
        while (!atomicReferenceArray.compareAndSet(i, null, t16VarM3554g)) {
            if (atomicReferenceArray.get(i) != null) {
                k26 k26Var2 = (k26) atomicReferenceArray.get(i);
                k26Var2.getClass();
                return k26Var2;
            }
        }
        return t16VarM3554g;
    }

    /* JADX INFO: renamed from: L */
    public void m1536L() {
        if (((Map) this.f1637c).get(g36.class) == null) {
            return;
        }
        xh2.m11303i();
    }

    /* JADX INFO: renamed from: M */
    public void m1537M(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.f1636b = Integer.valueOf(i);
    }

    /* JADX INFO: renamed from: N */
    public void m1538N(wx4 wx4Var, g16 g16Var, byte[] bArr) throws GeneralSecurityException, IOException {
        zd6 zd6VarM1546W = m1546W();
        byte[] bArrMo1340b = g16Var.mo1340b(zd6VarM1546W.m9843c(), bArr);
        qb6 qb6VarM9492w = rb6.m9492w();
        ah5 ah5VarM11293e = xg5.m11293e(bArrMo1340b, 0, bArrMo1340b.length);
        qb6VarM9492w.m6826e();
        rb6.m9490u((rb6) qb6VarM9492w.f9243b, ah5VarM11293e);
        fe6 fe6VarM10696a = vn5.m10696a(zd6VarM1546W);
        qb6VarM9492w.m6826e();
        rb6.m9491v((rb6) qb6VarM9492w.f9243b, fe6VarM10696a);
        if (((SharedPreferences.Editor) wx4Var.f18595b).putString((String) wx4Var.f18596c, im4.m4972B(((rb6) qb6VarM9492w.m6825d()).m9843c())).commit()) {
            return;
        }
        gu0.m4318i("Failed to write to SharedPreferences");
    }

    /* JADX INFO: renamed from: O */
    public void m1539O(l95 l95Var) throws GeneralSecurityException, IOException {
        String str;
        zd6 zd6VarM1546W = m1546W();
        for (wd6 wd6Var : zd6VarM1546W.m11965A()) {
            if (wd6Var.m10994z().m4911x() == 1 || wd6Var.m10994z().m4911x() == 2 || wd6Var.m10994z().m4911x() == 3) {
                switch (wd6Var.m10994z().m4911x()) {
                    case 1:
                        str = "UNKNOWN_KEYMATERIAL";
                        break;
                    case 2:
                        str = "SYMMETRIC";
                        break;
                    case 3:
                        str = "ASYMMETRIC_PRIVATE";
                        break;
                    case 4:
                        str = "ASYMMETRIC_PUBLIC";
                        break;
                    case 5:
                        str = "REMOTE";
                        break;
                    case 6:
                        str = "UNRECOGNIZED";
                        break;
                    default:
                        throw null;
                }
                throw new GeneralSecurityException(n32.m7634j("keyset contains key material of type ", str, " for type url ", wd6Var.m10994z().m4910A()));
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) l95Var.f9750b;
        try {
            zd6 zd6Var = zd6VarM1546W;
            int iMo7490b = zd6Var.mo7490b(null);
            if (iMo7490b > 4096) {
                iMo7490b = 4096;
            }
            gh5 gh5Var = new gh5(byteArrayOutputStream, iMo7490b);
            zd6Var.m7492k(gh5Var);
            if (gh5Var.f5920d > 0) {
                gh5Var.m4177Q();
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    /* JADX INFO: renamed from: P */
    public void m1540P(kj5 kj5Var) {
        Iterator it = kj5Var.f9298a.iterator();
        while (it.hasNext()) {
            ((HashMap) this.f1636b).put(Integer.valueOf(((tk5) it.next()).f16239a).toString(), kj5Var);
        }
    }

    /* JADX INFO: renamed from: R */
    public bm0 m1541R() throws GeneralSecurityException {
        dc0 a36Var;
        List<em5> list = (List) this.f1636b;
        ArrayList arrayList = new ArrayList(list.size());
        for (em5 em5Var : list) {
            if (em5Var.m3424a() instanceof gy5) {
                a36Var = ((gy5) em5Var.m3424a()).mo3479D0();
            } else {
                if (!(em5Var.m3424a() instanceof a36)) {
                    throw new GeneralSecurityException("Cannot get Public Key for key of type ".concat(String.valueOf(em5Var.m3424a().getClass())));
                }
                w92 w92Var = ((a36) em5Var.m3424a()).f67j;
                String str = (String) w92Var.f18165b;
                w26 w26VarM6238e = j26.f8132d.m6238e(str);
                if (!(w26VarM6238e instanceof d36)) {
                    throw new GeneralSecurityException(n32.m7633i("manager for key type ", str, " is not a PrivateKeyManager"));
                }
                d36 d36Var = (d36) w26VarM6238e;
                w92 w92VarM10899i = w92.m10899i(d36Var.f18039a, (xg5) w92Var.f18166c, jd1.m6438l0(d36Var.f18041c), jd1.m6434j0(4), null);
                y36 y36Var = y36.f19368b;
                dc0 dc0VarMo1586d = ((i56) y36Var.f19369a.get()).mo1586d(w92VarM10899i);
                if (!(dc0VarMo1586d instanceof gy5)) {
                    nl5.m7797e("Key not private key");
                    return null;
                }
                w92 w92VarMo1585b = ((i56) y36Var.f19369a.get()).mo1585b(((gy5) dc0VarMo1586d).mo3479D0());
                hd6 hd6VarM4905t = id6.m4905t();
                String str2 = (String) w92VarMo1585b.f18165b;
                hd6VarM4905t.m6826e();
                id6.m4907v((id6) hd6VarM4905t.f9243b, str2);
                xg5 xg5Var = (xg5) w92VarMo1585b.f18166c;
                hd6VarM4905t.m6826e();
                id6.m4908w((id6) hd6VarM4905t.f9243b, xg5Var);
                int iM6428f0 = jd1.m6428f0((zm5) w92VarMo1585b.f18167d);
                hd6VarM4905t.m6826e();
                id6.m4906u((id6) hd6VarM4905t.f9243b, iM6428f0);
                id6 id6Var = (id6) hd6VarM4905t.m6825d();
                a36Var = new a36(w92.m10899i(id6Var.m4910A(), id6Var.m4912z(), jd1.m6438l0(id6Var.m4911x()), (xm5) w92Var.f18168e, (Integer) w92Var.f18169f), null);
            }
            em5 em5Var2 = new em5(a36Var, em5Var.f4474b, em5Var.f4476d, em5Var.f4477e, false);
            int i = em5Var.f4476d;
            Integer numMo148B0 = a36Var.mo148B0();
            if (numMo148B0 != null && numMo148B0.intValue() != i) {
                nl5.m7797e("Wrong ID set for key with ID requirement");
                return null;
            }
            arrayList.add(em5Var2);
        }
        bm0 bm0Var = new bm0(arrayList, (Map) this.f1637c, 23, false);
        bm0Var.m1536L();
        return bm0Var;
    }

    /* JADX INFO: renamed from: S */
    public mi5 m1542S(lb4 lb4Var, mi5 mi5Var) {
        yk3.m11639E(lb4Var);
        if (!(mi5Var instanceof xi5)) {
            return mi5Var;
        }
        xi5 xi5Var = (xi5) mi5Var;
        ArrayList arrayList = xi5Var.f19008b;
        String str = xi5Var.f19007a;
        HashMap map = (HashMap) this.f1636b;
        return (map.containsKey(str) ? (kj5) map.get(str) : (kj5) this.f1637c).m6850a(str, lb4Var, arrayList);
    }

    /* JADX INFO: renamed from: T */
    public k26 m1543T(long j, int i, String str) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.f1636b;
        k26 k26Var = (k26) atomicReferenceArray.get(i);
        if (k26Var != null) {
            return k26Var;
        }
        e26 e26Var = new e26(str, (a70) ((f55) this.f1637c).f4841b, j);
        while (!atomicReferenceArray.compareAndSet(i, null, e26Var)) {
            if (atomicReferenceArray.get(i) != null) {
                k26 k26Var2 = (k26) atomicReferenceArray.get(i);
                k26Var2.getClass();
                return k26Var2;
            }
        }
        return e26Var;
    }

    /* JADX INFO: renamed from: U */
    public em5 m1544U() {
        for (em5 em5Var : (List) this.f1636b) {
            if (em5Var != null && em5Var.f4477e) {
                if (em5Var.f4475c == ll5.f10055c) {
                    return em5Var;
                }
                C0522cg.m1953m("Keyset has primary which isn't enabled");
                return null;
            }
        }
        C0522cg.m1953m("Keyset has no valid primary");
        return null;
    }

    /* JADX INFO: renamed from: V */
    public k26 m1545V(int i, String str, String str2) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.f1636b;
        k26 k26Var = (k26) atomicReferenceArray.get(i);
        if (k26Var != null) {
            return k26Var;
        }
        h26 h26Var = new h26(str, (a70) ((f55) this.f1637c).f4841b, str2);
        while (!atomicReferenceArray.compareAndSet(i, null, h26Var)) {
            if (atomicReferenceArray.get(i) != null) {
                k26 k26Var2 = (k26) atomicReferenceArray.get(i);
                k26Var2.getClass();
                return k26Var2;
            }
        }
        return h26Var;
    }

    /* JADX INFO: renamed from: W */
    public zd6 m1546W() {
        try {
            xd6 xd6VarM11964z = zd6.m11964z();
            for (em5 em5Var : (List) this.f1636b) {
                dc0 dc0VarM3424a = em5Var.m3424a();
                int i = em5Var.f4476d;
                int i2 = em5Var.f4474b;
                bn5 bn5Var = (bn5) (bn5.class.equals(bn5.class) ? bn5.class.cast(gk5.f5981g) : (!bn5.class.equals(sn5.class) || ((AtomicBoolean) cv5.f3272a.f17465b).get()) ? null : bn5.class.cast(new sn5(0)));
                if (bn5Var == null) {
                    throw new GeneralSecurityException("Passed in configuration cannot be used to parse and serialize proto keysets.");
                }
                w92 w92VarMo1585b = bn5Var.mo1585b(dc0VarM3424a);
                Integer numMo148B0 = dc0VarM3424a.mo148B0();
                if (numMo148B0 != null && numMo148B0.intValue() != i) {
                    throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
                }
                vd6 vd6VarM10985B = wd6.m10985B();
                hd6 hd6VarM4905t = id6.m4905t();
                String str = (String) w92VarMo1585b.f18165b;
                hd6VarM4905t.m6826e();
                id6.m4907v((id6) hd6VarM4905t.f9243b, str);
                xg5 xg5Var = (xg5) w92VarMo1585b.f18166c;
                hd6VarM4905t.m6826e();
                id6.m4908w((id6) hd6VarM4905t.f9243b, xg5Var);
                int iM6428f0 = jd1.m6428f0((zm5) w92VarMo1585b.f18167d);
                hd6VarM4905t.m6826e();
                id6.m4906u((id6) hd6VarM4905t.f9243b, iM6428f0);
                vd6VarM10985B.m6826e();
                wd6.m10987w((wd6) vd6VarM10985B.f9243b, (id6) hd6VarM4905t.m6825d());
                vd6VarM10985B.m6826e();
                ((wd6) vd6VarM10985B.f9243b).zzg = vc4.m10651d(i2);
                vd6VarM10985B.m6826e();
                ((wd6) vd6VarM10985B.f9243b).zzh = i;
                int iM6427e0 = jd1.m6427e0((xm5) w92VarMo1585b.f18168e);
                vd6VarM10985B.m6826e();
                ((wd6) vd6VarM10985B.f9243b).zzi = vc4.m10653f(iM6427e0);
                wd6 wd6Var = (wd6) vd6VarM10985B.m6825d();
                xd6VarM11964z.m6826e();
                zd6.m11963x((zd6) xd6VarM11964z.f9243b, wd6Var);
                if (em5Var.f4477e) {
                    xd6VarM11964z.m6826e();
                    ((zd6) xd6VarM11964z.f9243b).zze = i;
                }
            }
            return (zd6) xd6VarM11964z.m6825d();
        } catch (GeneralSecurityException e) {
            a34.m143q(e);
            return null;
        }
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: a */
    public void mo1547a(fl2 fl2Var) {
        ((l00) this.f1636b).mo1547a(fl2Var);
    }

    @Override // p000.ix3
    /* JADX INFO: renamed from: b */
    public r42 mo1548b(d42 d42Var) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f1637c;
        Class clsM7202A = lh0.m7202A(d42Var);
        Object c2673pu = concurrentHashMap.get(clsM7202A);
        if (c2673pu == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsM7202A, (c2673pu = new C2673pu((r42) ((n91) this.f1636b).invoke(d42Var))))) != null) {
            c2673pu = objPutIfAbsent;
        }
        return ((C2673pu) c2673pu).f13682a;
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: c */
    public void mo1549c(kl5 kl5Var) {
        ((l00) this.f1636b).mo1549c(kl5Var);
    }

    @Override // p000.ok5
    /* JADX INFO: renamed from: d */
    public lb4 mo1550d(mi5 mi5Var) {
        lb4 lb4VarM7135u = ((lb4) this.f1636b).m7135u();
        lb4VarM7135u.m7140z((String) this.f1637c, mi5Var);
        return lb4VarM7135u;
    }

    @Override // p000.a56
    /* JADX INFO: renamed from: e */
    public Object mo175e(em5 em5Var) throws GeneralSecurityException {
        Class cls;
        x46 x46Var = (x46) this.f1636b;
        eo5 eo5Var = (eo5) this.f1637c;
        dc0 dc0VarM3424a = em5Var.m3424a();
        switch (eo5Var.f4512a) {
            case 0:
                cls = yk5.class;
                break;
            case 1:
                cls = bl5.class;
                break;
            case 2:
                cls = gl5.class;
                break;
            case 3:
                cls = fl5.class;
                break;
            case 4:
                cls = v66.class;
                break;
            default:
                cls = rm5.class;
                break;
        }
        z46 z46Var = new z46(dc0VarM3424a.getClass(), cls);
        HashMap map = x46Var.f18714a;
        if (map.containsKey(z46Var)) {
            return ((v46) map.get(z46Var)).f17468c.mo1598b(dc0VarM3424a);
        }
        throw new GeneralSecurityException(n32.m7633i("No PrimitiveConstructor for ", String.valueOf(z46Var), " available, see https://developers.google.com/tink/faq/registration_errors"));
    }

    /* JADX INFO: renamed from: f */
    public void m1551f(HashMap map) {
        for (Map.Entry entry : map.entrySet()) {
            ((Bundle) this.f1637c).putString((String) entry.getKey(), (String) entry.getValue());
        }
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: g */
    public void mo1552g() {
        ((l00) this.f1636b).mo1552g();
    }

    @Override // p000.th3
    public Object get() {
        dl4 dl4Var = new dl4(2);
        dl4 dl4Var2 = new dl4(1);
        Object obj = ((th3) this.f1636b).get();
        th3 th3Var = (th3) this.f1637c;
        return new gs3(dl4Var, dl4Var2, C1319dl.f3768f, (yt3) obj, th3Var);
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: h */
    public void mo1553h(j64 j64Var, k00 k00Var, fl2 fl2Var) {
        by3 by3Var = ((dz1) this.f1637c).f3983b.f4694b;
        if (j64Var.m6332f()) {
            ((me2) by3Var.f1865c).mo4527b();
        } else {
            ((me2) by3Var.f1866d).mo4527b();
        }
        ((l00) this.f1636b).mo1553h(j64Var, k00Var, fl2Var);
    }

    /* JADX INFO: renamed from: i */
    public void m1554i(char c) {
        StringBuilder sb = (StringBuilder) this.f1637c;
        if (sb != null) {
            sb.append(c);
            return;
        }
        if (((String) this.f1636b) == null) {
            this.f1636b = String.valueOf(c);
            return;
        }
        StringBuilder sbM6343b = j74.m6343b();
        this.f1637c = sbM6343b;
        sbM6343b.append((String) this.f1636b);
        this.f1636b = null;
        ((StringBuilder) this.f1637c).append(c);
    }

    /* JADX INFO: renamed from: j */
    public void m1555j(String str) {
        StringBuilder sb = (StringBuilder) this.f1637c;
        if (sb != null) {
            sb.append(str);
            return;
        }
        if (((String) this.f1636b) == null) {
            this.f1636b = str;
            return;
        }
        StringBuilder sbM6343b = j74.m6343b();
        this.f1637c = sbM6343b;
        sbM6343b.append((String) this.f1636b);
        this.f1636b = null;
        ((StringBuilder) this.f1637c).append(str);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX INFO: renamed from: k */
    public CctBackendFactory m1556k(String str) {
        Bundle bundle;
        Map map;
        Object obj;
        if (((Map) this.f1637c) == null) {
            Context context = (Context) this.f1636b;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.f1637c = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.f1637c = map;
        }
        String str4 = (String) ((Map) this.f1637c).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public File m1557l() {
        if (((File) this.f1636b) == null) {
            synchronized (this) {
                try {
                    if (((File) this.f1636b) == null) {
                        String str = "PersistedInstallation." + ((C0618a) this.f1637c).m2203g() + ".json";
                        C0618a c0618a = (C0618a) this.f1637c;
                        c0618a.m2200a();
                        File file = new File(c0618a.f2641a.getNoBackupFilesDir(), str);
                        this.f1636b = file;
                        if (file.exists()) {
                            return (File) this.f1636b;
                        }
                        C0618a c0618a2 = (C0618a) this.f1637c;
                        c0618a2.m2200a();
                        File file2 = new File(c0618a2.f2641a.getFilesDir(), str);
                        if (file2.exists() && !file2.renameTo((File) this.f1636b)) {
                            Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                            return file2;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (File) this.f1636b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public /* synthetic */ void mo224m(pb5 pb5Var) {
        ((va5) this.f1636b).zza();
    }

    /* JADX INFO: renamed from: n */
    public ArrayList m1558n(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1636b;
        fr3 fr3VarM3858o = fr3.m3858o(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            fr3VarM3858o.mo3862N(1);
        } else {
            fr3VarM3858o.mo3859B(1, str);
        }
        workDatabase_Impl.m1615b();
        Cursor cursorM1619k = workDatabase_Impl.m1619k(fr3VarM3858o);
        try {
            ArrayList arrayList = new ArrayList(cursorM1619k.getCount());
            while (cursorM1619k.moveToNext()) {
                arrayList.add(cursorM1619k.isNull(0) ? null : cursorM1619k.getString(0));
            }
            return arrayList;
        } finally {
            cursorM1619k.close();
            fr3VarM3858o.m3866p();
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean m1559o() {
        return (((StringBuilder) this.f1637c) == null && ((String) this.f1636b) == null) ? false : true;
    }

    @Override // p000.sa1
    public void onFailure(Throwable th) {
        zx5 zx5Var = (zx5) this.f1637c;
        zx5Var.mo1242N();
        gu5 gu5Var = (gu5) zx5Var.f19021a;
        zx5Var.f20829x = false;
        zx5Var.m12115m0().add((o26) this.f1636b);
        if (zx5Var.f20830y > ((Integer) tq5.f16442v0.m9898a(null)).intValue()) {
            zx5Var.f20830y = 1;
            cs5 cs5Var = gu5Var.f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3251x.m12037c(cs5.m2778W(gu5Var.m4333r().m6579U()), cs5.m2778W(th.toString()), "registerTriggerAsync failed. May try later. App ID, throwable");
            return;
        }
        cs5 cs5Var2 = gu5Var.f6170f;
        gu5.m4323m(cs5Var2);
        cs5Var2.f3251x.m12038d("registerTriggerAsync failed. App ID, delay in seconds, throwable", cs5.m2778W(gu5Var.m4333r().m6579U()), cs5.m2778W(String.valueOf(zx5Var.f20830y)), cs5.m2778W(th.toString()));
        int i = zx5Var.f20830y;
        if (zx5Var.f20831z == null) {
            zx5Var.f20831z = new fw5(zx5Var, gu5Var, 1);
        }
        zx5Var.f20831z.m11325b(((long) i) * 1000);
        int i2 = zx5Var.f20830y;
        zx5Var.f20830y = i2 + i2;
    }

    @Override // p000.sa1
    public void onSuccess(Object obj) {
        zx5 zx5Var = (zx5) this.f1637c;
        zx5Var.mo1242N();
        gu5 gu5Var = (gu5) zx5Var.f19021a;
        bt5 bt5Var = gu5Var.f6169e;
        gu5.m4321k(bt5Var);
        SparseArray sparseArrayM1642U = bt5Var.m1642U();
        o26 o26Var = (o26) this.f1636b;
        sparseArrayM1642U.put(o26Var.f11561c, Long.valueOf(o26Var.f11560b));
        bt5 bt5Var2 = gu5Var.f6169e;
        gu5.m4321k(bt5Var2);
        int[] iArr = new int[sparseArrayM1642U.size()];
        long[] jArr = new long[sparseArrayM1642U.size()];
        for (int i = 0; i < sparseArrayM1642U.size(); i++) {
            iArr[i] = sparseArrayM1642U.keyAt(i);
            jArr[i] = ((Long) sparseArrayM1642U.valueAt(i)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        bt5Var2.f1732C.m1683B(bundle);
        zx5Var.f20829x = false;
        zx5Var.f20830y = 1;
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4323m(cs5Var);
        cs5Var.f3243B.m12036b(o26Var.f11559a, "Successfully registered trigger URI");
        zx5Var.m12116n0();
    }

    /* JADX INFO: renamed from: p */
    public void m1560p(String str, String str2) {
        ArrayList arrayList = ((eg1) this.f1637c).f4309b;
        if (str.isEmpty()) {
            C0522cg.m1952l("name is empty");
            return;
        }
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                C0522cg.m1952l(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i2), str));
                return;
            }
        }
        if (str2 == null) {
            C0522cg.m1952l("value == null");
            return;
        }
        int length2 = str2.length();
        for (int i3 = 0; i3 < length2; i3++) {
            char cCharAt2 = str2.charAt(i3);
            if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                C0522cg.m1952l(String.format(Locale.US, "Unexpected char %#04x at %d in header value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i3), str2));
                return;
            }
        }
        while (i < arrayList.size()) {
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
        arrayList.add(str);
        arrayList.add(str2.trim());
    }

    /* JADX INFO: renamed from: q */
    public void m1561q(C2838tl c2838tl) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", c2838tl.f16241a);
            jSONObject.put("Status", ba0.m1357C(c2838tl.f16242b));
            jSONObject.put("AuthToken", c2838tl.f16243c);
            jSONObject.put("RefreshToken", c2838tl.f16244d);
            jSONObject.put("TokenCreationEpochInSecs", c2838tl.f16246f);
            jSONObject.put("ExpiresInSecs", c2838tl.f16245e);
            jSONObject.put("FisError", c2838tl.f16247g);
            C0618a c0618a = (C0618a) this.f1637c;
            c0618a.m2200a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", c0618a.f2641a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(m1557l())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: r */
    public void mo1562r(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.f1636b;
        jf4 jf4VarM6474i = jf4.m6474i(absSeekBar.getContext(), attributeSet, f1633d, i);
        Drawable drawableM6480g = jf4VarM6474i.m6480g(0);
        if (drawableM6480g != null) {
            if (drawableM6480g instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableM6480g;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable drawableM1567w = m1567w(animationDrawable.getFrame(i2), true);
                    drawableM1567w.setLevel(10000);
                    animationDrawable2.addFrame(drawableM1567w, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                drawableM6480g = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(drawableM6480g);
        }
        Drawable drawableM6480g2 = jf4VarM6474i.m6480g(1);
        if (drawableM6480g2 != null) {
            absSeekBar.setProgressDrawable(m1567w(drawableM6480g2, false));
        }
        jf4VarM6474i.m6483k();
    }

    /* JADX INFO: renamed from: s */
    public void m1563s(oq4 oq4Var) {
        b04 b04Var = (b04) this.f1637c;
        ((wq2) this.f1636b).m11054i(oq4Var);
        if (oq4Var instanceof u53) {
            b04Var.m1304i((u53) oq4Var);
        } else if (oq4Var instanceof s53) {
            b04Var.m1305j(((s53) oq4Var).f15203j);
        }
    }

    /* JADX INFO: renamed from: t */
    public C2838tl m1564t() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(m1557l());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, 16384);
                    if (i < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        int iOptInt = jSONObject.optInt("Status", 0);
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i2 = C2838tl.f16240h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i3 = ba0.m1361G(5)[iOptInt];
        if (i3 == 0) {
            C0522cg.m1954n("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i3 != 0) {
            return new C2838tl(strOptString, i3, strOptString2, strOptString3, jOptLong2, jOptLong, strOptString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i3 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        C0522cg.m1953m(ba0.m1377p("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) throws Throwable {
        ?? r2;
        FileWriter fileWriter;
        ?? r3 = 0;
        switch (this.f1635a) {
            case 6:
                Boolean bool = (Boolean) obj;
                mb0 mb0Var = (mb0) this.f1637c;
                if (bool.booleanValue()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
                    }
                    boolean zBooleanValue = bool.booleanValue();
                    C1466g5 c1466g5 = mb0Var.f10440b;
                    if (zBooleanValue) {
                        ((TaskCompletionSource) c1466g5.f5619i).trySetResult(null);
                        return ((Task) this.f1636b).onSuccessTask(mb0Var.f10443e.f5782a, new kd1(this, 7));
                    }
                    c1466g5.getClass();
                    C0522cg.m1953m("An invalid data collection token was used.");
                    return null;
                }
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
                }
                Iterator it = kz0.m7008h(((File) mb0Var.f10445g.f9546c).listFiles(mb0.f10437t)).iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
                kz0 kz0Var = mb0Var.f10451m.f4700b.f208b;
                ad0.m326b(kz0.m7008h(((File) kz0Var.f9548e).listFiles()));
                ad0.m326b(kz0.m7008h(((File) kz0Var.f9549f).listFiles()));
                ad0.m326b(kz0.m7008h(((File) kz0Var.f9550v).listFiles()));
                mb0Var.f10456r.trySetResult(null);
                return Tasks.forResult(null);
            default:
                C2527ml c2527ml = (C2527ml) this.f1637c;
                JSONObject jSONObject = (JSONObject) ((ExecutorService) ((gd0) this.f1636b).f5784c.f3595b).submit(new CallableC3044ye(this, 5)).get();
                if (jSONObject != null) {
                    d04 d04VarM4295x = ((gr3) c2527ml.f10675f).m4295x(jSONObject);
                    kl5 kl5Var = (kl5) c2527ml.f10676v;
                    long j = d04VarM4295x.f3353c;
                    kl5Var.getClass();
                    boolean zIsLoggable = Log.isLoggable("FirebaseCrashlytics", 2);
                    if (zIsLoggable) {
                        r2 = zIsLoggable;
                        Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
                        r2 = "Writing settings to cache file...";
                    }
                    try {
                        try {
                            try {
                                r2 = zIsLoggable;
                                jSONObject.put("expires_at", j);
                                try {
                                    fileWriter = new FileWriter((File) kl5Var.f9339b);
                                    try {
                                        fileWriter.write(jSONObject.toString());
                                        fileWriter.flush();
                                        r2 = fileWriter;
                                    } catch (Exception e) {
                                        e = e;
                                        Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                                        r2 = fileWriter;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    fileWriter = null;
                                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                                    r2 = fileWriter;
                                    u30.m10294o(r2, "Failed to close settings writer.");
                                    C2527ml.m7521d("Loaded settings: ", jSONObject);
                                    String str = ((j04) c2527ml.f10674e).f8094f;
                                    SharedPreferences.Editor editorEdit = ((Context) c2527ml.f10673d).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                                    editorEdit.putString("existing_instance_identifier", str);
                                    editorEdit.apply();
                                    ((AtomicReference) c2527ml.f10678x).set(d04VarM4295x);
                                    ((TaskCompletionSource) ((AtomicReference) c2527ml.f10679y).get()).trySetResult(d04VarM4295x);
                                    return Tasks.forResult(null);
                                }
                            } catch (Exception e3) {
                                e = e3;
                            }
                            u30.m10294o(r2, "Failed to close settings writer.");
                            C2527ml.m7521d("Loaded settings: ", jSONObject);
                            String str2 = ((j04) c2527ml.f10674e).f8094f;
                            SharedPreferences.Editor editorEdit2 = ((Context) c2527ml.f10673d).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                            editorEdit2.putString("existing_instance_identifier", str2);
                            editorEdit2.apply();
                            ((AtomicReference) c2527ml.f10678x).set(d04VarM4295x);
                            ((TaskCompletionSource) ((AtomicReference) c2527ml.f10679y).get()).trySetResult(d04VarM4295x);
                        } catch (Throwable th) {
                            th = th;
                            r3 = r2;
                            u30.m10294o(r3, "Failed to close settings writer.");
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        u30.m10294o(r3, "Failed to close settings writer.");
                        throw th;
                    }
                    break;
                }
                return Tasks.forResult(null);
        }
    }

    public String toString() {
        switch (this.f1635a) {
            case 9:
                u11 u11VarM9565A = rl5.m9565A(this);
                u11VarM9565A.m10230b((l00) this.f1636b, "delegate");
                return u11VarM9565A.toString();
            case 17:
                StringBuilder sb = (StringBuilder) this.f1637c;
                if (sb != null) {
                    return sb.toString();
                }
                String str = (String) this.f1636b;
                return str != null ? str : "";
            case 23:
                return vn5.m10696a(m1546W()).toString();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m1565u() {
        StringBuilder sb = (StringBuilder) this.f1637c;
        if (sb != null) {
            String[] strArr = j74.f8247a;
            if (sb.length() <= 8192) {
                sb.delete(0, sb.length());
                j74.f8251e.m9824o(sb);
            }
            this.f1637c = null;
        }
        this.f1636b = null;
    }

    /* JADX INFO: renamed from: v */
    public ListenableFuture m1566v(InterfaceC2870ue interfaceC2870ue, Executor executor) {
        executor.getClass();
        zt0 zt0Var = new zt0(yt0.f19994a);
        zt0Var.f20734b = executor;
        zt0Var.f20733a = this;
        wx4 wx4Var = new wx4(6, zt0Var, interfaceC2870ue);
        a04 a04Var = new a04();
        ListenableFuture listenableFuture = (ListenableFuture) ((AtomicReference) this.f1636b).getAndSet(a04Var);
        ql4 ql4Var = new ql4();
        ql4Var.f14238x = new pl4(ql4Var, wx4Var);
        listenableFuture.mo2193a(ql4Var, zt0Var);
        ListenableFuture listenableFutureM10627e = va1.m10627e(ql4Var);
        xt0 xt0Var = new xt0(ql4Var, a04Var, listenableFuture, listenableFutureM10627e, zt0Var, 0);
        vm0 vm0Var = vm0.f17763a;
        listenableFutureM10627e.mo2193a(xt0Var, vm0Var);
        ql4Var.mo2193a(xt0Var, vm0Var);
        return listenableFutureM10627e;
    }

    /* JADX INFO: renamed from: w */
    public Drawable m1567w(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.f1637c) == null) {
                this.f1637c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = m1567w(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    /* JADX INFO: renamed from: x */
    public String m1568x() {
        StringBuilder sb = (StringBuilder) this.f1637c;
        if (sb == null) {
            String str = (String) this.f1636b;
            return str != null ? str : "";
        }
        this.f1636b = sb.toString();
        j74.m6352k((StringBuilder) this.f1637c);
        this.f1637c = null;
        return (String) this.f1636b;
    }

    /* JADX INFO: renamed from: y */
    public int m1569y(Context context, od1 od1Var) {
        int i;
        int iM3058c;
        lh0.m7228k(context);
        lh0.m7228k(od1Var);
        int iMo3293j = od1Var.mo3293j();
        SparseIntArray sparseIntArray = (SparseIntArray) this.f1636b;
        synchronized (sparseIntArray) {
            i = sparseIntArray.get(iMo3293j, -1);
        }
        if (i != -1) {
            return i;
        }
        SparseIntArray sparseIntArray2 = (SparseIntArray) this.f1636b;
        synchronized (sparseIntArray2) {
            iM3058c = 0;
            int i2 = 0;
            while (true) {
                try {
                    if (i2 >= sparseIntArray2.size()) {
                        iM3058c = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray2.keyAt(i2);
                    if (iKeyAt > iMo3293j && sparseIntArray2.get(iKeyAt) == 0) {
                        break;
                    }
                    i2++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iM3058c == -1) {
                iM3058c = ((de1) this.f1637c).m3058c(context, iMo3293j);
            }
            sparseIntArray2.put(iMo3293j, iM3058c);
        }
        return iM3058c;
    }

    /* JADX INFO: renamed from: z */
    public void m1570z() {
        boolean z;
        Set set = (Set) this.f1636b;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.f2433e.set(null);
            synchronized (basePendingResult.f2429a) {
                try {
                    if (((GoogleApiClient) basePendingResult.f2430b.get()) == null || !basePendingResult.f2439k) {
                        basePendingResult.m2036b();
                    }
                    synchronized (basePendingResult.f2429a) {
                        z = basePendingResult.f2437i;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                set.remove(basePendingResult);
            }
        }
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public void mo12158zza(String str) {
        ((o75) this.f1637c).mo12158zza(str);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        ((TaskCompletionSource) this.f1636b).setException(exc);
        C0620b.m2246c((Context) this.f1637c);
    }

    public /* synthetic */ bm0(int i, boolean z) {
        this.f1635a = i;
    }

    public /* synthetic */ bm0(Context context, int i) {
        this.f1635a = i;
        this.f1636b = context;
        this.f1637c = null;
    }

    public /* synthetic */ bm0(Object obj, Object obj2, int i, boolean z) {
        this.f1635a = i;
        this.f1636b = obj;
        this.f1637c = obj2;
    }

    public /* synthetic */ bm0(int i, Object obj, Object obj2) {
        this.f1635a = i;
        this.f1637c = obj;
        this.f1636b = obj2;
    }

    public bm0(C0620b c0620b, TaskCompletionSource taskCompletionSource, Context context) {
        this.f1635a = 21;
        this.f1636b = taskCompletionSource;
        this.f1637c = context;
        Objects.requireNonNull(c0620b);
    }

    public bm0(f55 f55Var, int i) {
        this.f1635a = 28;
        this.f1637c = f55Var;
        this.f1636b = new AtomicReferenceArray(i);
    }

    public bm0(o75 o75Var, va5 va5Var, o75 o75Var2) {
        this.f1635a = 19;
        this.f1636b = va5Var;
        this.f1637c = o75Var2;
    }

    public bm0(de1 de1Var) {
        this.f1635a = 18;
        this.f1636b = new SparseIntArray();
        lh0.m7228k(de1Var);
        this.f1637c = de1Var;
    }

    public bm0(String str, FirebaseAuth firebaseAuth) {
        this.f1635a = 11;
        Bundle bundle = new Bundle();
        this.f1636b = bundle;
        Bundle bundle2 = new Bundle();
        this.f1637c = bundle2;
        C0618a c0618a = firebaseAuth.f2655a;
        c0618a.m2200a();
        bundle.putString("com.google.firebase.auth.KEY_API_KEY", c0618a.f2643c.f18660a);
        bundle.putString("com.google.firebase.auth.KEY_PROVIDER_ID", str);
        bundle.putBundle("com.google.firebase.auth.KEY_PROVIDER_CUSTOM_PARAMS", bundle2);
        bundle.putString("com.google.firebase.auth.internal.CLIENT_VERSION", xc2.m11248l().m11254m());
        bundle.putString("com.google.firebase.auth.KEY_TENANT_ID", firebaseAuth.m2220f());
        bundle.putString("com.google.firebase.auth.KEY_FIREBASE_APP_NAME", firebaseAuth.f2655a.getName());
        bundle.putString("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN", firebaseAuth.f2654A);
    }

    public bm0(WorkDatabase_Impl workDatabase_Impl) {
        this.f1635a = 0;
        this.f1636b = workDatabase_Impl;
        this.f1637c = new am0(workDatabase_Impl, 0);
    }

    public bm0(AbsSeekBar absSeekBar) {
        this.f1635a = 1;
        this.f1636b = absSeekBar;
    }

    public bm0(C0618a c0618a) {
        this.f1635a = 13;
        this.f1637c = c0618a;
    }

    public bm0(n91 n91Var) {
        this.f1635a = 5;
        this.f1636b = n91Var;
        this.f1637c = new ConcurrentHashMap();
    }
}
