package com.xrosstools.xflow.idea.editor;

import com.intellij.openapi.fileEditor.FileEditorPolicy;
import com.intellij.openapi.fileTypes.FileType;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import com.xrosstools.idea.gef.AbstractDiagramEditorProvider;
import com.xrosstools.idea.gef.PanelContentProvider;
import com.xrosstools.gef.ContentProvider;
import com.xrosstools.xflow.idea.editor.model.XflowDiagram;
import org.jetbrains.annotations.NotNull;

public class XflowEditorProvider extends AbstractDiagramEditorProvider<XflowDiagram> {
    @Override
    public FileType getFileType() {
        return XflowFileType.INSTANCE;
    }

    @Override
    public String getExtention() {
        return XflowFileType.EXTENSION;
    }

    @NotNull
    @Override
    public String getEditorTypeId() {
        return "Xross Flow Edtitor";
    }

    @Override
    public PanelContentProvider<XflowDiagram> createPanelContentProvider(@NotNull Project project, @NotNull VirtualFile virtualFile) {
        return new XflowPanelContentProvider(project, virtualFile);
    }

    public ContentProvider<XflowDiagram> createContentProvider(VirtualFile virtualFile) {
        //TODO is this right? using url instead of relative path?
        return new XflowContentProvider(virtualFile.getUrl(), virtualFile.getNameWithoutExtension());
    }

    @NotNull
    @Override
    public FileEditorPolicy getPolicy() {
        return FileEditorPolicy.HIDE_DEFAULT_EDITOR;
    }
}
