package io.flutter.plugins.firebase.firestore;

import android.util.Log;
import androidx.media3.common.PlaybackException;
import androidx.media3.extractor.p003ts.TsExtractor;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import java.io.ByteArrayOutputStream;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.C0522cg;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class GeneratedAndroidFirebaseFirestore {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class AggregateQuery {
        private String field;
        private AggregateType type;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private String field;
            private AggregateType type;

            public AggregateQuery build() {
                AggregateQuery aggregateQuery = new AggregateQuery();
                aggregateQuery.setType(this.type);
                aggregateQuery.setField(this.field);
                return aggregateQuery;
            }

            public Builder setField(String str) {
                this.field = str;
                return this;
            }

            public Builder setType(AggregateType aggregateType) {
                this.type = aggregateType;
                return this;
            }
        }

        public static AggregateQuery fromList(ArrayList<Object> arrayList) {
            AggregateQuery aggregateQuery = new AggregateQuery();
            aggregateQuery.setType((AggregateType) arrayList.get(0));
            aggregateQuery.setField((String) arrayList.get(1));
            return aggregateQuery;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && AggregateQuery.class == obj.getClass()) {
                AggregateQuery aggregateQuery = (AggregateQuery) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.type, aggregateQuery.type) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.field, aggregateQuery.field)) {
                    return true;
                }
            }
            return false;
        }

        public String getField() {
            return this.field;
        }

        public AggregateType getType() {
            return this.type;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{AggregateQuery.class, this.type, this.field});
        }

        public void setField(String str) {
            this.field = str;
        }

        public void setType(AggregateType aggregateType) {
            if (aggregateType != null) {
                this.type = aggregateType;
            } else {
                C0522cg.m1953m("Nonnull field \"type\" is null.");
            }
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.type);
            arrayList.add(this.field);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class AggregateQueryResponse {
        private String field;
        private AggregateType type;
        private Double value;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private String field;
            private AggregateType type;
            private Double value;

            public AggregateQueryResponse build() {
                AggregateQueryResponse aggregateQueryResponse = new AggregateQueryResponse();
                aggregateQueryResponse.setType(this.type);
                aggregateQueryResponse.setField(this.field);
                aggregateQueryResponse.setValue(this.value);
                return aggregateQueryResponse;
            }

            public Builder setField(String str) {
                this.field = str;
                return this;
            }

            public Builder setType(AggregateType aggregateType) {
                this.type = aggregateType;
                return this;
            }

            public Builder setValue(Double d) {
                this.value = d;
                return this;
            }
        }

        public static AggregateQueryResponse fromList(ArrayList<Object> arrayList) {
            AggregateQueryResponse aggregateQueryResponse = new AggregateQueryResponse();
            aggregateQueryResponse.setType((AggregateType) arrayList.get(0));
            aggregateQueryResponse.setField((String) arrayList.get(1));
            aggregateQueryResponse.setValue((Double) arrayList.get(2));
            return aggregateQueryResponse;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && AggregateQueryResponse.class == obj.getClass()) {
                AggregateQueryResponse aggregateQueryResponse = (AggregateQueryResponse) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.type, aggregateQueryResponse.type) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.field, aggregateQueryResponse.field) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.value, aggregateQueryResponse.value)) {
                    return true;
                }
            }
            return false;
        }

        public String getField() {
            return this.field;
        }

        public AggregateType getType() {
            return this.type;
        }

        public Double getValue() {
            return this.value;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{AggregateQueryResponse.class, this.type, this.field, this.value});
        }

        public void setField(String str) {
            this.field = str;
        }

        public void setType(AggregateType aggregateType) {
            if (aggregateType != null) {
                this.type = aggregateType;
            } else {
                C0522cg.m1953m("Nonnull field \"type\" is null.");
            }
        }

        public void setValue(Double d) {
            this.value = d;
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            arrayList.add(this.type);
            arrayList.add(this.field);
            arrayList.add(this.value);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum AggregateSource {
        SERVER(0);

        final int index;

        AggregateSource(int i) {
            this.index = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum AggregateType {
        COUNT(0),
        SUM(1),
        AVERAGE(2);

        final int index;

        AggregateType(int i) {
            this.index = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.CLASS)
    public @interface CanIgnoreReturnValue {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum DocumentChangeType {
        ADDED(0),
        MODIFIED(1),
        REMOVED(2);

        final int index;

        DocumentChangeType(int i) {
            this.index = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DocumentReferenceRequest {
        private Map<Object, Object> data;
        private InternalDocumentOption option;
        private String path;
        private ServerTimestampBehavior serverTimestampBehavior;
        private Source source;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private Map<Object, Object> data;
            private InternalDocumentOption option;
            private String path;
            private ServerTimestampBehavior serverTimestampBehavior;
            private Source source;

            public DocumentReferenceRequest build() {
                DocumentReferenceRequest documentReferenceRequest = new DocumentReferenceRequest();
                documentReferenceRequest.setPath(this.path);
                documentReferenceRequest.setData(this.data);
                documentReferenceRequest.setOption(this.option);
                documentReferenceRequest.setSource(this.source);
                documentReferenceRequest.setServerTimestampBehavior(this.serverTimestampBehavior);
                return documentReferenceRequest;
            }

            public Builder setData(Map<Object, Object> map) {
                this.data = map;
                return this;
            }

            public Builder setOption(InternalDocumentOption internalDocumentOption) {
                this.option = internalDocumentOption;
                return this;
            }

            public Builder setPath(String str) {
                this.path = str;
                return this;
            }

            public Builder setServerTimestampBehavior(ServerTimestampBehavior serverTimestampBehavior) {
                this.serverTimestampBehavior = serverTimestampBehavior;
                return this;
            }

            public Builder setSource(Source source) {
                this.source = source;
                return this;
            }
        }

        public static DocumentReferenceRequest fromList(ArrayList<Object> arrayList) {
            DocumentReferenceRequest documentReferenceRequest = new DocumentReferenceRequest();
            documentReferenceRequest.setPath((String) arrayList.get(0));
            documentReferenceRequest.setData((Map) arrayList.get(1));
            documentReferenceRequest.setOption((InternalDocumentOption) arrayList.get(2));
            documentReferenceRequest.setSource((Source) arrayList.get(3));
            documentReferenceRequest.setServerTimestampBehavior((ServerTimestampBehavior) arrayList.get(4));
            return documentReferenceRequest;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && DocumentReferenceRequest.class == obj.getClass()) {
                DocumentReferenceRequest documentReferenceRequest = (DocumentReferenceRequest) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.path, documentReferenceRequest.path) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.data, documentReferenceRequest.data) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.option, documentReferenceRequest.option) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.source, documentReferenceRequest.source) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.serverTimestampBehavior, documentReferenceRequest.serverTimestampBehavior)) {
                    return true;
                }
            }
            return false;
        }

        public Map<Object, Object> getData() {
            return this.data;
        }

        public InternalDocumentOption getOption() {
            return this.option;
        }

        public String getPath() {
            return this.path;
        }

        public ServerTimestampBehavior getServerTimestampBehavior() {
            return this.serverTimestampBehavior;
        }

        public Source getSource() {
            return this.source;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{DocumentReferenceRequest.class, this.path, this.data, this.option, this.source, this.serverTimestampBehavior});
        }

        public void setData(Map<Object, Object> map) {
            this.data = map;
        }

        public void setOption(InternalDocumentOption internalDocumentOption) {
            this.option = internalDocumentOption;
        }

        public void setPath(String str) {
            if (str != null) {
                this.path = str;
            } else {
                C0522cg.m1953m("Nonnull field \"path\" is null.");
            }
        }

        public void setServerTimestampBehavior(ServerTimestampBehavior serverTimestampBehavior) {
            this.serverTimestampBehavior = serverTimestampBehavior;
        }

        public void setSource(Source source) {
            this.source = source;
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(5);
            arrayList.add(this.path);
            arrayList.add(this.data);
            arrayList.add(this.option);
            arrayList.add(this.source);
            arrayList.add(this.serverTimestampBehavior);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class FirestorePigeonFirebaseApp {
        private String appName;
        private String databaseURL;
        private InternalFirebaseSettings settings;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private String appName;
            private String databaseURL;
            private InternalFirebaseSettings settings;

            public FirestorePigeonFirebaseApp build() {
                FirestorePigeonFirebaseApp firestorePigeonFirebaseApp = new FirestorePigeonFirebaseApp();
                firestorePigeonFirebaseApp.setAppName(this.appName);
                firestorePigeonFirebaseApp.setSettings(this.settings);
                firestorePigeonFirebaseApp.setDatabaseURL(this.databaseURL);
                return firestorePigeonFirebaseApp;
            }

            public Builder setAppName(String str) {
                this.appName = str;
                return this;
            }

            public Builder setDatabaseURL(String str) {
                this.databaseURL = str;
                return this;
            }

            public Builder setSettings(InternalFirebaseSettings internalFirebaseSettings) {
                this.settings = internalFirebaseSettings;
                return this;
            }
        }

        public static FirestorePigeonFirebaseApp fromList(ArrayList<Object> arrayList) {
            FirestorePigeonFirebaseApp firestorePigeonFirebaseApp = new FirestorePigeonFirebaseApp();
            firestorePigeonFirebaseApp.setAppName((String) arrayList.get(0));
            firestorePigeonFirebaseApp.setSettings((InternalFirebaseSettings) arrayList.get(1));
            firestorePigeonFirebaseApp.setDatabaseURL((String) arrayList.get(2));
            return firestorePigeonFirebaseApp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && FirestorePigeonFirebaseApp.class == obj.getClass()) {
                FirestorePigeonFirebaseApp firestorePigeonFirebaseApp = (FirestorePigeonFirebaseApp) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.appName, firestorePigeonFirebaseApp.appName) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.settings, firestorePigeonFirebaseApp.settings) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.databaseURL, firestorePigeonFirebaseApp.databaseURL)) {
                    return true;
                }
            }
            return false;
        }

        public String getAppName() {
            return this.appName;
        }

        public String getDatabaseURL() {
            return this.databaseURL;
        }

        public InternalFirebaseSettings getSettings() {
            return this.settings;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{FirestorePigeonFirebaseApp.class, this.appName, this.settings, this.databaseURL});
        }

        public void setAppName(String str) {
            if (str != null) {
                this.appName = str;
            } else {
                C0522cg.m1953m("Nonnull field \"appName\" is null.");
            }
        }

        public void setDatabaseURL(String str) {
            if (str != null) {
                this.databaseURL = str;
            } else {
                C0522cg.m1953m("Nonnull field \"databaseURL\" is null.");
            }
        }

        public void setSettings(InternalFirebaseSettings internalFirebaseSettings) {
            if (internalFirebaseSettings != null) {
                this.settings = internalFirebaseSettings;
            } else {
                C0522cg.m1953m("Nonnull field \"settings\" is null.");
            }
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            arrayList.add(this.appName);
            arrayList.add(this.settings);
            arrayList.add(this.databaseURL);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class FlutterError extends RuntimeException {
        public final String code;
        public final Object details;

        public FlutterError(String str, String str2, Object obj) {
            super(str2);
            this.code = str;
            this.details = obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InternalDocumentChange {
        private InternalDocumentSnapshot document;
        private Long newIndex;
        private Long oldIndex;
        private DocumentChangeType type;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private InternalDocumentSnapshot document;
            private Long newIndex;
            private Long oldIndex;
            private DocumentChangeType type;

            public InternalDocumentChange build() {
                InternalDocumentChange internalDocumentChange = new InternalDocumentChange();
                internalDocumentChange.setType(this.type);
                internalDocumentChange.setDocument(this.document);
                internalDocumentChange.setOldIndex(this.oldIndex);
                internalDocumentChange.setNewIndex(this.newIndex);
                return internalDocumentChange;
            }

            public Builder setDocument(InternalDocumentSnapshot internalDocumentSnapshot) {
                this.document = internalDocumentSnapshot;
                return this;
            }

            public Builder setNewIndex(Long l) {
                this.newIndex = l;
                return this;
            }

            public Builder setOldIndex(Long l) {
                this.oldIndex = l;
                return this;
            }

            public Builder setType(DocumentChangeType documentChangeType) {
                this.type = documentChangeType;
                return this;
            }
        }

        public static InternalDocumentChange fromList(ArrayList<Object> arrayList) {
            InternalDocumentChange internalDocumentChange = new InternalDocumentChange();
            internalDocumentChange.setType((DocumentChangeType) arrayList.get(0));
            internalDocumentChange.setDocument((InternalDocumentSnapshot) arrayList.get(1));
            internalDocumentChange.setOldIndex((Long) arrayList.get(2));
            internalDocumentChange.setNewIndex((Long) arrayList.get(3));
            return internalDocumentChange;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && InternalDocumentChange.class == obj.getClass()) {
                InternalDocumentChange internalDocumentChange = (InternalDocumentChange) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.type, internalDocumentChange.type) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.document, internalDocumentChange.document) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.oldIndex, internalDocumentChange.oldIndex) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.newIndex, internalDocumentChange.newIndex)) {
                    return true;
                }
            }
            return false;
        }

        public InternalDocumentSnapshot getDocument() {
            return this.document;
        }

        public Long getNewIndex() {
            return this.newIndex;
        }

        public Long getOldIndex() {
            return this.oldIndex;
        }

        public DocumentChangeType getType() {
            return this.type;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{InternalDocumentChange.class, this.type, this.document, this.oldIndex, this.newIndex});
        }

        public void setDocument(InternalDocumentSnapshot internalDocumentSnapshot) {
            if (internalDocumentSnapshot != null) {
                this.document = internalDocumentSnapshot;
            } else {
                C0522cg.m1953m("Nonnull field \"document\" is null.");
            }
        }

        public void setNewIndex(Long l) {
            if (l != null) {
                this.newIndex = l;
            } else {
                C0522cg.m1953m("Nonnull field \"newIndex\" is null.");
            }
        }

        public void setOldIndex(Long l) {
            if (l != null) {
                this.oldIndex = l;
            } else {
                C0522cg.m1953m("Nonnull field \"oldIndex\" is null.");
            }
        }

        public void setType(DocumentChangeType documentChangeType) {
            if (documentChangeType != null) {
                this.type = documentChangeType;
            } else {
                C0522cg.m1953m("Nonnull field \"type\" is null.");
            }
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(4);
            arrayList.add(this.type);
            arrayList.add(this.document);
            arrayList.add(this.oldIndex);
            arrayList.add(this.newIndex);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InternalDocumentOption {
        private Boolean merge;
        private List<List<String>> mergeFields;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private Boolean merge;
            private List<List<String>> mergeFields;

            public InternalDocumentOption build() {
                InternalDocumentOption internalDocumentOption = new InternalDocumentOption();
                internalDocumentOption.setMerge(this.merge);
                internalDocumentOption.setMergeFields(this.mergeFields);
                return internalDocumentOption;
            }

            public Builder setMerge(Boolean bool) {
                this.merge = bool;
                return this;
            }

            public Builder setMergeFields(List<List<String>> list) {
                this.mergeFields = list;
                return this;
            }
        }

        public static InternalDocumentOption fromList(ArrayList<Object> arrayList) {
            InternalDocumentOption internalDocumentOption = new InternalDocumentOption();
            internalDocumentOption.setMerge((Boolean) arrayList.get(0));
            internalDocumentOption.setMergeFields((List) arrayList.get(1));
            return internalDocumentOption;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && InternalDocumentOption.class == obj.getClass()) {
                InternalDocumentOption internalDocumentOption = (InternalDocumentOption) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.merge, internalDocumentOption.merge) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.mergeFields, internalDocumentOption.mergeFields)) {
                    return true;
                }
            }
            return false;
        }

        public Boolean getMerge() {
            return this.merge;
        }

        public List<List<String>> getMergeFields() {
            return this.mergeFields;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{InternalDocumentOption.class, this.merge, this.mergeFields});
        }

        public void setMerge(Boolean bool) {
            this.merge = bool;
        }

        public void setMergeFields(List<List<String>> list) {
            this.mergeFields = list;
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.merge);
            arrayList.add(this.mergeFields);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InternalDocumentSnapshot {
        private Map<String, Object> data;
        private InternalSnapshotMetadata metadata;
        private String path;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private Map<String, Object> data;
            private InternalSnapshotMetadata metadata;
            private String path;

            public InternalDocumentSnapshot build() {
                InternalDocumentSnapshot internalDocumentSnapshot = new InternalDocumentSnapshot();
                internalDocumentSnapshot.setPath(this.path);
                internalDocumentSnapshot.setData(this.data);
                internalDocumentSnapshot.setMetadata(this.metadata);
                return internalDocumentSnapshot;
            }

            public Builder setData(Map<String, Object> map) {
                this.data = map;
                return this;
            }

            public Builder setMetadata(InternalSnapshotMetadata internalSnapshotMetadata) {
                this.metadata = internalSnapshotMetadata;
                return this;
            }

            public Builder setPath(String str) {
                this.path = str;
                return this;
            }
        }

        public static InternalDocumentSnapshot fromList(ArrayList<Object> arrayList) {
            InternalDocumentSnapshot internalDocumentSnapshot = new InternalDocumentSnapshot();
            internalDocumentSnapshot.setPath((String) arrayList.get(0));
            internalDocumentSnapshot.setData((Map) arrayList.get(1));
            internalDocumentSnapshot.setMetadata((InternalSnapshotMetadata) arrayList.get(2));
            return internalDocumentSnapshot;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && InternalDocumentSnapshot.class == obj.getClass()) {
                InternalDocumentSnapshot internalDocumentSnapshot = (InternalDocumentSnapshot) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.path, internalDocumentSnapshot.path) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.data, internalDocumentSnapshot.data) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.metadata, internalDocumentSnapshot.metadata)) {
                    return true;
                }
            }
            return false;
        }

        public Map<String, Object> getData() {
            return this.data;
        }

        public InternalSnapshotMetadata getMetadata() {
            return this.metadata;
        }

        public String getPath() {
            return this.path;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{InternalDocumentSnapshot.class, this.path, this.data, this.metadata});
        }

        public void setData(Map<String, Object> map) {
            this.data = map;
        }

        public void setMetadata(InternalSnapshotMetadata internalSnapshotMetadata) {
            if (internalSnapshotMetadata != null) {
                this.metadata = internalSnapshotMetadata;
            } else {
                C0522cg.m1953m("Nonnull field \"metadata\" is null.");
            }
        }

        public void setPath(String str) {
            if (str != null) {
                this.path = str;
            } else {
                C0522cg.m1953m("Nonnull field \"path\" is null.");
            }
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            arrayList.add(this.path);
            arrayList.add(this.data);
            arrayList.add(this.metadata);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InternalFirebaseSettings {
        private Long cacheSizeBytes;
        private String host;
        private Boolean ignoreUndefinedProperties;
        private Boolean persistenceEnabled;
        private Boolean sslEnabled;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private Long cacheSizeBytes;
            private String host;
            private Boolean ignoreUndefinedProperties;
            private Boolean persistenceEnabled;
            private Boolean sslEnabled;

            public InternalFirebaseSettings build() {
                InternalFirebaseSettings internalFirebaseSettings = new InternalFirebaseSettings();
                internalFirebaseSettings.setPersistenceEnabled(this.persistenceEnabled);
                internalFirebaseSettings.setHost(this.host);
                internalFirebaseSettings.setSslEnabled(this.sslEnabled);
                internalFirebaseSettings.setCacheSizeBytes(this.cacheSizeBytes);
                internalFirebaseSettings.setIgnoreUndefinedProperties(this.ignoreUndefinedProperties);
                return internalFirebaseSettings;
            }

            public Builder setCacheSizeBytes(Long l) {
                this.cacheSizeBytes = l;
                return this;
            }

            public Builder setHost(String str) {
                this.host = str;
                return this;
            }

            public Builder setIgnoreUndefinedProperties(Boolean bool) {
                this.ignoreUndefinedProperties = bool;
                return this;
            }

            public Builder setPersistenceEnabled(Boolean bool) {
                this.persistenceEnabled = bool;
                return this;
            }

            public Builder setSslEnabled(Boolean bool) {
                this.sslEnabled = bool;
                return this;
            }
        }

        public static InternalFirebaseSettings fromList(ArrayList<Object> arrayList) {
            InternalFirebaseSettings internalFirebaseSettings = new InternalFirebaseSettings();
            internalFirebaseSettings.setPersistenceEnabled((Boolean) arrayList.get(0));
            internalFirebaseSettings.setHost((String) arrayList.get(1));
            internalFirebaseSettings.setSslEnabled((Boolean) arrayList.get(2));
            internalFirebaseSettings.setCacheSizeBytes((Long) arrayList.get(3));
            internalFirebaseSettings.setIgnoreUndefinedProperties((Boolean) arrayList.get(4));
            return internalFirebaseSettings;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && InternalFirebaseSettings.class == obj.getClass()) {
                InternalFirebaseSettings internalFirebaseSettings = (InternalFirebaseSettings) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.persistenceEnabled, internalFirebaseSettings.persistenceEnabled) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.host, internalFirebaseSettings.host) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.sslEnabled, internalFirebaseSettings.sslEnabled) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.cacheSizeBytes, internalFirebaseSettings.cacheSizeBytes) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.ignoreUndefinedProperties, internalFirebaseSettings.ignoreUndefinedProperties)) {
                    return true;
                }
            }
            return false;
        }

        public Long getCacheSizeBytes() {
            return this.cacheSizeBytes;
        }

        public String getHost() {
            return this.host;
        }

        public Boolean getIgnoreUndefinedProperties() {
            return this.ignoreUndefinedProperties;
        }

        public Boolean getPersistenceEnabled() {
            return this.persistenceEnabled;
        }

        public Boolean getSslEnabled() {
            return this.sslEnabled;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{InternalFirebaseSettings.class, this.persistenceEnabled, this.host, this.sslEnabled, this.cacheSizeBytes, this.ignoreUndefinedProperties});
        }

        public void setCacheSizeBytes(Long l) {
            this.cacheSizeBytes = l;
        }

        public void setHost(String str) {
            this.host = str;
        }

        public void setIgnoreUndefinedProperties(Boolean bool) {
            if (bool != null) {
                this.ignoreUndefinedProperties = bool;
            } else {
                C0522cg.m1953m("Nonnull field \"ignoreUndefinedProperties\" is null.");
            }
        }

        public void setPersistenceEnabled(Boolean bool) {
            this.persistenceEnabled = bool;
        }

        public void setSslEnabled(Boolean bool) {
            this.sslEnabled = bool;
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(5);
            arrayList.add(this.persistenceEnabled);
            arrayList.add(this.host);
            arrayList.add(this.sslEnabled);
            arrayList.add(this.cacheSizeBytes);
            arrayList.add(this.ignoreUndefinedProperties);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InternalGetOptions {
        private ServerTimestampBehavior serverTimestampBehavior;
        private Source source;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private ServerTimestampBehavior serverTimestampBehavior;
            private Source source;

            public InternalGetOptions build() {
                InternalGetOptions internalGetOptions = new InternalGetOptions();
                internalGetOptions.setSource(this.source);
                internalGetOptions.setServerTimestampBehavior(this.serverTimestampBehavior);
                return internalGetOptions;
            }

            public Builder setServerTimestampBehavior(ServerTimestampBehavior serverTimestampBehavior) {
                this.serverTimestampBehavior = serverTimestampBehavior;
                return this;
            }

            public Builder setSource(Source source) {
                this.source = source;
                return this;
            }
        }

        public static InternalGetOptions fromList(ArrayList<Object> arrayList) {
            InternalGetOptions internalGetOptions = new InternalGetOptions();
            internalGetOptions.setSource((Source) arrayList.get(0));
            internalGetOptions.setServerTimestampBehavior((ServerTimestampBehavior) arrayList.get(1));
            return internalGetOptions;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && InternalGetOptions.class == obj.getClass()) {
                InternalGetOptions internalGetOptions = (InternalGetOptions) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.source, internalGetOptions.source) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.serverTimestampBehavior, internalGetOptions.serverTimestampBehavior)) {
                    return true;
                }
            }
            return false;
        }

        public ServerTimestampBehavior getServerTimestampBehavior() {
            return this.serverTimestampBehavior;
        }

        public Source getSource() {
            return this.source;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{InternalGetOptions.class, this.source, this.serverTimestampBehavior});
        }

        public void setServerTimestampBehavior(ServerTimestampBehavior serverTimestampBehavior) {
            if (serverTimestampBehavior != null) {
                this.serverTimestampBehavior = serverTimestampBehavior;
            } else {
                C0522cg.m1953m("Nonnull field \"serverTimestampBehavior\" is null.");
            }
        }

        public void setSource(Source source) {
            if (source != null) {
                this.source = source;
            } else {
                C0522cg.m1953m("Nonnull field \"source\" is null.");
            }
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.source);
            arrayList.add(this.serverTimestampBehavior);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InternalPipelineResult {
        private Long createTime;
        private Map<String, Object> data;
        private String documentPath;
        private Long updateTime;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private Long createTime;
            private Map<String, Object> data;
            private String documentPath;
            private Long updateTime;

            public InternalPipelineResult build() {
                InternalPipelineResult internalPipelineResult = new InternalPipelineResult();
                internalPipelineResult.setDocumentPath(this.documentPath);
                internalPipelineResult.setCreateTime(this.createTime);
                internalPipelineResult.setUpdateTime(this.updateTime);
                internalPipelineResult.setData(this.data);
                return internalPipelineResult;
            }

            public Builder setCreateTime(Long l) {
                this.createTime = l;
                return this;
            }

            public Builder setData(Map<String, Object> map) {
                this.data = map;
                return this;
            }

            public Builder setDocumentPath(String str) {
                this.documentPath = str;
                return this;
            }

            public Builder setUpdateTime(Long l) {
                this.updateTime = l;
                return this;
            }
        }

        public static InternalPipelineResult fromList(ArrayList<Object> arrayList) {
            InternalPipelineResult internalPipelineResult = new InternalPipelineResult();
            internalPipelineResult.setDocumentPath((String) arrayList.get(0));
            internalPipelineResult.setCreateTime((Long) arrayList.get(1));
            internalPipelineResult.setUpdateTime((Long) arrayList.get(2));
            internalPipelineResult.setData((Map) arrayList.get(3));
            return internalPipelineResult;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && InternalPipelineResult.class == obj.getClass()) {
                InternalPipelineResult internalPipelineResult = (InternalPipelineResult) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.documentPath, internalPipelineResult.documentPath) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.createTime, internalPipelineResult.createTime) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.updateTime, internalPipelineResult.updateTime) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.data, internalPipelineResult.data)) {
                    return true;
                }
            }
            return false;
        }

        public Long getCreateTime() {
            return this.createTime;
        }

        public Map<String, Object> getData() {
            return this.data;
        }

        public String getDocumentPath() {
            return this.documentPath;
        }

        public Long getUpdateTime() {
            return this.updateTime;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{InternalPipelineResult.class, this.documentPath, this.createTime, this.updateTime, this.data});
        }

        public void setCreateTime(Long l) {
            this.createTime = l;
        }

        public void setData(Map<String, Object> map) {
            this.data = map;
        }

        public void setDocumentPath(String str) {
            this.documentPath = str;
        }

        public void setUpdateTime(Long l) {
            this.updateTime = l;
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(4);
            arrayList.add(this.documentPath);
            arrayList.add(this.createTime);
            arrayList.add(this.updateTime);
            arrayList.add(this.data);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InternalPipelineSnapshot {
        private Long executionTime;
        private List<InternalPipelineResult> results;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private Long executionTime;
            private List<InternalPipelineResult> results;

            public InternalPipelineSnapshot build() {
                InternalPipelineSnapshot internalPipelineSnapshot = new InternalPipelineSnapshot();
                internalPipelineSnapshot.setResults(this.results);
                internalPipelineSnapshot.setExecutionTime(this.executionTime);
                return internalPipelineSnapshot;
            }

            public Builder setExecutionTime(Long l) {
                this.executionTime = l;
                return this;
            }

            public Builder setResults(List<InternalPipelineResult> list) {
                this.results = list;
                return this;
            }
        }

        public static InternalPipelineSnapshot fromList(ArrayList<Object> arrayList) {
            InternalPipelineSnapshot internalPipelineSnapshot = new InternalPipelineSnapshot();
            internalPipelineSnapshot.setResults((List) arrayList.get(0));
            internalPipelineSnapshot.setExecutionTime((Long) arrayList.get(1));
            return internalPipelineSnapshot;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && InternalPipelineSnapshot.class == obj.getClass()) {
                InternalPipelineSnapshot internalPipelineSnapshot = (InternalPipelineSnapshot) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.results, internalPipelineSnapshot.results) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.executionTime, internalPipelineSnapshot.executionTime)) {
                    return true;
                }
            }
            return false;
        }

        public Long getExecutionTime() {
            return this.executionTime;
        }

        public List<InternalPipelineResult> getResults() {
            return this.results;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{InternalPipelineSnapshot.class, this.results, this.executionTime});
        }

        public void setExecutionTime(Long l) {
            if (l != null) {
                this.executionTime = l;
            } else {
                C0522cg.m1953m("Nonnull field \"executionTime\" is null.");
            }
        }

        public void setResults(List<InternalPipelineResult> list) {
            if (list != null) {
                this.results = list;
            } else {
                C0522cg.m1953m("Nonnull field \"results\" is null.");
            }
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.results);
            arrayList.add(this.executionTime);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InternalQueryParameters {
        private List<Object> endAt;
        private List<Object> endBefore;
        private Map<String, Object> filters;
        private Long limit;
        private Long limitToLast;
        private List<List<Object>> orderBy;
        private List<Object> startAfter;
        private List<Object> startAt;
        private List<List<Object>> where;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private List<Object> endAt;
            private List<Object> endBefore;
            private Map<String, Object> filters;
            private Long limit;
            private Long limitToLast;
            private List<List<Object>> orderBy;
            private List<Object> startAfter;
            private List<Object> startAt;
            private List<List<Object>> where;

            public InternalQueryParameters build() {
                InternalQueryParameters internalQueryParameters = new InternalQueryParameters();
                internalQueryParameters.setWhere(this.where);
                internalQueryParameters.setOrderBy(this.orderBy);
                internalQueryParameters.setLimit(this.limit);
                internalQueryParameters.setLimitToLast(this.limitToLast);
                internalQueryParameters.setStartAt(this.startAt);
                internalQueryParameters.setStartAfter(this.startAfter);
                internalQueryParameters.setEndAt(this.endAt);
                internalQueryParameters.setEndBefore(this.endBefore);
                internalQueryParameters.setFilters(this.filters);
                return internalQueryParameters;
            }

            public Builder setEndAt(List<Object> list) {
                this.endAt = list;
                return this;
            }

            public Builder setEndBefore(List<Object> list) {
                this.endBefore = list;
                return this;
            }

            public Builder setFilters(Map<String, Object> map) {
                this.filters = map;
                return this;
            }

            public Builder setLimit(Long l) {
                this.limit = l;
                return this;
            }

            public Builder setLimitToLast(Long l) {
                this.limitToLast = l;
                return this;
            }

            public Builder setOrderBy(List<List<Object>> list) {
                this.orderBy = list;
                return this;
            }

            public Builder setStartAfter(List<Object> list) {
                this.startAfter = list;
                return this;
            }

            public Builder setStartAt(List<Object> list) {
                this.startAt = list;
                return this;
            }

            public Builder setWhere(List<List<Object>> list) {
                this.where = list;
                return this;
            }
        }

        public static InternalQueryParameters fromList(ArrayList<Object> arrayList) {
            InternalQueryParameters internalQueryParameters = new InternalQueryParameters();
            internalQueryParameters.setWhere((List) arrayList.get(0));
            internalQueryParameters.setOrderBy((List) arrayList.get(1));
            internalQueryParameters.setLimit((Long) arrayList.get(2));
            internalQueryParameters.setLimitToLast((Long) arrayList.get(3));
            internalQueryParameters.setStartAt((List) arrayList.get(4));
            internalQueryParameters.setStartAfter((List) arrayList.get(5));
            internalQueryParameters.setEndAt((List) arrayList.get(6));
            internalQueryParameters.setEndBefore((List) arrayList.get(7));
            internalQueryParameters.setFilters((Map) arrayList.get(8));
            return internalQueryParameters;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && InternalQueryParameters.class == obj.getClass()) {
                InternalQueryParameters internalQueryParameters = (InternalQueryParameters) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.where, internalQueryParameters.where) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.orderBy, internalQueryParameters.orderBy) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.limit, internalQueryParameters.limit) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.limitToLast, internalQueryParameters.limitToLast) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.startAt, internalQueryParameters.startAt) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.startAfter, internalQueryParameters.startAfter) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.endAt, internalQueryParameters.endAt) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.endBefore, internalQueryParameters.endBefore) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.filters, internalQueryParameters.filters)) {
                    return true;
                }
            }
            return false;
        }

        public List<Object> getEndAt() {
            return this.endAt;
        }

        public List<Object> getEndBefore() {
            return this.endBefore;
        }

        public Map<String, Object> getFilters() {
            return this.filters;
        }

        public Long getLimit() {
            return this.limit;
        }

        public Long getLimitToLast() {
            return this.limitToLast;
        }

        public List<List<Object>> getOrderBy() {
            return this.orderBy;
        }

        public List<Object> getStartAfter() {
            return this.startAfter;
        }

        public List<Object> getStartAt() {
            return this.startAt;
        }

        public List<List<Object>> getWhere() {
            return this.where;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{InternalQueryParameters.class, this.where, this.orderBy, this.limit, this.limitToLast, this.startAt, this.startAfter, this.endAt, this.endBefore, this.filters});
        }

        public void setEndAt(List<Object> list) {
            this.endAt = list;
        }

        public void setEndBefore(List<Object> list) {
            this.endBefore = list;
        }

        public void setFilters(Map<String, Object> map) {
            this.filters = map;
        }

        public void setLimit(Long l) {
            this.limit = l;
        }

        public void setLimitToLast(Long l) {
            this.limitToLast = l;
        }

        public void setOrderBy(List<List<Object>> list) {
            this.orderBy = list;
        }

        public void setStartAfter(List<Object> list) {
            this.startAfter = list;
        }

        public void setStartAt(List<Object> list) {
            this.startAt = list;
        }

        public void setWhere(List<List<Object>> list) {
            this.where = list;
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(9);
            arrayList.add(this.where);
            arrayList.add(this.orderBy);
            arrayList.add(this.limit);
            arrayList.add(this.limitToLast);
            arrayList.add(this.startAt);
            arrayList.add(this.startAfter);
            arrayList.add(this.endAt);
            arrayList.add(this.endBefore);
            arrayList.add(this.filters);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InternalQuerySnapshot {
        private List<InternalDocumentChange> documentChanges;
        private List<InternalDocumentSnapshot> documents;
        private InternalSnapshotMetadata metadata;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private List<InternalDocumentChange> documentChanges;
            private List<InternalDocumentSnapshot> documents;
            private InternalSnapshotMetadata metadata;

            public InternalQuerySnapshot build() {
                InternalQuerySnapshot internalQuerySnapshot = new InternalQuerySnapshot();
                internalQuerySnapshot.setDocuments(this.documents);
                internalQuerySnapshot.setDocumentChanges(this.documentChanges);
                internalQuerySnapshot.setMetadata(this.metadata);
                return internalQuerySnapshot;
            }

            public Builder setDocumentChanges(List<InternalDocumentChange> list) {
                this.documentChanges = list;
                return this;
            }

            public Builder setDocuments(List<InternalDocumentSnapshot> list) {
                this.documents = list;
                return this;
            }

            public Builder setMetadata(InternalSnapshotMetadata internalSnapshotMetadata) {
                this.metadata = internalSnapshotMetadata;
                return this;
            }
        }

        public static InternalQuerySnapshot fromList(ArrayList<Object> arrayList) {
            InternalQuerySnapshot internalQuerySnapshot = new InternalQuerySnapshot();
            internalQuerySnapshot.setDocuments((List) arrayList.get(0));
            internalQuerySnapshot.setDocumentChanges((List) arrayList.get(1));
            internalQuerySnapshot.setMetadata((InternalSnapshotMetadata) arrayList.get(2));
            return internalQuerySnapshot;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && InternalQuerySnapshot.class == obj.getClass()) {
                InternalQuerySnapshot internalQuerySnapshot = (InternalQuerySnapshot) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.documents, internalQuerySnapshot.documents) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.documentChanges, internalQuerySnapshot.documentChanges) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.metadata, internalQuerySnapshot.metadata)) {
                    return true;
                }
            }
            return false;
        }

        public List<InternalDocumentChange> getDocumentChanges() {
            return this.documentChanges;
        }

        public List<InternalDocumentSnapshot> getDocuments() {
            return this.documents;
        }

        public InternalSnapshotMetadata getMetadata() {
            return this.metadata;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{InternalQuerySnapshot.class, this.documents, this.documentChanges, this.metadata});
        }

        public void setDocumentChanges(List<InternalDocumentChange> list) {
            if (list != null) {
                this.documentChanges = list;
            } else {
                C0522cg.m1953m("Nonnull field \"documentChanges\" is null.");
            }
        }

        public void setDocuments(List<InternalDocumentSnapshot> list) {
            if (list != null) {
                this.documents = list;
            } else {
                C0522cg.m1953m("Nonnull field \"documents\" is null.");
            }
        }

        public void setMetadata(InternalSnapshotMetadata internalSnapshotMetadata) {
            if (internalSnapshotMetadata != null) {
                this.metadata = internalSnapshotMetadata;
            } else {
                C0522cg.m1953m("Nonnull field \"metadata\" is null.");
            }
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            arrayList.add(this.documents);
            arrayList.add(this.documentChanges);
            arrayList.add(this.metadata);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InternalSnapshotMetadata {
        private Boolean hasPendingWrites;
        private Boolean isFromCache;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private Boolean hasPendingWrites;
            private Boolean isFromCache;

            public InternalSnapshotMetadata build() {
                InternalSnapshotMetadata internalSnapshotMetadata = new InternalSnapshotMetadata();
                internalSnapshotMetadata.setHasPendingWrites(this.hasPendingWrites);
                internalSnapshotMetadata.setIsFromCache(this.isFromCache);
                return internalSnapshotMetadata;
            }

            public Builder setHasPendingWrites(Boolean bool) {
                this.hasPendingWrites = bool;
                return this;
            }

            public Builder setIsFromCache(Boolean bool) {
                this.isFromCache = bool;
                return this;
            }
        }

        public static InternalSnapshotMetadata fromList(ArrayList<Object> arrayList) {
            InternalSnapshotMetadata internalSnapshotMetadata = new InternalSnapshotMetadata();
            internalSnapshotMetadata.setHasPendingWrites((Boolean) arrayList.get(0));
            internalSnapshotMetadata.setIsFromCache((Boolean) arrayList.get(1));
            return internalSnapshotMetadata;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && InternalSnapshotMetadata.class == obj.getClass()) {
                InternalSnapshotMetadata internalSnapshotMetadata = (InternalSnapshotMetadata) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.hasPendingWrites, internalSnapshotMetadata.hasPendingWrites) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.isFromCache, internalSnapshotMetadata.isFromCache)) {
                    return true;
                }
            }
            return false;
        }

        public Boolean getHasPendingWrites() {
            return this.hasPendingWrites;
        }

        public Boolean getIsFromCache() {
            return this.isFromCache;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{InternalSnapshotMetadata.class, this.hasPendingWrites, this.isFromCache});
        }

        public void setHasPendingWrites(Boolean bool) {
            if (bool != null) {
                this.hasPendingWrites = bool;
            } else {
                C0522cg.m1953m("Nonnull field \"hasPendingWrites\" is null.");
            }
        }

        public void setIsFromCache(Boolean bool) {
            if (bool != null) {
                this.isFromCache = bool;
            } else {
                C0522cg.m1953m("Nonnull field \"isFromCache\" is null.");
            }
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.hasPendingWrites);
            arrayList.add(this.isFromCache);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InternalTransactionCommand {
        private Map<Object, Object> data;
        private InternalDocumentOption option;
        private String path;
        private InternalTransactionType type;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Builder {
            private Map<Object, Object> data;
            private InternalDocumentOption option;
            private String path;
            private InternalTransactionType type;

            public InternalTransactionCommand build() {
                InternalTransactionCommand internalTransactionCommand = new InternalTransactionCommand();
                internalTransactionCommand.setType(this.type);
                internalTransactionCommand.setPath(this.path);
                internalTransactionCommand.setData(this.data);
                internalTransactionCommand.setOption(this.option);
                return internalTransactionCommand;
            }

            public Builder setData(Map<Object, Object> map) {
                this.data = map;
                return this;
            }

            public Builder setOption(InternalDocumentOption internalDocumentOption) {
                this.option = internalDocumentOption;
                return this;
            }

            public Builder setPath(String str) {
                this.path = str;
                return this;
            }

            public Builder setType(InternalTransactionType internalTransactionType) {
                this.type = internalTransactionType;
                return this;
            }
        }

        public static InternalTransactionCommand fromList(ArrayList<Object> arrayList) {
            InternalTransactionCommand internalTransactionCommand = new InternalTransactionCommand();
            internalTransactionCommand.setType((InternalTransactionType) arrayList.get(0));
            internalTransactionCommand.setPath((String) arrayList.get(1));
            internalTransactionCommand.setData((Map) arrayList.get(2));
            internalTransactionCommand.setOption((InternalDocumentOption) arrayList.get(3));
            return internalTransactionCommand;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && InternalTransactionCommand.class == obj.getClass()) {
                InternalTransactionCommand internalTransactionCommand = (InternalTransactionCommand) obj;
                if (GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.type, internalTransactionCommand.type) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.path, internalTransactionCommand.path) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.data, internalTransactionCommand.data) && GeneratedAndroidFirebaseFirestore.pigeonDeepEquals(this.option, internalTransactionCommand.option)) {
                    return true;
                }
            }
            return false;
        }

        public Map<Object, Object> getData() {
            return this.data;
        }

        public InternalDocumentOption getOption() {
            return this.option;
        }

        public String getPath() {
            return this.path;
        }

        public InternalTransactionType getType() {
            return this.type;
        }

        public int hashCode() {
            return GeneratedAndroidFirebaseFirestore.pigeonDeepHashCode(new Object[]{InternalTransactionCommand.class, this.type, this.path, this.data, this.option});
        }

        public void setData(Map<Object, Object> map) {
            this.data = map;
        }

        public void setOption(InternalDocumentOption internalDocumentOption) {
            this.option = internalDocumentOption;
        }

        public void setPath(String str) {
            if (str != null) {
                this.path = str;
            } else {
                C0522cg.m1953m("Nonnull field \"path\" is null.");
            }
        }

        public void setType(InternalTransactionType internalTransactionType) {
            if (internalTransactionType != null) {
                this.type = internalTransactionType;
            } else {
                C0522cg.m1953m("Nonnull field \"type\" is null.");
            }
        }

        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(4);
            arrayList.add(this.type);
            arrayList.add(this.path);
            arrayList.add(this.data);
            arrayList.add(this.option);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum InternalTransactionResult {
        SUCCESS(0),
        FAILURE(1);

        final int index;

        InternalTransactionResult(int i) {
            this.index = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum InternalTransactionType {
        GET(0),
        UPDATE(1),
        SET(2),
        DELETE_TYPE(3);

        final int index;

        InternalTransactionType(int i) {
            this.index = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum ListenSource {
        DEFAULT_SOURCE(0),
        CACHE(1);

        final int index;

        ListenSource(int i) {
            this.index = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface NullableResult<T> {
        void error(Throwable th);

        void success(T t);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum PersistenceCacheIndexManagerRequest {
        ENABLE_INDEX_AUTO_CREATION(0),
        DISABLE_INDEX_AUTO_CREATION(1),
        DELETE_ALL_INDEXES(2);

        final int index;

        PersistenceCacheIndexManagerRequest(int i) {
            this.index = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static class PigeonCodec extends FlutterFirebaseFirestoreMessageCodec {
        public static final PigeonCodec INSTANCE = new PigeonCodec();

        private PigeonCodec() {
        }

        @Override // io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreMessageCodec, io.flutter.plugin.common.StandardMessageCodec
        public Object readValueOfType(byte b, ByteBuffer byteBuffer) {
            switch (b) {
                case -127:
                    Object value = readValue(byteBuffer);
                    if (value == null) {
                        return null;
                    }
                    return DocumentChangeType.values()[((Long) value).intValue()];
                case -126:
                    Object value2 = readValue(byteBuffer);
                    if (value2 == null) {
                        return null;
                    }
                    return Source.values()[((Long) value2).intValue()];
                case -125:
                    Object value3 = readValue(byteBuffer);
                    if (value3 == null) {
                        return null;
                    }
                    return ListenSource.values()[((Long) value3).intValue()];
                case -124:
                    Object value4 = readValue(byteBuffer);
                    if (value4 == null) {
                        return null;
                    }
                    return ServerTimestampBehavior.values()[((Long) value4).intValue()];
                case -123:
                    Object value5 = readValue(byteBuffer);
                    if (value5 == null) {
                        return null;
                    }
                    return AggregateSource.values()[((Long) value5).intValue()];
                case -122:
                    Object value6 = readValue(byteBuffer);
                    if (value6 == null) {
                        return null;
                    }
                    return PersistenceCacheIndexManagerRequest.values()[((Long) value6).intValue()];
                case -121:
                    Object value7 = readValue(byteBuffer);
                    if (value7 == null) {
                        return null;
                    }
                    return InternalTransactionResult.values()[((Long) value7).intValue()];
                case -120:
                    Object value8 = readValue(byteBuffer);
                    if (value8 == null) {
                        return null;
                    }
                    return InternalTransactionType.values()[((Long) value8).intValue()];
                case -119:
                    Object value9 = readValue(byteBuffer);
                    if (value9 == null) {
                        return null;
                    }
                    return AggregateType.values()[((Long) value9).intValue()];
                case -118:
                    return InternalFirebaseSettings.fromList((ArrayList) readValue(byteBuffer));
                case -117:
                    return FirestorePigeonFirebaseApp.fromList((ArrayList) readValue(byteBuffer));
                case -116:
                    return InternalSnapshotMetadata.fromList((ArrayList) readValue(byteBuffer));
                case -115:
                    return InternalDocumentSnapshot.fromList((ArrayList) readValue(byteBuffer));
                case -114:
                    return InternalDocumentChange.fromList((ArrayList) readValue(byteBuffer));
                case -113:
                    return InternalQuerySnapshot.fromList((ArrayList) readValue(byteBuffer));
                case -112:
                    return InternalPipelineResult.fromList((ArrayList) readValue(byteBuffer));
                case -111:
                    return InternalPipelineSnapshot.fromList((ArrayList) readValue(byteBuffer));
                case PlaybackException.ERROR_CODE_CONTENT_ALREADY_PLAYING /* -110 */:
                    return InternalGetOptions.fromList((ArrayList) readValue(byteBuffer));
                case PlaybackException.ERROR_CODE_END_OF_PLAYLIST /* -109 */:
                    return InternalDocumentOption.fromList((ArrayList) readValue(byteBuffer));
                case PlaybackException.ERROR_CODE_SETUP_REQUIRED /* -108 */:
                    return InternalTransactionCommand.fromList((ArrayList) readValue(byteBuffer));
                case PlaybackException.ERROR_CODE_SKIP_LIMIT_REACHED /* -107 */:
                    return DocumentReferenceRequest.fromList((ArrayList) readValue(byteBuffer));
                case PlaybackException.ERROR_CODE_NOT_AVAILABLE_IN_REGION /* -106 */:
                    return InternalQueryParameters.fromList((ArrayList) readValue(byteBuffer));
                case PlaybackException.ERROR_CODE_PARENTAL_CONTROL_RESTRICTED /* -105 */:
                    return AggregateQuery.fromList((ArrayList) readValue(byteBuffer));
                case PlaybackException.ERROR_CODE_CONCURRENT_STREAM_LIMIT /* -104 */:
                    return AggregateQueryResponse.fromList((ArrayList) readValue(byteBuffer));
                default:
                    return super.readValueOfType(b, byteBuffer);
            }
        }

        @Override // io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreMessageCodec, io.flutter.plugin.common.StandardMessageCodec
        public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            if (obj instanceof DocumentChangeType) {
                byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_AC3);
                writeValue(byteArrayOutputStream, Integer.valueOf(((DocumentChangeType) obj).index));
                return;
            }
            if (obj instanceof Source) {
                byteArrayOutputStream.write(130);
                writeValue(byteArrayOutputStream, Integer.valueOf(((Source) obj).index));
                return;
            }
            if (obj instanceof ListenSource) {
                byteArrayOutputStream.write(131);
                writeValue(byteArrayOutputStream, Integer.valueOf(((ListenSource) obj).index));
                return;
            }
            if (obj instanceof ServerTimestampBehavior) {
                byteArrayOutputStream.write(132);
                writeValue(byteArrayOutputStream, Integer.valueOf(((ServerTimestampBehavior) obj).index));
                return;
            }
            if (obj instanceof AggregateSource) {
                byteArrayOutputStream.write(133);
                writeValue(byteArrayOutputStream, Integer.valueOf(((AggregateSource) obj).index));
                return;
            }
            if (obj instanceof PersistenceCacheIndexManagerRequest) {
                byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO);
                writeValue(byteArrayOutputStream, Integer.valueOf(((PersistenceCacheIndexManagerRequest) obj).index));
                return;
            }
            if (obj instanceof InternalTransactionResult) {
                byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_E_AC3);
                writeValue(byteArrayOutputStream, Integer.valueOf(((InternalTransactionResult) obj).index));
                return;
            }
            if (obj instanceof InternalTransactionType) {
                byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_DTS_HD);
                writeValue(byteArrayOutputStream, Integer.valueOf(((InternalTransactionType) obj).index));
                return;
            }
            if (obj instanceof AggregateType) {
                byteArrayOutputStream.write(137);
                writeValue(byteArrayOutputStream, Integer.valueOf(((AggregateType) obj).index));
                return;
            }
            if (obj instanceof InternalFirebaseSettings) {
                byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_DTS);
                writeValue(byteArrayOutputStream, ((InternalFirebaseSettings) obj).toList());
                return;
            }
            if (obj instanceof FirestorePigeonFirebaseApp) {
                byteArrayOutputStream.write(TsExtractor.TS_STREAM_TYPE_DTS_UHD);
                writeValue(byteArrayOutputStream, ((FirestorePigeonFirebaseApp) obj).toList());
                return;
            }
            if (obj instanceof InternalSnapshotMetadata) {
                byteArrayOutputStream.write(140);
                writeValue(byteArrayOutputStream, ((InternalSnapshotMetadata) obj).toList());
                return;
            }
            if (obj instanceof InternalDocumentSnapshot) {
                byteArrayOutputStream.write(141);
                writeValue(byteArrayOutputStream, ((InternalDocumentSnapshot) obj).toList());
                return;
            }
            if (obj instanceof InternalDocumentChange) {
                byteArrayOutputStream.write(142);
                writeValue(byteArrayOutputStream, ((InternalDocumentChange) obj).toList());
                return;
            }
            if (obj instanceof InternalQuerySnapshot) {
                byteArrayOutputStream.write(143);
                writeValue(byteArrayOutputStream, ((InternalQuerySnapshot) obj).toList());
                return;
            }
            if (obj instanceof InternalPipelineResult) {
                byteArrayOutputStream.write(144);
                writeValue(byteArrayOutputStream, ((InternalPipelineResult) obj).toList());
                return;
            }
            if (obj instanceof InternalPipelineSnapshot) {
                byteArrayOutputStream.write(145);
                writeValue(byteArrayOutputStream, ((InternalPipelineSnapshot) obj).toList());
                return;
            }
            if (obj instanceof InternalGetOptions) {
                byteArrayOutputStream.write(146);
                writeValue(byteArrayOutputStream, ((InternalGetOptions) obj).toList());
                return;
            }
            if (obj instanceof InternalDocumentOption) {
                byteArrayOutputStream.write(147);
                writeValue(byteArrayOutputStream, ((InternalDocumentOption) obj).toList());
                return;
            }
            if (obj instanceof InternalTransactionCommand) {
                byteArrayOutputStream.write(148);
                writeValue(byteArrayOutputStream, ((InternalTransactionCommand) obj).toList());
                return;
            }
            if (obj instanceof DocumentReferenceRequest) {
                byteArrayOutputStream.write(149);
                writeValue(byteArrayOutputStream, ((DocumentReferenceRequest) obj).toList());
                return;
            }
            if (obj instanceof InternalQueryParameters) {
                byteArrayOutputStream.write(150);
                writeValue(byteArrayOutputStream, ((InternalQueryParameters) obj).toList());
            } else if (obj instanceof AggregateQuery) {
                byteArrayOutputStream.write(151);
                writeValue(byteArrayOutputStream, ((AggregateQuery) obj).toList());
            } else if (!(obj instanceof AggregateQueryResponse)) {
                super.writeValue(byteArrayOutputStream, obj);
            } else {
                byteArrayOutputStream.write(152);
                writeValue(byteArrayOutputStream, ((AggregateQueryResponse) obj).toList());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface Result<T> {
        void error(Throwable th);

        void success(T t);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum ServerTimestampBehavior {
        NONE(0),
        ESTIMATE(1),
        PREVIOUS(2);

        final int index;

        ServerTimestampBehavior(int i) {
            this.index = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum Source {
        SERVER_AND_CACHE(0),
        SERVER(1),
        CACHE(2);

        final int index;

        Source(int i) {
            this.index = i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface VoidResult {
        void error(Throwable th);

        void success();
    }

    public static boolean pigeonDeepEquals(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            double[] dArr = (double[]) obj;
            double[] dArr2 = (double[]) obj2;
            if (dArr.length != dArr2.length) {
                return false;
            }
            for (int i = 0; i < dArr.length; i++) {
                if (!pigeonDoubleEquals(dArr[i], dArr2[i])) {
                    return false;
                }
            }
            return true;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            List list2 = (List) obj2;
            if (list.size() != list2.size()) {
                return false;
            }
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (!pigeonDeepEquals(list.get(i2), list2.get(i2))) {
                    return false;
                }
            }
            return true;
        }
        if (!(obj instanceof Map) || !(obj2 instanceof Map)) {
            if ((obj instanceof Double) && (obj2 instanceof Double)) {
                return pigeonDoubleEquals(((Double) obj).doubleValue(), ((Double) obj2).doubleValue());
            }
            return ((obj instanceof Float) && (obj2 instanceof Float)) ? pigeonFloatEquals(((Float) obj).floatValue(), ((Float) obj2).floatValue()) : obj.equals(obj2);
        }
        Map map = (Map) obj;
        Map map2 = (Map) obj2;
        if (map.size() != map2.size()) {
            return false;
        }
        loop2: for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            for (Map.Entry entry2 : map2.entrySet()) {
                if (pigeonDeepEquals(key, entry2.getKey())) {
                    if (!pigeonDeepEquals(value, entry2.getValue())) {
                        break loop2;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static int pigeonDeepHashCode(Object obj) {
        int iPigeonDeepHashCode = 0;
        if (obj == null) {
            return 0;
        }
        if (obj instanceof byte[]) {
            return Arrays.hashCode((byte[]) obj);
        }
        if (obj instanceof int[]) {
            return Arrays.hashCode((int[]) obj);
        }
        if (obj instanceof long[]) {
            return Arrays.hashCode((long[]) obj);
        }
        int iPigeonDeepHashCode2 = 1;
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length = dArr.length;
            while (iPigeonDeepHashCode < length) {
                iPigeonDeepHashCode2 = (iPigeonDeepHashCode2 * 31) + pigeonDoubleHashCode(dArr[iPigeonDeepHashCode]);
                iPigeonDeepHashCode++;
            }
            return iPigeonDeepHashCode2;
        }
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iPigeonDeepHashCode2 = (iPigeonDeepHashCode2 * 31) + pigeonDeepHashCode(it.next());
            }
            return iPigeonDeepHashCode2;
        }
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                iPigeonDeepHashCode += pigeonDeepHashCode(entry.getValue()) ^ (pigeonDeepHashCode(entry.getKey()) * 31);
            }
            return iPigeonDeepHashCode;
        }
        if (!(obj instanceof Object[])) {
            if (obj instanceof Double) {
                return pigeonDoubleHashCode(((Double) obj).doubleValue());
            }
            return obj instanceof Float ? pigeonFloatHashCode(((Float) obj).floatValue()) : obj.hashCode();
        }
        Object[] objArr = (Object[]) obj;
        int length2 = objArr.length;
        while (iPigeonDeepHashCode < length2) {
            iPigeonDeepHashCode2 = (iPigeonDeepHashCode2 * 31) + pigeonDeepHashCode(objArr[iPigeonDeepHashCode]);
            iPigeonDeepHashCode++;
        }
        return iPigeonDeepHashCode2;
    }

    public static boolean pigeonDoubleEquals(double d, double d2) {
        if ((d == 0.0d ? 0.0d : d) != (d2 != 0.0d ? d2 : 0.0d)) {
            return Double.isNaN(d) && Double.isNaN(d2);
        }
        return true;
    }

    public static int pigeonDoubleHashCode(double d) {
        if (d == 0.0d) {
            d = 0.0d;
        }
        long jDoubleToLongBits = Double.doubleToLongBits(d);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public static boolean pigeonFloatEquals(float f, float f2) {
        if ((f == 0.0f ? 0.0f : f) != (f2 != 0.0f ? f2 : 0.0f)) {
            return Float.isNaN(f) && Float.isNaN(f2);
        }
        return true;
    }

    public static int pigeonFloatHashCode(float f) {
        if (f == 0.0f) {
            f = 0.0f;
        }
        return Float.floatToIntBits(f);
    }

    public static ArrayList<Object> wrapError(Throwable th) {
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) th;
            arrayList.add(flutterError.code);
            arrayList.add(flutterError.getMessage());
            arrayList.add(flutterError.details);
            return arrayList;
        }
        arrayList.add(th.toString());
        arrayList.add(th.getClass().getSimpleName());
        arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        return arrayList;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface FirebaseFirestoreHostApi {
        static MessageCodec<Object> getCodec() {
            return PigeonCodec.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$0(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.loadBundle((FirestorePigeonFirebaseApp) arrayList2.get(0), (byte[]) arrayList2.get(1), new Result<String>() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.1
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void success(String str) {
                    arrayList.add(0, str);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$1(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.namedQueryGet((FirestorePigeonFirebaseApp) arrayList2.get(0), (String) arrayList2.get(1), (InternalGetOptions) arrayList2.get(2), new Result<InternalQuerySnapshot>() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.2
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void success(InternalQuerySnapshot internalQuerySnapshot) {
                    arrayList.add(0, internalQuerySnapshot);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$10(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.transactionCreate((FirestorePigeonFirebaseApp) arrayList2.get(0), (Long) arrayList2.get(1), (Long) arrayList2.get(2), new Result<String>() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.11
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void success(String str) {
                    arrayList.add(0, str);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$11(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.transactionStoreResult((String) arrayList2.get(0), (InternalTransactionResult) arrayList2.get(1), (List) arrayList2.get(2), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.12
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$12(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.transactionGet((FirestorePigeonFirebaseApp) arrayList2.get(0), (String) arrayList2.get(1), (String) arrayList2.get(2), new Result<InternalDocumentSnapshot>() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.13
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void success(InternalDocumentSnapshot internalDocumentSnapshot) {
                    arrayList.add(0, internalDocumentSnapshot);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$13(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.documentReferenceSet((FirestorePigeonFirebaseApp) arrayList2.get(0), (DocumentReferenceRequest) arrayList2.get(1), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.14
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$14(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.documentReferenceUpdate((FirestorePigeonFirebaseApp) arrayList2.get(0), (DocumentReferenceRequest) arrayList2.get(1), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.15
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$15(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.documentReferenceGet((FirestorePigeonFirebaseApp) arrayList2.get(0), (DocumentReferenceRequest) arrayList2.get(1), new Result<InternalDocumentSnapshot>() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.16
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void success(InternalDocumentSnapshot internalDocumentSnapshot) {
                    arrayList.add(0, internalDocumentSnapshot);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$16(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.documentReferenceDelete((FirestorePigeonFirebaseApp) arrayList2.get(0), (DocumentReferenceRequest) arrayList2.get(1), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.17
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$17(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.queryGet((FirestorePigeonFirebaseApp) arrayList2.get(0), (String) arrayList2.get(1), (Boolean) arrayList2.get(2), (InternalQueryParameters) arrayList2.get(3), (InternalGetOptions) arrayList2.get(4), new Result<InternalQuerySnapshot>() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.18
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void success(InternalQuerySnapshot internalQuerySnapshot) {
                    arrayList.add(0, internalQuerySnapshot);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$18(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.aggregateQuery((FirestorePigeonFirebaseApp) arrayList2.get(0), (String) arrayList2.get(1), (InternalQueryParameters) arrayList2.get(2), (AggregateSource) arrayList2.get(3), (List) arrayList2.get(4), (Boolean) arrayList2.get(5), new Result<List<AggregateQueryResponse>>() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.19
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void success(List<AggregateQueryResponse> list) {
                    arrayList.add(0, list);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$19(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.writeBatchCommit((FirestorePigeonFirebaseApp) arrayList2.get(0), (List) arrayList2.get(1), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.20
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$2(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.clearPersistence((FirestorePigeonFirebaseApp) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.3
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$20(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.querySnapshot((FirestorePigeonFirebaseApp) arrayList2.get(0), (String) arrayList2.get(1), (Boolean) arrayList2.get(2), (InternalQueryParameters) arrayList2.get(3), (InternalGetOptions) arrayList2.get(4), (Boolean) arrayList2.get(5), (ListenSource) arrayList2.get(6), new Result<String>() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.21
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void success(String str) {
                    arrayList.add(0, str);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$21(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.documentReferenceSnapshot((FirestorePigeonFirebaseApp) arrayList2.get(0), (DocumentReferenceRequest) arrayList2.get(1), (Boolean) arrayList2.get(2), (ListenSource) arrayList2.get(3), new Result<String>() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.22
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void success(String str) {
                    arrayList.add(0, str);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$22(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.persistenceCacheIndexManagerRequest((FirestorePigeonFirebaseApp) arrayList2.get(0), (PersistenceCacheIndexManagerRequest) arrayList2.get(1), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.23
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$23(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.executePipeline((FirestorePigeonFirebaseApp) arrayList2.get(0), (List) arrayList2.get(1), (Map) arrayList2.get(2), new Result<InternalPipelineSnapshot>() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.24
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void success(InternalPipelineSnapshot internalPipelineSnapshot) {
                    arrayList.add(0, internalPipelineSnapshot);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$3(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.disableNetwork((FirestorePigeonFirebaseApp) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.4
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$4(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.enableNetwork((FirestorePigeonFirebaseApp) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.5
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$5(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.terminate((FirestorePigeonFirebaseApp) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.6
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$6(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.waitForPendingWrites((FirestorePigeonFirebaseApp) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.7
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$7(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            firebaseFirestoreHostApi.setIndexConfiguration((FirestorePigeonFirebaseApp) arrayList2.get(0), (String) arrayList2.get(1), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.8
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$8(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.setLoggingEnabled((Boolean) ((ArrayList) obj).get(0), new VoidResult() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.9
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.VoidResult
                public void success() {
                    arrayList.add(0, null);
                    reply.reply(arrayList);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$9(FirebaseFirestoreHostApi firebaseFirestoreHostApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            firebaseFirestoreHostApi.snapshotsInSyncSetup((FirestorePigeonFirebaseApp) ((ArrayList) obj).get(0), new Result<String>() { // from class: io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.10
                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void error(Throwable th) {
                    reply.reply(GeneratedAndroidFirebaseFirestore.wrapError(th));
                }

                @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.Result
                public void success(String str) {
                    arrayList.add(0, str);
                    reply.reply(arrayList);
                }
            });
        }

        static void setUp(BinaryMessenger binaryMessenger, String str, final FirebaseFirestoreHostApi firebaseFirestoreHostApi) {
            String strConcat = str.isEmpty() ? "" : ".".concat(str);
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.loadBundle".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i2 = i;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i2) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.namedQueryGet".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i2 = 2;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i3 = i2;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i3) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.clearPersistence".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i3 = 7;
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i4 = i3;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i4) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.disableNetwork".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i4 = 8;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i5 = i4;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i5) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.enableNetwork".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i5 = 9;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i6 = i5;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i6) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel5.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel6 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.terminate".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i6 = 10;
                basicMessageChannel6.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i7 = i6;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i7) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel6.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel7 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.waitForPendingWrites".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i7 = 12;
                basicMessageChannel7.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i8 = i7;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i8) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel7.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel8 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.setIndexConfiguration".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i8 = 13;
                basicMessageChannel8.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i9 = i8;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i9) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel8.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel9 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.setLoggingEnabled".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i9 = 14;
                basicMessageChannel9.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i10 = i9;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i10) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel9.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel10 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.snapshotsInSyncSetup".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i10 = 15;
                basicMessageChannel10.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i11 = i10;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i11) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel10.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel11 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.transactionCreate".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i11 = 11;
                basicMessageChannel11.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i12 = i11;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i12) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel11.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel12 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.transactionStoreResult".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i12 = 16;
                basicMessageChannel12.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i13 = i12;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i13) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel12.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel13 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.transactionGet".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i13 = 17;
                basicMessageChannel13.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i14 = i13;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i14) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel13.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel14 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceSet".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i14 = 18;
                basicMessageChannel14.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i15 = i14;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i15) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel14.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel15 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceUpdate".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i15 = 19;
                basicMessageChannel15.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i16 = i15;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i16) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel15.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel16 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceGet".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i16 = 20;
                basicMessageChannel16.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i17 = i16;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i17) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel16.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel17 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceDelete".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i17 = 21;
                basicMessageChannel17.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i18 = i17;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i18) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel17.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel18 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.queryGet".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i18 = 22;
                basicMessageChannel18.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i19 = i18;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i19) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel18.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel19 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.aggregateQuery".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i19 = 23;
                basicMessageChannel19.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i110 = i19;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i110) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel19.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel20 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.writeBatchCommit".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i20 = 1;
                basicMessageChannel20.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i110 = i20;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i110) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel20.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel21 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.querySnapshot".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i21 = 3;
                basicMessageChannel21.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i110 = i21;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i110) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel21.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel22 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.documentReferenceSnapshot".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i22 = 4;
                basicMessageChannel22.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i110 = i22;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i110) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel22.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel23 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.persistenceCacheIndexManagerRequest".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi != null) {
                final int i23 = 5;
                basicMessageChannel23.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i110 = i23;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i110) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel23.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel24 = new BasicMessageChannel(binaryMessenger, "dev.flutter.pigeon.cloud_firestore_platform_interface.FirebaseFirestoreHostApi.executePipeline".concat(strConcat), getCodec());
            if (firebaseFirestoreHostApi == null) {
                basicMessageChannel24.setMessageHandler(null);
            } else {
                final int i24 = 6;
                basicMessageChannel24.setMessageHandler(new BasicMessageChannel.MessageHandler(firebaseFirestoreHostApi) { // from class: gb1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi f5736b;

                    {
                        this.f5736b = firebaseFirestoreHostApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        int i110 = i24;
                        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi firebaseFirestoreHostApi2 = this.f5736b;
                        switch (i110) {
                            case 0:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$0(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 1:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$19(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 2:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$1(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 3:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$20(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 4:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$21(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 5:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$22(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 6:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$23(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 7:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$2(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 8:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$3(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 9:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$4(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 10:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$5(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 11:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$10(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 12:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$6(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 13:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$7(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 14:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$8(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 15:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$9(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 16:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$11(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 17:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$12(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 18:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$13(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 19:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$14(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 20:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$15(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 21:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$16(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            case 22:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$17(firebaseFirestoreHostApi2, obj, reply);
                                break;
                            default:
                                GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.lambda$setUp$18(firebaseFirestoreHostApi2, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        void aggregateQuery(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, InternalQueryParameters internalQueryParameters, AggregateSource aggregateSource, List<AggregateQuery> list, Boolean bool, Result<List<AggregateQueryResponse>> result);

        void clearPersistence(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, VoidResult voidResult);

        void disableNetwork(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, VoidResult voidResult);

        void documentReferenceDelete(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, DocumentReferenceRequest documentReferenceRequest, VoidResult voidResult);

        void documentReferenceGet(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, DocumentReferenceRequest documentReferenceRequest, Result<InternalDocumentSnapshot> result);

        void documentReferenceSet(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, DocumentReferenceRequest documentReferenceRequest, VoidResult voidResult);

        void documentReferenceSnapshot(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, DocumentReferenceRequest documentReferenceRequest, Boolean bool, ListenSource listenSource, Result<String> result);

        void documentReferenceUpdate(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, DocumentReferenceRequest documentReferenceRequest, VoidResult voidResult);

        void enableNetwork(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, VoidResult voidResult);

        void executePipeline(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, List<Map<String, Object>> list, Map<String, Object> map, Result<InternalPipelineSnapshot> result);

        void loadBundle(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, byte[] bArr, Result<String> result);

        void namedQueryGet(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, InternalGetOptions internalGetOptions, Result<InternalQuerySnapshot> result);

        void persistenceCacheIndexManagerRequest(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, PersistenceCacheIndexManagerRequest persistenceCacheIndexManagerRequest, VoidResult voidResult);

        void queryGet(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, Boolean bool, InternalQueryParameters internalQueryParameters, InternalGetOptions internalGetOptions, Result<InternalQuerySnapshot> result);

        void querySnapshot(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, Boolean bool, InternalQueryParameters internalQueryParameters, InternalGetOptions internalGetOptions, Boolean bool2, ListenSource listenSource, Result<String> result);

        void setIndexConfiguration(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, VoidResult voidResult);

        void setLoggingEnabled(Boolean bool, VoidResult voidResult);

        void snapshotsInSyncSetup(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, Result<String> result);

        void terminate(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, VoidResult voidResult);

        void transactionCreate(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, Long l, Long l2, Result<String> result);

        void transactionGet(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, String str2, Result<InternalDocumentSnapshot> result);

        void transactionStoreResult(String str, InternalTransactionResult internalTransactionResult, List<InternalTransactionCommand> list, VoidResult voidResult);

        void waitForPendingWrites(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, VoidResult voidResult);

        void writeBatchCommit(FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, List<InternalTransactionCommand> list, VoidResult voidResult);

        static void setUp(BinaryMessenger binaryMessenger, FirebaseFirestoreHostApi firebaseFirestoreHostApi) {
            setUp(binaryMessenger, "", firebaseFirestoreHostApi);
        }
    }
}
