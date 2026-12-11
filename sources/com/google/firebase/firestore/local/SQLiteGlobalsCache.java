package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.protobuf.ByteString;
import p000.b11;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class SQLiteGlobalsCache implements GlobalsCache {
    private static final String SESSION_TOKEN = "sessionToken";

    /* JADX INFO: renamed from: db */
    private final SQLitePersistence f2727db;

    public SQLiteGlobalsCache(SQLitePersistence sQLitePersistence) {
        this.f2727db = sQLitePersistence;
    }

    private byte[] get(String str) {
        return (byte[]) this.f2727db.query("SELECT value FROM globals WHERE name = ?").binding(str).firstValue(new b11(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] lambda$get$0(Cursor cursor) {
        return cursor.getBlob(0);
    }

    private void set(String str, byte[] bArr) {
        this.f2727db.execute("INSERT OR REPLACE INTO globals (name, value) VALUES (?, ?)", str, bArr);
    }

    @Override // com.google.firebase.firestore.local.GlobalsCache
    public ByteString getSessionsToken() {
        byte[] bArr = get(SESSION_TOKEN);
        return bArr == null ? ByteString.EMPTY : ByteString.copyFrom(bArr);
    }

    @Override // com.google.firebase.firestore.local.GlobalsCache
    public void setSessionToken(ByteString byteString) {
        set(SESSION_TOKEN, byteString.toByteArray());
    }
}
