package p000;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qq0 {

    /* JADX INFO: renamed from: j */
    public static final Object f14318j = new Object();

    /* JADX INFO: renamed from: k */
    public static volatile qq0 f14319k;

    /* JADX INFO: renamed from: a */
    public final ReentrantReadWriteLock f14320a;

    /* JADX INFO: renamed from: b */
    public final C1567ie f14321b;

    /* JADX INFO: renamed from: c */
    public volatile int f14322c;

    /* JADX INFO: renamed from: d */
    public final Handler f14323d;

    /* JADX INFO: renamed from: e */
    public final C1560i8 f14324e;

    /* JADX INFO: renamed from: f */
    public final pq0 f14325f;

    /* JADX INFO: renamed from: g */
    public final jc4 f14326g;

    /* JADX INFO: renamed from: h */
    public final int f14327h;

    /* JADX INFO: renamed from: i */
    public final xi0 f14328i;

    public qq0(h51 h51Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f14320a = reentrantReadWriteLock;
        this.f14322c = 3;
        pq0 pq0Var = h51Var.f6366a;
        this.f14325f = pq0Var;
        int i = h51Var.f6367b;
        this.f14327h = i;
        this.f14328i = h51Var.f6368c;
        this.f14323d = new Handler(Looper.getMainLooper());
        this.f14321b = new C1567ie(0);
        this.f14326g = new jc4(14);
        C1560i8 c1560i8 = new C1560i8(this);
        this.f14324e = c1560i8;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.f14322c = 0;
            } catch (Throwable th) {
                this.f14320a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (m9317b() == 0) {
            try {
                pq0Var.mo4047a(new nq0(c1560i8));
            } catch (Throwable th2) {
                m9319d(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static qq0 m9316a() {
        qq0 qq0Var;
        synchronized (f14318j) {
            try {
                qq0Var = f14319k;
                if (!(qq0Var != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qq0Var;
    }

    /* JADX INFO: renamed from: b */
    public final int m9317b() {
        this.f14320a.readLock().lock();
        try {
            return this.f14322c;
        } finally {
            this.f14320a.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m9318c() {
        if (!(this.f14327h == 1)) {
            C0522cg.m1953m("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (m9317b() == 1) {
            return;
        }
        this.f14320a.writeLock().lock();
        try {
            if (this.f14322c == 0) {
                this.f14320a.writeLock().unlock();
                return;
            }
            this.f14322c = 0;
            this.f14320a.writeLock().unlock();
            C1560i8 c1560i8 = this.f14324e;
            qq0 qq0Var = (qq0) c1560i8.f7035a;
            try {
                qq0Var.f14325f.mo4047a(new nq0(c1560i8));
            } catch (Throwable th) {
                qq0Var.m9319d(th);
            }
        } catch (Throwable th2) {
            this.f14320a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9319d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f14320a.writeLock().lock();
        try {
            this.f14322c = 2;
            arrayList.addAll(this.f14321b);
            this.f14321b.clear();
            this.f14320a.writeLock().unlock();
            this.f14323d.post(new RunnableC2350j2(arrayList, this.f14322c, th));
        } catch (Throwable th2) {
            this.f14320a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x009a A[Catch: all -> 0x007c, TryCatch #3 {all -> 0x007c, blocks: (B:35:0x0054, B:38:0x0059, B:40:0x005d, B:42:0x006a, B:49:0x0089, B:51:0x0093, B:53:0x0096, B:55:0x009a, B:57:0x00aa, B:58:0x00ad), top: B:108:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00aa A[Catch: all -> 0x007c, TryCatch #3 {all -> 0x007c, blocks: (B:35:0x0054, B:38:0x0059, B:40:0x005d, B:42:0x006a, B:49:0x0089, B:51:0x0093, B:53:0x0096, B:55:0x009a, B:57:0x00aa, B:58:0x00ad), top: B:108:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fe  */
    /* JADX INFO: renamed from: e */
    public final CharSequence m9320e(CharSequence charSequence, int i, int i2) throws Throwable {
        CharSequence charSequence2;
        Throwable th;
        int i3;
        int i4;
        vm4[] vm4VarArr;
        int i5;
        int spanStart;
        boolean z = false;
        oo4 oo4Var = null;
        if (!(m9317b() == 1)) {
            C0522cg.m1953m("Not initialized yet");
            return null;
        }
        if (i < 0) {
            C0522cg.m1952l("start cannot be negative");
            return null;
        }
        if (i2 < 0) {
            C0522cg.m1952l("end cannot be negative");
            return null;
        }
        if (!(i <= i2)) {
            C0522cg.m1952l("start should be <= than end");
            return null;
        }
        if (charSequence == null) {
            return null;
        }
        if (!(i <= charSequence.length())) {
            C0522cg.m1952l("start should be < than charSequence length");
            return null;
        }
        if (!(i2 <= charSequence.length())) {
            C0522cg.m1952l("end should be < than charSequence length");
            return null;
        }
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        lx4 lx4Var = (lx4) this.f14324e.f7036b;
        lx4Var.getClass();
        boolean z2 = charSequence instanceof m44;
        if (z2) {
            ((m44) charSequence).m7380a();
        }
        if (z2) {
            oo4Var = new oo4((Spannable) charSequence);
            if (oo4Var != null) {
                for (vm4 vm4Var : vm4VarArr) {
                    spanStart = oo4Var.f12818b.getSpanStart(vm4Var);
                    int spanEnd = oo4Var.f12818b.getSpanEnd(vm4Var);
                    if (spanStart != i2) {
                        oo4Var.removeSpan(vm4Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd, i2);
                }
            }
            i3 = i;
            i4 = i2;
            if (i3 != i4) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            }
            ((m44) charSequence2).m7381b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    oo4Var = new oo4((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((m44) charSequence2).m7381b();
                    throw th;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, vm4.class) <= i2) {
                oo4Var = new oo4();
                oo4Var.f12817a = false;
                oo4Var.f12818b = new SpannableString(charSequence);
            }
            if (oo4Var != null && (vm4VarArr = (vm4[]) oo4Var.f12818b.getSpans(i, i2, vm4.class)) != null && vm4VarArr.length > 0) {
                while (i5 < r2) {
                    spanStart = oo4Var.f12818b.getSpanStart(vm4Var);
                    int spanEnd2 = oo4Var.f12818b.getSpanEnd(vm4Var);
                    if (spanStart != i2) {
                        oo4Var.removeSpan(vm4Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd2, i2);
                }
            }
            i3 = i;
            i4 = i2;
            if (i3 != i4 || i3 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                try {
                    charSequence2 = charSequence;
                    try {
                        oo4 oo4Var2 = (oo4) lx4Var.m7333L(charSequence2, i3, i4, Integer.MAX_VALUE, false, new kx4(oo4Var, (jc4) lx4Var.f10255b, z));
                        if (oo4Var2 != null) {
                            Spannable spannable = oo4Var2.f12818b;
                            if (z2) {
                                ((m44) charSequence2).m7381b();
                            }
                            return spannable;
                        }
                        if (!z2) {
                            return charSequence2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        if (!z2) {
                            throw th;
                        }
                        ((m44) charSequence2).m7381b();
                        throw th;
                    }
                } catch (Throwable th4) {
                    charSequence2 = charSequence;
                    th = th4;
                }
            }
            ((m44) charSequence2).m7381b();
            return charSequence2;
        } catch (Throwable th5) {
            th = th5;
            charSequence2 = charSequence;
        }
        if (!z2) {
            throw th;
        }
        ((m44) charSequence2).m7381b();
        throw th;
    }

    /* JADX INFO: renamed from: f */
    public final void m9321f(oq0 oq0Var) {
        t93.m9972g(oq0Var, "initCallback cannot be null");
        this.f14320a.writeLock().lock();
        try {
            if (this.f14322c == 1 || this.f14322c == 2) {
                this.f14323d.post(new RunnableC2350j2(Arrays.asList(oq0Var), this.f14322c, (Throwable) null));
            } else {
                this.f14321b.add(oq0Var);
            }
        } finally {
            this.f14320a.writeLock().unlock();
        }
    }
}
