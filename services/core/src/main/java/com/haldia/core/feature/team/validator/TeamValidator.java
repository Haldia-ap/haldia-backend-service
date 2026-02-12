package com.haldia.core.feature.team.validator;

import com.haldia.common.exceptionHandler.ExceptionUtils;
import com.haldia.core.feature.team.contracts.request.EmployeeHierarchyReq;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class TeamValidator {

    public void validateBuddyHierarchies(List<EmployeeHierarchyReq> employeeHierarchies) {
        Set<EmployeeHierarchyReq> visitedNodes = new HashSet<>();
        employeeHierarchies.stream().forEach(root-> validateNotBelongsToOtherHierarchy(root,visitedNodes));

        employeeHierarchies.stream().forEach(root -> validateHasCycle(root,new HashSet<>()));

    }
    private boolean validateNotBelongsToOtherHierarchy(EmployeeHierarchyReq node, Set<EmployeeHierarchyReq> visitedNodes) {
        // If this node has already been visited in the current traversal, there is a cycle
        if (visitedNodes.contains(node)) {
            throw ExceptionUtils.resourceNotFoundException("employee "+node.getAuthId()+" belongs to other hierarchy");
        }

        // Mark the current node as visited
        visitedNodes.add(node);

        // Recursively check for cycles in child nodes
        if (node.getHierarchies() != null) {
            for (EmployeeHierarchyReq child : node.getHierarchies()) {
                if (validateNotBelongsToOtherHierarchy(child, visitedNodes)) {
                    throw ExceptionUtils.resourceNotFoundException("buddy "+child.getAuthId()+" belongs to other hierarchy");
                }
            }
        }

        return false;
    }


    public boolean validateHasCycle(EmployeeHierarchyReq root,Set<EmployeeHierarchyReq> visitedNodes ) {

        return hasCycle(root,visitedNodes);
    }
    private boolean hasCycle(EmployeeHierarchyReq node, Set<EmployeeHierarchyReq> visitedNodes) {
        // If this node has already been visited in the current traversal, there is a cycle
        if (visitedNodes.contains(node)) {
            throw ExceptionUtils.resourceNotFoundException("Employee hierarchy has cycle for "+node.getAuthId());
        }

        // Mark the current node as visited
        visitedNodes.add(node);

        // Recursively check for cycles in child nodes
        if (node.getHierarchies() != null) {
            for (EmployeeHierarchyReq child : node.getHierarchies()) {
                if (hasCycle(child, visitedNodes)) {
                    throw ExceptionUtils.resourceNotFoundException("Employee hierarchy has cycle for "+child.getAuthId());
                }
            }
        }

        // Remove the current node from the visited set after processing its children
        visitedNodes.remove(node);

        return false;
    }

}
