package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.Status;
import com.google.android.play.core.integrity.model.C0603b;
import java.util.Locale;
import p000.C0522cg;
import p000.C2865u9;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class StandardIntegrityException extends C2865u9 {

    /* JADX INFO: renamed from: a */
    private final Throwable f2505a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandardIntegrityException(int i, Throwable th) {
        super(new Status(i, "Standard Integrity API error (" + i + "): " + C0603b.m2184a(i) + ".", null, null));
        Locale locale = Locale.ROOT;
        if (i != 0) {
            this.f2505a = th;
        } else {
            C0522cg.m1952l("ErrorCode should not be 0.");
            throw null;
        }
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f2505a;
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }
}
