package p000;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.google.common.util.concurrent.ListenableFuture;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: x7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2990x7 implements uy1, py5, InterfaceC2870ue {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18753a;

    /* JADX INFO: renamed from: b */
    public int f18754b;

    /* JADX INFO: renamed from: c */
    public Object f18755c;

    public C2990x7(int i) {
        this.f18753a = i;
        switch (i) {
            case 2:
                break;
            case 5:
                this.f18755c = new ArrayList();
                this.f18754b = 128;
                break;
            default:
                this.f18754b = 1;
                this.f18755c = Collections.singletonList(null);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m11174a(int i) {
        CharSequence charSequence = (CharSequence) this.f18755c;
        return dc0.m2975Q((i <= 0 || i > charSequence.length()) ? -1 : Character.codePointBefore(charSequence, i), i < charSequence.length() ? Character.codePointAt(charSequence, i) : -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.py5
    /* JADX INFO: renamed from: b */
    public byte[] mo9013b(int i, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrM10753C;
        byte[] bArrMo4837b;
        int i2 = 16;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i3 = 2;
        switch (this.f18753a) {
            case 6:
                if (bArr2.length < i) {
                    nl5.m7797e("ciphertext too short");
                    return null;
                }
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, i, bArr2.length);
                ro5 ro5Var = (ro5) this.f18755c;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, ro5Var.f14925a);
                int i4 = ro5Var.f14925a;
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i4, ro5Var.f14926b + i4);
                lb4 lb4Var = new lb4(i2, (boolean) (objArr == true ? 1 : 0));
                lb4Var.f9771c = null;
                lb4Var.f9772d = null;
                lb4Var.f9773e = null;
                lb4Var.f9770b = ro5Var;
                lb4Var.f9771c = new v45(e75.m3328a(bArrCopyOf), i3);
                lb4Var.f9772d = new v45(e75.m3328a(bArrCopyOfRange2), i3);
                return xg6.m11297c(lb4Var.m7128n()).mo1339a(bArrCopyOfRange, q65.f13906d);
            default:
                if (bArr2.length < i) {
                    nl5.m7797e("ciphertext too short");
                    return null;
                }
                byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArr2, i, bArr2.length);
                jf4 jf4Var = new jf4(25, (boolean) (objArr2 == true ? 1 : 0));
                jf4Var.f8404c = null;
                jf4Var.f8405d = null;
                jf4Var.f8403b = (yv5) this.f18755c;
                jf4Var.f8404c = new v45(e75.m3328a(bArr), i3);
                qv5 qv5VarM6490t = jf4Var.m6490t();
                ng6 ng6Var = new ng6(((e75) qv5VarM6490t.f14420k.f17465b).m3329b(), qv5VarM6490t.f14421l);
                byte[][] bArr3 = {q65.f13906d};
                int length = bArrCopyOfRange3.length;
                byte[] bArr4 = ng6Var.f11153c;
                if (length < bArr4.length + 16) {
                    nl5.m7797e("Ciphertext too short.");
                    return null;
                }
                if (!m56.m7388b(bArr4, bArrCopyOfRange3)) {
                    nl5.m7797e("Decryption failed (OutputPrefix mismatch).");
                    return null;
                }
                Cipher cipher = (Cipher) ng6.f11150f.get();
                byte[] bArrCopyOfRange4 = Arrays.copyOfRange(bArrCopyOfRange3, bArr4.length, bArr4.length + 16);
                byte[] bArr5 = (byte[]) bArrCopyOfRange4.clone();
                bArr5[8] = (byte) (bArr5[8] & 127);
                bArr5[12] = (byte) (bArr5[12] & 127);
                cipher.init(2, new SecretKeySpec(ng6Var.f11152b, "AES"), new IvParameterSpec(bArr5));
                int length2 = bArr4.length + 16;
                int length3 = bArrCopyOfRange3.length - length2;
                byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange3, length2, length3);
                if (length3 == 0 && bArrDoFinal == null && "The Android Project".equals(System.getProperty("java.vendor"))) {
                    bArrDoFinal = new byte[0];
                }
                byte[][] bArr6 = (byte[][]) Arrays.copyOf(bArr3, 2);
                bArr6[1] = bArrDoFinal;
                int length4 = bArr6.length;
                i76 i76Var = ng6Var.f11151a;
                if (length4 == 0) {
                    bArrMo4837b = i76Var.mo4837b(16, ng6.f11149e);
                } else {
                    byte[] bArrMo4837b2 = i76Var.mo4837b(16, ng6.f11148d);
                    for (int i5 = 0; i5 < bArr6.length - 1; i5++) {
                        byte[] bArr7 = bArr6[i5];
                        if (bArr7 == null) {
                            bArr7 = new byte[0];
                        }
                        bArrMo4837b2 = vx5.m10753C(tx3.m10175M(bArrMo4837b2), i76Var.mo4837b(16, bArr7));
                    }
                    byte[] bArr8 = bArr6[bArr6.length - 1];
                    if (bArr8.length >= 16) {
                        if (bArr8.length < bArrMo4837b2.length) {
                            C0522cg.m1952l("xorEnd requires a.length >= b.length");
                            return null;
                        }
                        int length5 = bArr8.length - bArrMo4837b2.length;
                        bArrM10753C = Arrays.copyOf(bArr8, bArr8.length);
                        for (int i6 = 0; i6 < bArrMo4837b2.length; i6++) {
                            int i7 = length5 + i6;
                            bArrM10753C[i7] = (byte) (bArrM10753C[i7] ^ bArrMo4837b2[i6]);
                        }
                    } else {
                        if (bArr8.length >= 16) {
                            C0522cg.m1952l("x must be smaller than a block.");
                            return null;
                        }
                        byte[] bArrCopyOf2 = Arrays.copyOf(bArr8, 16);
                        bArrCopyOf2[bArr8.length] = -128;
                        bArrM10753C = vx5.m10753C(bArrCopyOf2, tx3.m10175M(bArrMo4837b2));
                    }
                    bArrMo4837b = i76Var.mo4837b(16, bArrM10753C);
                }
                if (MessageDigest.isEqual(bArrCopyOfRange4, bArrMo4837b)) {
                    return bArrDoFinal;
                }
                throw new AEADBadTagException("Integrity check failed.");
        }
    }

    /* JADX INFO: renamed from: c */
    public DialogInterfaceC3036y7 m11175c() {
        C2824t7 c2824t7 = (C2824t7) this.f18755c;
        DialogInterfaceC3036y7 dialogInterfaceC3036y7 = new DialogInterfaceC3036y7(c2824t7.f15912a, this.f18754b);
        View view = c2824t7.f15916e;
        C2948w7 c2948w7 = dialogInterfaceC3036y7.f19458f;
        if (view != null) {
            c2948w7.f18122w = view;
        } else {
            CharSequence charSequence = c2824t7.f15915d;
            if (charSequence != null) {
                c2948w7.f18103d = charSequence;
                TextView textView = c2948w7.f18120u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = c2824t7.f15914c;
            if (drawable != null) {
                c2948w7.f18118s = drawable;
                ImageView imageView = c2948w7.f18119t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c2948w7.f18119t.setImageDrawable(drawable);
                }
            }
        }
        String str = c2824t7.f15917f;
        if (str != null) {
            c2948w7.f18104e = str;
            TextView textView2 = c2948w7.f18121v;
            if (textView2 != null) {
                textView2.setText(str);
            }
        }
        CharSequence charSequence2 = c2824t7.f15918g;
        if (charSequence2 != null) {
            c2948w7.m10851c(-1, charSequence2, c2824t7.f15919h);
        }
        CharSequence charSequence3 = c2824t7.f15920i;
        if (charSequence3 != null) {
            c2948w7.m10851c(-2, charSequence3, c2824t7.f15921j);
        }
        if (c2824t7.f15924m != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c2824t7.f15913b.inflate(c2948w7.f18094A, (ViewGroup) null);
            int i = c2824t7.f15926o ? c2948w7.f18095B : c2948w7.f18096C;
            ListAdapter c2908v7 = c2824t7.f15924m;
            if (c2908v7 == null) {
                c2908v7 = new C2908v7(c2824t7.f15912a, i, R.id.text1, null);
            }
            c2948w7.f18123x = c2908v7;
            c2948w7.f18124y = c2824t7.f15927p;
            if (c2824t7.f15925n != null) {
                alertController$RecycleListView.setOnItemClickListener(new C2781s7(c2824t7, c2948w7));
            }
            if (c2824t7.f15926o) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c2948w7.f18105f = alertController$RecycleListView;
        }
        dialogInterfaceC3036y7.setCancelable(true);
        dialogInterfaceC3036y7.setCanceledOnTouchOutside(true);
        dialogInterfaceC3036y7.setOnCancelListener(c2824t7.f15922k);
        dialogInterfaceC3036y7.setOnDismissListener(null);
        lj2 lj2Var = c2824t7.f15923l;
        if (lj2Var != null) {
            dialogInterfaceC3036y7.setOnKeyListener(lj2Var);
        }
        return dialogInterfaceC3036y7;
    }

    @Override // p000.InterfaceC2870ue
    public /* synthetic */ ListenableFuture call() {
        return ((C0017ab) this.f18755c).m308x(this.f18754b);
    }

    /* JADX INFO: renamed from: d */
    public void m11176d(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.f18755c;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.f18755c = Arrays.copyOf(cArr, i3);
        }
    }

    @Override // p000.uy1
    /* JADX INFO: renamed from: e */
    public void mo4284e(char c) {
        m11176d(this.f18754b, 1);
        char[] cArr = (char[]) this.f18755c;
        int i = this.f18754b;
        this.f18754b = i + 1;
        cArr[i] = c;
    }

    /* JADX INFO: renamed from: f */
    public int m11177f(int i) {
        if (i >= this.f18754b) {
            return -8;
        }
        int iCodePointAt = Character.codePointAt((CharSequence) this.f18755c, i);
        return Character.charCount(iCodePointAt) | (iCodePointAt << 3);
    }

    @Override // p000.uy1
    /* JADX INFO: renamed from: h */
    public void mo4285h(String str) {
        byte b;
        str.getClass();
        m11176d(this.f18754b, str.length() + 2);
        char[] cArr = (char[]) this.f18755c;
        int i = this.f18754b;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            byte[] bArr = d74.f3499b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    m11176d(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr2 = d74.f3499b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        ((char[]) this.f18755c)[i4] = cCharAt;
                        i4 = i6;
                    } else if (b == 1) {
                        String str2 = d74.f3498a[cCharAt];
                        str2.getClass();
                        m11176d(i4, str2.length());
                        str2.getChars(0, str2.length(), (char[]) this.f18755c, i4);
                        int length3 = str2.length() + i4;
                        this.f18754b = length3;
                        i4 = length3;
                    } else {
                        char[] cArr2 = (char[]) this.f18755c;
                        cArr2[i4] = '\\';
                        cArr2[i4 + 1] = (char) b;
                        i4 += 2;
                        this.f18754b = i4;
                    }
                }
                m11176d(i4, 1);
                ((char[]) this.f18755c)[i4] = '\"';
                this.f18754b = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        this.f18754b = i3 + 1;
    }

    @Override // p000.uy1
    /* JADX INFO: renamed from: i */
    public void mo4286i(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        m11176d(this.f18754b, length);
        str.getChars(0, str.length(), (char[]) this.f18755c, this.f18754b);
        this.f18754b += length;
    }

    public String toString() {
        switch (this.f18753a) {
            case 2:
                return new String((char[]) this.f18755c, 0, this.f18754b);
            default:
                return super.toString();
        }
    }

    @Override // p000.uy1
    public void writeLong(long j) {
        mo4286i(String.valueOf(j));
    }

    @Override // p000.py5
    public int zza() {
        switch (this.f18753a) {
            case 6:
                break;
        }
        return this.f18754b;
    }

    public C2990x7(yv5 yv5Var) {
        this.f18753a = 7;
        this.f18755c = yv5Var;
        this.f18754b = yv5Var.f20049a;
    }

    public C2990x7(ro5 ro5Var) {
        this.f18753a = 6;
        this.f18755c = ro5Var;
        this.f18754b = ro5Var.f14925a + ro5Var.f14926b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2990x7(Context context) {
        this(context, DialogInterfaceC3036y7.m11503e(context, 0));
        this.f18753a = 0;
    }

    public C2990x7(Context context, int i) {
        this.f18753a = 0;
        this.f18755c = new C2824t7(new ContextThemeWrapper(context, DialogInterfaceC3036y7.m11503e(context, i)));
        this.f18754b = i;
    }

    public /* synthetic */ C2990x7(Object obj, int i, int i2) {
        this.f18753a = i2;
        this.f18755c = obj;
        this.f18754b = i;
    }

    public C2990x7(ArrayList arrayList) {
        this.f18753a = 1;
        this.f18754b = 0;
        this.f18755c = arrayList;
    }
}
