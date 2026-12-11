package p000;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ia4 {
    public static final ha4 Companion = new ha4();

    /* JADX INFO: renamed from: a */
    public final int f7101a;

    public ia4(int i) {
        this.f7101a = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m4887a(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = nz1.m7911j(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e) {
            Log.w("SupportSQLite", "delete failed: ", e);
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo3170b(a91 a91Var);

    /* JADX INFO: renamed from: c */
    public abstract void mo3171c(a91 a91Var);

    /* JADX INFO: renamed from: d */
    public abstract void mo3172d(a91 a91Var, int i, int i2);

    /* JADX INFO: renamed from: e */
    public abstract void mo3173e(a91 a91Var);

    /* JADX INFO: renamed from: f */
    public abstract void mo3174f(a91 a91Var, int i, int i2);
}
