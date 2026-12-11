package com.google.firebase.firestore.core;

import com.google.firebase.firestore.FirebaseFirestoreSettings;
import com.google.firebase.firestore.model.DatabaseId;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class DatabaseInfo {
    private final DatabaseId databaseId;
    private final int grpcFlowControlWindow;
    private final String host;
    private final String persistenceKey;
    private final boolean sslEnabled;

    public DatabaseInfo(DatabaseId databaseId, String str, String str2, boolean z, int i) {
        this.databaseId = databaseId;
        this.persistenceKey = str;
        this.host = str2;
        this.sslEnabled = z;
        this.grpcFlowControlWindow = i;
    }

    public DatabaseId getDatabaseId() {
        return this.databaseId;
    }

    public int getGrpcFlowControlWindow() {
        return this.grpcFlowControlWindow;
    }

    public String getHost() {
        return this.host;
    }

    public String getPersistenceKey() {
        return this.persistenceKey;
    }

    public boolean isSslEnabled() {
        return this.sslEnabled;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DatabaseInfo(databaseId:");
        sb.append(this.databaseId);
        sb.append(" host:");
        return vc4.m10665r(sb, this.host, ")");
    }

    public DatabaseInfo(DatabaseId databaseId, String str, String str2, boolean z) {
        this(databaseId, str, str2, z, FirebaseFirestoreSettings.DEFAULT_GRPC_FLOW_CONTROL_WINDOW);
    }
}
