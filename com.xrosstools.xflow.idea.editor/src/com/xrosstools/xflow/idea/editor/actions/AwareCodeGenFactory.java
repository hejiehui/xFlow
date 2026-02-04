package com.xrosstools.xflow.idea.editor.actions;

import com.xrosstools.idea.gef.actions.CodeGenHelper;
import com.xrosstools.idea.gef.actions.codegen.GeneratorFactory;
import com.xrosstools.idea.gef.actions.codegen.SimpleImplGenerator;
import com.xrosstools.xflow.idea.editor.model.BaseNode;
import com.xrosstools.xflow.idea.editor.model.PropertyConstants;

import java.util.Set;

public class AwareCodeGenFactory extends GeneratorFactory {
    public static final String NODE_CONFIG_AWARE = "NodeConfigAware";

    private static final String NODE_CONFIG_AWARE_BODY =
                    "    @Override\n" +
                    "    public void initNodeConfig(DataMap config) {\n" +
                    "    }";

    public static final String GLOBAL_CONFIG_AWARE = "GlobalConfigAware";

    private static final String GLOBAL_CONFIG_AWARE_BODY =
                    "    @Override\n" +
                    "    public void initGlobalConfig(DataMap config) {\n" +
                    "    }";

    public static final String FLOW_CONFIG_AWARE = "FlowConfigAware";

    private static final String FLOW_CONFIG_AWARE_BODY =
                    "    @Override\n" +
                    "    public void initFlowConfig(DataMap config) {\n" +
                    "    }";

    private static final String IMPORTS = "com.xrosstools.xflow.*";

    public static final String[] AWARES = new String[] {NODE_CONFIG_AWARE, FLOW_CONFIG_AWARE, GLOBAL_CONFIG_AWARE};

    public static final AwareCodeGenFactory INSTANCE = new AwareCodeGenFactory();

    public AwareCodeGenFactory() {
        register(NODE_CONFIG_AWARE, new ConfigAwareCodeGen().setInterfaceName(NODE_CONFIG_AWARE).setMethods(NODE_CONFIG_AWARE_BODY).setImports(IMPORTS));
        register(FLOW_CONFIG_AWARE, new SimpleImplGenerator().setInterfaceName(FLOW_CONFIG_AWARE).setMethods(FLOW_CONFIG_AWARE_BODY).setImports(IMPORTS));
        register(GLOBAL_CONFIG_AWARE, new SimpleImplGenerator().setInterfaceName(GLOBAL_CONFIG_AWARE).setMethods(GLOBAL_CONFIG_AWARE_BODY));
    }

    private static class ConfigAwareCodeGen extends SimpleImplGenerator {
        private static final String FIELD_TEMPLATE = "private static final String %s = \"%s\";";

        public <T> String[] generateFields(T model) {
            String[] fields = EMPTY;
            if(model instanceof BaseNode) {
                Set<String> names = ((BaseNode)model).keySet(PropertyConstants.PROPERTIES_CATEGORY);
                fields = new String[names.size()];
                int i = 0;
                for(String name: names) {
                    fields[i++] = String.format(FIELD_TEMPLATE, CodeGenHelper.toConstantName(name), name);
                }
            }
            return fields;
        }
    }
}