package io.ktor.utils.p007io;

import p000.i44;
import p000.tx3;
import p000.y34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DeprecationKt {
    public static final String IO_DEPRECATION_MESSAGE = "\n    We're migrating to the new kotlinx-io library.\n    This declaration is deprecated and will be removed in Ktor 4.0.0\n    If you have any problems with migration, please contact us in \n    https://youtrack.jetbrains.com/issue/KTOR-6030/Migrate-to-new-kotlinx.io-library\n    ";

    public static final String readText(i44 i44Var) {
        i44Var.getClass();
        return tx3.m10194x(i44Var);
    }

    public static final void release(y34 y34Var) {
        y34Var.getClass();
        y34Var.close();
    }
}
