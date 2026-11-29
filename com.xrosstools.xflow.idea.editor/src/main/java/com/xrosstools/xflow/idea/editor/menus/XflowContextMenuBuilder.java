package com.xrosstools.xflow.idea.editor.menus;

import com.xrosstools.gef.ContextMenuBuilder;
import com.xrosstools.idea.gef.actions.Action;
import com.xrosstools.idea.gef.actions.ImplementationMenuBuilder;
import com.xrosstools.idea.gef.actions.PropertyMenuBuilder;
import com.xrosstools.idea.gef.commands.PropertyChangeCommand;
import com.xrosstools.idea.gef.parts.EditPart;
import com.xrosstools.idea.gef.routers.RouterStyle;
import com.xrosstools.xflow.idea.editor.actions.NodeGeneratorAction;
import com.xrosstools.xflow.idea.editor.model.*;
import com.xrosstools.xflow.idea.editor.parts.BaseNodePart;
import com.xrosstools.xflow.idea.editor.parts.LinkPart;
import com.xrosstools.xflow.idea.editor.parts.XflowDiagramPart;
import com.xrosstools.xflow.idea.editor.parts.XflowPart;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class XflowContextMenuBuilder extends ContextMenuBuilder<XflowDiagram> implements PropertyConstants {
    private XflowDiagram diagram;

    public void contentChanged(XflowDiagram diagram) {
        this.diagram = diagram;
    }

    @Override
    public List<Action> buildContextMenu(Object selected) {
        EditPart part = (EditPart)selected;
        List<Action> menu = new ArrayList<>();
        if(part instanceof XflowDiagramPart) {
            buildDiagramContextMenu(menu, (XflowDiagramPart) part);
        } else if(part instanceof XflowPart) {
            buildFlowContextMenu(menu, (XflowPart)part);
        } else if(part instanceof BaseNodePart) {
            buildNodeContextMenu(menu, (BaseNodePart)part);
        } else if(part instanceof LinkPart) {
            buildLinkContextMenu(menu, (LinkPart)part);
        }

        return menu;
    }

    private void buildDiagramContextMenu(List<Action> menu, XflowDiagramPart part) {
        XflowDiagram diagram = (XflowDiagram)part.getModel();
        PropertyMenuBuilder.buildPropertyMenu(menu, PROPERTIES_CATEGORY, "property", diagram);
    }

    private void buildFlowContextMenu(List<Action> menu, XflowPart part) {
        Xflow xflow = (Xflow)part.getModel();
        PropertyMenuBuilder.buildPropertyMenu(menu, PROPERTIES_CATEGORY, "property", xflow);
    }

    private void buildNodeContextMenu(List<Action> menu, BaseNodePart part) {
        BaseNode node = (BaseNode)part.getModel();

        if(NodeType.isReferToClass(node.getType()) || NodeType.isReferToClassMethod(node.getType()))
            menu.add(new NodeGeneratorAction(node));

        if(NodeType.isReferToClass(node.getType())) {
            ImplementationMenuBuilder.buildImplementationMenu(menu, node, PROP_IMPLEMENTATION, false);
            addSeparator(menu);
        }

        if(NodeType.isReferToClassMethod(node.getType())) {
            ImplementationMenuBuilder.buildImplementationMenu(menu, node, PROP_IMPLEMENTATION, true);
            addSeparator(menu);
        }

        if(NodeType.isPropertiesSupported(node.getType())) {
            String implementation = (String) node.get(PROP_IMPLEMENTATION).get();
            PropertyMenuBuilder.addPredefinedPropertiesMenu(menu, node, PROPERTIES_CATEGORY, implementation);
            PropertyMenuBuilder.buildPropertyMenu(menu, PROPERTIES_CATEGORY, "property", node);
        }
    }

    private void buildLinkContextMenu(List<Action> menu, LinkPart part) {
        Link link = (Link)part.getModel();
        RouterStyle curStyle = link.getStyle();
        for(RouterStyle style: RouterStyle.values()) {
            if(curStyle != style)
                menu.add(createItem(style.getDisplayName(), false, new PropertyChangeCommand(link, PROP_STYLE, curStyle, style)));
        }
    }
}
