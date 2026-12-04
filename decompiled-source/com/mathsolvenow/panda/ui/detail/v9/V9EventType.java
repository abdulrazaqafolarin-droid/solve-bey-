package com.mathsolvenow.panda.ui.detail.v9;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: V9EventType.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9EventType;", "", "<init>", "()V", "Command", "Type", "ContentSection", "ContentSectionType", "ContentType", "ContentSubSection", "ComponentType", "SolvingJsonKey", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class V9EventType {

    @NotNull
    public static final V9EventType INSTANCE = new V9EventType();

    /* JADX INFO: compiled from: V9EventType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9EventType$Command;", "", "<init>", "()V", "PENDING", "", "DONE", "KEEPALIVE", "ERROR", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Command {

        @NotNull
        public static final String DONE = "done";

        @NotNull
        public static final String ERROR = "error";

        @NotNull
        public static final Command INSTANCE = new Command();

        @NotNull
        public static final String KEEPALIVE = "keepalive";

        @NotNull
        public static final String PENDING = "pending";
    }

    /* JADX INFO: compiled from: V9EventType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9EventType$ComponentType;", "", "<init>", "()V", "QUESTION_THINKING", "", "ANSWER_CHEMISTRY_PIC", "FINAL_ANSWER", "QUESTIONS_STEP_STYLE", "QUESTION_SINGLE", "QUESTION_MULTIPLE", "QUESTION_MARKDOWN", "CHART_STEPS_SINGLE", "JSXGRAPH_STEPS_SINGLE", "LEGACY_GEOGEBRA_GRAPH", "ANIMATED_ILLUSTRATION", "VIDEO_ENTRY", "IMAGE_GALLERY", "GRAPH", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ComponentType {

        @NotNull
        public static final String ANIMATED_ILLUSTRATION = "animated_illustration";

        @NotNull
        public static final String ANSWER_CHEMISTRY_PIC = "answer_chemistry_pic";

        @NotNull
        public static final String CHART_STEPS_SINGLE = "chart_steps_single";

        @NotNull
        public static final String FINAL_ANSWER = "final_answer";

        @NotNull
        public static final String GRAPH = "graph";

        @NotNull
        public static final String IMAGE_GALLERY = "image_gallery";

        @NotNull
        public static final ComponentType INSTANCE = new ComponentType();

        @NotNull
        public static final String JSXGRAPH_STEPS_SINGLE = "jsxgraph_steps_single";

        @NotNull
        public static final String LEGACY_GEOGEBRA_GRAPH = "legacy_geogebra_graph";

        @NotNull
        public static final String QUESTIONS_STEP_STYLE = "questions_step_style";

        @NotNull
        public static final String QUESTION_MARKDOWN = "question_markdown";

        @NotNull
        public static final String QUESTION_MULTIPLE = "question_multiple";

        @NotNull
        public static final String QUESTION_SINGLE = "question_single";

        @NotNull
        public static final String QUESTION_THINKING = "question_thinking";

        @NotNull
        public static final String VIDEO_ENTRY = "video_entry";
    }

    /* JADX INFO: compiled from: V9EventType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9EventType$ContentSection;", "", "<init>", "()V", "OCR", "", "QUESTION_TYPE", "THINKING", "SOLVING", "ERROR", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ContentSection {

        @NotNull
        public static final String ERROR = "error";

        @NotNull
        public static final ContentSection INSTANCE = new ContentSection();

        @NotNull
        public static final String OCR = "ocr";

        @NotNull
        public static final String QUESTION_TYPE = "questionType";

        @NotNull
        public static final String SOLVING = "solving";

        @NotNull
        public static final String THINKING = "thinking";
    }

    /* JADX INFO: compiled from: V9EventType.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\r\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9EventType$ContentSectionType;", "", "<init>", "()V", "JSON", "", "MARKDOWN", "JSON_OVERWRITE", "MARKDOWN_OVERWRITE", "isJson", "", "type", "isMarkdown", "isOverwrite", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ContentSectionType {

        @NotNull
        public static final ContentSectionType INSTANCE = new ContentSectionType();

        @NotNull
        public static final String JSON = "json";

        @NotNull
        public static final String JSON_OVERWRITE = "json/overwrite";

        @NotNull
        public static final String MARKDOWN = "markdown";

        @NotNull
        public static final String MARKDOWN_OVERWRITE = "markdown/overwrite";

        public final boolean isJson(@Nullable String type) {
            if (Intrinsics.areEqual(type, "json")) {
                return true;
            }
            return type != null && StringsKt.contains$default(type, "json", false, 2, (Object) null);
        }

        public final boolean isMarkdown(@Nullable String type) {
            if (Intrinsics.areEqual(type, "markdown")) {
                return true;
            }
            return type != null && StringsKt.contains$default(type, "markdown", false, 2, (Object) null);
        }

        public final boolean isOverwrite(@Nullable String type) {
            return type != null && StringsKt.contains$default(type, "overwrite", false, 2, (Object) null);
        }
    }

    /* JADX INFO: compiled from: V9EventType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9EventType$ContentSubSection;", "", "<init>", "()V", "THINKING_OUTPUT", "", "SOLVING_OUTPUT", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ContentSubSection {

        @NotNull
        public static final ContentSubSection INSTANCE = new ContentSubSection();

        @NotNull
        public static final String SOLVING_OUTPUT = "solving-output";

        @NotNull
        public static final String THINKING_OUTPUT = "thinking-output";
    }

    /* JADX INFO: compiled from: V9EventType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9EventType$ContentType;", "", "<init>", "()V", "JSON", "", "MARKDOWN", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ContentType {

        @NotNull
        public static final ContentType INSTANCE = new ContentType();

        @NotNull
        public static final String JSON = "json";

        @NotNull
        public static final String MARKDOWN = "markdown";
    }

    /* JADX INFO: compiled from: V9EventType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9EventType$SolvingJsonKey;", "", "<init>", "()V", "FINAL_ANSWER", "", "QUESTIONS_STEP_STYLE", "QUESTION_SINGLE", "QUESTION_MULTIPLE", "ANSWER_CHEMISTRY_PIC", "CHART_STEPS_SINGLE", "JSXGRAPH_STEPS_SINGLE", "ANIMATED_ILLUSTRATION", "VIDEO_ENTRY", "IMAGE_GALLERY", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SolvingJsonKey {

        @NotNull
        public static final String ANIMATED_ILLUSTRATION = "animated_illustration";

        @NotNull
        public static final String ANSWER_CHEMISTRY_PIC = "answer_chemistry_pic";

        @NotNull
        public static final String CHART_STEPS_SINGLE = "chart_steps_single";

        @NotNull
        public static final String FINAL_ANSWER = "final_answer";

        @NotNull
        public static final String IMAGE_GALLERY = "image_gallery";

        @NotNull
        public static final SolvingJsonKey INSTANCE = new SolvingJsonKey();

        @NotNull
        public static final String JSXGRAPH_STEPS_SINGLE = "jsxgraph_steps_single";

        @NotNull
        public static final String QUESTIONS_STEP_STYLE = "questions_step_style";

        @NotNull
        public static final String QUESTION_MULTIPLE = "question_multiple";

        @NotNull
        public static final String QUESTION_SINGLE = "question_single";

        @NotNull
        public static final String VIDEO_ENTRY = "video_entry";
    }

    /* JADX INFO: compiled from: V9EventType.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9EventType$Type;", "", "<init>", "()V", "INIT", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Type {

        @NotNull
        public static final String INIT = "init";

        @NotNull
        public static final Type INSTANCE = new Type();
    }

    private V9EventType() {
    }
}
