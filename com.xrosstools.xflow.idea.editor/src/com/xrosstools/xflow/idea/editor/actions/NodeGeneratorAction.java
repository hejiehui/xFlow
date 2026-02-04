package com.xrosstools.xflow.idea.editor.actions;

import com.intellij.openapi.project.Project;
import com.xrosstools.idea.gef.actions.codegen.AbstractOptionalGeneratorAction;
import com.xrosstools.idea.gef.actions.codegen.ImplementationGenerator;
import com.xrosstools.idea.gef.commands.Command;
import com.xrosstools.idea.gef.commands.PropertyChangeCommand;
import com.xrosstools.idea.gef.util.IPropertySource;
import com.xrosstools.xflow.idea.editor.model.BaseNode;
import com.xrosstools.xflow.idea.editor.model.PropertyConstants;
import com.xrosstools.xflow.idea.editor.model.RouterNode;

import java.util.ArrayList;
import java.util.List;

import static com.xrosstools.idea.gef.actions.CodeGenHelper.toClassName;

public class NodeGeneratorAction extends AbstractOptionalGeneratorAction {
    private NodeCodeGenFactory nodeCodeGenFactory = NodeCodeGenFactory.INSTANCE;
    private AwareCodeGenFactory awareCodeGenFactory = AwareCodeGenFactory.INSTANCE;

    public String getDefaultClassName(IPropertySource source, String classType) {
        String suffix = source instanceof RouterNode ? "router" : "activity";
        String name = String.format("%s %s", source.getPropertyValue(PropertyConstants.PROP_ID), suffix);
        return toClassName(name);
    }

    public String getOptionMessage(IPropertySource source, String classType) {
        return "Implement optional awareness";
    }

    public String[] getOptions(IPropertySource source, String property) {
        return AwareCodeGenFactory.AWARES;
    }

    public List<ImplementationGenerator> getGenerators(IPropertySource source, String classType, List<String> selectedOptions) {
        List<ImplementationGenerator> generators = new ArrayList<>();
        generators.add(nodeCodeGenFactory.getGenerator(classType));

        //Generate awareness code
        for(String sel: selectedOptions) {
            generators.add(awareCodeGenFactory.getGenerator(sel));
        }

        return generators;
    }

    @Override
    public Command createCommand(IPropertySource source, String classType, String fullClassName, List<String> selectedOptions) {
        return new PropertyChangeCommand(source, PropertyConstants.PROP_IMPLEMENTATION, fullClassName);
    }

    public NodeGeneratorAction(Project project, BaseNode node){
        super(project, node, node.getType().getDisplayName());
    }
}
