package com.xrosstools.xflow.idea.editor;

import com.xrosstools.gef.AbstractContentProvider;
import com.xrosstools.gef.ContextMenuBuilder;
import com.xrosstools.gef.EditorInteraction;
import com.xrosstools.idea.gef.actions.Action;
import com.xrosstools.idea.gef.parts.AbstractTreeEditPart;
import com.xrosstools.idea.gef.parts.EditPart;
import com.xrosstools.idea.gef.parts.EditPartFactory;
import com.xrosstools.xflow.idea.editor.actions.GenerateHelperAction;
import com.xrosstools.xflow.idea.editor.menus.XflowContextMenuBuilder;
import com.xrosstools.xflow.idea.editor.menus.XflowContextMenuProvider;
import com.xrosstools.xflow.idea.editor.model.*;
import com.xrosstools.xflow.idea.editor.parts.XflowPartFactory;
import com.xrosstools.xflow.idea.editor.treeparts.XflowTreePartFactory;

import javax.swing.*;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class XflowContentProvider extends AbstractContentProvider<XflowDiagram> implements XflowIcons {
    private XflowDiagram diagram;
    private String uri;
    private String fileName;

    private XflowDiagramFactory factory = new XflowDiagramFactory();

    private Map<Icon, String> iconStringMap = new HashMap<Icon, String>();

    public XflowContentProvider(String uri) {
        this(uri, getFileName(uri));
    }

    public XflowContentProvider(String uri, String fileName) {
        this.uri = uri;
        this.fileName = fileName;
        initIconMap();
    }

    @Override
    public ContextMenuBuilder<XflowDiagram> createContextMenuBuilder() {
        return new XflowContextMenuBuilder();
    }

    private void initIconMap() {
        iconStringMap.put(XFLOW_ICON, "xflow");
        iconStringMap.put(FLOW_ICON, "flow");
        iconStringMap.put(START_ICON, "start");
        iconStringMap.put(END_ICON, "end");
        iconStringMap.put(LINK_ICON, "link");

        iconStringMap.put(AUTO_ACTIVITY_ICON, "auto_activity");
        iconStringMap.put(TASK_ACTIVITY_ICON, "task_activity");
        iconStringMap.put(EVENT_ACTIVITY_ICON, "event_activity");
        iconStringMap.put(WAIT_ACTIVITY_ICON, "wait_activity");
        iconStringMap.put(SUBFLOW_ACTIVITY_ICON, "subflow_activity");

        iconStringMap.put(INCLUSIVE_ROUTER_ICON, "inclusive_router");
        iconStringMap.put(EXCLUSIVE_ROUTER_ICON, "exclusive_router");
        iconStringMap.put(PARALLEL_ROUTER_ICON, "parallel_router");
        iconStringMap.put(BINARY_ROUTER_ICON, "binary_router");

        iconStringMap.put(PROPERTIES_ICON, "properties");
        iconStringMap.put(PROPERTY_ICON, "property");

        iconStringMap.put(GENERATE_HELPER_ICON, "generate_helper");
    }

    @Override
    public Map<Icon, String> getIconMap() {
        return iconStringMap;
    }

    @Override
    public XflowDiagram convert(String text) throws Exception {
        //new ByteArrayInputStream(text.getBytes(virtualFile.getCharset()))));
        diagram = factory.getFromXML(DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new ByteArrayInputStream(text.getBytes())));
        return diagram;
    }

    @Override
    public String convert(XflowDiagram diagram) throws Exception {
        return XflowDiagramFactory.format(factory.convertToXML(diagram));
    }


    @Override
    public List<Action> getPaletteItems() {
        EditorInteraction<XflowDiagram> editorInteraction = getEditorInteraction();
        List<Action> actions = new ArrayList<>();
        actions.add(createConnectionAction("Link", Link.class, LINK_ICON));

        actions.add(createModelAction("Xflow", Xflow.class, XFLOW_ICON));

        for(NodeType type: NodeType.values()) {
            actions.add(createModelAction(type.getDisplayName(), type.getTypeClass(), type.getTypeIcon()));
        }

        actions.add(register(new GenerateHelperAction(fileName, uri, diagram)));
        return actions;
    }

    @Override
    public EditPartFactory createEditPartFactory() {
        return new XflowPartFactory(null);
    }

    @Override
    public EditPartFactory createTreePartFactory() {
        return new XflowTreePartFactory();
    }
}
