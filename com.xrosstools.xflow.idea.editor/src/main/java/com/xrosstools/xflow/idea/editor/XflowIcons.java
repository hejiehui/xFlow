package com.xrosstools.xflow.idea.editor;

import javax.swing.*;
import java.net.URL;

public interface XflowIcons {
    Icon XFLOW_ICON = loadIcon("/icons/xflow.png");
    Icon FLOW_ICON = loadIcon("/icons/flow.png");
    Icon START_ICON = loadIcon("/icons/start.png");
    Icon END_ICON = loadIcon("/icons/end.png");
    Icon LINK_ICON = loadIcon("/icons/link.png");

    Icon AUTO_ACTIVITY_ICON = loadIcon("/icons/auto_activity.png");
    Icon TASK_ACTIVITY_ICON = loadIcon("/icons/task_activity.png");
    Icon EVENT_ACTIVITY_ICON = loadIcon("/icons/event_activity.png");
    Icon WAIT_ACTIVITY_ICON = loadIcon("/icons/wait_activity.png");
    Icon SUBFLOW_ACTIVITY_ICON = loadIcon("/icons/subflow_activity.png");

    Icon INCLUSIVE_ROUTER_ICON = loadIcon("/icons/inclusive_router.png");
    Icon EXCLUSIVE_ROUTER_ICON = loadIcon("/icons/exclusive_router.png");
    Icon PARALLEL_ROUTER_ICON = loadIcon("/icons/parallel_router.png");
    Icon BINARY_ROUTER_ICON = loadIcon("/icons/binary_router.png");

    Icon PROPERTIES_ICON = loadIcon("/icons/properties.png");
    Icon PROPERTY_ICON = loadIcon("/icons/property.png");

    Icon GENERATE_HELPER_ICON = loadIcon("/icons/generate_helper.png");

    static Icon loadIcon(String path) {
        try {
            URL url = XflowIcons.class.getResource(path);
            return url != null ? new ImageIcon(url) : null;
        } catch (Throwable e) {
            return null;
        }
    }
}
