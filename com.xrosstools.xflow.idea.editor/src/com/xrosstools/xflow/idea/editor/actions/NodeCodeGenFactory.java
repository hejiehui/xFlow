package com.xrosstools.xflow.idea.editor.actions;

import com.xrosstools.idea.gef.actions.codegen.GeneratorFactory;
import com.xrosstools.idea.gef.actions.codegen.SimpleImplGenerator;
import com.xrosstools.xflow.idea.editor.model.NodeType;

public class NodeCodeGenFactory extends GeneratorFactory {
    public static final String AUTO_ACTIVITY = "AutoActivity";

    private static final String AUTO_ACTIVITY_BODY =
                    "    @Override\n"+
                    "    public void execute(XflowContext context) {\n" +
                    "    }";

    public static final String TASK_ACTIVITY = "TaskActivity";

    private static final String[] TASK_ACTIVITY_BODY = new String[]{
                    "    @Override\n" +
                    "    public List<Task> create(XflowContext context) {\n" +
                    "        return null;\n" +
                    "    }",

                    "    @Override\n" +
                    "    public boolean submit(XflowContext context, List<Task> tasks, Task task) {\n" +
                    "        return false;\n" +
                    "    }",
    };

    private static final String[] TASK_ACTIVITY_IMPORTS = new String[]{
                    "com.xrosstools.xflow.*",
                    "java.util.List"
    };

    public static final String EVENT_ACTIVITY = "EventActivity";

    private static final String[] EVENT_ACTIVITY_BODY = new String[]{
                    "    @Override\n" +
                    "    public EventSpec specify(XflowContext context) {\n" +
                    "        return null;\n" +
                    "    }",

                    "    @Override\n" +
                    "    public void notify(XflowContext context, EventSpec spec, Event event) {\n" +
                    "    }",
    };

    public static final String SUBFLOW_ACTIVITY = "SubflowActivity";

    private static final String[] SUBFLOW_ACTIVITY_BODY = new String[]{
                    "    @Override\n" +
                    "    public XflowContext createContext(XflowContext parentContext) {\n" +
                    "        XflowContext childContext = new XflowContext();\n" +
                    "        return childContext;\n" +
                    "    }",

                    "    @Override\n" +
                    "    public void mergeSubflow(XflowContext parentContext, XflowContext subFlowContext) {\n" +
                    "    }",
    };

    public static final String BINARY_ROUTER = "BinaryRouter";

    private static final String BINARY_ROUTER_BODY =
                    "    @Override\n" +
                    "    public boolean route(XflowContext context) {\n" +
                    "        return false;\n" +
                    "    }";

    public static final String EXCLUSIVE_ROUTER = "ExclusiveRouter";

    private static final String EXCLUSIVE_ROUTER_BODY =
                    "    @Override\n" +
                    "    public String route(XflowContext context) {\n" +
                    "        return null;\n" +
                    "    }";

    public static final String INCLUSIVE_ROUTER = "InclusiveRouter";

    private static final String INCLUSIVE_ROUTER_BODY =
                    "    @Override\n" +
                    "    public String[] route(XflowContext context) {\n" +
                    "        return null;\n" +
                    "    }";

    private static final String[] IMPORTS = new String[]{
            "com.xrosstools.xflow.*",
    };

    public static final String[] AWARES = new String[] {AUTO_ACTIVITY, EXCLUSIVE_ROUTER, SUBFLOW_ACTIVITY};

    public static final NodeCodeGenFactory INSTANCE = new NodeCodeGenFactory();

    public NodeCodeGenFactory() {
        register(NodeType.AUTO_ACTIVITY.getDisplayName(), new SimpleImplGenerator().setInterfaceName(AUTO_ACTIVITY).setMethods(AUTO_ACTIVITY_BODY).setImports(IMPORTS));
        register(NodeType.TASK_ACTIVITY.getDisplayName(), new SimpleImplGenerator().setInterfaceName(TASK_ACTIVITY).setMethods(TASK_ACTIVITY_BODY).setImports(TASK_ACTIVITY_IMPORTS));
        register(NodeType.EVENT_ACTIVITY.getDisplayName(), new SimpleImplGenerator().setInterfaceName(EVENT_ACTIVITY).setMethods(EVENT_ACTIVITY_BODY).setImports(IMPORTS));
        register(NodeType.SUBFLOW_ACTIVITY.getDisplayName(), new SimpleImplGenerator().setInterfaceName(SUBFLOW_ACTIVITY).setMethods(SUBFLOW_ACTIVITY_BODY).setImports(IMPORTS));
        register(NodeType.BINARY_ROUTER.getDisplayName(), new SimpleImplGenerator().setInterfaceName(BINARY_ROUTER).setMethods(BINARY_ROUTER_BODY).setImports(IMPORTS));
        register(NodeType.EXCLUSIVE_ROUTER.getDisplayName(), new SimpleImplGenerator().setInterfaceName(EXCLUSIVE_ROUTER).setMethods(EXCLUSIVE_ROUTER_BODY).setImports(IMPORTS));
        register(NodeType.INCLUSIVE_ROUTER.getDisplayName(), new SimpleImplGenerator().setInterfaceName(INCLUSIVE_ROUTER).setMethods(INCLUSIVE_ROUTER_BODY).setImports(IMPORTS));
    }
}